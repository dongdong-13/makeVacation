package com.example.leaveapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.*
import com.example.leaveapp.ui.screens.*

@Composable
fun AppNav() {
    val nav = rememberNavController()
    NavHost(navController = nav, startDestination = "home") {
        composable("home") { HomeScreen(onRequestLeave = { nav.navigate("request") }, onAdmin = { nav.navigate("admin") }) }
        composable("request") { RequestLeaveScreen(onSubmit = { nav.popBackStack() }) }
        composable("admin") { AdminApprovalScreen(onPolicy = { nav.navigate("policy") }) }
        composable("policy") { AdminPolicyScreen() }
    }
}
