package com.thamrinjaya.app.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// UI v2 — token warna dari Figma "Desain Mobile Thamrin Jaya Group".
// Nama token lama dipertahankan, nilainya diganti ke palet v2 (zinc netral),
// supaya semua layar yang memakai token ini ikut berubah.
val Slate900: Color @Composable get() = MaterialTheme.colorScheme.onSurface
val Slate800: Color @Composable get() = MaterialTheme.colorScheme.onSurfaceVariant
val Slate700: Color @Composable get() = MaterialTheme.colorScheme.onSurfaceVariant
val Slate600: Color @Composable get() = MaterialTheme.colorScheme.onSurfaceVariant
// Muted text color. Material's outline token is intentionally lighter and
// meant for decoration, so it does not have enough contrast as body text.
val Slate500: Color @Composable get() =
    if (isSystemInDarkTheme()) Color(0xFFA1A1AA) else Color(0xFF71717A)
val Slate400: Color @Composable get() = MaterialTheme.colorScheme.outlineVariant
val Slate300: Color @Composable get() = MaterialTheme.colorScheme.outlineVariant
val Slate200: Color @Composable get() = MaterialTheme.colorScheme.outline
val Slate100: Color @Composable get() = MaterialTheme.colorScheme.surfaceVariant
val Slate50: Color @Composable get() = MaterialTheme.colorScheme.background

val White: Color @Composable get() = MaterialTheme.colorScheme.surface
val WhatsAppGreen = Color(0xFF15803D) // action/whatsapp
val WhatsAppDark = Color(0xFF166534)

// Token baru v2
val GroupAccent: Color @Composable get() = MaterialTheme.colorScheme.primary
val GroupAccentSubtle: Color @Composable get() = MaterialTheme.colorScheme.secondaryContainer
val PageBackground: Color @Composable get() = MaterialTheme.colorScheme.background
val LinkBlue: Color @Composable get() = MaterialTheme.colorScheme.primary
val SuccessText: Color @Composable get() = MaterialTheme.colorScheme.onTertiaryContainer
val SuccessBg: Color @Composable get() = MaterialTheme.colorScheme.tertiaryContainer
val ErrorColor: Color @Composable get() = MaterialTheme.colorScheme.error
val ErrorBg: Color @Composable get() = MaterialTheme.colorScheme.errorContainer

@Composable
fun brandAccentForeground(accentColor: Color): Color {
    if (!isSystemInDarkTheme()) return accentColor

    val lightening = 0.62f
    return Color(
        red = accentColor.red * (1f - lightening) + lightening,
        green = accentColor.green * (1f - lightening) + lightening,
        blue = accentColor.blue * (1f - lightening) + lightening,
        alpha = accentColor.alpha
    )
}

@Composable
fun brandAccentContainer(lightColor: Color): Color =
    if (isSystemInDarkTheme()) MaterialTheme.colorScheme.surfaceVariant else lightColor

// Business Unit Accent Colors (v2)
val GlobalindoAccent = Color(0xFFB45309)
val GlobalindoLight = Color(0xFFFEF3C7)

val MultipackAccent = Color(0xFF056882)
val MultipackLight = Color(0xFFE6F4F7)

val HteAccent = Color(0xFF810F13)
val HteLight = Color(0xFFFCEFEF)

val MaxtechAccent = Color(0xFF272D58)
val MaxtechLight = Color(0xFFECEEF8)

val SinarJayaAccent = Color(0xFF00657B)
val SinarJayaLight = Color(0xFFE6F6F8)

val TopPrintingAccent = Color(0xFF8E101C)
val TopPrintingLight = Color(0xFFFEEFF0)
