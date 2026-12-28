package com.uygulama26.tv

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView

class MainActivity : AppCompatActivity() {
    private var player: ExoPlayer? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val playerView = findViewById<PlayerView>(R.id.playerView)
        val exoPlayer = ExoPlayer.Builder(this).build().also { player = it }
        playerView.player = exoPlayer
        exoPlayer.setMediaItem(MediaItem.fromUri("https://storage.googleapis.com/wvmedia/clear/h264/tears/tears_hd.mp4"))
        exoPlayer.prepare()
        exoPlayer.playWhenReady = true
    }
    override fun onStop() {
        super.onStop()
        player?.release()
        player = null
    }
}
