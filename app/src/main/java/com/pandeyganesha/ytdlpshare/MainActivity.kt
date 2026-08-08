package com.pandeyganesha.ytdlpshare

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.pandeyganesha.ytdlpshare.ui.theme.YtDlpShareTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val sharedText = intent.getStringExtra(Intent.EXTRA_TEXT)
        if (!sharedText.isNullOrBlank()){
            downloadWithTermux(sharedText)
        }
        setContent {
            YtDlpShareTheme {
                Scaffold( modifier = Modifier.fillMaxSize() ) { innerPadding ->
                    Text(
                        text = sharedText ?: "No Url received",
                        modifier =  Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }

private fun downloadWithTermux(url: String){
    val intent = Intent("com.termux.RUN_COMMAND").apply{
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
                "-P",
                "/data/data/com.termux/files/home/storage/downloads/yt-dlp/videos",
                "--exec",
                "sh -c 'termux-notification -t \"yt-dlp\" -c \"Download complete\"'",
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