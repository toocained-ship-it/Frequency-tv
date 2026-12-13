package org.imdtv.iptvtv

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.VideoView
import androidx.activity.ComponentActivity

class SplashActivity : ComponentActivity() {
    private var navigated = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        try {
            setContentView(R.layout.activity_splash)
            val videoView = findViewById<VideoView>(R.id.splashVideoView)
            val videoUri = Uri.parse("android.resource://$packageName/${R.raw.frequency_splash}")

            videoView.setOnPreparedListener { mp ->
                mp.isLooping = false
                videoView.start()
            }

            videoView.setOnCompletionListener {
                goToMain()
            }

            videoView.setOnErrorListener { _, _, _ ->
                goToMain()
                true
            }

            videoView.setVideoURI(videoUri)
        } catch (e: Exception) {
            goToMain()
        }
    }

    private fun goToMain() {
        if (navigated) return
        navigated = true
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }
}
