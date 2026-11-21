package com.example.assignment1

import android.annotation.SuppressLint
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.Switch
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import androidx.core.graphics.toColorInt

class MainActivity : ComponentActivity() {

    private lateinit var app: LinearLayout
    private lateinit var score: TextView
    private lateinit var element: TextView
    private lateinit var perform: Button
    private lateinit var deduct: Button
    private lateinit var reset: Button
    private lateinit var finish: TextView
    private lateinit var scoreText: TextView
    private lateinit var elementText: TextView
    private lateinit var title: TextView
    private lateinit var switchMode: Switch
    private var scoreNum = 0
    private var elementNum = 0
    private var count = 0

    private val light = "#F8F8F8".toColorInt()
    private val dark = "#2A2A2A".toColorInt()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.app_layout_port)

        deduct = findViewById(R.id.btnDeduct)
        perform = findViewById(R.id.btnPerform)
        reset = findViewById(R.id.btnReset)
        element = findViewById(R.id.txtElementNum)
        score = findViewById(R.id.txtScoreNum)
        finish = findViewById(R.id.txtFinish)
        scoreText = findViewById(R.id.txtScore)
        elementText = findViewById(R.id.txtElement)
        title = findViewById(R.id.txtTitle)
        switchMode = findViewById(R.id.switchMode)
        app = findViewById(R.id.app)

        changeColour(score, scoreNum)
        lightMode()

        if(savedInstanceState != null) {
            score.text = savedInstanceState.getInt("Score").toString()
            element.text = savedInstanceState.getInt("Element").toString()
        }

        switchMode.setOnClickListener { modeSwitch(switchMode) }

        perform.setOnClickListener {
            if (elementNum < 10) {
                element.text = (++elementNum).toString()
            }
            deduct.isEnabled = true
            scoreNum += when (elementNum) {
                in 0..3 -> 1
                in 4..7 -> 2
                in 8..10 -> 3
                else -> 0
            }

            changeColour(score, scoreNum)

            score.text = scoreNum.toString()
            element.text = elementNum.toString()

            if (scoreNum == 20) {
                isFinished(deduct, perform, finish)
            }

        }

        deduct.setOnClickListener {
            if (scoreNum < 2) {
                score.text = 0.toString()
            } else {
                score.text = (scoreNum - 2).toString()
            }

            isFinished(deduct, perform, finish)
        }

        reset.setOnClickListener {
            scoreNum = 0
            elementNum = 0
            count = 0

            score.text = scoreNum.toString()
            element.text = elementNum.toString()
            score.setTextColor(Color.GRAY)

            perform.isEnabled = true
            deduct.isEnabled = false
            finish.alpha = 0.0F
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString("Score Number", score.text.toString())
        outState.putString("Element Number", element.text.toString())
        outState.putInt("Count", count)
        outState.putInt("Score", scoreNum)
        outState.putInt("Element", elementNum)
        outState.putBoolean("Perform", perform.isEnabled)
        outState.putBoolean("Deduct", deduct.isEnabled)
        outState.putBoolean("Reset", reset.isEnabled)
        outState.putFloat("Finish", finish.alpha)
        outState.putBoolean("Mode", switchMode.isChecked)
    }

    override fun onRestoreInstanceState(savedInstanceState: Bundle) {
        super.onRestoreInstanceState(savedInstanceState)
        score.text = savedInstanceState.getInt("Score").toString()
        element.text = savedInstanceState.getInt("Element").toString()
        elementNum = savedInstanceState.getInt("Element")
        scoreNum = savedInstanceState.getInt("Score")
        changeColour(score, scoreNum)
        perform.isEnabled = savedInstanceState.getBoolean("Perform")
        deduct.isEnabled = savedInstanceState.getBoolean("Deduct")
        reset.isEnabled = savedInstanceState.getBoolean("Reset")
        finish.alpha = savedInstanceState.getFloat("Finish")
        switchMode.isChecked = savedInstanceState.getBoolean("Mode")
        modeSwitch(switchMode)
    }

    private fun changeColour(text: TextView, value: Int) {
        when (value) {
            in 0..3 -> text.setTextColor(Color.rgb(255, 0, 0))
            in 4..11 -> text.setTextColor(Color.GREEN)
            in 12..20 -> text.setTextColor(Color.rgb(255, 165, 0))
        }
    }

    private fun isFinished(button1: Button, button2: Button, text: TextView){
        button1.isEnabled = false
        button2.isEnabled = false
        text.alpha = 1.0F
        Toast.makeText(this, "Performance Over.", Toast.LENGTH_SHORT).show()
    }

    @SuppressLint("SetTextI18n")
    private fun lightMode(){
        app.setBackgroundColor(light)
        title.setTextColor(dark)
        finish.setTextColor(dark)
        scoreText.setTextColor(dark)
        elementText.setTextColor(dark)
        element.setTextColor(dark)
        switchMode.text = "Light Mode"
        switchMode.setTextColor(dark)
    }

    @SuppressLint("SetTextI18n")
    private fun darkMode(){
        app.setBackgroundColor(dark)
        title.setTextColor(light)
        finish.setTextColor(light)
        scoreText.setTextColor(light)
        elementText.setTextColor(light)
        element.setTextColor(light)
        switchMode.text = "Dark Mode"
        switchMode.setTextColor(light)
    }

    private fun modeSwitch(toggle: Switch) {
        if (toggle.isChecked) {
            darkMode()
        } else { lightMode() }
    }
}