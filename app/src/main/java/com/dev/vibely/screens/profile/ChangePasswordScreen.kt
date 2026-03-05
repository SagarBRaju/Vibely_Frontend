package com.dev.vibely.screens.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.dev.vibely.components.AppBackButton
import com.dev.vibely.components.AppColors
import com.dev.vibely.components.text.AppText
import com.dev.vibely.components.textfield.AppProfileInput
import com.dev.vibely.viewmodel.profile.EditProfileViewModel

@Composable
fun ChangePasswordScreen(
    navController: NavHostController,
    vm: EditProfileViewModel = viewModel()
) {

    val state by vm.passwordState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.White)
    ) {

        AppBackButton(showText = true, text = "Change Password")

        Spacer(Modifier.height(20.dp))

        Column(modifier = Modifier.padding(horizontal = 16.dp)) {
            AppProfileInput(
                label = "Email",
                value = state.email,
                onValueChange = {},
                enabled = false
            )

            Spacer(Modifier.height(16.dp))

            AppProfileInput(
                label = "Old Password",
                value = state.oldPassword,
                onValueChange = vm::updateOldPassword,
                error = state.oldPasswordError
            )

            Spacer(Modifier.height(16.dp))

            AppProfileInput(
                label = "New Password",
                value = state.newPassword,
                onValueChange = vm::updateNewPassword,
                error = state.newPasswordError
            )

            Spacer(Modifier.height(24.dp))

            Button(
                onClick = { vm.changePassword() },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = AppColors.PrimaryPink
                )
            ) {

                if (state.loading) {
                    CircularProgressIndicator(
                        color = AppColors.White,
                        modifier = Modifier.size(18.dp)
                    )

                } else {
                    AppText(
                        text = "Update Password",
                        color = AppColors.White
                    )
                }
            }
        }
    }
}