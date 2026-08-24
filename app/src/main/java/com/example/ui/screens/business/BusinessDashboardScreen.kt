package com.example.ui.screens.business

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.data.model.User
import com.example.ui.AppViewModel
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BusinessDashboardScreen(viewModel: AppViewModel, navController: NavController, user: User) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Provider Dashboard") },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        containerColor = BackgroundLight
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // Header
            Column {
                Text("Welcome,", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 16.sp)
                Text(user.name, fontSize = 28.sp, fontWeight = FontWeight.Black, color = TextDark)
                Spacer(modifier = Modifier.height(4.dp))
                Text("What would you like to post today?", fontSize = 16.sp, color = Teal600)
            }

            // Quick Actions Grid
            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    ProviderActionCard(
                        modifier = Modifier.weight(1f),
                        title = "Post a Job",
                        icon = "💼",
                        bgColor = Blue100,
                        fgColor = Blue900,
                        onClick = { navController.navigate("add_job") }
                    )
                    ProviderActionCard(
                        modifier = Modifier.weight(1f),
                        title = "List Bedspace",
                        icon = "🏠",
                        bgColor = Orange100,
                        fgColor = Orange900,
                        onClick = { navController.navigate("add_bedspace") }
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    ProviderActionCard(
                        modifier = Modifier.weight(1f),
                        title = "List Food",
                        icon = "🍱",
                        bgColor = Green100,
                        fgColor = Green900,
                        onClick = { navController.navigate("add_food") }
                    )
                    ProviderActionCard(
                        modifier = Modifier.weight(1f),
                        title = "List Service",
                        icon = "🔧",
                        bgColor = Purple100,
                        fgColor = Purple900,
                        onClick = { navController.navigate("add_service") }
                    )
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Your Listing Status", fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("All systems operational. Post any service to reach local seekers instantly.", color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
    }
}

@Composable
fun ProviderActionCard(modifier: Modifier = Modifier, title: String, icon: String, bgColor: Color, fgColor: Color, onClick: () -> Unit) {
    Card(
        modifier = modifier
            .height(120.dp)
            .clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = bgColor),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(icon, fontSize = 32.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Text(title, color = fgColor, fontWeight = FontWeight.Bold, fontSize = 16.sp)
        }
    }
}
