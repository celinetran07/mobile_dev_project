package com.example.budget_app.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName="spending_table")
data class Spending (
    @PrimaryKey(autoGenerate = true)
    val id : Int,
    val category : String,
    val totalSpending : Double
)