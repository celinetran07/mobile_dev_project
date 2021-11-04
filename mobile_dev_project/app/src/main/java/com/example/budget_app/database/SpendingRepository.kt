package com.example.budget_app.database

import androidx.lifecycle.LiveData

class SpendingRepository (private val spendingDao: SpendingDao){
    val readDataVal:List<Spending> = spendingDao.readAllData();
    suspend fun addSpending(spending: Spending){
        spendingDao.addSpending(spending)
    }
    suspend fun deleteAllSpending(){
        spendingDao.deleteAllSpending()
    }
    suspend fun updateSpending(spending: Spending){
        spendingDao.updateSpending(spending)
    }

}