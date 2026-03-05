package com.dev.vibely.screens.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.dev.chatapp.R
import com.dev.vibely.components.*
import com.dev.vibely.components.imageicon.AppIcon
import com.dev.vibely.components.imageicon.AppImage
import com.dev.vibely.components.text.AppText
import com.dev.vibely.components.textfield.AppProfileInput
import com.dev.vibely.navigation.Routes
import com.dev.vibely.viewmodel.profile.EditProfileViewModel

@Composable
fun EditProfileScreen(
    navController: NavHostController,
    vm: EditProfileViewModel = viewModel()
) {

    val state by vm.state.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.White),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        AppBackButton(showText = true, text = "Edit Profile")

        Spacer(Modifier.height(20.dp))

        Column(
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box {
                AppImage(
                    model = R.drawable.main_chat_bg,
                    modifier = Modifier
                        .size(90.dp)
                        .clip(CircleShape)
                )

                Box(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .size(26.dp)
                        .clip(CircleShape)
                        .background(AppColors.PrimaryPink),
                    contentAlignment = Alignment.Center
                ) {

                    AppIcon(
                        icon = Icons.Outlined.Edit,
                        contentDescription = null,
                        tint = AppColors.White,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }

            Spacer(Modifier.height(30.dp))

            AppProfileInput(
                label = "First Name*",
                value = state.firstName,
                onValueChange = vm::updateFirstName,
                error = state.firstNameError
            )

            Spacer(Modifier.height(16.dp))

            AppProfileInput(
                label = "Last Name*",
                value = state.lastName,
                onValueChange = vm::updateLastName,
                error = state.lastNameError
            )

            Spacer(Modifier.height(16.dp))

            AppProfileInput(
                label = "Email*",
                value = state.email,
                onValueChange = {},
                enabled = false
            )

            Spacer(Modifier.height(16.dp))

            AppProfileInput(
                label = "Phone Number*",
                value = state.phone,
                onValueChange = vm::updatePhone
            )

            Spacer(Modifier.height(16.dp))

            AppProfileInput(
                label = "Address*",
                value = state.address,
                onValueChange = vm::updateAddress
            )

            Spacer(Modifier.height(24.dp))

            Button(
                onClick = { vm.saveProfile() },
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
                    AppText("Save", color = AppColors.White)
                }
            }

            Spacer(Modifier.height(14.dp))

            OutlinedButton(
                onClick = {
                    navController.navigate(Routes.CHANGE_PASSWORD)
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            ) {

                AppText("Change Password")
            }
            
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}