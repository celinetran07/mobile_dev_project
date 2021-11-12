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
import android.widget.EditText
import android.widget.ProgressBar
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.budget_app.database.SpendingViewModel
import kotlinx.android.synthetic.main.fragment_pie_chart.*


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
     private lateinit var mySpendingViewModel: SpendingViewModel


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val  tabletSize = resources.getBoolean(R.bool.isTablet)
        val  screenOrientation  = resources.getBoolean(R.bool.isLandscape)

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
            //print()
        }
        binding.checkFragmentBtn!!.setOnClickListener {
            val currentFragment = supportFragmentManager.findFragmentById(R.id.fragmentContainer)
            if (currentFragment != null) {

            }
            if(currentFragment?.id==2131230938){
                setPieFragmentCategories();
            }
        }

        //setPieFragmentCategories()


    }

    private fun setPieFragmentCategories() {
          //Get all spendings
          mySpendingViewModel = ViewModelProvider(this).get(SpendingViewModel::class.java)
          val totalSpending = mySpendingViewModel.getAllValues();
          //Get each category using id

           val giftsProg = findViewById<ProgressBar>(R.id.stats_gifts)
           val housingProg = findViewById<ProgressBar>(R.id.stats_housing)
           val entertainmentProg = findViewById<ProgressBar>(R.id.stats_entertainment)
           val junkProg = findViewById<ProgressBar>(R.id.stats_junkfood)
           val homeProg = findViewById<ProgressBar>(R.id.stats_homefood)
           val transportationProg = findViewById<ProgressBar>(R.id.stats_transportation)
           val progList = listOf<ProgressBar>(giftsProg,housingProg,entertainmentProg,junkProg,homeProg,transportationProg)
          // Get the spending for each category
          val categorySpendings = listOf<Double>(totalSpending[5].totalSpending,totalSpending[4].totalSpending,totalSpending[3].totalSpending,totalSpending[2].totalSpending,totalSpending[1].totalSpending,totalSpending[0].totalSpending)
          val spendingsTotal = totalSpending[5].totalSpending+totalSpending[4].totalSpending+totalSpending[3].totalSpending+totalSpending[2].totalSpending+totalSpending[1].totalSpending+totalSpending[0].totalSpending
          var indx = 0
          for(progCategory in progList){
              var percentageValue=CalculatePercentageProgress(totalSpending[indx].totalSpending,spendingsTotal)
              println("percentageValue "+percentageValue)
              var lastProgVal=0
              var totalVal=0
              if(indx!=0){

//                  if(indx==1){
//                      lastProgVal=CalculatePercentageProgress(totalSpending[0].totalSpending,spendingsTotal)
//                      var total = percentageValue+lastProgVal
//                      println("total "+total)
//                      progCategory.progress=percentageValue+lastProgVal
//                      totalVal+=percentageValue+lastProgVal
//                  }
//                  if(indx==2){
//                      lastProgVal=CalculatePercentageProgress(totalSpending[1].totalSpending,spendingsTotal)
//                      var total = percentageValue+lastProgVal
//                      println("total "+total)
//                      progCategory.progress=percentageValue+lastProgVal
//                  }
//                  if(indx==3){
//                      lastProgVal=CalculatePercentageProgress(totalSpending[2].totalSpending,spendingsTotal)
//                      var total = percentageValue+lastProgVal
//                      println("total "+total)
//                      progCategory.progress=percentageValue+lastProgVal
//                  }
//                  if(indx==4){
//                      lastProgVal=CalculatePercentageProgress(totalSpending[3].totalSpending,spendingsTotal)
//                      var total = percentageValue+lastProgVal
//                      println("total "+total)
//                      progCategory.progress=percentageValue+lastProgVal
//                  }
                  lastProgVal=CalculatePercentageProgress(totalSpending[indx-1].totalSpending,spendingsTotal)
                  progCategory.progress=percentageValue+totalVal
                  //totalVal+=percentageValue
                  println("totalVal "+totalVal + " for" +totalSpending[indx].category)
              }else{
                  progCategory.progress=percentageValue
                  //totalVal+=percentageValue
                  println("totalVal "+totalVal + " for" +totalSpending[indx].category)
              }
              totalVal+=percentageValue
              indx++
          }
        //Set values for each category
    }

    private fun CalculatePercentageProgress(progSpending: Double, spendingsTotal: Double): Int {
        //println("progSpending "+progSpending)
        //println("spendingsTotal "+spendingsTotal)
      val percentageForHundred = (progSpending/spendingsTotal)*100

        return percentageForHundred.toInt()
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