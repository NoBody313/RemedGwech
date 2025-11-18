package com.studygroup.remedgwech.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.studygroup.remedgwech.core.routes.Login
import com.studygroup.remedgwech.core.routes.Register
import com.studygroup.remedgwech.ui.screen.LoginScreen
import com.studygroup.remedgwech.ui.screen.RegisterScreen

@Composable
fun AppNavigation(navController: NavHostController) {
    NavHost(navController, startDestination = Login) {
        composable<Login> {
            LoginScreen(navController)
        }

        composable<Register> {
            val args = it.toRoute<Register>()
            RegisterScreen(navController, args.username)
        }
    }
}