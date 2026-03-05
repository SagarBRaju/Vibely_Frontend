package com.dev.vibely.components.logo


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.dev.chatapp.R
import com.dev.vibely.components.clickDebounce
import com.dev.vibely.components.imageicon.AppImage
import com.dev.vibely.components.text.AppText
import com.dev.vibely.navigation.Routes
import okhttp3.Route

@Composable
fun AppLogo(
    modifier: Modifier = Modifier,
    logo: Any = R.drawable.main_chat_bg,
    appName: String = "Vibely",
    showName: Boolean = false,
    logoSize: Int = 20,
    navHostController: NavHostController
) {
    Row(
        modifier = modifier.clickDebounce { navHostController.navigate(Routes.ABOUT) },
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        AppImage(
            model = logo,
            modifier = Modifier.size(logoSize.dp),
            contentDescription = "App Logo"
        )

        if (showName) {
            Spacer(modifier = Modifier.width(8.dp))
            AppText(
                text = appName,
                fontSize = 24,
                fontWeight = FontWeight.Bold
            )
        }
    }
}