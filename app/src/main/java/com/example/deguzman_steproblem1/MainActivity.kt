package com.example.deguzman_steproblem1

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.random.Random

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        var hScore = 0
        var rScore = 0

        val rockBtn: Button = findViewById(R.id.rock_btn)
        val paperBtn: Button = findViewById(R.id.paper_btn)
        val scissorBtn: Button = findViewById(R.id.scissor_btn)
        val resetBtn: Button = findViewById(R.id.reset_btn)

        val resultTv: TextView = findViewById(R.id.won)
        val humanScoreTv: TextView = findViewById(R.id.human_score)
        val robotScoreTv: TextView = findViewById(R.id.robot_score)
        val humanImg: ImageView = findViewById(R.id.human_img)
        val robotImg: ImageView = findViewById(R.id.robot_img)


        fun playGame(humanChoice: Int) {
            val drawables = arrayOf(R.drawable.rock, R.drawable.hand, R.drawable.scissors)
            humanImg.setImageResource(drawables[humanChoice])

            val robotChoice = Random.nextInt(3)
            robotImg.setImageResource(drawables[robotChoice])

            val choices = arrayOf("Rock", "Paper", "Scissor")

            val robotChoiceStr = choices[robotChoice]
            val humanChoiceStr = choices[humanChoice]

            val resultText = when {
                humanChoice == robotChoice -> {
                    "Tie! Both chose $robotChoiceStr"
                }

                (humanChoice == 0 && robotChoice == 2) ||
                        (humanChoice == 1 && robotChoice == 0) ||
                        (humanChoice == 2 && robotChoice == 1) -> {
                    hScore++
                    humanScoreTv.text = hScore.toString()
                    "You won! $humanChoiceStr beats $robotChoiceStr"
                }

                else -> {
                    rScore++
                    robotScoreTv.text = rScore.toString()
                    "You lost! $robotChoiceStr beats $humanChoiceStr"
                }
            }
            resultTv.text = resultText
        }


        rockBtn.setOnClickListener { playGame(0) }
        paperBtn.setOnClickListener { playGame(1) }
        scissorBtn.setOnClickListener { playGame(2) }

        resetBtn.setOnClickListener {
            hScore = 0
            rScore = 0
            humanScoreTv.text = "0"
            robotScoreTv.text = "0"
            resultTv.text = "Game Reset"
            humanImg.setImageResource(R.drawable.human)
            robotImg.setImageResource(R.drawable.robot)
        }


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
