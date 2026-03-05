package com.dev.vibely.components.password

data class PasswordValidationState(
    val hasMinLength: Boolean = false,
    val hasUppercase: Boolean = false,
    val hasNumber: Boolean = false,
    val hasSpecialChar: Boolean = false
) {
    val isValid: Boolean
        get() = hasMinLength &&
                hasUppercase &&
                hasNumber &&
                hasSpecialChar

    val strength: Int
        get() = listOf(
            hasMinLength,
            hasUppercase,
            hasNumber,
            hasSpecialChar
        ).count { it }
}