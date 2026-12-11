package com.example.composefromscratch.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddBusiness
import androidx.compose.material.icons.filled.Crop
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController


@Composable
fun MainScreen(onOpenDetail: () -> Unit) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val rutaActual = backStackEntry?.destination?.route

    Scaffold(bottomBar = {
        NavigationBar {
            NavigationBarItem(
                selected = rutaActual == "screen1",
                onClick = { navController.navigate("screen1") { launchSingleTop = true } },
                icon = { Icon(Icons.Default.Home, contentDescription = null) },
                label = { Text("Screen1") }
            )
            NavigationBarItem(
                selected = rutaActual == "screen2",
                onClick = { navController.navigate("screen2") { launchSingleTop = true } },
                icon = { Icon(Icons.Default.Crop, contentDescription = null) },
                label = { Text("Screen2") }
            )
            NavigationBarItem(
                selected = rutaActual == "screen3",
                onClick = { navController.navigate("screen3") { launchSingleTop = true } },
                icon = { Icon(Icons.Default.AddBusiness, contentDescription = null) },
                label = { Text("Screen3") }
            )
        }
    }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "screen1",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("screen1") { Screen1(onOpenDetail = onOpenDetail) }
            composable("screen2") { Screen2() }
            composable("screen3") { Screen3() }
        }
    }
}