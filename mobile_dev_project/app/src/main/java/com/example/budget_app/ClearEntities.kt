package com.example.budget_app

import android.content.DialogInterface
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.core.content.ContentProviderCompat.requireContext
import androidx.lifecycle.ViewModelProvider
import com.example.budget_app.database.Spending
import com.example.budget_app.database.SpendingViewModel

/**
 * Maria Barba 1932567
 * Cathy Tham 1944919
 * Celine Tran 1938648
 *
 * The ClearEntries class allows user to clear all spendings by updating it to 0.
 */
class ClearEntities : AppCompatActivity() {

    private lateinit var mySpendingViewModel: SpendingViewModel
    override fun onCreate(savedInstanceState: Bundle?) {
        mySpendingViewModel = ViewModelProvider(this).get(SpendingViewModel::class.java)
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_clear_entities)
        val totalSpending = mySpendingViewModel.getAllValues();
        //take as input the button value and set to a value
        val clearBtn = findViewById<Button>(R.id.clearButton)
        //when the button is clicked, update the database to have values of 0 for every category
        clearBtn.setOnClickListener {
                updateSpendingDataToDB(0.00, 0.00, 0.00, 0.00, 0.00, 0.00)
        }
    }
    //Inflates the menu
    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        val inflater: MenuInflater = menuInflater
        inflater.inflate(R.menu.mymenu, menu)
        return true
    }
    //Changes activities according to the selected page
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
    private fun updateSpendingDataToDB(transportSpendingSum : Double ,homeSpendingSum : Double,junkSpendingSum : Double ,entertainmentSpendingSum : Double ,housingSpendingSum : Double ,giftsSpendingSum : Double)  {
        Toast.makeText(applicationContext,"Clicked !", Toast.LENGTH_LONG).show()
        if(inputCheck(transportSpendingSum,homeSpendingSum,junkSpendingSum,entertainmentSpendingSum,housingSpendingSum,giftsSpendingSum)){
            // Create Spending obj
            val spendingCat1 = Spending(0, resources.getString(R.string.category1), transportSpendingSum)
            println(spendingCat1.totalSpending )
            val spendingCat2 = Spending(1, resources.getString(R.string.category2), homeSpendingSum)
            println(spendingCat2.totalSpending )
            val spendingCat3 = Spending(2, resources.getString(R.string.category3), junkSpendingSum)
            println(spendingCat3.totalSpending )
            val spendingCat4 = Spending(3, resources.getString(R.string.category4), entertainmentSpendingSum)
            println(spendingCat4.totalSpending )
            val spendingCat5 = Spending(4, resources.getString(R.string.category5), housingSpendingSum)
            println(spendingCat5.totalSpending )
            val spendingCat6= Spending(5, resources.getString(R.string.category6), giftsSpendingSum)
            println(spendingCat6.totalSpending )
            // Add Data to Database
            mySpendingViewModel.updateSpending(spendingCat1)
            mySpendingViewModel.updateSpending(spendingCat2)
            mySpendingViewModel.updateSpending(spendingCat3)
            mySpendingViewModel.updateSpending(spendingCat4)
            mySpendingViewModel.updateSpending(spendingCat5)
            mySpendingViewModel.updateSpending(spendingCat6)

            val toastStringCorrect =resources.getString(R.string.correctUpdate)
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


    private fun deleteSpendings(totalSpending:List<Spending>) {

        //mySpendingViewModel.deleteAllSpending()
        //Get the toast error message
        val toastString = resources.getString(R.string.toastMessage)
        //Display the error message with toast
        Toast.makeText(applicationContext, toastString, Toast.LENGTH_LONG).show()
        /**val builder = AlertDialog.Builder(applicationContext)
        builder.setPositiveButton("Yes") { _, _ ->
            mySpendingViewModel.deleteAllSpending()
            Toast.makeText(
                applicationContext,
                "Successfully removed everything",
                Toast.LENGTH_SHORT
            ).show()
        }**/
    }
}
