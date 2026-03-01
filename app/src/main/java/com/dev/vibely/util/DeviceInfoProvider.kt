package com.dev.vibely.util

import android.content.Context
import android.content.pm.PackageManager
import android.content.res.Configuration
import android.os.Build

class DeviceInfoProvider(private val context: Context) {

    val manufacturer: String
        get() = Build.MANUFACTURER

    val model: String
        get() = Build.MODEL

    val brand: String
        get() = Build.BRAND

    val deviceName: String
        get() {
            val manufacturer = Build.MANUFACTURER
            val model = Build.MODEL

            return if (model.startsWith(manufacturer, ignoreCase = true)) {
                model.replaceFirstChar { it.uppercase() }
            } else {
                "${manufacturer.replaceFirstChar { it.uppercase() }} $model"
            }
        }

    val osVersion: String
        get() = Build.VERSION.RELEASE

    val apiLevel: Int
        get() = Build.VERSION.SDK_INT

    val deviceType: String
        get() = when {
            isTv() -> "Android TV"
            isTablet() -> "Tablet"
            isEmulator() -> "Emulator"
            else -> "Android"
        }

    private fun isTablet(): Boolean {
        return (context.resources.configuration.screenLayout
                and Configuration.SCREENLAYOUT_SIZE_MASK) >=
                Configuration.SCREENLAYOUT_SIZE_LARGE
    }

    private fun isTv(): Boolean {
        return context.packageManager.hasSystemFeature(
            PackageManager.FEATURE_LEANBACK
        )
    }

    private fun isEmulator(): Boolean {
        return (Build.FINGERPRINT.startsWith("generic")
                || Build.MODEL.contains("google_sdk")
                || Build.MODEL.contains("Emulator")
                || Build.MANUFACTURER.contains("Genymotion")
                || Build.BRAND.startsWith("generic"))
    }

    fun asMap(): Map<String, Any> {
        return mapOf(
            "deviceName" to deviceName,
            "manufacturer" to manufacturer,
            "model" to model,
            "brand" to brand,
            "deviceType" to deviceType,
            "osVersion" to osVersion,
            "apiLevel" to apiLevel
        )
    }
}