package com.example.data.repository

import com.example.data.dao.AppDao
import com.example.data.model.Bedspace
import com.example.data.model.FoodListing
import com.example.data.model.Job
import com.example.data.model.ServiceListing
import com.example.data.model.User
import kotlinx.coroutines.flow.Flow

class AppRepository(private val appDao: AppDao) {
    val allJobs: Flow<List<Job>> = appDao.getAllJobs()
    val allBedspaces: Flow<List<Bedspace>> = appDao.getAllBedspaces()
    val allFood: Flow<List<FoodListing>> = appDao.getAllFoodListings()
    val allServices: Flow<List<ServiceListing>> = appDao.getAllServiceListings()

    suspend fun insertUser(user: User) = appDao.insertUser(user)
    suspend fun getUserByPhone(phone: String): User? = appDao.getUserByPhone(phone)

    suspend fun insertJob(job: Job) = appDao.insertJob(job)
    suspend fun insertBedspace(bedspace: Bedspace) = appDao.insertBedspace(bedspace)
    suspend fun insertFood(food: FoodListing) = appDao.insertFoodListing(food)
    suspend fun insertService(service: ServiceListing) = appDao.insertServiceListing(service)
    suspend fun getJobById(id: Int): Job? = appDao.getJobById(id)
    suspend fun getBedspaceById(id: Int): Bedspace? = appDao.getBedspaceById(id)
}
