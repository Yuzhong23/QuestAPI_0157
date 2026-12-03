package com.example.questapi_0157.uicontorller

import android.os.Build
import androidx.annotation.RequiresExtension
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.questapi_0157.uicontorller.route.DestinasiEntry
import com.example.questapi_0157.uicontorller.route.DestinasiHome
import com.example.questapi_0157.view.EntrySiswaScreen
import com.example.questapi_0157.view.HomeScreen


@RequiresExtension(extension = Build.VERSION_CODES.S, version = 7)
@Composable
fun DataSiswaApp(navController: NavHostController = rememberNavController(), modifier: Modifier){
    HostNavigasi(navController = navController)
}

@RequiresExtension(extension = Build.VERSION_CODES.S, version = 7)
@Composable
fun HostNavigasi(
    navController: NavHostController,
    modifier: Modifier = Modifier
){
    NavHost(navController = navController, startDestination = DestinasiHome.route, modifier = Modifier ){
        composable(DestinasiHome.route) {
            HomeScreen(navigateToItemEntry = { navController.navigate(DestinasiEntry.route) },
            )
        }
        composable(DestinasiEntry.route){
            EntrySiswaScreen(navigateBack = { navController.navigate(DestinasiHome.route) })
        }
    }
}