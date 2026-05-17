package com.example.myapplication

import android.net.Uri
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.MediaController
import kotlinx.android.synthetic.main.activity_vedio.*

class VedioActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_vedio)

        videoView.setVideoURI(Uri.parse("android.resource://" + packageName + "/" +R.raw.vedio))
        val med=MediaController(this)
        videoView.setMediaController(med)
        videoView.start()
    }
}