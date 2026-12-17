<div align="center">
    <img src="./app/src/main/ic_launcher-playstore.png" width="128" height="128" style="display: block; margin: 0 auto"/>
    <h1>ViMusic</h1>
    <p>An Android application for streaming music from YouTube Music</p>
</div>

This fork has all the latest fixes as of December 17, 2026 is based on [ViMusic](https://github.com/vfsfitvnm/ViMusic), originally created by [vfsfitvnm](https://github.com/vfsfitvnm). Thanks to vfsfitvnm and the ViMusic contributors for their work.

## Changes in this version

### December 17, 2026

These changes are relative to [upstream ViMusic commit `6e83b8b`](https://github.com/vfsfitvnm/ViMusic/commit/6e83b8b).

| Area          | What changed                                                                                                     | Source files                                                                                                                                                                                                                                                                                                                                                      |
| ------------- | ---------------------------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Playback      | Replaced the playback client rejected by YouTube Music and selected audio formats that have a stream URL.        | [Player.kt](innertube/src/main/kotlin/it/vfsfitvnm/innertube/requests/Player.kt), [Context.kt](innertube/src/main/kotlin/it/vfsfitvnm/innertube/models/Context.kt), [PlayerBody.kt](innertube/src/main/kotlin/it/vfsfitvnm/innertube/models/bodies/PlayerBody.kt), [PlayerResponse.kt](innertube/src/main/kotlin/it/vfsfitvnm/innertube/models/PlayerResponse.kt) |
| Playback fallback | Tries a second client when the primary client asks for sign-in or returns no usable audio. Uses the fallback only if it returns a playable stream for the requested video ID. | [Player.kt](innertube/src/main/kotlin/it/vfsfitvnm/innertube/requests/Player.kt), [Context.kt](innertube/src/main/kotlin/it/vfsfitvnm/innertube/models/Context.kt) |
| Playback errors | Reports unavailable or restricted tracks when YouTube Music rejects playback. Checks the video ID only on successful playback responses. | [PlayerService.kt](app/src/main/kotlin/it/vfsfitvnm/vimusic/service/PlayerService.kt), [Thumbnail.kt](app/src/main/kotlin/it/vfsfitvnm/vimusic/ui/screens/player/Thumbnail.kt) |
| Quick Picks   | Finds the Related tab by name, falls back to song search, and offers Retry when neither request returns results. | [QuickPicks.kt](app/src/main/kotlin/it/vfsfitvnm/vimusic/ui/screens/home/QuickPicks.kt), [RelatedPage.kt](innertube/src/main/kotlin/it/vfsfitvnm/innertube/requests/RelatedPage.kt)                                                                                                                                                                               |
| Search        | Clears stale suggestions when the query changes and hides history when the pause setting is enabled.             | [OnlineSearch.kt](app/src/main/kotlin/it/vfsfitvnm/vimusic/ui/screens/search/OnlineSearch.kt)                                                                                                                                                                                                                                                                     |
| Player colors | Cancels older artwork color calculations when new artwork arrives.                                               | [MainActivity.kt](app/src/main/kotlin/it/vfsfitvnm/vimusic/MainActivity.kt)                                                                                                                                                                                                                                                                                       |

---

<p align="center">
  <img src="./fastlane/metadata/android/en-US/images/phoneScreenshots/1.jpg" width="30%" />
  <img src="./fastlane/metadata/android/en-US/images/phoneScreenshots/2.jpg" width="30%" />
  <img src="./fastlane/metadata/android/en-US/images/phoneScreenshots/3.jpg" width="30%" />

  <img src="./fastlane/metadata/android/en-US/images/phoneScreenshots/4.jpg" width="30%" />
  <img src="./fastlane/metadata/android/en-US/images/phoneScreenshots/5.jpg" width="30%" />
  <img src="./fastlane/metadata/android/en-US/images/phoneScreenshots/6.jpg" width="30%" />
</p>

## Features

- Stream available songs and video audio from YouTube Music
- Background playback
- Cache audio chunks for offline playback
- Search for songs, albums, artists, videos, and playlists
- Browse Quick Picks, with song search as a fallback when recommendations are unavailable
- Bookmark artists and albums
- Import playlists
- Fetch, display and edit songs lyrics or synchronized lyrics
- Local playlist management
- Reorder songs in playlist or queue
- Light/Dark/Dynamic theme
- Skip silence
- Sleep timer
- Audio normalization
- Android Auto
- Persistent queue
- Open YouTube/YouTube Music links (`watch`, `playlist`, `channel`)
- ...

## Build and run from source

Use JDK 17 and the Android SDK with Android 13 (API 33) and Platform-Tools installed. Set `ANDROID_HOME` to your SDK directory or let Android Studio configure the SDK for the project. Add the SDK's `platform-tools` directory to your `PATH` to run `adb` from the terminal.

From the project root, run the Gradle wrapper to build the debug APK and run the unit tests.

```sh
./gradlew :app:assembleDebug test
```

On Windows, use `gradlew.bat` in place of `./gradlew`. The APK is written to `app/build/outputs/apk/debug/app-debug.apk`.

### Install on a phone with ADB

Enable **USB debugging** in Developer options, connect your phone with a USB data cable, and accept the debugging prompt. For Wi-Fi on Android 11 or later, enable **Wireless debugging** and pair the phone with your computer on the same network. [Android ADB setup guide](https://developer.android.com/tools/adb)

If a paired phone is missing from `adb devices -l`, use the **IP address & Port** shown on the main Wireless debugging screen. The pairing dialog has a separate port.

```sh
adb connect PHONE_IP:PORT
adb devices -l
```

Once your phone is listed as `device`, install and launch the APK. If multiple devices are connected, add `-s SERIAL` after `adb` in both commands.

```sh
adb install -r app/build/outputs/apk/debug/app-debug.apk
adb shell am start -n it.vfsfitvnm.vimusic.debug/it.vfsfitvnm.vimusic.MainActivity
```

The app appears as **Debug** in the launcher and can be installed alongside the release app.

## Playback

Search, recommendations, and audio streams depend on YouTube Music. If Quick Picks cannot load recommendations, it tries song search and offers **Retry** if that request also fails. Some tracks require sign-in or have regional restrictions, so availability can vary.

## Acknowledgments

- [**YouTube-Internal-Clients**](https://github.com/zerodytrash/YouTube-Internal-Clients): A python script that discovers hidden YouTube API clients. Just a research project.
- [**ionicons**](https://github.com/ionic-team/ionicons): Premium hand-crafted icons built by Ionic, for Ionic apps and web apps everywhere.

<a href="https://www.flaticon.com/authors/ilham-fitrotul-hayat" title="music icons">App icon based on icon created by Ilham Fitrotul Hayat - Flaticon</a>

## Disclaimer

This project and its contents are not affiliated with, funded, authorized, endorsed by, or in any way associated with YouTube, Google LLC or any of its affiliates and subsidiaries.

Any trademark, service mark, trade name, or other intellectual property rights used in this project are owned by the respective owners.
