package com.example.work_on_buttons

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.TextView
//import kotlin.random.Random
//import java.util.*

class SecondActivity : AppCompatActivity() {

    companion object {
        const val TOTAL_COUNT = "total_count"
    }
//
//    private var textViewRandom: TextView? = null
//    private var textViewLabel: TextView? = null


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

//        showRandomNumber()
    }

    fun onMain(view: View) {
        Log.i("MyLog", "Home")
        val mainIntent = Intent(this,MainActivity::class.java)
        startActivity(mainIntent)
    }

//    fun showRandomNumber() {
//
//        textViewLabel = findViewById(R.id.textViewLabel)
//        textViewRandom = findViewById(R.id.textViewRandom)
//
//
//        val count = intent.getIntExtra(TOTAL_COUNT, 0)
//
//        val random = Random
//        var randomInt = 0
//
//        if (count > 0) {
//            randomInt = random.nextInt(count + 1)
//        }
//
//
//        textViewRandom.text = Integet.toString(randomInt)
//
//        textViewLabel.text = getString(R.string.random_heading,count)
//
//
//    }
}