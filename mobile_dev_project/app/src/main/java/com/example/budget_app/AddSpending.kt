package com.example.budget_app

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView

class AddSpending : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_spending)
        //get the value of the TextView that will display the version of the app
        val displayVersion = findViewById<TextView>(R.id.versionTextView)
        //display the result
        displayVersion.text =resources.getString(R.string.version)
    }
}