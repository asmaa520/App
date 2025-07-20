package com.asmaa.app2

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    lateinit var browsingActionBtn: Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        browsingActionBtn=findViewById(R.id.browsing_action_btn)
        browsingActionBtn.setOnClickListener{
            val browsingIntent=Intent(Intent.ACTION_VIEW)
            browsingIntent.data= Uri.parse("https://www.google.com")
            startActivity(browsingIntent)
        }

    }
}