package com.example.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.LeaveApplication
import com.example.ui.screens.DashboardScreen
import com.example.ui.screens.AddLeaveScreen
import com.example.ui.screens.LeaveListScreen
import com.example.ui.viewmodel.LeaveViewModel
import com.example.ui.viewmodel.LeaveViewModelFactory

@Composable
fun AppNavigation(
    navController: NavHostController,
    application: LeaveApplication,
    modifier: Modifier = Modifier
) {
    val factory = LeaveViewModelFactory(application.repository, application.profileStore)
    val viewModel: LeaveViewModel = viewModel(factory = factory)

    NavHost(navController = navController, startDestination = "dashboard", modifier = modifier) {
        composable("dashboard") {
            DashboardScreen(
                viewModel = viewModel,
                onNavigateToAddLeave = { navController.navigate("add_leave") },
                onNavigateToLeaveList = { navController.navigate("leave_list") },
                onNavigateToCalendar = { navController.navigate("calendar") },
                onNavigateToSettings = { navController.navigate("settings") }
            )
        }
        composable("add_leave") {
            AddLeaveScreen(
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }
        composable("leave_list") {
            LeaveListScreen(
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }
        composable("calendar") {
            com.example.ui.screens.CalendarScreen(
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }
        composable("settings") {
            com.example.ui.screens.SettingsScreen(
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
