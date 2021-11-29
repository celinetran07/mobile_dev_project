package com.example.budget_app.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
/**
 * Maria Barba 1932567
 * Cathy Tham 1944919
 * Celine Tran 1938648
 *
 * The SpendingDatabase class creates a Spending table in Room database.
 * Changes to the database will be made on the main thread since the data is not live..
 */
@Database(entities = [Spending :: class],version=1,exportSchema = false)
abstract class SpendingDatabase : RoomDatabase(){
    abstract fun spendingDao():SpendingDao
    companion object {
        @Volatile
        private var INSTANCE : SpendingDatabase? = null

        /**
         * returnDatabase returns a SpendingDatabase
         */
        fun returnDatabase(context: Context):SpendingDatabase{
            val tempInstance = INSTANCE
            if(tempInstance != null){
                return tempInstance
            }
            synchronized(this){
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    SpendingDatabase::class.java,
                    "spending_database"
                ).createFromAsset("databases/spending_database").allowMainThreadQueries().build()
                INSTANCE = instance
                return instance
            }
        }
    }

}
