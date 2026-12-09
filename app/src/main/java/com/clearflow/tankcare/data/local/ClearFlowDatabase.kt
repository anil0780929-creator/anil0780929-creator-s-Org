package com.clearflow.tankcare.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [LeadEntity::class], version = 1, exportSchema = false)
abstract class ClearFlowDatabase : RoomDatabase() {
    abstract fun leadDao(): LeadDao

    companion object {
        @Volatile
        private var INSTANCE: ClearFlowDatabase? = null

        fun getInstance(context: Context): ClearFlowDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    ClearFlowDatabase::class.java,
                    "clearflow_tank_care.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
