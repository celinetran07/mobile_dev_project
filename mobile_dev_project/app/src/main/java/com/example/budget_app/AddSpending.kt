package com.example.budget_app

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.text.TextUtils
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.ContentProviderCompat.requireContext
import androidx.lifecycle.ViewModelProvider
import com.example.budget_app.database.Spending
import com.example.budget_app.database.SpendingViewModel


class AddSpending : AppCompatActivity() {
    private lateinit var mySpendingViewModel: SpendingViewModel

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_spending)
        mySpendingViewModel = ViewModelProvider(this).get(SpendingViewModel::class.java)
        val totalSpending = mySpendingViewModel.getAllValues();
        //get the value of the user input for category one, transportation
        val getTransportationSpending = findViewById<EditText>(R.id.categoryOneEditText)
        //get the value of the user input for category one, home food
        val getHomeFoodSpending = findViewById<EditText>(R.id.categoryTwoEditText)
        //get the value of the user input for category one, junk food
        val getJunkFoodSpending = findViewById<EditText>(R.id.categoryThreeEditText)
        //get the value of the user input for category one, entertainment
        val getEntertainmentSpending = findViewById<EditText>(R.id.categoryFourEditText)
        //get the value of the user input for category one, housing
        val getHousingSpending = findViewById<EditText>(R.id.categoryFiveEditText)
        //get the value of the user input for category one, gifts
        val getGiftsSpending = findViewById<EditText>(R.id.categorySixEditText)
        val editTextList = listOf<EditText>(getTransportationSpending,getHomeFoodSpending,getJunkFoodSpending,getEntertainmentSpending,getHousingSpending,getGiftsSpending)
        val listCategory= listOf<String>(R.string.category1.toString(),R.string.category2.toString(),R.string.category3.toString(),R.string.category4.toString(),R.string.category5.toString(),R.string.category6.toString())
        //take as input the button value and set to a value
        val addSpendingBtn = findViewById<Button>(R.id.addSpendingButton)



        //when the button is clicked, calls method that adds information to database
        addSpendingBtn.setOnClickListener {

            if(totalSpending.isEmpty()){
                insertSpendingDataToDB(0.00,0.00,0.00,0.00,0.00,0.00)
            }else{
                    var categorySpendingIndex = 0
                    for( editText in editTextList) {
                        if (editText.text.toString().isNotEmpty()) {

                            var categorySpendingCategory = ""
                                if(categorySpendingIndex==0) {
                                    categorySpendingCategory = resources.getString(R.string.category1)
                                }
                                else if(categorySpendingIndex==1){
                                    categorySpendingCategory=resources.getString(R.string.category2)
                                }
                                else if(categorySpendingIndex==3){
                                    categorySpendingCategory=resources.getString(R.string.category3)
                                }
                                else if(categorySpendingIndex==4) {
                                    categorySpendingCategory =
                                        resources.getString(R.string.category4)
                                }
                                else if(categorySpendingIndex==5) {
                                    categorySpendingCategory =
                                        resources.getString(R.string.category5)
                                }
                                else{
                                    categorySpendingCategory=resources.getString(R.string.category6)
                                }
                                val categorySpendingSum = editText.text.toString().toDouble()
                                val spendingObj = Spending(categorySpendingIndex, categorySpendingCategory, categorySpendingSum)
                                mySpendingViewModel.updateSpending(spendingObj)

                        }
                        categorySpendingIndex++
                }
//                val transportSpendingSum = getTransportationSpending.text.toString().toDouble()
//                val homeSpendingSum = getHomeFoodSpending.text.toString().toDouble()
//                val junkSpendingSum = getJunkFoodSpending.text.toString().toDouble()
//                val entertainmentSpendingSum = getEntertainmentSpending.text.toString().toDouble()
//                val housingSpendingSum = getHousingSpending.text.toString().toDouble()
//                val giftsSpendingSum = getGiftsSpending.text.toString().toDouble()
//                updateSpendingDataToDB(transportSpendingSum,homeSpendingSum,junkSpendingSum,entertainmentSpendingSum,housingSpendingSum,giftsSpendingSum,totalSpending);
                }
    }
}

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        val inflater: MenuInflater = menuInflater
        inflater.inflate(R.menu.mymenu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        // Handle item selection
        return when (item.itemId) {
            R.id.about -> {
                //call method to do something
                displayAbout()
                true
            }
            R.id.add_spending -> {
                //call method to do something
                addSpending()
                true
            }
            R.id.clear_entries -> {
                //call method to do something
                clearEntries()
                true
            }
            R.id.current_status -> {
                //call method to do something
                displayStatus()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun displayAbout() {
        // Do something in response to clicking menu option
        val intent = Intent(this, DisplayAboutInfo::class.java).apply{}
        startActivity(intent)

    }

    private fun addSpending() {
        // Do something in response to clicking menu option
        val intent = Intent(this, AddSpending::class.java).apply{}
        startActivity(intent)

    }

    private fun clearEntries() {
        // Do something in response to clicking menu option
        val intent = Intent(this, ClearEntities::class.java).apply{}
        startActivity(intent)

    }

    private fun displayStatus() {
        // Do something in response to clicking menu option
        val intent = Intent(this, DisplayStatus::class.java).apply{}
        startActivity(intent)

    }
    private fun insertSpendingDataToDB(transportSpendingSum : Double ,homeSpendingSum : Double,junkSpendingSum : Double ,entertainmentSpendingSum : Double ,housingSpendingSum : Double ,giftsSpendingSum : Double)  {
        Toast.makeText(applicationContext,"Clicked !", Toast.LENGTH_LONG).show()
        if(inputCheck(transportSpendingSum,homeSpendingSum,junkSpendingSum,entertainmentSpendingSum,housingSpendingSum,giftsSpendingSum)){
            // Create Spending obj
            val spendingCat1 = Spending(0, resources.getString(R.string.category1), transportSpendingSum)
            val spendingCat2 = Spending(1, resources.getString(R.string.category2), homeSpendingSum)
            val spendingCat3 = Spending(2, resources.getString(R.string.category3), junkSpendingSum)
            val spendingCat4 = Spending(3, resources.getString(R.string.category4), entertainmentSpendingSum)
            val spendingCat5 = Spending(4, resources.getString(R.string.category5), housingSpendingSum)
            val spendingCat6= Spending(5, resources.getString(R.string.category6), giftsSpendingSum)
            // Add Data to Database
            mySpendingViewModel.addSpending(spendingCat1)
            mySpendingViewModel.addSpending(spendingCat2)
            mySpendingViewModel.addSpending(spendingCat3)
            mySpendingViewModel.addSpending(spendingCat4)
            mySpendingViewModel.addSpending(spendingCat5)
            mySpendingViewModel.addSpending(spendingCat6)
            val toastStringCorrect =resources.getString(R.string.correctAdd)
            Toast.makeText(applicationContext,toastStringCorrect, Toast.LENGTH_LONG).show()

        }else{
            val toastStringCorrect =resources.getString(R.string.incorrectAdd)
            Toast.makeText(applicationContext,toastStringCorrect, Toast.LENGTH_LONG).show()
        }
    }

    private fun updateSpendingDataToDB(transportSpendingSum : Double ,homeSpendingSum : Double,junkSpendingSum : Double ,entertainmentSpendingSum : Double ,housingSpendingSum : Double ,giftsSpendingSum : Double, totalSpending : List<Spending>)  {
        Toast.makeText(applicationContext,"Clicked !", Toast.LENGTH_LONG).show()
        if(inputCheck(transportSpendingSum,homeSpendingSum,junkSpendingSum,entertainmentSpendingSum,housingSpendingSum,giftsSpendingSum)){
            val spendingCat1 = Spending(totalSpending[0].id, totalSpending[0].category, totalSpending[0].totalSpending + transportSpendingSum)
            val spendingCat2 = Spending(totalSpending[1].id, totalSpending[1].category, totalSpending[1].totalSpending+ homeSpendingSum, )
            val spendingCat3 = Spending(totalSpending[2].id, totalSpending[2].category, totalSpending[2].totalSpending+ junkSpendingSum, )
            val spendingCat4 = Spending(totalSpending[3].id, totalSpending[3].category, totalSpending[3].totalSpending+entertainmentSpendingSum, )
            val spendingCat5 = Spending(totalSpending[4].id, totalSpending[4].category, totalSpending[4].totalSpending+housingSpendingSum, )
            val spendingCat6 = Spending(totalSpending[5].id, totalSpending[5].category, totalSpending[5].totalSpending+giftsSpendingSum, )
            // Update Current Spending
            mySpendingViewModel.updateSpending(spendingCat1)
            mySpendingViewModel.updateSpending(spendingCat2)
            mySpendingViewModel.updateSpending(spendingCat3)
            mySpendingViewModel.updateSpending(spendingCat4)
            mySpendingViewModel.updateSpending(spendingCat5)
            mySpendingViewModel.updateSpending(spendingCat6)
            val toastStringCorrect =resources.getString(R.string.correctAdd)
            Toast.makeText(applicationContext,toastStringCorrect, Toast.LENGTH_LONG).show()

        }else{
            val toastStringCorrect =resources.getString(R.string.incorrectAdd)
            Toast.makeText(applicationContext,toastStringCorrect, Toast.LENGTH_LONG).show()
        }
    }
    private fun inputCheck(transportSpendingSum : Double ,homeSpendingSum : Double,junkSpendingSum : Double ,entertainmentSpendingSum : Double ,housingSpendingSum : Double ,giftsSpendingSum : Double): Boolean{
        return !(transportSpendingSum.toString().isEmpty() && homeSpendingSum.toString().isEmpty() &&
                junkSpendingSum.toString().isEmpty() && entertainmentSpendingSum.toString().isEmpty() &&
                housingSpendingSum.toString().isEmpty() && giftsSpendingSum.toString().isEmpty())
    }

}