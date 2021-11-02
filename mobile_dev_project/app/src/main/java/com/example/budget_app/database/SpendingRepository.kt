package com.example.budget_app.database

import androidx.lifecycle.LiveData

class SpendingRepository (private val spendingDao: SpendingDao){
    val readDataVals:LiveData<List<Spending>> = spendingDao.readAllData();
    suspend fun addSpending(spending : Spending){
        spendingDao.addSpending(spending)
    }
}