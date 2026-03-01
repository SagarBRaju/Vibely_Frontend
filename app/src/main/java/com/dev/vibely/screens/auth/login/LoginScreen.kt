package com.dev.vibely.screens.auth.login

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.RadioButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.dev.vibely.components.AppColors
import com.dev.vibely.components.buttons.PrimaryButton
import com.dev.vibely.components.clickDebounce
import com.dev.vibely.components.loader.VibelyWaveLoader
import com.dev.vibely.components.logo.AppLogo
import com.dev.vibely.components.text.AppHeading
import com.dev.vibely.components.text.AppText
import com.dev.vibely.components.text.ErrorText
import com.dev.vibely.components.textfield.AppTextField
import com.dev.vibely.navigation.Routes
import com.dev.vibely.network.base.res.NetworkResult
import com.dev.vibely.viewmodel.auth.login.LoginViewModel

@Composable
fun LoginScreen(
    navHostController: NavHostController,
    viewModel: LoginViewModel = viewModel()
) {

    val loginType by viewModel.loginType.collectAsState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.White)
    ) {
        LoginHeader()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
        ) {

            Spacer(modifier = Modifier.height(60.dp))

            AppHeading(
                "Login Here",
                modifier = Modifier.align(Alignment.CenterHorizontally),
                color = AppColors.Blue
            )

            Spacer(modifier = Modifier.height(20.dp))

            AppText(
                text = "Welcome back you’ve been \nmissed!",
                color = AppColors.Black,
                fontSize = 14,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.align(Alignment.CenterHorizontally),
            )

            Spacer(modifier = Modifier.height(24.dp))

            when (loginType) {

                LoginType.EMAIL_PASSWORD -> {
                    PasswordLoginSection(
                        viewModel,
                        navHostController = navHostController
                    )
                }

                LoginType.EMAIL_OTP,
                LoginType.MOBILE_OTP -> {

                    OtpLoginSection(viewModel)
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            RegisterSection(
                navHostController,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
        }
    }
}

@Composable
fun PasswordLoginSection(
    viewModel: LoginViewModel,
    navHostController: NavHostController
) {
    val email by viewModel.email.collectAsState()
    val password by viewModel.password.collectAsState()
    val enabled by viewModel.isPasswordLoginEnabled.collectAsState()

    val  loginWithEmailAndPasswordResponse by viewModel.loginWithEmailAndPasswordState.collectAsState()
    val isLoading = loginWithEmailAndPasswordResponse is NetworkResult.Loading
    val isError = loginWithEmailAndPasswordResponse is NetworkResult.Error
    val response = (loginWithEmailAndPasswordResponse as? NetworkResult.Success)

    val emailError by viewModel.emailError.collectAsState()
    val passwordError by viewModel.passwordError.collectAsState()

    LaunchedEffect(key1 = loginWithEmailAndPasswordResponse) {
        if (response != null) {
            if (response.code == 200){
                navHostController.navigate(Routes.PROFILE) {
                    popUpTo(0) {
                        inclusive = true
                    }
                    launchSingleTop = true
                }
            }
        }
    }

    Column {

        AppTextField(
            value = email,
            onValueChange = viewModel::updateEmail,
            label = "Email",
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email
            ),
            supportingText = {
                emailError?.let {
                    AppText(it, color = Color.Red, fontSize = 12)
                }
            },
        )



        AppTextField(
            value = password,
            onValueChange = viewModel::updatePassword,
            label = "Password",
            isPasswordField = true,
            supportingText = {
                passwordError?.let {
                    AppText(it, color = Color.Red, fontSize = 12)
                }
            },
        )

        if (isError) {
            ErrorText(
                text = (loginWithEmailAndPasswordResponse as NetworkResult.Error).message,
                fontSize = 14,
                fontWeight = FontWeight.SemiBold
            )
        }

        Spacer(modifier = Modifier.height(14.dp))

        AppText(
            text = "ForgotPassword?",
            modifier = Modifier
                .align(Alignment.End)
                .clickDebounce {
                    navHostController.navigate(Routes.FORGOT_PASSWORD)
                },
            color = AppColors.Blue
        )

        Spacer(modifier = Modifier.height(24.dp))

        if (isLoading) {
            VibelyWaveLoader(modifier = Modifier.align(Alignment.CenterHorizontally))
        } else {
            PrimaryButton(
                onClick = viewModel::loginWithEmailAndPassword,
                enabled = enabled,
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.CenterHorizontally),
                cornerRadius = 10,
                backgroundColor = AppColors.Blue
            ) {
                AppText("Login", color = Color.White)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        AppText(
            text = "Login with OTP",
            color = AppColors.PrimaryPink,
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .clickDebounce {
                    viewModel.setLoginType(LoginType.EMAIL_OTP)
                }
        )
    }
}

@Composable
fun OtpLoginSection(
    viewModel: LoginViewModel
) {
    val loginType by viewModel.loginType.collectAsState()
    val email by viewModel.email.collectAsState()
    val mobile by viewModel.mobile.collectAsState()
    val otp by viewModel.otp.collectAsState()

    val otpSent by viewModel.otpSent.collectAsState()
    val resendTimer by viewModel.resendTimer.collectAsState()

    val otpLoading by viewModel.otpLoading.collectAsState()

    val sendEnabled by viewModel.isSendOtpEnabled.collectAsState()
    val isButtonEnabled by viewModel.isVerifyOtpEnabled.collectAsState()

    val isEmail = loginType == LoginType.EMAIL_OTP

    Column {

        LoginTypeSelector(viewModel)

        Spacer(modifier = Modifier.height(16.dp))

        AppTextField(
            value = if (isEmail) email else mobile,
            onValueChange = {
                if (isEmail)
                    viewModel.updateEmail(it)
                else
                    viewModel.updateMobile(it)
            },
            label = if (isEmail) "Email" else "Mobile Number",
            keyboardOptions = KeyboardOptions(
                keyboardType =
                if (isEmail)
                    KeyboardType.Email
                else
                    KeyboardType.Number
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (otpSent) {

            AppTextField(
                value = otp,
                onValueChange = viewModel::updateOtp,
                label = "Enter OTP",
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number
                )
            )

            Spacer(modifier = Modifier.height(12.dp))

            ResendOtpSection(viewModel, resendTimer)

            Spacer(modifier = Modifier.height(24.dp))

            if (true)
                VibelyWaveLoader(modifier = Modifier.align(Alignment.CenterHorizontally))
            else
                PrimaryButton(
                    onClick = viewModel::loginWithEmailAndPassword,
                    enabled = isButtonEnabled,
                    modifier = Modifier
                        .fillMaxWidth()
                        .align(Alignment.CenterHorizontally),
                    backgroundColor = AppColors.Blue,
                    cornerRadius = 10
                ) {
                    AppText("Verify & Login", color = Color.White)
                }

        } else {
            if (otpLoading)
                VibelyWaveLoader(modifier = Modifier.align(Alignment.CenterHorizontally))
            else
                PrimaryButton(
                    onClick = viewModel::sendOtp,
                    enabled = sendEnabled,
                    modifier = Modifier
                        .fillMaxWidth()
                        .align(Alignment.CenterHorizontally),
                    backgroundColor = AppColors.Blue,
                    cornerRadius = 10
                ) {


                    AppText("Send OTP", color = Color.White)
                }
        }

        Spacer(modifier = Modifier.height(16.dp))

        AppText(
            text = "Login with Password",
            color = AppColors.PrimaryPink,
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .clickDebounce {
                    viewModel.setLoginType(LoginType.EMAIL_PASSWORD)
                }
        )
    }
}

@Composable
fun LoginTypeSelector(
    viewModel: LoginViewModel
) {

    val loginType by viewModel.loginType.collectAsState()

    Row(verticalAlignment = Alignment.CenterVertically) {

        RadioButton(
            selected = loginType == LoginType.EMAIL_OTP,
            onClick = {
                viewModel.setLoginType(LoginType.EMAIL_OTP)
            }
        )

        AppText("Email")

        RadioButton(
            selected = loginType == LoginType.MOBILE_OTP,
            onClick = {
                viewModel.setLoginType(LoginType.MOBILE_OTP)
            }
        )

        AppText("Mobile")
    }
}

@Composable
fun ResendOtpSection(
    viewModel: LoginViewModel,
    resendTimer: Int
) {

    if (resendTimer > 0) {
        AppText(
            "Resend in ${resendTimer}s",
            color = Color.Gray
        )

    } else {
        AppText(
            "Resend OTP",
            color = AppColors.PrimaryPink,
            modifier = Modifier.clickDebounce {
                viewModel.resendOtp()
            }
        )
    }
}

@Composable
fun LoginHeader() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
    ) {
        AppLogo(logoSize = 50)
    }
}

@Composable
fun RegisterSection(
    navHostController: NavHostController,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
    ) {

        AppText("Don't have an account? ")

        AppText(
            "Register",
            color = AppColors.PrimaryPink,
            modifier = Modifier.clickDebounce {
                navHostController.navigate(Routes.REGISTER)
            }
        )
    }
}