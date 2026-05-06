package com.example.flashquiz


import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
data class Question(
    val statement: String,
    val isHack: Boolean,
    val explanation: String
)

class QuizActivity : AppCompatActivity() {

    // List of questions (flashcards)
    private val questions = listOf(
        Question("Putting your phone in rice fixes water damage", false, "Rice does not effectively remove moisture."),
        Question("Turning off notifications improves focus", true, "Reducing distractions improves productivity."),
        Question("Drinking coffee dehydrates you", false, "Moderate coffee does not dehydrate."),
        Question("Making to-do lists improves productivity", true, "Lists help organise tasks."),
        Question("Charging overnight damages battery", false, "Modern phones prevent overcharging.")
    )

    private var currentIndex = 0   // Tracks current question
    private var score = 0          // Tracks correct answers

    // UI components
    private lateinit var questionText: TextView
    private lateinit var feedbackText: TextView
    private lateinit var nextButton: Button
    private lateinit var hackButton: Button
    private lateinit var mythButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)

        // Link UI elements
        questionText = findViewById(R.id.questionText)
        feedbackText = findViewById(R.id.feedbackText)
        nextButton = findViewById(R.id.nextButton)
        hackButton = findViewById(R.id.hackButton)
        mythButton = findViewById(R.id.mythButton)

        // Display first question
        displayQuestion()

        // Hack button clicked (True)
        hackButton.setOnClickListener {
            checkAnswer(true)
        }

        // Myth button clicked (False)
        mythButton.setOnClickListener {
            checkAnswer(false)
        }

        // Next button logic (loop through questions)
        nextButton.setOnClickListener {
            currentIndex++

            Log.d("QUIZ", "Moving to question index: $currentIndex")

            if (currentIndex < questions.size) {
                displayQuestion()
                feedbackText.text = ""
            } else {
                // End of quiz → go to score screen
                val intent = Intent(this, ScoreActivity::class.java)
                intent.putExtra("SCORE", score)
                intent.putExtra("TOTAL", questions.size)
                startActivity(intent)
            }
        }
    }

    // Function to display current question
    private fun displayQuestion() {
        val question = questions[currentIndex]
        questionText.text = question.statement

        Log.d("QUIZ", "Displaying: ${question.statement}")
    }

    // Function to check answer
    private fun checkAnswer(userAnswer: Boolean) {
        val correctAnswer = questions[currentIndex].isHack

        if (userAnswer == correctAnswer) {
            score++
            feedbackText.text = "Correct! ✅"
        } else {
            feedbackText.text = "Wrong! ❌"
        }

        Log.d("QUIZ", "Score: $score")
    }
}