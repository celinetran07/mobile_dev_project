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
import com.example.budget_app.database.SpendingViewModel

class ClearEntities : AppCompatActivity() {

    private lateinit var mySpendingViewModel: SpendingViewModel
    override fun onCreate(savedInstanceState: Bundle?) {
        mySpendingViewModel = ViewModelProvider(this).get(SpendingViewModel::class.java)
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_clear_entities)


        //take as input the button value and set to a value
        val clearBtn = findViewById<Button>(R.id.clearButton)
        //when the button is clicked, show confirmation to user
        clearBtn.setOnClickListener {
            deleteSpendings();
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

    private fun deleteSpendings() {
        mySpendingViewModel.deleteAllSpending()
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
