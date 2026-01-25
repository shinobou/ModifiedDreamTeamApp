package com.example.modifieddreamteamapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.btnStudent1).setOnClickListener {
            startActivity(Intent(this, BioStudent1::class.java))
        }

        findViewById<Button>(R.id.btnStudent2).setOnClickListener {
            startActivity(Intent(this, BioStudent2::class.java))
        }

        findViewById<Button>(R.id.btnStudent3).setOnClickListener {
            startActivity(Intent(this, BioStudent3::class.java))
        }

        findViewById<Button>(R.id.btnStudent4).setOnClickListener {
            startActivity(Intent(this, BioStudent4::class.java))
        }

        findViewById<Button>(R.id.btnStudent5).setOnClickListener {
            startActivity(Intent(this, BioStudent5::class.java))
        }
    }
}

