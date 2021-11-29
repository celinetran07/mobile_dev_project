package com.example.budget_app

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.widget.TextView
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.budget_app.database.SpendingViewModel
/**
 * Maria Barba 1932567
 * Cathy Tham 1944919
 * Celine Tran 1938648
 *
 * The DisplayStatus shows all the database values to the user.
 */
class DisplayStatus : AppCompatActivity() {

    //get all values from mySpendingViewModel
    private lateinit var mySpendingViewModel: SpendingViewModel
    /**
     * onCreate method called when the DisplayStatus is called from the menu
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //set the layout to display status
        setContentView(R.layout.activity_display_status)
        //get data from mySpendingViewModel
        mySpendingViewModel = ViewModelProvider(this).get(SpendingViewModel::class.java)
        //store data from mySpendingViewModel
        val totalSpending = mySpendingViewModel.getAllValues();
        //find the recyclerview
        val recyclerview = findViewById<RecyclerView>(R.id.recyclerview)
        // this creates a vertical layout Manager
        recyclerview.layoutManager = LinearLayoutManager(this)
        // fill ArrayList of class ItemsViewModel that will be displayed in the display status fragment
        val data = ArrayList<ItemsViewModel>()
        data.add(ItemsViewModel(resources.getString(R.string.category1), totalSpending[0].totalSpending))
        data.add(ItemsViewModel(resources.getString(R.string.category2), totalSpending[1].totalSpending))
        data.add(ItemsViewModel(resources.getString(R.string.category3), totalSpending[2].totalSpending))
        data.add(ItemsViewModel(resources.getString(R.string.category4), totalSpending[3].totalSpending))
        data.add(ItemsViewModel(resources.getString(R.string.category5), totalSpending[4].totalSpending))
        data.add(ItemsViewModel(resources.getString(R.string.category6), totalSpending[5].totalSpending))
        // This will pass the ArrayList to our Adapter
        val adapter = CustomAdapter(data)
        // Setting the Adapter with the recyclerview
        recyclerview.adapter = adapter
    }

    /**
     * onCreateOptionsMenu inflates the menu
     */
    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        val inflater: MenuInflater = menuInflater
        inflater.inflate(R.menu.mymenu, menu)
        return true
    }

    /**
     * onOptionsItemSelected changes activities according to the selected page
     */
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        // Handle item selection
        return when (item.itemId) {
            R.id.about -> {
                //call the About activity
                displayAbout()
                true
            }
            R.id.add_spending -> {
                //call the Add Spending activity
                addSpending()
                true
            }
            R.id.clear_entries -> {
                //call the Clear Entries activity
                clearEntries()
                true
            }
            R.id.current_status -> {
                //call the Display Current Status activity
                displayStatus()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
    /**
     * displayAbout passes the DisplayAboutInfo activity through Intent
     */
    private fun displayAbout() {
        // Pass the DisplayAboutInfo activity using Intents
        val intent = Intent(this, DisplayAboutInfo::class.java).apply{}
        startActivity(intent)

    }
    /**
     * addSpending passes the AddSpending activity through Intent
     */
    private fun addSpending() {
        // Pass the AddSpending activity using Intents
        val intent = Intent(this, AddSpending::class.java).apply{}
        startActivity(intent)

    }
    /**
     * clearEntries passes the ClearEntities activity through Intent
     */
    private fun clearEntries() {
        // Pass the ClearEntities activity using Intents
        val intent = Intent(this, ClearEntities::class.java).apply{}
        startActivity(intent)

    }
    /**
     * displayStatus passes the DisplayStatus activity through Intent
     */
    private fun displayStatus() {
        // Pass the DisplayStatus activity using Intents
        val intent = Intent(this, DisplayStatus::class.java).apply{}
        startActivity(intent)

    }
}