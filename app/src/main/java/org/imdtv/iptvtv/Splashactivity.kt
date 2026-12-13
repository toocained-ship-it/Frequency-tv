package org.imdtv.iptvtv

import android.content.Intent
import android.media.MediaPlayer
import android.os.Bundle
import android.view.SurfaceHolder
import android.view.SurfaceView
import android.widget.Toast
import androidx.activity.ComponentActivity

class SplashActivity : ComponentActivity(), SurfaceHolder.Callback {
    private var navigated = false
    private var mediaPlayer: MediaPlayer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val surfaceView = SurfaceView(this)
        surfaceView.holder.addCallback(this)
        setContentView(surfaceView)
    }

    override fun surfaceCreated(holder: SurfaceHolder) {
        try {
            val afd = resources.openRawResourceFd(R.raw.frequency_splash)
            mediaPlayer = MediaPlayer().apply {
                setDisplay(holder)
                setDataSource(afd.fileDescriptor, afd.startOffset, afd.length)
                afd.close()
                isLooping = false
                setOnPreparedListener { it.start() }
                setOnCompletionListener { goToMain() }
                setOnErrorListener { _, what, extra ->
                    Toast.makeText(this@SplashActivity, "Splash error: $what / $extra", Toast.LENGTH_LONG).show()
                    goToMain()
                    true
                }
                prepareAsync()
            }
        } catch (e: Exception) {
            Toast.makeText(this, "Splash failed: ${e.message}", Toast.LENGTH_LONG).show()
            goToMain()
        }
    }

    override fun surfaceChanged(holder: SurfaceHolder, format: Int, width: Int, height: Int) {}

    override fun surfaceDestroyed(holder: SurfaceHolder) {
        mediaPlayer?.release()
        mediaPlayer = null
    }

    private fun goToMain() {
        if (navigated) return
        navigated = true
        mediaPlayer?.release()
        mediaPlayer = null
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }
}
