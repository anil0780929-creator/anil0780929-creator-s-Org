package com.clearflow.tankcare.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "leads")
data class LeadEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val createdAt: Long = System.currentTimeMillis(),
    val name: String,
    val phone: String,
    val email: String?,
    val location: String,
    val serviceType: String,
    val propertyType: String?,
    val message: String?,
    val source: String = "android",
    val status: String = "submitted"
)
