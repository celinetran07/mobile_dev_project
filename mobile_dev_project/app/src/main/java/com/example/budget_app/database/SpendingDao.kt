package com.example.budget_app.database

import androidx.lifecycle.LiveData
import androidx.room.*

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