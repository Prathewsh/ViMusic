package it.vfsfitvnm.innertube.requests

import io.ktor.client.call.body
import io.ktor.client.request.header
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.HttpHeaders
import it.vfsfitvnm.innertube.Innertube
import it.vfsfitvnm.innertube.models.Context
import it.vfsfitvnm.innertube.models.PlayerResponse
import it.vfsfitvnm.innertube.models.bodies.PlayerBody
import it.vfsfitvnm.innertube.utils.runCatchingNonCancellable
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withTimeoutOrNull

suspend fun Innertube.player(body: PlayerBody) = runCatchingNonCancellable {
    val response = requestPlayer(body)
    val status = response.playabilityStatus?.status
    if (status != "LOGIN_REQUIRED" &&
        (status != "OK" || response.streamingData?.highestQualityFormat != null)
    ) {
        return@runCatchingNonCancellable response
    }

    val fallback = withTimeoutOrNull(8_000) {
        runCatchingNonCancellable {
            requestPlayer(body.copy(context = Context.PlaybackFallback))
        }?.getOrNull()
    }
    currentCoroutineContext().ensureActive()

    fallback?.takeIf {
        it.playabilityStatus?.status == "OK" &&
            it.videoDetails?.videoId == body.videoId &&
            it.streamingData?.highestQualityFormat != null
    } ?: response
}

private suspend fun Innertube.requestPlayer(body: PlayerBody): PlayerResponse =
    client.post(player) {
        val playbackClient = body.context.client
        playbackClient.userAgent?.let { header(HttpHeaders.UserAgent, it) }
        when (playbackClient.clientName) {
            "VISIONOS" -> header("X-YouTube-Client-Name", "101")
            "IOS_PRODUCER" -> header("X-YouTube-Client-Name", "92")
        }
        header("X-YouTube-Client-Version", playbackClient.clientVersion)
        setBody(body)
        mask("playabilityStatus.status,playerConfig.audioConfig,streamingData.adaptiveFormats,videoDetails.videoId")
    }.body<PlayerResponse>()
