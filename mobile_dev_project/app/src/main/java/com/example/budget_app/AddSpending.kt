package com.example.budget_app

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.widget.*
import androidx.lifecycle.ViewModelProvider
import com.example.budget_app.database.Spending
import com.example.budget_app.database.SpendingViewModel
import kotlinx.android.synthetic.main.activity_add_spending.*
import android.widget.ArrayAdapter
import android.widget.Toast


/**
 * Maria Barba 1932567
 * Cathy Tham 1944919
 * Celine Tran 1938648
 *
 * The AddSpending class provides the functionalities to add various spending for its interface.
 * It also contains the menu to navigate through other pages.
 */
class AddSpending : AppCompatActivity() {
    private lateinit var mySpendingViewModel: SpendingViewModel
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_spending)
        mySpendingViewModel = ViewModelProvider(this).get(SpendingViewModel::class.java)

        // Create an ArrayAdapter
        val adapter = ArrayAdapter.createFromResource(this,
            R.array.categories_list, android.R.layout.simple_spinner_item)
        // Specify the layout to use when the list of choices appears
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)

        val totalSpending = mySpendingViewModel.getAllValues();

        //take as input the button value and set to a value
        val addSpendingInputBtn = findViewById<Button>(R.id.addSpendingButton)




        //when the button is clicked, calls method that adds information to database
        addSpendingInputBtn.setOnClickListener {
            //get the value of the user input
            val getUserSpendingInput = findViewById<EditText>(R.id.addSpendingEditText).text.toString()

            //checks if there are any spending. Should be used when app is first opened.
            if(totalSpending.isEmpty()){
                insertSpendingDataToDBWhenEmpty(0.00,0.00,0.00,0.00,0.00,0.00)

            }else {
                if (getUserSpendingInput.isNotEmpty()) {
                    //get the value of the user input for category one, transportation
                    val display = findViewById<TextView>(R.id.textView)

                    //display the amount entered to user
                    display.text = getUserSpendingInput
                    //display toast
                    Toast.makeText(this,
                        "Add " + display.text +"$ to " + spinnerCategories.selectedItem.toString(), Toast.LENGTH_LONG).show()

                    //convert user input to double
                    val categorySpendingAmount = getUserSpendingInput.toDouble()
                    println("Amount" + categorySpendingAmount);
                    updateSpendingDataToDB(categorySpendingAmount, spinnerCategories.selectedItem.toString(), totalSpending);
                    println("Selected category " + spinnerCategories.selectedItem.toString());
                }

                //if user enters nothing, toast?
                else{
                    val toastStringCorrect = resources.getString(R.string.incorrectAdd)
                    Toast.makeText(applicationContext, toastStringCorrect, Toast.LENGTH_LONG).show()

                }

            }
        }
    }
    //Allows use of the menu button. When clicked, it is inflated.
    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        val inflater: MenuInflater = menuInflater
        inflater.inflate(R.menu.mymenu, menu)
        return true
    }
    //Handles navigation to the different pages on the application by calling their methods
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

    //Allows navigation to the about page
    private fun displayAbout() {
        // Do something in response to clicking menu option
        val intent = Intent(this, DisplayAboutInfo::class.java).apply{}
        startActivity(intent)

    }

    //Allows navigation to the add spending page.
    private fun addSpending() {
        // Do something in response to clicking menu option
        val intent = Intent(this, AddSpending::class.java).apply{}
        startActivity(intent)

    }
    //Allows navigation to the clear entries page.
    private fun clearEntries() {
        // Do something in response to clicking menu option
        val intent = Intent(this, ClearEntities::class.java).apply{}
        startActivity(intent)

    }

    //Allows navigation to the display status page.
    private fun displayStatus() {
        // Do something in response to clicking menu option
        val intent = Intent(this, DisplayStatus::class.java).apply{}
        startActivity(intent)

    }
    //Method to insert data to the database. Is is only called when it is empty.
    private fun insertSpendingDataToDB(categorySpendingAmount: Double, category: String)  {
        if(inputCheck(categorySpendingAmount)){
            when(category){
                "Transportation" -> updateDb(0,resources.getString(R.string.category1),categorySpendingAmount)

                "Home Food" -> updateDb(1,resources.getString(R.string.category2),categorySpendingAmount)

                "Junk Food" -> updateDb(2,resources.getString(R.string.category3),categorySpendingAmount)

                "Entertainment" -> updateDb(3,resources.getString(R.string.category4),categorySpendingAmount)

                "Housing" -> updateDb(4, resources.getString(R.string.category5),categorySpendingAmount)

                "Gifts" -> updateDb(5, resources.getString(R.string.category6),categorySpendingAmount)
            }

            val toastStringCorrect =resources.getString(R.string.correctAdd)
            Toast.makeText(applicationContext,toastStringCorrect, Toast.LENGTH_LONG).show()

        }else{
            val toastStringCorrect =resources.getString(R.string.incorrectAdd)
            Toast.makeText(applicationContext,toastStringCorrect, Toast.LENGTH_LONG).show()
        }
    }

    //Method to insert data to the database. Is is only called when it is empty.
    private fun insertSpendingDataToDBWhenEmpty(transportSpendingSum : Double ,homeSpendingSum : Double,junkSpendingSum : Double ,entertainmentSpendingSum : Double ,housingSpendingSum : Double ,giftsSpendingSum : Double)  {
        Toast.makeText(applicationContext,"Clicked !", Toast.LENGTH_LONG).show()
        if(inputCheckForEmpty(transportSpendingSum,homeSpendingSum,junkSpendingSum,entertainmentSpendingSum,housingSpendingSum,giftsSpendingSum)){
            //Create Spending obj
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


    //Method that updates the database each time the user enters new data.
    private fun updateSpendingDataToDB(categorySpendingAmount: Double, category: String, totalSpending: List<Spending>)  {
        Toast.makeText(applicationContext,"Clicked !", Toast.LENGTH_LONG).show()

        if(inputCheck(categorySpendingAmount)){
            if(category == resources.getString(R.string.category1)){
                updateDb(1,resources.getString(R.string.category1),categorySpendingAmount)
            }else if(category == resources.getString(R.string.category2)) {
                updateDb(2,resources.getString(R.string.category2),categorySpendingAmount)

            }else if(category == resources.getString(R.string.category3)){
                updateDb(3,resources.getString(R.string.category3),categorySpendingAmount)

            }else if(category == resources.getString(R.string.category4) ){
                updateDb(4,resources.getString(R.string.category4),categorySpendingAmount)

            }else if(category == resources.getString(R.string.category5)){
                updateDb(5,resources.getString(R.string.category5),categorySpendingAmount)

            }else{
                updateDb(6,resources.getString(R.string.category6),categorySpendingAmount)

            }



            val toastStringCorrect =resources.getString(R.string.correctAdd)
            Toast.makeText(applicationContext,toastStringCorrect, Toast.LENGTH_LONG).show()

        }else{
            val toastStringCorrect =resources.getString(R.string.incorrectAdd)
            Toast.makeText(applicationContext,toastStringCorrect, Toast.LENGTH_LONG).show()
        }
    }

    private fun updateDb(categoryNumber: Int,category: String,categorySpendingAmount: Double){
        val totalSpending = mySpendingViewModel.getAllValues();
        val spendingCat = Spending(categoryNumber, category, totalSpending[categoryNumber].totalSpending + categorySpendingAmount)
        // Update Current Spending

        mySpendingViewModel.updateSpending(spendingCat)

    }

    private fun addToDb(categoryNumber: Int,category: String,categorySpendingAmount: Double){

        val spendingCat = Spending(categoryNumber, category, categorySpendingAmount)
        // Update Current Spending
        mySpendingViewModel.updateSpending(spendingCat)

    }


    //Method checks if the inputs are empty before entering into db.
    private fun inputCheck(categorySpendingAmount : Double ): Boolean{
        return categorySpendingAmount.toString().isNotEmpty()
    }

    //Method checks if the inputs are empty before entering into db.
    private fun inputCheckForEmpty(transportSpendingSum : Double ,homeSpendingSum : Double,junkSpendingSum : Double ,entertainmentSpendingSum : Double ,housingSpendingSum : Double ,giftsSpendingSum : Double): Boolean{
        return !(transportSpendingSum.toString().isEmpty() && homeSpendingSum.toString().isEmpty() &&
                junkSpendingSum.toString().isEmpty() && entertainmentSpendingSum.toString().isEmpty() &&
                housingSpendingSum.toString().isEmpty() && giftsSpendingSum.toString().isEmpty())
    }


}
