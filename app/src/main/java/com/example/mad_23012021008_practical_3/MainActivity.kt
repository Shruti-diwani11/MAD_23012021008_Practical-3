package com.example.mad_23012021008_practical_3


import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.AlarmClock
import android.provider.MediaStore
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.net.toUri


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        findViewById<Button>(R.id.buttonBrowse).setOnClickListener {
            Intent(
                Intent.ACTION_VIEW,
                findViewById<EditText>(R.id.editTextWebUrl).text.toString().toUri()
            ).also {
                startActivity(it)
            }
        }

        findViewById<Button>(R.id.buttonCall).setOnClickListener {
            Intent(
                Intent.ACTION_DIAL,
                "tel:${findViewById<EditText>(R.id.editTextPhone).text}".toUri()
            ).also {
                startActivity(it)
            }
        }

        findViewById<Button>(R.id.buttonCallLog).setOnClickListener {
            val show = Intent(Intent.ACTION_VIEW)
            show.setData("content://call_log/calls".toUri())
            startActivity(show)
        }

        findViewById<Button>(R.id.buttonGallery).setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW)
            intent.type = "image/*"
            startActivity(intent)
        }

        findViewById<Button>(R.id.buttonCamera).setOnClickListener {
            val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE).also {startActivity(it)}
        }

        findViewById<Button>(R.id.buttonAlarm).setOnClickListener {
            val intent = Intent(AlarmClock.ACTION_SHOW_ALARMS).also { startActivity(it) }
        }

        findViewById<Button>(R.id.buttonLogin).setOnClickListener {
            Intent(this, LoginActivity::class.java).putExtra("username","username").putExtra("password","password").also { startActivity(it) }
        }
    }
}
