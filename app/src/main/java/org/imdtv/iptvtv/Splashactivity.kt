package org.hari14.iptvtv

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.VideoView
import androidx.activity.ComponentActivity

class SplashActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        val videoView = findViewById<VideoView>(R.id.splashVideoView)
        val videoUri = Uri.parse("android.resource://$packageName/${R.raw.frequency_splash}")
        videoView.setVideoURI(videoUri)

        videoView.setOnCompletionListener {
            goToMain()
        }

        videoView.setOnErrorListener { _, _, _ ->
            goToMain()
            true
        }

        videoView.start()
    }

    private fun goToMain() {
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }
}
