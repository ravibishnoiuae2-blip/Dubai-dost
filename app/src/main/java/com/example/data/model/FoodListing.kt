package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "food_listings")
data class FoodListing(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val businessName: String,
    val cuisine: String,
    val location: String,
    val mealPrice: Double,
    val deliveryAvailable: Boolean = false,
    val verified: Boolean = false,
    val rating: Double = 0.0
)
