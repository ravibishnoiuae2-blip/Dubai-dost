package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "service_listings")
data class ServiceListing(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val businessName: String,
    val category: String,
    val location: String,
    val description: String,
    val priceRange: String,
    val verified: Boolean = false,
    val rating: Double = 0.0
)
