package com.example.knowledge_hub

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main2)
        val call = findViewById<TextView>(R.id.textView10)
        call.setOnClickListener {
            intent = Intent(Intent.ACTION_DIAL)
            intent.data = Uri.parse("tel:9999999")
            startActivity(intent)
        }
        val android = findViewById<CardView>(R.id.cardview1)
        android.setOnClickListener {
            intent = Intent(applicationContext, MainActivity3::class.java)
            startActivity(intent)
        }
        val ios = findViewById<CardView>(R.id.cardview4)
        ios.setOnClickListener {
            intent = Intent(applicationContext, MainActivity4::class.java)
            startActivity(intent)
        }
        val webdev = findViewById<CardView>(R.id.cardview6)
        webdev.setOnClickListener {
            intent = Intent(applicationContext, MainActivity5::class.java)
            startActivity(intent)
        }
        val ml = findViewById<CardView>(R.id.cardview2)
        ml.setOnClickListener {
            intent = Intent(applicationContext, MainActivity6::class.java)
            startActivity(intent)
        }
        val cyber=findViewById<CardView>(R.id.cardview3)
        cyber.setOnClickListener {
            intent = Intent(applicationContext, MainActivity7::class.java)
            startActivity(intent)
        }
        val fullstack=findViewById<CardView>(R.id.cardview5)
        fullstack.setOnClickListener {
            intent = Intent(applicationContext, MainActivity8::class.java)
            startActivity(intent)
        }
    }

    }
