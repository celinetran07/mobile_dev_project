package com.example.budget_app.database

import androidx.lifecycle.LiveData
import androidx.room.*
/**
 * Maria Barba 1932567
 * Cathy Tham 1944919
 * Celine Tran 1938648
 *
 * The SpendingDao class creates a DAO which allows to access the database through queries.
 * It contains queries to Insert, Read, Delete and Update Spending values inside the databse.
 */

@Dao
interface SpendingDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun addSpending(spending: Spending)

    @Query("SELECT * FROM spending_table ORDER BY totalSpending ASC")
    fun readAllData() : List<Spending>
    
    @Query("DELETE FROM spending_table")
    suspend fun deleteAllSpending()

    @Update
    suspend fun updateSpending(spending: Spending)

}