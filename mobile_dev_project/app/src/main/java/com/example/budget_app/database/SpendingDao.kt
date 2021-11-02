package com.example.budget_app.database

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface SpendingDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun addSpending(spending: Spending) : Long
    @Query("SELECT * FROM spending_table ORDER BY totalSpending ASC")
    fun readAllData() : LiveData<List<Spending>>
}