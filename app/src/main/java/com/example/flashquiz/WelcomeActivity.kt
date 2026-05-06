package com.example.flashquiz


import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class WelcomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Link this activity to its XML layout
        setContentView(R.layout.activity_welcome)

        // Get reference to Start button
        val startButton = findViewById<Button>(R.id.startButton)

        // When Start button is clicked → go to QuizActivity
        startButton.setOnClickListener {
            val intent = Intent(this, QuizActivity::class.java)
            startActivity(intent)
        }
    }
}
