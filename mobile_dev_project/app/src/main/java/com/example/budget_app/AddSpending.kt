package com.example.budget_app

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView

class AddSpending : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_spending)
        //get the value of the user input for category one, transportation
        val getTransportationSpending = findViewById<TextView>(R.id.categoryOneEditText)
        //get the value of the user input for category one, home food
        val getHomeFoodSpending = findViewById<TextView>(R.id.categoryTwoEditText)
        //get the value of the user input for category one, junk food
        val getJunkFoodSpending = findViewById<TextView>(R.id.categoryThreeEditText)
        //get the value of the user input for category one, entertainment
        val getEntertainmentSpending = findViewById<TextView>(R.id.categoryFourEditText)
        //get the value of the user input for category one, housing
        val getHousingSpending = findViewById<TextView>(R.id.categoryFiveEditText)
        //get the value of the user input for category one, gifts
        val getGiftsSpending = findViewById<TextView>(R.id.categorySixEditText)


    }
}