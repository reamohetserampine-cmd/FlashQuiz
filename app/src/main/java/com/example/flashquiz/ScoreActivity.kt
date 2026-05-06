package com.example.flashquiz
import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class ScoreActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_score)

        val scoreText = findViewById<TextView>(R.id.scoreText)
        val feedbackText = findViewById<TextView>(R.id.finalFeedback)
        val reviewButton = findViewById<Button>(R.id.reviewButton)

        // Get data from QuizActivity
        val score = intent.getIntExtra("SCORE", 0)
        val total = intent.getIntExtra("TOTAL", 0)

        // Display score
        scoreText.text = "Score: $score / $total"

        // Personalized feedback
        feedbackText.text = when {
            score == total -> "Master Hacker! 🧠"
            score >= total / 2 -> "Good job! 👍"
            else -> "Stay Safe Online! ⚠️"
        }

        // Go to Review screen
        reviewButton.setOnClickListener {
            val intent = Intent(this, ReviewActivity::class.java)
            startActivity(intent)
        }
    }
}