package com.example.examapplication.presentation.screens.splash

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavController
import com.example.examapplication.R
import com.example.examapplication.presentation.navigation.NavigationRoot
import com.example.examapplication.presentation.ui.theme.Blue
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(navController: NavController){

    LaunchedEffect(key1 = true) {
        delay(1500)
        navController.navigate(NavigationRoot.REGISTER)

    }
    Column(horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier.fillMaxSize().background(Blue)) {
        Image(painter = painterResource(id= R.drawable.logo), contentDescription = "")
    }
}