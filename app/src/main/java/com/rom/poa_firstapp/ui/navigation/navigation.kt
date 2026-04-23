package com.rom.poa_firstapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.rom.poa_firstapp.ui.screen.authentication.forgotpassword.ForgotPasswordScreen
import com.rom.poa_firstapp.ui.screen.authentication.login.LoginScreen
import com.rom.poa_firstapp.ui.screen.authentication.signup.SignupScreen
import com.rom.poa_firstapp.ui.screen.chat.ChatScreen
import com.rom.poa_firstapp.ui.screen.driver.DriverHomeScreen
import com.rom.poa_firstapp.ui.screen.driver.PostRideScreen
import com.rom.poa_firstapp.ui.screen.onboarding.OnboardingScreen
import com.rom.poa_firstapp.ui.screen.passenger.PassengerHomeScreen
import com.rom.poa_firstapp.ui.screen.profile.DriverProfileScreen
import com.rom.poa_firstapp.ui.screen.profile.PassengerProfileScreen
import com.rom.poa_firstapp.ui.screen.roleselection.RoleSelectionScreen
import com.rom.poa_firstapp.ui.screen.trip.ActiveTripFreeScreen
import com.rom.poa_firstapp.ui.screen.trip.ActiveTripScreen
import com.rom.poa_firstapp.ui.screen.trip.TripSummaryFreeScreen
import com.rom.poa_firstapp.ui.screen.trip.TripSummaryScreen

import androidx.navigation.NavType
import androidx.navigation.navArgument

@Composable
fun AppNavigation(navController: NavHostController, modifier: Modifier) {
    NavHost(
        navController = navController,
        startDestination = ROUTES.Onboarding.name
    ) {
        composable(ROUTES.Onboarding.name) { OnboardingScreen(navController, modifier) }
        composable(ROUTES.Login.name) { LoginScreen(navController, modifier) }
        composable(ROUTES.Signup.name) { SignupScreen(navController, modifier) }
        composable(ROUTES.ForgotPassword.name) { ForgotPasswordScreen(navController, modifier) }
        composable(ROUTES.RoleSelection.name) { RoleSelectionScreen(navController) }
        composable(ROUTES.DriverHome.name) { DriverHomeScreen(navController) }
        composable(ROUTES.PassengerHome.name) { PassengerHomeScreen(navController) }
        composable(ROUTES.PostRide.name) { PostRideScreen(navController) }
        
        composable(
            route = "${ROUTES.Chat.name}/{isFree}",
            arguments = listOf(navArgument("isFree") { type = NavType.BoolType })
        ) { backStackEntry ->
            val isFree = backStackEntry.arguments?.getBoolean("isFree") ?: false
            ChatScreen(navController, isFree)
        }

        composable(ROUTES.TripActive.name) { ActiveTripScreen(navController) }
        composable(ROUTES.TripActiveFree.name) { ActiveTripFreeScreen(navController) }
        composable(ROUTES.TripSummary.name) { TripSummaryScreen(navController) }
        composable(ROUTES.TripSummaryFree.name) { TripSummaryFreeScreen(navController) }
        composable(ROUTES.DriverProfile.name) { DriverProfileScreen(navController) }
        composable(ROUTES.PassengerProfile.name) { PassengerProfileScreen(navController) }
    }
}
