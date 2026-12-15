package com.lucasdev.proxi.navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.lucasdev.proxi.auth.presentation.login.LoginScreen
import com.lucasdev.proxi.auth.presentation.login.LoginViewModel
import com.lucasdev.proxi.auth.presentation.register.RegisterScreen
import com.lucasdev.proxi.auth.presentation.register.RegisterViewModel
import com.lucasdev.proxi.create_reminder.presentation.CreateReminderScreen
import com.lucasdev.proxi.create_reminder.presentation.CreateReminderViewModel
import com.lucasdev.proxi.main.presentation.MainScreen
import com.lucasdev.proxi.main.presentation.MainViewModel
import com.lucasdev.proxi.splash.presentation.SplashScreen
import com.lucasdev.proxi.splash.presentation.SplashViewModel

@Composable
fun AppNavigation(paddingValues: PaddingValues) {
    val navController = rememberNavController()

    NavHost(navController, startDestination = SplashRoute) {
        composable<SplashRoute> {
            val vm = hiltViewModel<SplashViewModel>()
            SplashScreen(navController, vm)
        }
        composable<LoginRoute> {
            val vm = hiltViewModel<LoginViewModel>()
            LoginScreen(paddingValues, navController, vm)
        }
        composable<RegisterRoute> {
            val vm = hiltViewModel<RegisterViewModel>()
            RegisterScreen(paddingValues, navController, vm)
        }

        composable<MainRoute> {
            val vm = hiltViewModel<MainViewModel>()
            MainScreen(paddingValues, vm, navController)
        }

        composable<CreateReminderRoute> { backStackEntry ->
            val createReminder: CreateReminderRoute = backStackEntry.toRoute()
            val vm = hiltViewModel<CreateReminderViewModel>()
            CreateReminderScreen(
                paddingValues = paddingValues,
                navController = navController,
                vm = vm,
                placeName = createReminder.placeName,
                radius = createReminder.radius
            )
        }
    }
}