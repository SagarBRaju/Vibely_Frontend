package com.dev.vibely.components

import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput

fun Modifier.clickDebounce(
    enableClick: Boolean = true,
    intervalMillis: Long = 100,
    onClick: () -> Unit
): Modifier = this.pointerInput(Unit) {
    var lastClickTime = 0L

    detectTapGestures {
        val currentTime = System.currentTimeMillis()
        if (currentTime - lastClickTime >= intervalMillis) {
            lastClickTime = currentTime
            if (enableClick) {
                onClick()
            }
        }
    }
}