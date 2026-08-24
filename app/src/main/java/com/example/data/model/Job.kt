package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "jobs")
data class Job(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val company: String,
    val description: String,
    val salary: String,
    val location: String,
    val employmentType: String,
    val verified: Boolean = false,
    val postedDate: Long = System.currentTimeMillis()
)
