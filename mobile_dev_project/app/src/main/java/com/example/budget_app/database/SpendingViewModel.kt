package com.example.budget_app.database

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
/**
 * Maria Barba 1932567
 * Cathy Tham 1944919
 * Celine Tran 1938648
 *
 * The SpendingViewModel is the view model for the spending application.
 * It contains references for all views that are changed, interacts with the database.
 */
class SpendingViewModel(application : Application) : AndroidViewModel(application){


    private val repository: SpendingRepository

    init {
        //Get the database
        val spendingDao = SpendingDatabase.returnDatabase(application).spendingDao()
        repository = SpendingRepository(spendingDao)
    }

    /**
     * addSpending method adds a Spending object to the database
     */
    fun addSpending(user: Spending){
        viewModelScope.launch(Dispatchers.IO) {
            repository.addSpending(user)
        }
    }

    /**
     * deleteAllSpending method deletes all spending objects from the databse
     */
    fun deleteAllSpending(){
        viewModelScope.launch(Dispatchers.IO) {
            repository.deleteAllSpending()
        }
    }

    /**
     * getAllValues method returns all Spending objects from the database
     */
    fun getAllValues(): List<Spending> {
        val readData = repository.readDataVal;
        return readData;
    }

    /**
     * updateSpending method updates a spending object in the database
     */
    fun updateSpending(spending: Spending){
        viewModelScope.launch(Dispatchers.IO) {
            repository.updateSpending(spending)
        }
    }



}


