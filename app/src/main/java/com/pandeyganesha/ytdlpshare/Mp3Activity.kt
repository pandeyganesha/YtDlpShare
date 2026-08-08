package com.pandeyganesha.ytdlpshare

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity

class Mp3Activity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val url = intent.getStringExtra(Intent.EXTRA_TEXT)

        if (!url.isNullOrBlank()) {
            downloadMp3(url)
        }

        finish()
    }

    private fun downloadMp3(url: String) {

        val intent = Intent("com.termux.RUN_COMMAND").apply {

            setClassName(
                "com.termux",
                "com.termux.app.RunCommandService"
            )

            putExtra(
                "com.termux.RUN_COMMAND_PATH",
                "/data/data/com.termux/files/usr/bin/yt-dlp"
            )

            putExtra(
                "com.termux.RUN_COMMAND_ARGUMENTS",
                arrayOf(
                    "-x",
                    "--audio-format",
                    "mp3",
                    "-P",
                    "/data/data/com.termux/files/home/storage/downloads/yt-dlp/songs",
                    "--exec",
                    "sh -c 'termux-notification -t \"yt-dlp\" -c \"Song download complete\"'",
                    url
                )
            )

            putExtra(
                "com.termux.RUN_COMMAND_BACKGROUND",
                true
            )
        }

        startService(intent)
    }
}