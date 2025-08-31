package com.example.penalumni

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.penalumni.screens.LoginScreen
import com.example.penalumni.screens.SignUpScreen
import com.example.penalumni.viewmodel.UserViewModel
import dagger.hilt.android.AndroidEntryPoint
import androidx.lifecycle.viewmodel.compose.viewModel

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            val navController = rememberNavController()
            val userViewModel: UserViewModel = viewModel()

            NavHost(navController, startDestination = Routes.login) {
                composable(Routes.login) {
                    LoginScreen(navController = navController, viewModel = userViewModel)
                }
                composable(Routes.signUp) {
                    SignUpScreen(navController = navController, viewModel = userViewModel)
                }
            }
        }
    }
}
