package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.model.Bedspace
import com.example.data.model.FoodListing
import com.example.data.model.Job
import com.example.data.model.ServiceListing
import com.example.data.model.User
import com.example.data.repository.AppRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.PhoneAuthCredential
import com.google.firebase.auth.PhoneAuthOptions
import com.google.firebase.auth.PhoneAuthProvider
import com.google.firebase.FirebaseException
import java.util.concurrent.TimeUnit
import android.app.Activity
import android.widget.Toast

sealed class AuthState {
    object Welcome : AuthState()
    data class EnterPhone(val isLogin: Boolean, val error: String? = null) : AuthState()
    data class VerifyOtp(val phone: String, val isLogin: Boolean, val error: String? = null) : AuthState()
    data class SignupForm(val phone: String) : AuthState()
    data class Authenticated(val user: User) : AuthState()
}

class AppViewModel(private val repository: AppRepository) : ViewModel() {
    
    private val _authState = MutableStateFlow<AuthState>(AuthState.Welcome)
    val authState: StateFlow<AuthState> = _authState.asStateFlow()

    val jobs: StateFlow<List<Job>> = repository.allJobs
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val bedspaces: StateFlow<List<Bedspace>> = repository.allBedspaces
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val foodListings: StateFlow<List<FoodListing>> = repository.allFood
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val serviceListings: StateFlow<List<ServiceListing>> = repository.allServices
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    init {
        // Seed some demo data if empty
        viewModelScope.launch {
            repository.allJobs.collect { currentJobs ->
                if (currentJobs.isEmpty()) {
                    seedDemoData()
                }
            }
        }
    }

    fun navigateToWelcome() {
        _authState.value = AuthState.Welcome
    }

    fun navigateToLogin() {
        _authState.value = AuthState.EnterPhone(isLogin = true)
    }

    fun navigateToSignup() {
        _authState.value = AuthState.EnterPhone(isLogin = false)
    }

    private var verificationId: String? = null

    fun requestOtp(phone: String, isLogin: Boolean, activity: Activity, isWhatsApp: Boolean = false) {
        viewModelScope.launch {
            val user = repository.getUserByPhone(phone)
            if (isLogin && user == null) {
                _authState.value = AuthState.EnterPhone(isLogin = true, error = "Account not found. Please create an account.")
                return@launch
            }
            if (!isLogin && user != null) {
                _authState.value = AuthState.EnterPhone(isLogin = false, error = "Account already exists. Please log in.")
                return@launch
            }
            
            if (isWhatsApp) {
                Toast.makeText(activity, "WhatsApp verification requested for +971 $phone", Toast.LENGTH_LONG).show()
            }

            try {
                val callbacks = object : PhoneAuthProvider.OnVerificationStateChangedCallbacks() {
                    override fun onVerificationCompleted(credential: PhoneAuthCredential) {
                        // Auto-retrieval or instant validation
                        verifyOtp(phone, credential.smsCode ?: "0000", isLogin)
                    }

                    override fun onVerificationFailed(e: FirebaseException) {
                        _authState.value = AuthState.EnterPhone(isLogin, error = e.localizedMessage)
                    }

                    override fun onCodeSent(
                        backendVerificationId: String,
                        token: PhoneAuthProvider.ForceResendingToken
                    ) {
                        verificationId = backendVerificationId
                        _authState.value = AuthState.VerifyOtp(phone, isLogin)
                    }
                }

                val options = PhoneAuthOptions.newBuilder(FirebaseAuth.getInstance())
                    .setPhoneNumber("+971$phone")
                    .setTimeout(60L, TimeUnit.SECONDS)
                    .setActivity(activity)
                    .setCallbacks(callbacks)
                    .build()
                PhoneAuthProvider.verifyPhoneNumber(options)
            } catch (e: Exception) {
                // Fallback to mock behavior if Firebase is not configured (e.g. missing google-services.json)
                Toast.makeText(activity, "Firebase not configured. Using Mock OTP (Enter any 4 digits)", Toast.LENGTH_LONG).show()
                _authState.value = AuthState.VerifyOtp(phone, isLogin)
            }
        }
    }

    fun verifyOtp(phone: String, otp: String, isLogin: Boolean) {
        viewModelScope.launch {
            if (verificationId != null) {
                try {
                    val credential = PhoneAuthProvider.getCredential(verificationId!!, otp)
                    FirebaseAuth.getInstance().signInWithCredential(credential).addOnCompleteListener { task ->
                        if (task.isSuccessful) {
                            handleSuccessfulAuth(phone, isLogin)
                        } else {
                            _authState.value = AuthState.VerifyOtp(phone, isLogin, error = task.exception?.localizedMessage ?: "Authentication failed.")
                        }
                    }
                    return@launch
                } catch (e: Exception) {
                    _authState.value = AuthState.VerifyOtp(phone, isLogin, error = e.localizedMessage)
                    return@launch
                }
            } else {
                // Mock behavior
                handleSuccessfulAuth(phone, isLogin)
            }
        }
    }

