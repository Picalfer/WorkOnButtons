package com.example.work_on_buttons

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.TextView
import android.widget.Toast
import kotlin.math.log

class MainActivity : AppCompatActivity() {

    private var textView1: TextView? = null
    private var number: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        Log.i("MyLog", "onCreate")    // можно d - debug, w - warning, v - verbose, i - information, e - error

        textView1 = findViewById(R.id.number)
        textView1?.text = number.toString()

    }

    fun toastMe(view: View) {
        val myToast = Toast.makeText(this,"Hello, Toast!", Toast.LENGTH_SHORT)
        myToast.show()
        Log.i("MyLog", "toast1")
    }

    fun countMe(view: View) {
        val countString = textView1?.text.toString()
        var count:Int = Integer.parseInt(countString)
        count++

        textView1?.text = count.toString()
        Log.i("MyLog", "count")
    }

    fun randomMe(view: View) {
        Log.i("MyLog", "random")
        val randomIntent = Intent(this,SecondActivity::class.java)
//
//        val countString = textView1?.text.toString()
//
//        val count = Integer.parseInt(countString)
//
//        randomIntent.putExtra(SecondActivity.TOTAL_COUNT, count)
//
        startActivity(randomIntent)
    }

    override fun onStart() {
        super.onStart()
        Log.i("MyLog", "onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.i("MyLog", "onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.i("MyLog", "onPause")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.i("MyLog", "onDestroy")
    }

    override fun onStop() {
        super.onStop()
        Log.i("MyLog", "onStop")
    }

    override fun onRestart() {
        super.onRestart()
        Log.i("MyLog", "onRestart")
    }
}