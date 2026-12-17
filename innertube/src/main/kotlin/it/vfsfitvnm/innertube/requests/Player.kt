package it.vfsfitvnm.innertube.requests

import io.ktor.client.call.body
import io.ktor.client.request.header
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.HttpHeaders
import it.vfsfitvnm.innertube.Innertube
import it.vfsfitvnm.innertube.models.PlayerResponse
import it.vfsfitvnm.innertube.models.bodies.PlayerBody
import it.vfsfitvnm.innertube.utils.runCatchingNonCancellable

suspend fun Innertube.player(body: PlayerBody) = runCatchingNonCancellable {
    client.post(player) {
        val playbackClient = body.context.client
        playbackClient.userAgent?.let { header(HttpHeaders.UserAgent, it) }
        if (playbackClient.clientName == "VISIONOS") {
            header("X-YouTube-Client-Name", "101")
        }
        header("X-YouTube-Client-Version", playbackClient.clientVersion)
        setBody(body)
        mask("playabilityStatus.status,playerConfig.audioConfig,streamingData.adaptiveFormats,videoDetails.videoId")
    }.body<PlayerResponse>()
}
