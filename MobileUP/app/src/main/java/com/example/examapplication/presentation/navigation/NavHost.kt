package com.example.examapplication.presentation.navigation

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.examapplication.presentation.screens.forgot.ForgotPasswordScreen

import com.example.examapplication.presentation.screens.register.RegisterScreen
import com.example.examapplication.presentation.screens.splash.SplashScreen

@Composable
fun NavHost(){
    val navController = rememberNavController()
    Surface(color = MaterialTheme.colorScheme.background) {

            NavHost(navController = navController, startDestination = NavigationRoot.SPLASH) {
composable(NavigationRoot.SPLASH){
    SplashScreen(navController)
}
                composable(NavigationRoot.REGISTER) {
                    RegisterScreen(navController)
                }



                composable(NavigationRoot.REGISTER) {
                    RegisterScreen(navController)
                }

                composable(NavigationRoot.FORGOT) {
                    ForgotPasswordScreen()
                }
    }
} }