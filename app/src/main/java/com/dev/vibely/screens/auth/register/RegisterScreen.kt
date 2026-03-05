package com.dev.vibely.screens.auth.register

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material3.Checkbox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.dev.vibely.components.AppColors
import com.dev.vibely.components.buttons.PrimaryButton
import com.dev.vibely.components.clickDebounce
import com.dev.vibely.components.imageicon.AppIcon
import com.dev.vibely.components.loader.VibelyWaveLoader
import com.dev.vibely.components.logo.AppLogo
import com.dev.vibely.components.password.PasswordValidationState
import com.dev.vibely.components.password.PasswordValidationView
import com.dev.vibely.components.text.AppHeading
import com.dev.vibely.components.text.AppText
import com.dev.vibely.components.text.ErrorText
import com.dev.vibely.components.textfield.AppTextField
import com.dev.vibely.navigation.Routes
import com.dev.vibely.network.base.res.NetworkResult
import com.dev.vibely.screens.legal.LegalType
import com.dev.vibely.viewmodel.auth.register.RegisterViewModel

@Composable
fun RegisterScreen(
    navHostController: NavHostController,
    viewModel: RegisterViewModel = viewModel(),
) {
    val email by viewModel.email.collectAsState()
    val password by viewModel.password.collectAsState()
    val confirmPassword by viewModel.confirmPassword.collectAsState()

    val emailError by viewModel.emailError.collectAsState()
    val passwordError by viewModel.passwordError.collectAsState()
    val confirmPasswordError by viewModel.confirmPasswordError.collectAsState()

    val isValid by viewModel.isFormValid.collectAsState()
    val agreeTerms by viewModel.agreeTerms.collectAsState()

    val emailFocusRequester = remember { FocusRequester() }
    val passwordFocusRequester = remember { FocusRequester() }
    val confirmPasswordFocusRequester = remember { FocusRequester() }

    val registerApiResponse by viewModel.registerState.collectAsState()
    val isLoading = registerApiResponse is NetworkResult.Loading
    val isError = registerApiResponse is NetworkResult.Error
    val response = (registerApiResponse as? NetworkResult.Success)

    val keyboardController = LocalSoftwareKeyboardController.current

    /*LaunchedEffect(Unit) {
        emailFocusRequester.requestFocus()
    }*/

    LaunchedEffect(key1 = registerApiResponse) {
        if (response != null) {
            if (response.code == 200){
                navHostController.currentBackStackEntry
                    ?.savedStateHandle
                    ?.set("userId", response.data?.userId)

                navHostController.currentBackStackEntry
                    ?.savedStateHandle
                    ?.set("email", response.data?.email)

                navHostController.currentBackStackEntry
                    ?.savedStateHandle
                    ?.set("otpId", response.data?.otpId)
                navHostController.navigate(Routes.VERIFY_EMAIL)
                viewModel.reset()
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.AppBg)
    ) {
        AppLogo(logoSize = 50, navHostController = navHostController)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
        ) {


            AppHeading(
                text = "Create Account",
                modifier = Modifier
                    .padding(top = 30.dp)
                    .align(Alignment.CenterHorizontally),
                color = AppColors.Blue
            )

            Spacer(modifier = Modifier.height(20.dp))

            AppText(
                text = "Create an account so you can explore all the " +
                        "\nexciting features",
                color = AppColors.Black,
                fontSize = 14,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.align(Alignment.CenterHorizontally),
            )

            Spacer(modifier = Modifier.height(24.dp))

            AppTextField(
                value = email,
                onValueChange = viewModel::updateEmail,
                label = "Email",
                isError = emailError != null,
                supportingText = {
                    emailError?.let {
                        AppText(it, color = AppColors.Red, fontSize = 12)
                    }
                },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Email,
                    imeAction = ImeAction.Next
                ),
                keyboardActions = KeyboardActions {
                    passwordFocusRequester.requestFocus()
                },
                modifier = Modifier.focusRequester(emailFocusRequester),
                leadingIcon = {
                    AppIcon(Icons.Outlined.Email)
                }
            )

            Spacer(modifier = Modifier.height(16.dp))

            AppTextField(
                value = password,
                onValueChange = viewModel::updatePassword,
                label = "Password",
                isError = passwordError != null,
                supportingText = {
                    PasswordValidationView(
                        state = validatePassword(password)
                    )
                },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Password,
                    imeAction = ImeAction.Next
                ),
                keyboardActions = KeyboardActions {
                    confirmPasswordFocusRequester.requestFocus()
                },
                modifier = Modifier.focusRequester(passwordFocusRequester),
                leadingIcon = {
                    AppIcon(Icons.Outlined.Lock)
                },
                isPasswordField = true
            )

            Spacer(modifier = Modifier.height(16.dp))

            AppTextField(
                value = confirmPassword,
                onValueChange = viewModel::updateConfirmPassword,
                label = "Confirm Password",
                isError = confirmPasswordError != null,
                supportingText = {
                    confirmPasswordError?.let {
                        AppText(it, color = Color.Red, fontSize = 12)
                    }
                },
                keyboardOptions = KeyboardOptions(
                    imeAction = ImeAction.Done
                ),
                keyboardActions = KeyboardActions(
                    onDone = {
                        keyboardController?.hide()
                        if (isValid && agreeTerms) {
                            viewModel.register()
                        }
                    }
                ),
                modifier = Modifier.focusRequester(confirmPasswordFocusRequester),
                leadingIcon = {
                    AppIcon(Icons.Outlined.Lock)
                },
                isPasswordField = true
            )

            if (isError) {
                ErrorText(
                    text = (registerApiResponse as NetworkResult.Error).message,
                    fontSize = 14,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Checkbox(
                    checked = agreeTerms,
                    onCheckedChange = viewModel::updateAgreeTerms
                )

                AppText("I agree to ")

                AppText(
                    text = "Terms & Conditions",
                    color = AppColors.PrimaryPink,
                    modifier = Modifier.clickDebounce {
                        navHostController.currentBackStackEntry
                            ?.savedStateHandle
                            ?.set("termType", LegalType.TERMS.name)
                        navHostController.navigate(Routes.TERMS_AND_CONDITIONS)
                    }
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            if (isLoading) {
                VibelyWaveLoader(
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )
            } else {
                PrimaryButton(
                    onClick = {
                        viewModel.register()
                    },
                    enabled = isValid && agreeTerms,
                    modifier = Modifier
                        .fillMaxWidth()
                        .align(Alignment.CenterHorizontally),
                    backgroundColor = AppColors.Blue,
                    cornerRadius = 10
                ) {
                    AppText(
                        "Register",
                        color = AppColors.White,
                        fontSize = 18,
                        fontWeight = FontWeight.Bold,
                    )
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            Row(
                modifier = Modifier
                    .padding(bottom = 24.dp)
                    .align(Alignment.CenterHorizontally)
            ) {

                AppText("Already have an account? ")

                AppText(
                    text = "Login",
                    color = AppColors.PrimaryPink,
                    modifier = Modifier.clickDebounce {
                        navHostController.navigate(Routes.LOGIN)
                    }
                )
            }
        }
    }
}

fun validatePassword(password: String): PasswordValidationState {
    val isValid =
        password.length >= 8 &&
                password.any { it.isLetter() } &&
                password.any { it.isDigit() }

    return PasswordValidationState(
        hasNumber = isValid,
        hasUppercase = isValid,
        hasSpecialChar = isValid,
        hasMinLength = isValid
    )
}