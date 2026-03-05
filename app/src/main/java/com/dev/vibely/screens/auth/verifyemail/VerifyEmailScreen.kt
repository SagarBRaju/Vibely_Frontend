package com.dev.vibely.screens.auth.verifyemail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.dev.chatapp.R
import com.dev.vibely.components.AppColors
import com.dev.vibely.components.buttons.PrimaryButton
import com.dev.vibely.components.clickDebounce
import com.dev.vibely.components.imageicon.AppIcon
import com.dev.vibely.components.loader.VibelyWaveLoader
import com.dev.vibely.components.logo.AppLogo
import com.dev.vibely.components.text.AppHeading
import com.dev.vibely.components.text.AppText
import com.dev.vibely.components.text.ErrorText
import com.dev.vibely.components.textfield.AppTextField
import com.dev.vibely.navigation.Routes
import com.dev.vibely.network.base.res.NetworkResult
import com.dev.vibely.networkutil.response.EmailVerificationResponse
import com.dev.vibely.viewmodel.auth.VerifyEmailViewModel
import kotlinx.coroutines.delay

@Composable
fun VerifyEmailScreen(
    navHostController: NavHostController,
    viewModel: VerifyEmailViewModel = viewModel(),
) {

    val email =
        navHostController.previousBackStackEntry
            ?.savedStateHandle
            ?.get<String>("email")

    val otpId =
        navHostController.previousBackStackEntry
            ?.savedStateHandle
            ?.get<String>("otpId")

    val otp by viewModel.otp.collectAsState()
    val resendLoading by viewModel.resendLoading.collectAsState()
    val verifyState by viewModel.verifyEmailState.collectAsState()

    when (verifyState) {
        is NetworkResult.Success -> {
            val response = (verifyState as? NetworkResult.Success)
            if (response != null) {
                EmailVerificationSuccessSection(
                    navHostController = navHostController,
                    verifyResponse = response.data
                )
            }
        }

        else -> {
            verifyState?.let {
                VerifyEmailContent(
                    email = email,
                    otp = otp,
                    resendLoading = resendLoading,
                    verifyState = it,
                    onOtpChange = viewModel::updateOtp,
                    onVerifyClick = {
                        if (otpId != null && email != null) {
                            viewModel.verifyEmail(otpId, email)
                        }
                    },
                    onResendClick = viewModel::resendCode,
                    navHostController = navHostController
                )
            }
        }
    }
}

@Composable
private fun VerifyEmailContent(
    email: String?,
    otp: String,
    resendLoading: Boolean,
    verifyState: NetworkResult<*>,
    onOtpChange: (String) -> Unit,
    onVerifyClick: () -> Unit,
    onResendClick: () -> Unit,
    navHostController: NavHostController
) {
    val isLoading = verifyState is NetworkResult.Loading
    val isError = verifyState is NetworkResult.Error

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(40.dp))

        AppLogo(logo = R.drawable.main_chat_bg, logoSize = 200, navHostController = navHostController)

        AppHeading("Verify your email")

        Spacer(modifier = Modifier.height(10.dp))

        email?.let {
            AppTextField(
                value = it,
                onValueChange = {},
                readOnly = true,
                label = "Email",
                leadingIcon = { AppIcon(Icons.Outlined.Email) }
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        AppTextField(
            value = otp,
            onValueChange = onOtpChange,
            label = "Enter verification code",
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )

        if (isError) {
            Spacer(modifier = Modifier.height(10.dp))
            ErrorText(
                text = (verifyState as NetworkResult.Error).message,
                fontSize = 14,
                fontWeight = FontWeight.SemiBold
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        if (isLoading) {
            VibelyWaveLoader()
        } else {
            PrimaryButton(
                onClick = onVerifyClick,
                enabled = otp.length == 6,
                modifier = Modifier.fillMaxWidth(),
                cornerRadius = 10,
                backgroundColor = AppColors.Blue,
            ) {
                AppText("Verify Email", color = Color.White)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row {
            AppText("Didn't receive code? ")
            AppText(
                text = if (resendLoading) "Sending..." else "Resend",
                color = AppColors.PrimaryPink,
                modifier = Modifier.clickDebounce { onResendClick() }
            )
        }
    }
}

@Composable
fun EmailVerificationSuccessSection(
    navHostController: NavHostController,
    verifyResponse: EmailVerificationResponse?
) {
    val clipboardManager = LocalClipboardManager.current
    var copied by remember { mutableStateOf(false) }

    val refId = verifyResponse?.emailVerificationReferenceId
    var secondsLeft by remember { mutableIntStateOf(10) }

    LaunchedEffect(Unit) {
        while (secondsLeft > 0) {
            delay(1000)
            secondsLeft--
        }

        navHostController.navigate(Routes.LOGIN) {
            popUpTo(Routes.VERIFY_EMAIL) {
                inclusive = true
            }
            launchSingleTop = true
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Icon(
            imageVector = Icons.Default.CheckCircle,
            contentDescription = null,
            tint = Color(0xFF4CAF50),
            modifier = Modifier.size(90.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        AppText(
            text = "Email Verified Successfully 🎉",
            fontWeight = FontWeight.Bold,
            fontSize = 18
        )

        Spacer(modifier = Modifier.height(8.dp))

        AppText(
            text = "Redirecting to login in $secondsLeft seconds..."
        )

        if (!refId.isNullOrBlank()) {

            Spacer(modifier = Modifier.height(20.dp))

            AppText(
                text = "Reference ID",
                fontWeight = FontWeight.SemiBold,
                fontSize = 14
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color(0xFFF5F5F5))
                    .clickDebounce {
                        clipboardManager.setText(AnnotatedString(refId))
                        copied = true
                    }
                    .padding(horizontal = 12.dp, vertical = 10.dp)
            ) {

                AppText(
                    text = refId,
                    fontSize = 13,
                    color = Color.Gray,
                    modifier = Modifier.weight(1f)
                )

                Icon(
                    imageVector = Icons.Default.ContentCopy,
                    contentDescription = "Copy",
                    tint = AppColors.PrimaryPink
                )
            }

            if (copied) {
                Spacer(modifier = Modifier.height(6.dp))
                AppText(
                    text = "Copied to clipboard",
                    fontSize = 12,
                    color = AppColors.SuccessGreen
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        PrimaryButton(
            onClick = {
                navHostController.navigate(Routes.LOGIN) {
                    popUpTo(Routes.VERIFY_EMAIL) {
                        inclusive = true
                    }
                    launchSingleTop = true
                }
            },
            cornerRadius = 10,
            backgroundColor = AppColors.Blue,
            modifier = Modifier.fillMaxWidth()
        ) {
            AppText("Login Now", color = Color.White)
        }
    }
}
