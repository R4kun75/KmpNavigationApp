package org.example.project

import androidx.compose.material3.MaterialTheme // Import do Material 3
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun App() {
    MaterialTheme {
        val navController = rememberNavController()

        NavHost(navController = navController, startDestination = "list") {

            composable(route = "list") {
                DeviceListScreen(
                    onDeviceClick = { deviceName ->
                        navController.navigate("detail/$deviceName")
                    }
                )
            }

            composable(route = "detail/{deviceName}") { backStackEntry ->
                val deviceName = backStackEntry.arguments?.getString("deviceName") ?: "Desconhecido"

                DeviceDetailScreen(
                    deviceName = deviceName,
                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}