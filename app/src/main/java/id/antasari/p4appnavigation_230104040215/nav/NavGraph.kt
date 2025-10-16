package id.antasari.p4appnavigation_230104040215.nav

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.NavType
import androidx.navigation.navArgument
import id.antasari.p4appnavigation_230104040215.screens.ActivityAScreen
import id.antasari.p4appnavigation_230104040215.screens.ActivityBScreen
import id.antasari.p4appnavigation_230104040215.screens.ActivityCScreen
import id.antasari.p4appnavigation_230104040215.screens.ActivityDScreen
import id.antasari.p4appnavigation_230104040215.screens.BackStackStep1Screen
import id.antasari.p4appnavigation_230104040215.screens.BackStackStep2Screen
import id.antasari.p4appnavigation_230104040215.screens.BackStackStep3Screen
import id.antasari.p4appnavigation_230104040215.screens.HomeScreen
import id.antasari.p4appnavigation_230104040215.screens.HubScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NavGraph() {
    val navController = rememberNavController()
    val currentBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = currentBackStackEntry?.destination?.route

    Scaffold(
        topBar = {
            TopBar(
                currentRoute = currentRoute,
                onBackClick = { navController.navigateUp() }
            )
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = Route.Home.path,
            modifier = Modifier.padding(paddingValues)
        ) {
            // Home
            composable(Route.Home.path) {
                HomeScreen(navController = navController)
            }

            // Activity A/B
            composable(Route.ActivityA.path) {
                ActivityAScreen(navController = navController)
            }
            composable(Route.ActivityB.path) {
                ActivityBScreen(navController = navController)
            }

            // Activity C/D
            composable(Route.ActivityC.path) {
                ActivityCScreen(navController = navController)
            }
            composable(
                route = Route.ActivityD.path,
                arguments = listOf(
                    navArgument("name") { type = NavType.StringType },
                    navArgument("nim") { type = NavType.StringType }
                )
            ) { backStackEntry ->
                val name = backStackEntry.arguments?.getString("name")
                val nim = backStackEntry.arguments?.getString("nim")
                ActivityDScreen(
                    navController = navController,
                    name = name,
                    nim = nim
                )
            }

            // Back Stack
            composable(Route.BackStackStep1.path) {
                BackStackStep1Screen(navController = navController)
            }
            composable(Route.BackStackStep2.path) {
                BackStackStep2Screen(navController = navController)
            }
            composable(Route.BackStackStep3.path) {
                BackStackStep3Screen(navController = navController)
            }

            // Hub
            composable(Route.Hub.path) {
                HubScreen(navController = navController)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBar(
    currentRoute: String?,
    onBackClick: () -> Unit
) {
    val title = when {
        currentRoute == Route.Home.path -> "Navio"
        currentRoute == Route.ActivityA.path -> "Activity A"
        currentRoute == Route.ActivityB.path -> "Activity B"
        currentRoute == Route.ActivityC.path -> "Activity C"
        currentRoute?.startsWith("activity_d/") == true -> "Activity D"
        currentRoute == Route.BackStackStep1.path -> "Back Stack - Step 1"
        currentRoute == Route.BackStackStep2.path -> "Back Stack - Step 2"
        currentRoute == Route.BackStackStep3.path -> "Back Stack - Step 3"
        currentRoute == Route.Hub.path || currentRoute == Route.HubDashboard.path -> "Dashboard"
        currentRoute == Route.HubMessages.path -> "Messages"
        currentRoute == Route.HubMessageDetail.path -> "Message Detail"
        currentRoute == Route.HubProfile.path -> "Profile"
        else -> "Navio"
    }

    val showBackButton = currentRoute != Route.Home.path

    TopAppBar(
        title = { Text(title) },
        navigationIcon = {
            if (showBackButton) {
                IconButton(onClick = onBackClick) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back"
                    )
                }
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primary,
            titleContentColor = MaterialTheme.colorScheme.onPrimary,
            navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
        )
    )
}

@Composable
fun Placeholder(text: String) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(text = text, style = MaterialTheme.typography.headlineMedium)
    }
}