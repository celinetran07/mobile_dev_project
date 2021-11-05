package com.example.budget_app.database

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Maria Barba 1932567
 * Cathy Tham 1944919
 * Celine Tran 1938648
 *
 * The Spending class creates a Spending entity for a table called
 * spending_table. The table has three columns : id, category and totalSpending.
 */

@Entity(tableName="spending_table")
data class Spending (
    @PrimaryKey(autoGenerate = true)
    val id : Int,
    val category : String,
    val totalSpending : Double
)