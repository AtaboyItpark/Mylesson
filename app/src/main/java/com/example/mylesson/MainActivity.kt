package com.example.mylesson

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    lateinit var textQ:TextView
    lateinit var btnA: Button
    lateinit var btnB: Button
    lateinit var btnD: Button
    lateinit var btnc: Button


    var correctQuestoin = 0

  var score:0
    var  savol=listOf()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
val correctAnswer = null

QuestionGame("Abrorda nechta miya bor?", optionA = "1", optionB = "0", optionC = "0.5", optionD = "2", correctAnswer = 0)
        QuestionGame("Abror qachon odam bo'ladi?", optionA = "Hech qachon", optionB = "O'zi biladi", optionC = "O'zi ham bilmaydi", optionD = "", correctAnswer ="Hech qachon")
        QuestionGame("Doston qaysi Engilishcha so'zni zo'r aytadi?", optionA = "", optionB = "0", optionC = "0.5", optionD = "2", correctAnswer = 0)
        setContentView(R.layout.activity_main)
        var textQ = findViewById<TextView>(R.id.questoins)
        var btnA = findViewById<TextView>(R.id.questoins2)
        var btnB = findViewById<TextView>(R.id.questoins3)
        var btnc = findViewById<TextView>(R.id.questoins4)

loadAnswer()
        btnA.setOnClickListener { chekAnswer }
if (correctQuestoin < savol.size){
    val q =(correctQuestoin)
}

        }

    }

    private fun loadAnswer() {

    }
private fun checkAnswer(answer:String)