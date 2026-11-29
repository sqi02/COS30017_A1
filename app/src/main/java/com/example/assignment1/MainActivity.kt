package com.example.assignment1

import android.annotation.SuppressLint
import android.graphics.Color
import android.os.Bundle
import android.os.Looper
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.Space
import android.widget.Switch
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import androidx.core.graphics.toColorInt
import com.example.cos30017a1.R

class MainActivity : ComponentActivity() {

    //Application Variables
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
    private lateinit var content: LinearLayout
    private lateinit var btnBegin: Button
    private lateinit var spaceAbove: Space
    private var scoreNum = 0
    private var elementNum = 0
    private var count = 0

    //Colours needed for light and dark modes
    private val light = "#F8F8F8".toColorInt()
    private val dark = "#2A2A2A".toColorInt()


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.app_layout)

        //Link layout elements to variables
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
        content = findViewById(R.id.content)
        btnBegin = findViewById(R.id.btnBegin)
        spaceAbove = findViewById(R.id.titleAbove)

        //Set the content of the app to GONE
        content.visibility = View.GONE

        Log.d("Title Y: ", title.y.toString())
        //'Begin' button functionality
        btnBegin.setOnClickListener {

            //Move the title to the top of the screen
            title.animate().apply {
                duration = 1000
                translationY(-600f)
            }
            Log.d("Title Y: ", title.y.toString())

            //Get rid of the startup elements
            btnBegin.visibility = View.GONE



            //Reveal the app
            spaceAbove.postDelayed({spaceAbove.visibility = View.GONE}, 2000)
            content.postDelayed({content.visibility = View.VISIBLE}, 2000)
            title.postDelayed({title.y += 600f}, 2000)
            Log.d("Title Y: ", title.y.toString())


        }

        //Set the colour of the score text
        changeColour(score, scoreNum)
        //Set the values of score and element
        score.text = scoreNum.toString()
        element.text = elementNum.toString()


        //Set app to light mode on startup
        lightMode()

        //Set element and score text to variable value
        if(savedInstanceState != null) {
            score.text = savedInstanceState.getInt("Score").toString()
            element.text = savedInstanceState.getInt("Element").toString()
        }

        //Light and Dark mode toggle
        switchMode.setOnClickListener { modeSwitch(switchMode) }

        //'Perform' button functionality
        perform.setOnClickListener {

            //Increment score
            if (elementNum < 10) {
                element.text = (++elementNum).toString()
            }

            deduct.isEnabled = true

            //Set element number according to score
            scoreNum += when (elementNum) {
                in 0..3 -> 1
                in 4..7 -> 2
                in 8..10 -> 3
                else -> 0
            }

            //Change text colour according to Zone
            changeColour(score, scoreNum)

            //Set score and element text
            score.text = scoreNum.toString()
            element.text = elementNum.toString()

            //Score cannot exceed 20
            if (scoreNum == 20) {
                isFinished(deduct, perform, finish)
            }
        }

        //'Deduct' button functionality
        deduct.setOnClickListener {
            //Score deduction
            if (scoreNum < 2) {
                score.text = 0.toString()
            } else {
                score.text = (scoreNum - 2).toString()
            }

            //Set the routine as 'finished'
            isFinished(deduct, perform, finish)
        }

        //'Reset' button functionality
        reset.setOnClickListener {
            //Set all integers to 0
            scoreNum = 0
            elementNum = 0
            count = 0

            //Reset the colours and values
            score.text = scoreNum.toString()
            element.text = elementNum.toString()
            score.setTextColor(Color.GRAY)

            //Reset buttons to initial state
            perform.isEnabled = true
            deduct.isEnabled = false
            finish.alpha = 0.0F
        }
    }

    //Save app elements for orientation change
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
        outState.putInt("Begin", btnBegin.visibility)
        outState.putInt("Content", content.visibility)
        outState.putInt("Space Above", spaceAbove.visibility)
    }

    //Set app elements to replicate previous orientation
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
        btnBegin.visibility = savedInstanceState.getInt("Begin")
        content.visibility = savedInstanceState.getInt("Content")
        spaceAbove.visibility = savedInstanceState.getInt("Space Above")
    }

    //
    private fun isFinished(button1: Button, button2: Button, text: TextView){
        button1.isEnabled = false
        button2.isEnabled = false
        text.alpha = 1.0F
        Toast.makeText(this, "Performance Over.", Toast.LENGTH_SHORT).show()
    }

    //Set the colour of the score text according to value
    private fun changeColour(text: TextView, value: Int) {
        when (value) {
            in 0..3 -> text.setTextColor(Color.rgb(255, 0, 0))
            in 4..11 -> text.setTextColor(Color.GREEN)
            in 12..20 -> text.setTextColor(Color.rgb(255, 165, 0))
        }
    }

    //Set app to Light mode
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

    //Set app to Dark mode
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

    //Toggle between app modes
    private fun modeSwitch(toggle: Switch) {
        if (toggle.isChecked) {
            darkMode()
        } else { lightMode() }
    }
}
