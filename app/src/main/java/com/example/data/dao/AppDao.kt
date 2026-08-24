package com.example.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.data.model.Bedspace
import com.example.data.model.FoodListing
import com.example.data.model.Job
import com.example.data.model.ServiceListing
import com.example.data.model.User
import kotlinx.coroutines.flow.Flow

@Dao
interface AppDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: User)
    
    @Query("SELECT * FROM users WHERE phone = :phone LIMIT 1")
    suspend fun getUserByPhone(phone: String): User?

    @Query("SELECT * FROM jobs ORDER BY postedDate DESC")
    fun getAllJobs(): Flow<List<Job>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertJob(job: Job)
    
    @Query("SELECT * FROM jobs WHERE id = :id LIMIT 1")
    suspend fun getJobById(id: Int): Job?

    @Query("SELECT * FROM bedspaces ORDER BY postedDate DESC")
    fun getAllBedspaces(): Flow<List<Bedspace>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBedspace(bedspace: Bedspace)
    
    @Query("SELECT * FROM bedspaces WHERE id = :id LIMIT 1")
    suspend fun getBedspaceById(id: Int): Bedspace?
    @Query("SELECT * FROM food_listings")
    fun getAllFoodListings(): Flow<List<FoodListing>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFoodListing(food: FoodListing)

    @Query("SELECT * FROM service_listings")
    fun getAllServiceListings(): Flow<List<ServiceListing>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertServiceListing(service: ServiceListing)
}
