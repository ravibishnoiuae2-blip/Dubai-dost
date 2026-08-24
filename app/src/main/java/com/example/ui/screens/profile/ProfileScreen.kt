package com.example.ui.screens.profile

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.data.model.User
import com.example.ui.AppViewModel
import com.example.ui.theme.*

@Composable
fun ProfileScreen(viewModel: AppViewModel, user: User, navController: NavController) {
    if (user.role == "worker") {
        WorkerProfileScreen(viewModel, user)
    } else {
        BusinessProfileScreen(viewModel, user, navController)
    }
}

@Composable
fun WorkerProfileScreen(viewModel: AppViewModel, user: User) {
    val context = LocalContext.current
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundLight)
    ) {
        // Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Teal800)
                .padding(32.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(
                    modifier = Modifier
                        .size(100.dp)
                        .background(Color.White, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text("🧑‍🔧", fontSize = 48.sp)
                }
                Spacer(modifier = Modifier.height(16.dp))
                Text(user.name, color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                Text("+971 ${user.phone}", color = Teal100, fontSize = 14.sp)
                
                Spacer(modifier = Modifier.height(8.dp))
                
                Box(
                    modifier = Modifier
                        .background(Teal600, RoundedCornerShape(16.dp))
                        .padding(horizontal = 12.dp, vertical = 4.dp)
                ) {
                    Text("Service Seeker", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Actions
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("My Activity", fontWeight = FontWeight.Bold, color = TextDark, fontSize = 18.sp)
            
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                ActivityCard(modifier = Modifier.weight(1f), title = "Saved Jobs", count = "12", icon = "💼", bgColor = Blue100)
                ActivityCard(modifier = Modifier.weight(1f), title = "Saved Rooms", count = "3", icon = "🏠", bgColor = Orange100)
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Text("Settings & Support", fontWeight = FontWeight.Bold, color = TextDark, fontSize = 18.sp)
            
            ProfileMenuItem(icon = Icons.Filled.Person, title = "Personal Details") {
                Toast.makeText(context, "Opening Personal Details", Toast.LENGTH_SHORT).show()
            }
            ProfileMenuItem(icon = Icons.Filled.Article, title = "My Resume / CV") {
                Toast.makeText(context, "Opening Resume Builder", Toast.LENGTH_SHORT).show()
            }
            ProfileMenuItem(icon = Icons.Filled.SupportAgent, title = "Help & Support") {
                Toast.makeText(context, "Contacting Support", Toast.LENGTH_SHORT).show()
            }
            
            Spacer(modifier = Modifier.weight(1f))
            
            OutlinedButton(
                onClick = { viewModel.logout() },
                modifier = Modifier.fillMaxWidth().height(56.dp).padding(bottom = 24.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = Rose900),
                border = androidx.compose.foundation.BorderStroke(1.dp, Rose100)
            ) {
                Icon(Icons.Filled.ExitToApp, contentDescription = "Logout")
                Spacer(modifier = Modifier.width(8.dp))
                Text("Log Out", fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun BusinessProfileScreen(viewModel: AppViewModel, user: User, navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundLight)
    ) {
        // Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF0F172A)) // Dark slate for business
                .padding(32.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(
                    modifier = Modifier
                        .size(100.dp)
                        .background(Color.White, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text("🏢", fontSize = 48.sp)
                }
                Spacer(modifier = Modifier.height(16.dp))
                Text(user.name, color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                Text("+971 ${user.phone}", color = TextMuted, fontSize = 14.sp)
                
                Spacer(modifier = Modifier.height(8.dp))
                
                Box(
                    modifier = Modifier
                        .background(Color(0xFF22C55E), RoundedCornerShape(16.dp))
                        .padding(horizontal = 12.dp, vertical = 4.dp)
                ) {
                    Text("Verified Partner", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Actions
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("Dashboard", fontWeight = FontWeight.Bold, color = TextDark, fontSize = 18.sp)
            
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                ActivityCard(modifier = Modifier.weight(1f), title = "Active Jobs", count = "2", icon = "💼", bgColor = Teal100)
                ActivityCard(modifier = Modifier.weight(1f), title = "Applicants", count = "45", icon = "👥", bgColor = Purple100)
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Button(
                onClick = { navController.navigate("add_job") },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Teal600),
                shape = RoundedCornerShape(16.dp)
            ) {
                Icon(Icons.Filled.Add, contentDescription = "Add")
                Spacer(modifier = Modifier.width(8.dp))
                Text("Post a New Job", fontWeight = FontWeight.Bold)
            }
            
            Button(
                onClick = { navController.navigate("add_bedspace") },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Orange900),
                shape = RoundedCornerShape(16.dp)
            ) {
                Icon(Icons.Filled.Add, contentDescription = "Add")
                Spacer(modifier = Modifier.width(8.dp))
                Text("List a Bedspace / Room", fontWeight = FontWeight.Bold)
            }
            
            Spacer(modifier = Modifier.weight(1f))
            
            OutlinedButton(
                onClick = { viewModel.logout() },
                modifier = Modifier.fillMaxWidth().height(56.dp).padding(bottom = 24.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = Rose900),
                border = androidx.compose.foundation.BorderStroke(1.dp, Rose100)
            ) {
                Icon(Icons.Filled.ExitToApp, contentDescription = "Logout")
                Spacer(modifier = Modifier.width(8.dp))
                Text("Log Out", fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun ActivityCard(modifier: Modifier = Modifier, title: String, count: String, icon: String, bgColor: Color) {
    Card(
        modifier = modifier.height(100.dp),
        colors = CardDefaults.cardColors(containerColor = bgColor),
        shape = RoundedCornerShape(24.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                Text(icon, fontSize = 24.sp)
                Text(count, fontSize = 24.sp, fontWeight = FontWeight.Black, color = TextDark)
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(title, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = TextDark)
        }
    }
}

@Composable
fun ProfileMenuItem(icon: androidx.compose.ui.graphics.vector.ImageVector, title: String, onClick: () -> Unit = {}) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White, RoundedCornerShape(16.dp))
            .border(1.dp, Color(0xFFF1F5F9), RoundedCornerShape(16.dp))
            .clickable { onClick() }
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null, tint = Teal600)
        Spacer(modifier = Modifier.width(16.dp))
        Text(title, fontWeight = FontWeight.Bold, color = TextDark, modifier = Modifier.weight(1f))
        Icon(Icons.Filled.ChevronRight, contentDescription = null, tint = TextMuted)
    }
}

