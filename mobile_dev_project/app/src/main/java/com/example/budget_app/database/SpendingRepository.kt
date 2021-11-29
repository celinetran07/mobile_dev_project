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
    //Read all Spending data from database
    val readDataVal:List<Spending> = spendingDao.readAllData();

    /**
     * addSpending adds a spending object to the database
     */
    suspend fun addSpending(spending: Spending){
        spendingDao.addSpending(spending)
    }
    /**
     * deleteAllSpending deletes all spending objects from the database
     */
    suspend fun deleteAllSpending(){
        spendingDao.deleteAllSpending()
    }

    /**
     * updateSpending updates a spending object in the database
     */
    suspend fun updateSpending(spending: Spending){
        spendingDao.updateSpending(spending)
    }

}