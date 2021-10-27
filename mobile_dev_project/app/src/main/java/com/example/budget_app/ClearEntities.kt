package com.example.budget_app

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.Toast

class ClearEntities : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_clear_entities)

        //take as input the button value and set to a value
        val clearBtn = findViewById<Button>(R.id.clearButton)
        //when the button is clicked, show confirmation to user
        clearBtn.setOnClickListener {
            //Get the toast error message
            val toastString= resources.getString(R.string.toastMessage)
            //Display the error message with toast
            Toast.makeText(applicationContext,toastString, Toast.LENGTH_LONG).show()
        }
    }
}