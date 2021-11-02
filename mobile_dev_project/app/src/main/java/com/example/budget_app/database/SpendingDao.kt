package com.example.budget_app.database

import androidx.lifecycle.LiveData
import androidx.room.*

@Dao
interface SpendingDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun addSpending(spending: Spending):Long

    @Query("SELECT * FROM spending_table ORDER BY totalSpending ASC")
    fun readAllData() : LiveData<List<Spending>>
    
    @Query("DELETE FROM spending_table")
    suspend fun deleteAllSpending()

}