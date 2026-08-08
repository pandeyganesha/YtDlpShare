# YtDlpShare

An Android app that registers itself as a **Share target**. Share a video URL
(e.g. from the YouTube app) to YtDlpShare, and it forwards the URL to
[Termux](https://termux.dev/), which runs [`yt-dlp`](https://github.com/yt-dlp/yt-dlp)
to download the video directly on your phone — no PC required.

## How it works

1. You share a URL from any app (YouTube, browser, etc.) to **YtDlpShare**.
2. YtDlpShare reads the shared text and sends it to Termux via the
   `com.termux.RUN_COMMAND` intent (`RunCommandService`).
3. Termux runs `yt-dlp` in the background with that URL.
4. The downloaded file lands in `Download/yt-dlp/` on your device.
5. Optionally, Termux fires a notification once the download finishes.

## Requirements

- An Android device
- [Termux](https://github.com/termux/termux-app) (installed from GitHub releases, **not** the Play Store build)
- [Termux:API](https://github.com/termux/termux-api) app + package
- `yt-dlp` and `ffmpeg` installed inside Termux

## Setup & Usage

### 1. Install Termux

Install Termux from the [official GitHub release](https://github.com/termux/termux-app/releases).

### 2. Install Termux:API

Install the Termux:API APK from the [official GitHub release](https://github.com/termux/termux-api/releases).

Inside Termux:

```bash
pkg install termux-api
```

### 3. Give Termux storage access

```bash
termux-setup-storage
```

Allow the Android storage permission when prompted.

### 4. Install yt-dlp

Inside Termux:

```bash
pkg install yt-dlp
```

Install FFmpeg as well:

```bash
pkg install ffmpeg
```

### 5. Allow external apps to run Termux commands

Create/edit:

```bash
nano ~/.termux/termux.properties
```

Add:

```text
allow-external-apps=true
```

Restart Termux.

### 6. Build and install YtDlpShare

Build the Android app and install the generated APK on the phone.

The app registers itself as an Android Share target.

### 7. Grant Termux command permission

Open:

**Settings → Apps → YtDlpShare → Permissions → Additional permissions**

Enable:

**Run commands in Termux environment**

### 8. Download a video

Open YouTube and select a video.

Tap:

**Share → YtDlpShare**

The app receives the shared URL and sends it to Termux.

Termux runs:

```bash
yt-dlp -P ~/storage/downloads/yt-dlp "<URL>"
```

The video is saved in:

```text
Download/yt-dlp/
```

### 9. Download completion notification

The app can additionally pass this to yt-dlp:

```bash
--exec "sh -c 'termux-notification -t \"yt-dlp\" -c \"Download complete\"'"
```

When yt-dlp finishes, Android shows:

**yt-dlp — Download complete**

## Building from source

```bash
./gradlew assembleDebug
```

The APK is generated at `app/build/outputs/apk/debug/app-debug.apk`.

## Tech stack

- Kotlin
- Jetpack Compose
- Android `RUN_COMMAND` intent API (Termux)
