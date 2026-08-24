package com.example.ui.screens.bedspace

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.ui.AppViewModel
import com.example.ui.theme.BackgroundLight
import com.example.ui.theme.Orange900

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BedspaceDetailScreen(viewModel: AppViewModel, navController: NavController, bedspaceId: Int) {
    val bedspaces by viewModel.bedspaces.collectAsState(initial = emptyList())
    val bedspace = bedspaces.find { it.id == bedspaceId }
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Bedspace Details") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = {
                        Toast.makeText(context, "Bedspace saved to your profile!", Toast.LENGTH_SHORT).show()
                    }) {
                        Icon(Icons.Filled.BookmarkBorder, contentDescription = "Save")
                    }
                }
            )
        },
        containerColor = BackgroundLight
    ) { innerPadding ->
        if (bedspace != null) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .verticalScroll(rememberScrollState())
                    .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                // Header
                Column {
                    Text(bedspace.title, fontSize = 28.sp, fontWeight = FontWeight.Black)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("AED ${bedspace.monthlyPrice}/month", fontSize = 20.sp, color = Orange900, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text("📍 ${bedspace.location}", color = MaterialTheme.colorScheme.onSurfaceVariant)
                }

                Divider()

                // Key Info
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    com.example.ui.screens.jobs.InfoColumn(label = "Type", value = bedspace.roomType)
                    com.example.ui.screens.jobs.InfoColumn(label = "Gender", value = bedspace.genderPreference)
                    com.example.ui.screens.jobs.InfoColumn(label = "Available", value = "${bedspace.availableBeds} beds")
                }

                Divider()

                // Description
                Column {
                    Text("Description & Amenities", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(bedspace.description, fontSize = 16.sp, lineHeight = 24.sp)
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Text("Posted by ${bedspace.ownerName}", color = MaterialTheme.colorScheme.onSurfaceVariant)

                Spacer(modifier = Modifier.weight(1f))

                Button(
                    onClick = {
                        Toast.makeText(context, "Contacting Owner...", Toast.LENGTH_LONG).show()
                    },
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Orange900),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Text("Contact Owner", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                }
            }
        } else {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }
    }
}
