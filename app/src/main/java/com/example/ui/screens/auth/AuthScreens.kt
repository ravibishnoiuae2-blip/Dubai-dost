package com.example.ui.screens.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.AppViewModel
import com.example.ui.theme.*

@Composable
fun AuthWelcomeScreen(viewModel: AppViewModel) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundLight)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .background(Brush.verticalGradient(listOf(Teal800, Teal600))),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("🇦🇪", fontSize = 64.sp)
                Spacer(modifier = Modifier.height(16.dp))
                Text("Dubai Dost", color = Color.White, fontSize = 40.sp, fontWeight = FontWeight.Black, letterSpacing = (-1).sp)
                Text("Your Everyday Helper in Dubai", color = Teal100, fontSize = 16.sp, fontWeight = FontWeight.Medium)
            }
        }
        
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(32.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Button(
                onClick = { viewModel.navigateToSignup() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Teal600),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text("Create an Account", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }
            
            OutlinedButton(
                onClick = { viewModel.navigateToLogin() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = Teal800),
                border = androidx.compose.foundation.BorderStroke(2.dp, Teal600),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text("Log In", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun AuthPhoneScreen(viewModel: AppViewModel, isLogin: Boolean, error: String?) {
    var phone by remember { mutableStateOf("") }
    val title = if (isLogin) "Welcome Back" else "Create Account"
    val subtitle = if (isLogin) "Login with your mobile number" else "Register with your mobile number"
    val context = androidx.compose.ui.platform.LocalContext.current
    val activity = context as? androidx.activity.ComponentActivity

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundLight)
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(title, color = Teal800, fontSize = 32.sp, fontWeight = FontWeight.Black)
        Spacer(modifier = Modifier.height(8.dp))
        Text(subtitle, color = TextMuted, fontSize = 16.sp)
        
        Spacer(modifier = Modifier.height(48.dp))
        
        if (error != null) {
            Text(error, color = Rose900, fontSize = 14.sp, modifier = Modifier.padding(bottom = 16.dp), textAlign = TextAlign.Center)
        }
        
        OutlinedTextField(
            value = phone,
            onValueChange = { phone = it },
            label = { Text("Mobile Number") },
            prefix = { Text("+971 ") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
        )
        
        Spacer(modifier = Modifier.height(24.dp))
        
        Button(
            onClick = { if (phone.isNotBlank() && activity != null) viewModel.requestOtp(phone, isLogin, activity, false) },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Teal600),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Send OTP via SMS", fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }
        
        Spacer(modifier = Modifier.height(12.dp))
        
        Button(
            onClick = { if (phone.isNotBlank() && activity != null) viewModel.requestOtp(phone, isLogin, activity, true) },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF25D366)),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Verify via WhatsApp", fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        TextButton(onClick = { viewModel.navigateToWelcome() }) {
            Text("Cancel", color = TextMuted)
        }
    }
}

@Composable
fun AuthOtpScreen(viewModel: AppViewModel, phone: String, isLogin: Boolean, error: String?) {
    var otp by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundLight)
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Verify OTP", color = Teal800, fontSize = 32.sp, fontWeight = FontWeight.Black)
        Spacer(modifier = Modifier.height(8.dp))
        Text("Enter the code sent to +971 $phone", color = TextMuted, fontSize = 14.sp)
        
        Spacer(modifier = Modifier.height(48.dp))
        
        OutlinedTextField(
            value = otp,
            onValueChange = { otp = it },
            label = { Text("4-Digit OTP (e.g. 1234)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
        )
        
        Spacer(modifier = Modifier.height(24.dp))
        
        Button(
            onClick = { if (otp.isNotBlank()) viewModel.verifyOtp(phone, otp, isLogin) },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Teal600),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Verify & Continue", fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        TextButton(onClick = { viewModel.navigateToWelcome() }) {
            Text("Cancel", color = TextMuted)
        }
    }
}

@Composable
fun AuthSignupScreen(viewModel: AppViewModel, phone: String) {
    var name by remember { mutableStateOf("") }
    var selectedRole by remember { mutableStateOf("worker") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundLight)
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Complete Profile", color = Teal800, fontSize = 32.sp, fontWeight = FontWeight.Black)
        Spacer(modifier = Modifier.height(8.dp))
        Text("Tell us a bit about yourself", color = TextMuted, fontSize = 16.sp)
        
        Spacer(modifier = Modifier.height(48.dp))
        
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Full Name") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
        )
        
        Spacer(modifier = Modifier.height(24.dp))
        
        Text("I am here to...", modifier = Modifier.align(Alignment.Start), fontWeight = FontWeight.Bold, color = TextDark)
        Spacer(modifier = Modifier.height(12.dp))
        
        RoleSelectionCard(
            title = "Find Jobs & Bedspaces",
            subtitle = "I am a worker / looking for services",
            icon = "💼",
            isSelected = selectedRole == "worker",
            onClick = { selectedRole = "worker" }
        )
        
        Spacer(modifier = Modifier.height(12.dp))
        
        RoleSelectionCard(
            title = "Post Jobs & Services",
            subtitle = "I want to offer rooms, jobs, or services",
            icon = "🏢",
            isSelected = selectedRole == "business",
            onClick = { selectedRole = "business" }
        )
        
        Spacer(modifier = Modifier.height(32.dp))
        
        Button(
            onClick = { if (name.isNotBlank()) viewModel.completeSignup(phone, name, selectedRole) },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Teal600),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Finish Account Creation", fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun RoleSelectionCard(title: String, subtitle: String, icon: String, isSelected: Boolean, onClick: () -> Unit) {
    val borderColor = if (isSelected) Teal600 else Color(0xFFE2E8F0)
    val bgColor = if (isSelected) Teal50 else Color.White

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(bgColor, RoundedCornerShape(16.dp))
            .border(2.dp, borderColor, RoundedCornerShape(16.dp))
            .clickable { onClick() }
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(icon, fontSize = 32.sp)
        Spacer(modifier = Modifier.width(16.dp))
        Column {
            Text(title, fontWeight = FontWeight.Bold, color = TextDark, fontSize = 16.sp)
            Text(subtitle, color = TextMuted, fontSize = 12.sp)
        }
    }
}
