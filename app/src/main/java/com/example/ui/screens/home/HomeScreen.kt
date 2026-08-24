package com.example.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import android.widget.Toast
import com.example.ui.AppViewModel
import com.example.ui.theme.*

@Composable
fun HomeScreen(viewModel: AppViewModel, navController: NavController) {
    val context = LocalContext.current
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundLight)
    ) {
        item {
            // Top Bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 24.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        "Dubai Dost",
                        color = Teal800,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Black,
                        letterSpacing = (-0.5).sp
                    )
                    Text(
                        "YOUR EVERYDAY HELPER",
                        color = TextMuted,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        letterSpacing = 1.sp
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .background(Color.White, CircleShape)
                            .border(1.dp, Color(0xFFF1F5F9), CircleShape)
                            .clickable {
                                Toast.makeText(context, "No new notifications", Toast.LENGTH_SHORT).show()
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Text("🔔", fontSize = 20.sp)
                    }
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .background(Teal600, CircleShape)
                            .border(2.dp, Color.White, CircleShape)
                            .clickable { navController.navigate("profile") },
                        contentAlignment = Alignment.Center
                    ) {
                        Text("N", color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        item {
            // Search Bar
            Box(modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp)) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .background(Color.White, RoundedCornerShape(16.dp))
                        .border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(16.dp))
                        .padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("🔍", fontSize = 16.sp, modifier = Modifier.padding(end = 12.dp))
                    Text(
                        "Search jobs, bedspace, food...",
                        color = TextMuted,
                        fontSize = 14.sp,
                        modifier = Modifier.weight(1f)
                    )
                    Box(
                        modifier = Modifier
                            .background(Teal50, RoundedCornerShape(8.dp))
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Text("📍 Deira", color = Teal600, fontSize = 12.sp)
                    }
                }
            }
        }

        item {
            // Category Grid
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    CategoryCard(modifier = Modifier.weight(1f), title = "BEDSPACE", icon = "🏠", bg = Orange100, fg = Orange900) { navController.navigate("bedspaces") }
                    CategoryCard(modifier = Modifier.weight(1f), title = "JOBS", icon = "💼", bg = Blue100, fg = Blue900) { navController.navigate("jobs") }
                    CategoryCard(modifier = Modifier.weight(1f), title = "FOOD", icon = "🍱", bg = Green100, fg = Green900) { navController.navigate("food") }
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    CategoryCard(modifier = Modifier.weight(1f), title = "SERVICES", icon = "🔧", bg = Purple100, fg = Purple900) { navController.navigate("services") }
                    CategoryCard(modifier = Modifier.weight(1f), title = "TRANSPORT", icon = "🚌", bg = Amber100, fg = Amber900) { navController.navigate("coming_soon/Transport") }
                    CategoryCard(modifier = Modifier.weight(1f), title = "DOCS", icon = "📄", bg = Rose100, fg = Rose900) { navController.navigate("coming_soon/Documents") }
                }
            }
        }

        item {
            // Highlights Section
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Featured Jobs Near You", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = TextDark)
                    Text("View All", color = Teal600, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }

                // Job Card
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.White, RoundedCornerShape(32.dp))
                        .border(1.dp, Color(0xFFF1F5F9), RoundedCornerShape(32.dp))
                        .padding(16.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Box(
                        modifier = Modifier
                            .size(64.dp)
                            .background(Color(0xFFF1F5F9), RoundedCornerShape(16.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("🏗️", fontSize = 24.sp)
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("VERIFIED PARTNER", color = Teal600, fontSize = 10.sp, fontWeight = FontWeight.Black)
                            Box(
                                modifier = Modifier
                                    .background(Color(0xFF22C55E), CircleShape)
                                    .padding(horizontal = 8.dp, vertical = 2.dp)
                            ) {
                                Text("HOT", color = Color.White, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("Delivery Rider (Full-time)", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = TextDark)
                        Text("Talabat • Al Quoz Industrial", fontSize = 12.sp, color = TextMuted)
                        Spacer(modifier = Modifier.height(12.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("AED 2,800 + Bonus", fontSize = 14.sp, fontWeight = FontWeight.Black, color = TextDark)
                            Button(
                                onClick = { Toast.makeText(context, "Application Sent!", Toast.LENGTH_SHORT).show() },
                                colors = ButtonDefaults.buttonColors(containerColor = Teal600),
                                shape = RoundedCornerShape(12.dp),
                                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
                                modifier = Modifier.height(32.dp)
                            ) {
                                Text("APPLY", fontSize = 10.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                // Verified Bedspace Peek
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Teal900, RoundedCornerShape(32.dp))
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("STARTING FROM", color = Color.White.copy(alpha = 0.75f), fontSize = 10.sp, fontWeight = FontWeight.Bold)
                        Text("AED 499 / Month", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Black)
                        Text("Verified Bedspaces in Muhaisnah", color = Color.White, fontSize = 12.sp)
                    }
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .background(Color.White.copy(alpha = 0.2f), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("🏠", fontSize = 20.sp)
                    }
                }
            }
        }
    }
}

@Composable
fun CategoryCard(modifier: Modifier = Modifier, title: String, icon: String, bg: Color, fg: Color, onClick: () -> Unit) {
    Box(
        modifier = modifier
            .aspectRatio(1f)
            .clip(RoundedCornerShape(24.dp))
            .background(bg)
            .clickable { onClick() }
            .padding(12.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(icon, fontSize = 24.sp, modifier = Modifier.padding(bottom = 4.dp))
            Text(title, color = fg, fontSize = 10.sp, fontWeight = FontWeight.Bold)
        }
    }
}
