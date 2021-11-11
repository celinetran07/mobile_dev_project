package com.example.budget_app

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.view.View
import com.example.budget_app.databinding.ActivityMainBinding
import android.util.DisplayMetrics
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.anychart.AnyChart
import com.anychart.AnyChartView
import com.anychart.chart.common.dataentry.DataEntry
import com.anychart.chart.common.dataentry.ValueDataEntry
import com.anychart.charts.Pie
import com.example.budget_app.database.SpendingViewModel


const val ABOUT_INFO = "com.example.budget_app.INFO"
/**
 * Maria Barba 1932567
 * Cathy Tham 1944919
 * Celine Tran 1938648
 *
 * The MainActivity contains the main activity of the app.
 * */

class MainActivity : AppCompatActivity() {

     private lateinit var binding : ActivityMainBinding
     private var anychartView: AnyChartView = findViewById<AnyChartView>(R.id.any_chart_view)
     private lateinit var mySpendingViewModel: SpendingViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val  tabletSize = resources.getBoolean(R.bool.isTablet)
        val  screenOrientation  = resources.getBoolean(R.bool.isLandscape)

        setupPiechart();

        if(!tabletSize && !screenOrientation) {
            binding = ActivityMainBinding.inflate(layoutInflater)
            setContentView(binding.root)

            binding.PieChartButton!!.setOnClickListener {
                replaceFragment(PieChartFragment())
            }

            binding.aboutButton!!.setOnClickListener {
                replaceFragment(AboutFragment())
            }
        }else{
            setContentView(R.layout.activity_main)
        }

    }

    private fun setupPiechart() {
        mySpendingViewModel = ViewModelProvider(this).get(SpendingViewModel::class.java)
        val totalSpending = mySpendingViewModel.getAllValues();
        //anychartView =  findViewById<AnyChartView>(R.id.any_chart_view)
        val dataEntries = mutableListOf<DataEntry>()


        val pie = AnyChart.pie();
        var categorySpendingIndex = 0
        for (spending in totalSpending) {
            val value = ValueDataEntry(totalSpending[categorySpendingIndex].category,totalSpending[categorySpendingIndex].totalSpending)
            dataEntries.add(value)

            categorySpendingIndex += 1
        }
        pie.data (dataEntries);
        anychartView.setChart(pie);
    }

    private fun replaceFragment(fragment : Fragment) {
        val fragmentManager = supportFragmentManager
        val fragmentTransaction = fragmentManager.beginTransaction()
        fragmentTransaction.replace(R.id.fragmentContainer,fragment)
        fragmentTransaction.commit()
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