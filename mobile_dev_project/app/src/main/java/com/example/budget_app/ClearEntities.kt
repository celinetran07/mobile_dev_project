package com.example.budget_app

import android.content.DialogInterface
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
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
