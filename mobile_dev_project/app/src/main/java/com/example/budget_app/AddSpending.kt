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
    //create a variable to hold mySpendingViewModel
    private lateinit var mySpendingViewModel: SpendingViewModel

    /**
     * onCreate function runs when the user selects the "Add Spending" from the menu.
     */
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        //set add spending layout
        setContentView(R.layout.activity_add_spending)
        //get data from mySpendingViewModel
        mySpendingViewModel = ViewModelProvider(this).get(SpendingViewModel::class.java)

        // Create an ArrayAdapter
        val adapter = ArrayAdapter.createFromResource(this, R.array.categories_list, android.R.layout.simple_spinner_item)
        // Specify the layout to use when the list of choices appears
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        //store data from mySpendingViewModel
        val totalSpending = mySpendingViewModel.getAllValues()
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
                    //call the updateSpendingDataToDB method
                    updateSpendingDataToDB(categorySpendingAmount, spinnerCategories.selectedItem.toString(), totalSpending);
                } else{
                    //Retrieve the incorrect message from string resources
                    val toastStringCorrect = resources.getString(R.string.incorrectAdd)
                    //Display the error Toast
                    Toast.makeText(applicationContext, toastStringCorrect, Toast.LENGTH_LONG).show()
                }
            }
        }
    }
    /**
     * onCreateOptionsMenu allows use of the menu button. When clicked, it is inflated.
     */
    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        val inflater: MenuInflater = menuInflater
        inflater.inflate(R.menu.mymenu, menu)
        return true
    }
    /**
     * onOptionsItemSelected handles navigation to the different pages on
     * the application by calling their methods
     */
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        // Handle item selection
        return when (item.itemId) {
            R.id.about -> {
                //change to about activity
                displayAbout()
                true
            }
            R.id.add_spending -> {
                //change to add spending activity
                addSpending()
                true
            }
            R.id.clear_entries -> {
                //change to add clear activity
                clearEntries()
                true
            }
            R.id.current_status -> {
                //change to current status activity
                displayStatus()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    /**
     * displayAbout allows navigation to the about page
     */
    private fun displayAbout() {
        // pass DisplayAboutInfo activity through intents
        val intent = Intent(this, DisplayAboutInfo::class.java).apply{}
        startActivity(intent)

    }

    /**
     * addSpending allows navigation to the add spending page.
     */
    private fun addSpending() {
        // pass AddSpending activity through intents
        val intent = Intent(this, AddSpending::class.java).apply{}
        startActivity(intent)

    }
    /**
     * clearEntries allows navigation to the add spending page.
     */
    private fun clearEntries() {
        // pass clearEntries activity through intents
        val intent = Intent(this, ClearEntities::class.java).apply{}
        startActivity(intent)

    }

    /**
     * displayStatus allows navigation to the display status page.
     */
    private fun displayStatus() {
        // pass DisplayStatus activity through intents
        val intent = Intent(this, DisplayStatus::class.java).apply{}
        startActivity(intent)

    }

    /**
     * Method to insert data to the database. Is is only called when it is empty.
     */
    private fun insertSpendingDataToDB(categorySpendingAmount: Double, category: String)  {
        if(inputCheck(categorySpendingAmount)){
            when(category){
                "Transportation" -> updateDb(1,resources.getString(R.string.category1),categorySpendingAmount)

                "Home Food" -> updateDb(2,resources.getString(R.string.category2),categorySpendingAmount)

                "Junk Food" -> updateDb(3,resources.getString(R.string.category3),categorySpendingAmount)

                "Entertainment" -> updateDb(4,resources.getString(R.string.category4),categorySpendingAmount)

                "Housing" -> updateDb(5, resources.getString(R.string.category5),categorySpendingAmount)

                "Gifts" -> updateDb(6, resources.getString(R.string.category6),categorySpendingAmount)
            }
            //Display success message
            val toastStringCorrect =resources.getString(R.string.correctAdd)
            //Display toast message
            Toast.makeText(applicationContext,toastStringCorrect, Toast.LENGTH_LONG).show()

        }else{
            //Display error message
            val toastStringCorrect =resources.getString(R.string.incorrectAdd)
            Toast.makeText(applicationContext,toastStringCorrect, Toast.LENGTH_LONG).show()
        }
    }

    /**
     * insertSpendingDataToDBWhenEmpty is a method to insert data to the database.
     * Is is only called when it is empty.
     */
    private fun insertSpendingDataToDBWhenEmpty(transportSpendingSum : Double ,homeSpendingSum : Double,junkSpendingSum : Double ,entertainmentSpendingSum : Double ,housingSpendingSum : Double ,giftsSpendingSum : Double)  {
        // Display clicked message Toast
        Toast.makeText(applicationContext,"Clicked !", Toast.LENGTH_LONG).show()
        //Check that the input is not null
        if(inputCheckForEmpty(transportSpendingSum,homeSpendingSum,junkSpendingSum,entertainmentSpendingSum,housingSpendingSum,giftsSpendingSum)){
            //Create Spending objects
            val spendingCat1 = Spending(1, resources.getString(R.string.category1), transportSpendingSum)
            val spendingCat2 = Spending(2, resources.getString(R.string.category2), homeSpendingSum)
            val spendingCat3 = Spending(3, resources.getString(R.string.category3), junkSpendingSum)
            val spendingCat4 = Spending(4, resources.getString(R.string.category4), entertainmentSpendingSum)
            val spendingCat5 = Spending(5, resources.getString(R.string.category5), housingSpendingSum)
            val spendingCat6= Spending(6, resources.getString(R.string.category6), giftsSpendingSum)
            // Add Data to Database
            mySpendingViewModel.addSpending(spendingCat1)
            mySpendingViewModel.addSpending(spendingCat2)
            mySpendingViewModel.addSpending(spendingCat3)
            mySpendingViewModel.addSpending(spendingCat4)
            mySpendingViewModel.addSpending(spendingCat5)
            mySpendingViewModel.addSpending(spendingCat6)
            //Create a successful message
            val toastStringCorrect =resources.getString(R.string.correctAdd)
            //Display the toast message
            Toast.makeText(applicationContext,toastStringCorrect, Toast.LENGTH_LONG).show()

        }else{
            //Create an incorrect input message
            val toastStringCorrect =resources.getString(R.string.incorrectAdd)
            //Display the incorrect message toast
            Toast.makeText(applicationContext,toastStringCorrect, Toast.LENGTH_LONG).show()
        }
    }

    /**
     * updateSpendingDataToDB updates the database each time the user enters new data
     */
    private fun updateSpendingDataToDB(categorySpendingAmount: Double, category: String, totalSpending: List<Spending>)  {
        //Display the toast message that the update button has been clicked
        Toast.makeText(applicationContext,"Clicked !", Toast.LENGTH_LONG).show()
         // If the input is not null, update the data in the DB according to the selected category
        if(inputCheck(categorySpendingAmount)){
            if(category == resources.getString(R.string.category1)){
                updateDb(1,resources.getString(R.string.category1),categorySpendingAmount + totalSpending[0].totalSpending)
            }else if(category == resources.getString(R.string.category2)) {
                updateDb(2,resources.getString(R.string.category2),categorySpendingAmount + totalSpending[1].totalSpending)

            }else if(category == resources.getString(R.string.category3)){
                updateDb(3,resources.getString(R.string.category3),categorySpendingAmount +  totalSpending[2].totalSpending)

            }else if(category == resources.getString(R.string.category4) ){
                updateDb(4,resources.getString(R.string.category4),categorySpendingAmount + totalSpending[3].totalSpending)

            }else if(category == resources.getString(R.string.category5)){
                updateDb(5,resources.getString(R.string.category5),categorySpendingAmount+ totalSpending[4].totalSpending)

            }else{
                updateDb(6,resources.getString(R.string.category6),categorySpendingAmount + + totalSpending[5].totalSpending)

            }
            //Create a success message
            val toastStringCorrect =resources.getString(R.string.correctAdd)
            //Display successful message
            Toast.makeText(applicationContext,toastStringCorrect, Toast.LENGTH_LONG).show()

        }else{
            //Create an error message
            val toastStringCorrect =resources.getString(R.string.incorrectAdd)
            //Display the error message
            Toast.makeText(applicationContext,toastStringCorrect, Toast.LENGTH_LONG).show()
        }
    }

    /**
     * updateDb updates the database using the updateSpending method from the mySpendingViewModel class.
     */
    private fun updateDb(categoryNumber: Int,category: String,categorySpendingAmount: Double){
        val spendingCat = Spending(categoryNumber, category, categorySpendingAmount)
        // Update Current Spending
        mySpendingViewModel.updateSpending(spendingCat)

    }

    /**
     * addToDb adds data to the database when it is empty using the updateSppending method from mySpendingViewModel.
     */
    private fun addToDb(categoryNumber: Int,category: String,categorySpendingAmount: Double){
        val spendingCat = Spending(categoryNumber, category, categorySpendingAmount)
        // Update Current Spending
        mySpendingViewModel.updateSpending(spendingCat)

    }

    /**
     * Method checks if the inputs are empty before entering into db.
     */
    private fun inputCheck(categorySpendingAmount : Double ): Boolean{
        return categorySpendingAmount.toString().isNotEmpty()
    }

    /**
     * Method checks if the inputs are empty before entering into db.
     */
    private fun inputCheckForEmpty(transportSpendingSum : Double ,homeSpendingSum : Double,junkSpendingSum : Double ,entertainmentSpendingSum : Double ,housingSpendingSum : Double ,giftsSpendingSum : Double): Boolean{
        return !(transportSpendingSum.toString().isEmpty() && homeSpendingSum.toString().isEmpty() &&
                junkSpendingSum.toString().isEmpty() && entertainmentSpendingSum.toString().isEmpty() &&
                housingSpendingSum.toString().isEmpty() && giftsSpendingSum.toString().isEmpty())
    }


}