    private fun handleSuccessfulAuth(phone: String, isLogin: Boolean) {
        viewModelScope.launch {
            val user = repository.getUserByPhone(phone)
            if (isLogin && user != null) {
                _authState.value = AuthState.Authenticated(user)
            } else if (!isLogin) {
                _authState.value = AuthState.SignupForm(phone)
            } else {
                _authState.value = AuthState.VerifyOtp(phone, isLogin, error = "Authentication failed.")
            }
        }
    }

    fun completeSignup(phone: String, name: String, role: String) {
        viewModelScope.launch {
            val newUser = User(name = name, phone = phone, role = role)
            repository.insertUser(newUser)
            _authState.value = AuthState.Authenticated(newUser)
        }
    }

    fun logout() {
        _authState.value = AuthState.Welcome
    }

    fun addJob(title: String, company: String, description: String, salary: String, location: String) {
        viewModelScope.launch {
            val job = Job(
                title = title,
                company = company,
                description = description,
                salary = salary,
                location = location,
                employmentType = "Full Time",
                verified = false
            )
            repository.insertJob(job)
        }
    }

    fun addBedspace(title: String, description: String, location: String, monthlyPrice: Double) {
        viewModelScope.launch {
            val bedspace = Bedspace(
                title = title,
                description = description,
                location = location,
                monthlyPrice = monthlyPrice,
                roomType = "Shared",
                availableBeds = 1,
                genderPreference = "Any",
                verified = false,
                ownerName = "Business Provider"
            )
            repository.insertBedspace(bedspace)
        }
    }

    fun addFood(businessName: String, cuisine: String, location: String, mealPrice: Double, deliveryAvailable: Boolean) {
        viewModelScope.launch {
            val food = FoodListing(
                businessName = businessName,
                cuisine = cuisine,
                location = location,
                mealPrice = mealPrice,
                deliveryAvailable = deliveryAvailable,
                verified = false,
                rating = 0.0
            )
            repository.insertFood(food)
        }
    }

    fun addService(businessName: String, category: String, location: String, description: String, priceRange: String) {
        viewModelScope.launch {
            val service = ServiceListing(
                businessName = businessName,
                category = category,
                location = location,
                description = description,
                priceRange = priceRange,
                verified = false,
                rating = 0.0
            )
            repository.insertService(service)
        }
    }

    private suspend fun seedDemoData() {
        repository.insertJob(Job(title = "Delivery Rider", company = "Talabat", description = "Food delivery rider needed in Deira.", salary = "AED 3000", location = "Deira", employmentType = "Full Time", verified = true))
        repository.insertJob(Job(title = "Security Guard", company = "Transguard", description = "Security guard for residential building.", salary = "AED 2500", location = "Jumeirah", employmentType = "Full Time", verified = true))
        
        repository.insertBedspace(Bedspace(title = "Clean Bedspace in Al Nahda", description = "Spacious room with attached bath.", location = "Al Nahda 2", monthlyPrice = 600.0, roomType = "Shared", availableBeds = 2, genderPreference = "Male", verified = true, ownerName = "Ali"))
        repository.insertBedspace(Bedspace(title = "Executive Partition", description = "Private partition for executive bachelor.", location = "Bur Dubai", monthlyPrice = 1200.0, roomType = "Partition", availableBeds = 1, genderPreference = "Any", verified = false, ownerName = "Sara"))
        
        repository.insertFood(FoodListing(businessName = "Karachi Darbar", cuisine = "Pakistani, Indian", location = "Deira", mealPrice = 15.0, deliveryAvailable = true, verified = true, rating = 4.5))
        repository.insertFood(FoodListing(businessName = "Malabar Express", cuisine = "South Indian", location = "Al Karama", mealPrice = 12.0, deliveryAvailable = true, verified = true, rating = 4.2))

        repository.insertService(ServiceListing(businessName = "QuickFix Mobile Repair", category = "Electronics", location = "Bur Dubai", description = "Fast and reliable mobile screen and battery replacement.", priceRange = "AED 50 - AED 300", verified = true, rating = 4.8))
        repository.insertService(ServiceListing(businessName = "Al Madina Laundry", category = "Laundry", location = "Al Nahda", description = "Daily washing and ironing. Monthly packages available.", priceRange = "AED 2 per piece", verified = false, rating = 3.9))
    }
}

class AppViewModelFactory(private val repository: AppRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AppViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return AppViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

