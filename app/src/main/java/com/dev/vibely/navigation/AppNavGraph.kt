package com.dev.vibely.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.dev.vibely.screens.auth.ForgotPasswordScreen
import com.dev.vibely.screens.auth.RegisterScreen
import com.dev.vibely.screens.auth.TermsScreen
import com.dev.vibely.screens.auth.VerifyEmailScreen
import com.dev.vibely.screens.auth.login.LoginScreen
import com.dev.vibely.screens.faqs.HelpScreen
import com.dev.vibely.screens.profile.ProfileScreen
import com.dev.vibely.screens.splash.OnboardingScreen
import com.dev.vibely.screens.splash.SplashScreen

fun NavGraphBuilder.appNavGraph(navController: NavHostController) {

    composable(Routes.SPLASH) {
        SplashScreen(navController)
    }

    composable(Routes.ONBOARDING) {
        OnboardingScreen(navController)
    }

    //auth
    composable(Routes.REGISTER) {
        RegisterScreen(navController)
    }

    composable(Routes.VERIFY_EMAIL) {
        VerifyEmailScreen(navController)
    }

    composable(Routes.TERMS_AND_CONDITIONS) {
        TermsScreen(navController)
    }

    composable(Routes.LOGIN) {
        LoginScreen(navController)
    }

    composable(Routes.FORGOT_PASSWORD) {
        ForgotPasswordScreen(navController)
    }

    composable(Routes.FAQ_AND_HELP) {
        HelpScreen()
    }

    //home
    composable(Routes.PROFILE) {
        ProfileScreen(navController)
    }
}
