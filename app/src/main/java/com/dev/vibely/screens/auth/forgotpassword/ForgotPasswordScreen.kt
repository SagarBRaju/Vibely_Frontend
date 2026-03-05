package com.dev.vibely.screens.auth.forgotpassword

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.dev.vibely.components.AppColors
import com.dev.vibely.components.textfield.AppTextField
import com.dev.vibely.components.buttons.PrimaryButton
import com.dev.vibely.components.clickDebounce
import com.dev.vibely.components.loader.VibelyWaveLoader
import com.dev.vibely.components.logo.AppLogo
import com.dev.vibely.components.text.AppHeading
import com.dev.vibely.components.text.AppText
import com.dev.vibely.viewmodel.auth.ForgotPasswordViewModel
import com.dev.vibely.viewmodel.enums.ResetStep


@Composable
fun ForgotPasswordScreen(
    navController: NavHostController,
    viewModel: ForgotPasswordViewModel = viewModel()
) {
    val step by viewModel.step.collectAsState()

    val email by viewModel.email.collectAsState()
    val otp by viewModel.otp.collectAsState()
    val password by viewModel.password.collectAsState()
    val confirmPassword by viewModel.confirmPassword.collectAsState()

    val loading by viewModel.loading.collectAsState()
    val timer by viewModel.timer.collectAsState()

    val sendEnabled by viewModel.isSendOtpEnabled.collectAsState()
    val verifyEnabled by viewModel.isVerifyOtpEnabled.collectAsState()
    val updateEnabled by viewModel.isUpdatePasswordEnabled.collectAsState()

    Column(
        Modifier
            .fillMaxSize()
            .background(AppColors.AppBg)
            .padding(24.dp),

        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        if (step != ResetStep.SUCCESS) {
            AppLogo(logoSize = 200, navHostController = navController)

            Spacer(Modifier.height(16.dp))

            AppHeading("Forgot Password")
        }

        Spacer(Modifier.height(24.dp))

        AnimatedVisibility(step == ResetStep.EMAIL) {

            Column(horizontalAlignment = Alignment.CenterHorizontally) {

                AppTextField(
                    value = email,
                    onValueChange = viewModel::updateEmail,
                    label = "Email"
                )

                Spacer(Modifier.height(16.dp))

                if (loading)
                    VibelyWaveLoader(
                        modifier = Modifier.align(Alignment.CenterHorizontally)
                    )
                else
                    PrimaryButton(
                        onClick = viewModel::sendOtp,
                        enabled = sendEnabled,
                        modifier = Modifier.fillMaxWidth(),
                        cornerRadius = 10,
                        backgroundColor = AppColors.Blue
                    ) {
                        AppText("Send OTP", color = Color.White)
                    }
            }
        }

        AnimatedVisibility(step == ResetStep.OTP) {

            Column {
                AppTextField(
                    value = otp,
                    onValueChange = viewModel::updateOtp,
                    label = "Enter OTP",
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number
                    ),
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )

                Spacer(Modifier.height(12.dp))

                if (timer > 0)
                    AppText(
                        "Resend in ${timer}s",
                        modifier = Modifier.padding(start = 5.dp)
                    )
                else
                    AppText(
                        "Resend OTP",
                        modifier = Modifier
                            .padding(start = 5.dp)
                            .clickDebounce {
                                viewModel.resendOtp()
                            }
                    )

                Spacer(Modifier.height(16.dp))

                if (loading)
                    VibelyWaveLoader(modifier = Modifier.align(Alignment.CenterHorizontally))
                else
                    PrimaryButton(
                        onClick = viewModel::verifyOtp,
                        enabled = verifyEnabled,
                        modifier = Modifier.fillMaxWidth()
                            .align(Alignment.CenterHorizontally),
                        cornerRadius = 10,
                        backgroundColor = AppColors.Blue

                    ) {
                        AppText("Verify OTP", color = Color.White)
                    }
            }
        }


        AnimatedVisibility(step == ResetStep.PASSWORD) {

            Column(horizontalAlignment = Alignment.CenterHorizontally) {

                AppTextField(
                    value = password,
                    onValueChange = viewModel::updatePassword,
                    label = "New Password",
                    isPasswordField = true
                )

                Spacer(Modifier.height(12.dp))

                AppTextField(
                    value = confirmPassword,
                    onValueChange =
                    viewModel::updateConfirmPassword,
                    label = "Confirm Password",
                    isPasswordField = true
                )

                Spacer(Modifier.height(16.dp))
                if (loading)
                    VibelyWaveLoader(modifier = Modifier.align(Alignment.CenterHorizontally))
                else
                    PrimaryButton(
                        onClick = viewModel::updatePassword,
                        enabled = updateEnabled,
                        modifier = Modifier.fillMaxWidth(),
                        cornerRadius = 10,
                        backgroundColor = AppColors.Blue
                    ) {
                        AppText(
                            "Update Password",
                            color = Color.White
                        )
                    }
            }
        }


        AnimatedVisibility(step == ResetStep.SUCCESS) {
            Column(
                horizontalAlignment =
                Alignment.CenterHorizontally
            ) {
                AppLogo(logoSize = 200, navHostController = navController)

                AppHeading("Password Updated Successfully")

                Spacer(Modifier.height(8.dp))


                Spacer(Modifier.height(4.dp))

                AppText(
                    text = "You can now login using your new password.",
                    color = AppColors.Text1
                )

                Spacer(Modifier.height(16.dp))

                PrimaryButton(
                    onClick = {
                        navController.popBackStack()
                    }
                ) {
                    AppText(
                        "Back to Login",
                        color = AppColors.White
                    )
                }
            }
        }
    }
}
