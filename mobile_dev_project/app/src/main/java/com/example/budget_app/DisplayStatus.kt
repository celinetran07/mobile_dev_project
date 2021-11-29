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

    private lateinit var mySpendingViewModel: SpendingViewModel
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_display_status)
        mySpendingViewModel = ViewModelProvider(this).get(SpendingViewModel::class.java)
        val totalSpending = mySpendingViewModel.getAllValues();

        val recyclerview = findViewById<RecyclerView>(R.id.recyclerview)

        // this creates a vertical layout Manager
        recyclerview.layoutManager = LinearLayoutManager(this)

        // ArrayList of class ItemsViewModel
        val data = ArrayList<ItemsViewModel>()
        data.add(ItemsViewModel(resources.getString(R.string.category1), totalSpending[0].totalSpending))
        data.add(ItemsViewModel(resources.getString(R.string.category2), totalSpending[1].totalSpending))
        data.add(ItemsViewModel(resources.getString(R.string.category3), totalSpending[2].totalSpending))
        data.add(ItemsViewModel(resources.getString(R.string.category4), totalSpending[3].totalSpending))
        data.add(ItemsViewModel(resources.getString(R.string.category5), totalSpending[4].totalSpending))
        data.add(ItemsViewModel(resources.getString(R.string.category6), totalSpending[5].totalSpending))
//        // This loop will create 20 Views containing
//        // the image with the count of view
//        for (i in 1..6) {
//            data.add(ItemsViewModel(resources.getString(R.string.category1), totalSpending[0].totalSpending))
//        }

        // This will pass the ArrayList to our Adapter
        val adapter = CustomAdapter(data)

        // Setting the Adapter with the recyclerview
        recyclerview.adapter = adapter



//        //get the value of the user input for category ,one transportation
//        val transportationSpending = findViewById<TextView>(R.id.transportationStatusTextView)
//        //get the value of the user input for category two, home food
//        val homeFoodSpending = findViewById<TextView>(R.id.homeFoodStatusTextView)
//        //get the value of the user input for category three, junk food
//        val junkFoodSpending = findViewById<TextView>(R.id.junkFoodStatusTextView)
//        //get the value of the user input for category four, entertainment
//        val entertainmentSpending = findViewById<TextView>(R.id.entertainmentStatusTextView)
//        //get the value of the user input for category five, housing
//        val housingSpending = findViewById<TextView>(R.id.housingStatusTextView)
//        //get the value of the user input for category ,six gifts
//        val giftsSpending = findViewById<TextView>(R.id.giftsStatusTextView)
//        //set transportation spending
//        transportationSpending.text=totalSpending[0].totalSpending.toString()
//        //set home food spending
//        homeFoodSpending.text=totalSpending[1].totalSpending.toString()
//        //set junk food spending
//        junkFoodSpending.text=totalSpending[2].totalSpending.toString()
//        //set entertainment spending
//        entertainmentSpending.text=totalSpending[3].totalSpending.toString()
//        //set housing spending
//        housingSpending.text=totalSpending[4].totalSpending.toString()
//        //set gifts spending
//        giftsSpending.text=totalSpending[5].totalSpending.toString()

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
}