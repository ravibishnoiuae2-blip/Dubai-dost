package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "bedspaces")
data class Bedspace(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val description: String,
    val location: String,
    val monthlyPrice: Double,
    val roomType: String,
    val availableBeds: Int,
    val genderPreference: String,
    val verified: Boolean = false,
    val ownerName: String = "",
    val postedDate: Long = System.currentTimeMillis()
)
