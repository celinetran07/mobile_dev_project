package com.example.budget_app.database

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class SpendingViewModel(application : Application) : AndroidViewModel(application){


    private val repository: SpendingRepository

    init {
        val spendingDao = SpendingDatabase.returnDatabase(application).spendingDao()
        repository = SpendingRepository(spendingDao)

    }
    fun addSpending(user: Spending){
        viewModelScope.launch(Dispatchers.IO) {
            repository.addSpending(user)
        }
    }
    fun deleteAllSpending(){
        viewModelScope.launch(Dispatchers.IO) {
            repository.deleteAllSpending()
        }
    }
    //private val readAllData: List<Spending>
    fun getAllValues(): List<Spending> {
        val readData = repository.readDataVal;
        return readData;
    }
    fun updateSpending(spending: Spending){
        viewModelScope.launch(Dispatchers.IO) {
            repository.updateSpending(spending)
        }
    }



}


