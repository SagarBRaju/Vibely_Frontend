package com.dev.vibely.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.dev.vibely.screens.about.AboutAppScreen
import com.dev.vibely.screens.profile.ChangePasswordScreen
import com.dev.vibely.screens.auth.forgotpassword.ForgotPasswordScreen
import com.dev.vibely.screens.auth.login.LoginScreen
import com.dev.vibely.screens.auth.register.RegisterScreen
import com.dev.vibely.screens.auth.verifyemail.VerifyEmailScreen
import com.dev.vibely.screens.faqs.HelpScreen
import com.dev.vibely.screens.home.HomeScreen
import com.dev.vibely.screens.legal.LegalScreen
import com.dev.vibely.screens.profile.EditProfileScreen
import com.dev.vibely.screens.profile.ProfileScreen
import com.dev.vibely.screens.search.SearchScreen
import com.dev.vibely.screens.splash.OnboardingScreen
import com.dev.vibely.screens.splash.SplashScreen
import com.dev.vibely.screens.subscription.SubscriptionDetailsScreen
import com.dev.vibely.screens.subscription.SubscriptionScreen

fun NavGraphBuilder.appNavGraph(navController: NavHostController) {

    composable(Routes.SPLASH) {
        SplashScreen(navController)
    }

    composable(Routes.ONBOARDING) {
        OnboardingScreen(navController)
    }

    composable(Routes.ABOUT) {
        AboutAppScreen()
    }

    //auth
    composable(Routes.REGISTER) {
        RegisterScreen(navController)
    }

    composable(Routes.VERIFY_EMAIL) {
        VerifyEmailScreen(navController)
    }

    composable(Routes.TERMS_AND_CONDITIONS) {
        LegalScreen(navController)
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

    composable(Routes.HOME) {
        HomeScreen(navController)
    }

    composable(Routes.PROFILE) {
        ProfileScreen(navController)
    }

    composable(Routes.EDIT_PROFILE) {
        EditProfileScreen(navController)
    }

    composable(Routes.CHANGE_PASSWORD) {
        ChangePasswordScreen(navController)
    }

    composable(Routes.SUBSCRIPTION_SCREEN) {
        SubscriptionScreen(navController)
    }

    composable(Routes.SUBSCRIPTION_DETAILS_SCREEN) {
        SubscriptionDetailsScreen(navController)
    }

    composable(Routes.SEARCH_SCREEN) {
        SearchScreen(navController)
    }
}
