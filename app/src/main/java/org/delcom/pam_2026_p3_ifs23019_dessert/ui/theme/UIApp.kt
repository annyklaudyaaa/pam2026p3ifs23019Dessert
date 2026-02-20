package org.delcom.pam_2026_p3_ifs23019_dessert.ui.theme

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import org.delcom.pam_2026_p3_ifs23019_dessert.helper.ConstHelper
import org.delcom.pam_2026_p3_ifs23019_dessert.ui.theme.screens.HomeScreen
import org.delcom.pam_2026_p3_ifs23019_dessert.ui.theme.screens.DessertDetailScreen
import org.delcom.pam_2026_p3_ifs23019_dessert.ui.theme.screens.DessertScreen
import org.delcom.pam_2026_p3_ifs23019_dessert.ui.theme.screens.ProfileScreen

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun UIApp(
    navController: NavHostController = rememberNavController(),
) {
    Scaffold { _ ->
        NavHost(
            navController = navController,
            startDestination = ConstHelper.RouteNames.Home.path,
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF7F8FA))

        ) {
            // Home
            composable(
                route = ConstHelper.RouteNames.Home.path,
            ) { _ ->
                HomeScreen(
                    navController = navController,
                )
            }

            // Profile
            composable(
                route = ConstHelper.RouteNames.Profile.path,
            ) { _ ->
                ProfileScreen(
                    navController = navController,
                )
            }

            // Desserts
            composable(
                route = ConstHelper.RouteNames.Desserts.path,
            ) { _ ->
                DessertScreen(
                    navController = navController,
                )
            }

            // Dessert Detail
            composable(
                route = ConstHelper.RouteNames.DessertDetail.path,
                arguments = listOf(
                    navArgument("name") { type = NavType.StringType },
                )
            ) { backStackEntry ->
                val dessertName = backStackEntry.arguments?.getString("name") ?: ""

                DessertDetailScreen(
                    navController = navController,
                    dessertName = dessertName
                )
            }
        }
    }

}
