package com.zincstate.uilearning.navigations

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.zincstate.uilearning.screens.HomeScreen
import com.zincstate.uilearning.screens.LoginScreen
import com.zincstate.uilearning.screens.SetNewPasswordScreen
import com.zincstate.uilearning.screens.SignUpScreen

@Composable
fun MainNavigation(){
    val navController = rememberNavController()
    val currentUser = Firebase.auth.currentUser

    val startDest = if (currentUser != null) "home" else "login"

    NavHost(navController = navController, startDestination = startDest){
        composable("login"){
            LoginScreen(navController)
        }
        composable("signup"){
            SignUpScreen(navController)
        }

        composable("home"){
            HomeScreen(navController)
        }

        composable("forgot_password"){
            SetNewPasswordScreen(navController)
        }

    }

}
