package com.example.budget_app.database

import androidx.lifecycle.LiveData
/**
 * Maria Barba 1932567
 * Cathy Tham 1944919
 * Celine Tran 1938648
 *
 * The SpendingRepository class creates method calls to Display, Delete, Add and Update
 * Spending objects in the database.
 */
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