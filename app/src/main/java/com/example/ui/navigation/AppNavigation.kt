package com.example.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.example.ui.AppViewModel
import com.example.ui.AuthState
import com.example.ui.screens.auth.AuthPhoneScreen
import com.example.ui.screens.auth.AuthWelcomeScreen
import com.example.ui.screens.auth.AuthOtpScreen
import com.example.ui.screens.auth.AuthSignupScreen
import com.example.ui.screens.home.HomeScreen
import com.example.ui.screens.bedspace.BedspaceListScreen
import com.example.ui.screens.jobs.JobsListScreen
import com.example.ui.screens.profile.ProfileScreen

@Composable
fun AppNavigation(viewModel: AppViewModel) {
    val authState by viewModel.authState.collectAsStateWithLifecycle()

    when (val state = authState) {
        is AuthState.Welcome -> AuthWelcomeScreen(viewModel)
        is AuthState.EnterPhone -> AuthPhoneScreen(viewModel, state.isLogin, state.error)
        is AuthState.VerifyOtp -> AuthOtpScreen(viewModel, state.phone, state.isLogin, state.error)
        is AuthState.SignupForm -> AuthSignupScreen(viewModel, state.phone)
        is AuthState.Authenticated -> MainAppScaffold(viewModel, state.user)
    }
}

@Composable
fun MainAppScaffold(viewModel: AppViewModel, user: com.example.data.model.User) {
    val navController = rememberNavController()
    val isBusiness = user.role == "business"

    Scaffold(
        bottomBar = {
            NavigationBar {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination

                val items = if (isBusiness) {
                    listOf(
                        NavigationItem("business_home", "Dashboard", Icons.Filled.Dashboard),
                        NavigationItem("profile", "Profile", Icons.Filled.Person)
                    )
                } else {
                    listOf(
                        NavigationItem("home", "Home", Icons.Filled.Home),
                        NavigationItem("jobs", "Jobs", Icons.Filled.Search),
                        NavigationItem("bedspaces", "Bedspace", Icons.AutoMirrored.Filled.List),
                        NavigationItem("profile", "Profile", Icons.Filled.Person)
                    )
                }

                items.forEach { item ->
                    NavigationBarItem(
                        icon = { Icon(item.icon, contentDescription = item.title) },
                        label = { Text(item.title) },
                        selected = currentDestination?.hierarchy?.any { it.route == item.route } == true,
                        onClick = {
                            navController.navigate(item.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = if (isBusiness) "business_home" else "home",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("home") { HomeScreen(viewModel, navController) }
            composable("business_home") { com.example.ui.screens.business.BusinessDashboardScreen(viewModel, navController, user) }
            composable("jobs") { JobsListScreen(viewModel, navController) }
            composable("bedspaces") { BedspaceListScreen(viewModel, navController) }
            composable("profile") { ProfileScreen(viewModel, user, navController) }
            composable("add_job") { com.example.ui.screens.jobs.AddJobScreen(viewModel, navController) }
            composable("add_bedspace") { com.example.ui.screens.bedspace.AddBedspaceScreen(viewModel, navController) }
            
            composable("add_food") { com.example.ui.screens.food.AddFoodScreen(viewModel, navController) }
            composable("add_service") { com.example.ui.screens.services.AddServiceScreen(viewModel, navController) }
            
            composable("food") { com.example.ui.screens.food.FoodListScreen(viewModel, navController) }
            composable("services") { com.example.ui.screens.services.ServiceListScreen(viewModel, navController) }
            
            composable(
                route = "job_detail/{jobId}",
                arguments = listOf(navArgument("jobId") { type = NavType.IntType })
            ) { backStackEntry ->
                val jobId = backStackEntry.arguments?.getInt("jobId") ?: return@composable
                com.example.ui.screens.jobs.JobDetailScreen(viewModel, navController, jobId)
            }
            
            composable(
                route = "bedspace_detail/{bedspaceId}",
                arguments = listOf(navArgument("bedspaceId") { type = NavType.IntType })
            ) { backStackEntry ->
                val bedspaceId = backStackEntry.arguments?.getInt("bedspaceId") ?: return@composable
                com.example.ui.screens.bedspace.BedspaceDetailScreen(viewModel, navController, bedspaceId)
            }
            
            composable(
                route = "coming_soon/{title}",
                arguments = listOf(navArgument("title") { type = NavType.StringType })
            ) { backStackEntry ->
                val title = backStackEntry.arguments?.getString("title") ?: "Feature"
                com.example.ui.screens.GenericComingSoonScreen(title, navController)
            }
        }
    }
}

data class NavigationItem(val route: String, val title: String, val icon: androidx.compose.ui.graphics.vector.ImageVector)

