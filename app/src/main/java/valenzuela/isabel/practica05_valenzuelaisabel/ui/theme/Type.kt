package valenzuela.isabel.practica05_valenzuelaisabel.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import valenzuela.isabel.practica05_valenzuelaisabel.R

// Set of Material typography styles to start with

val AppFontFamily = FontFamily(
    Font(resId = R.font.gothic, weight = FontWeight.Normal),
    Font(resId = R.font.gothic_b, weight = FontWeight.Bold)
)

// Definimos una tipografía base para no repetir código
val defaultTypography = Typography()

val Typography = Typography(
    displayLarge = defaultTypography.displayLarge.copy(fontFamily = AppFontFamily),
    displayMedium = defaultTypography.displayMedium.copy(fontFamily = AppFontFamily),
    displaySmall = defaultTypography.displaySmall.copy(fontFamily = AppFontFamily),

    headlineLarge = defaultTypography.headlineLarge.copy(fontFamily = AppFontFamily),
    headlineMedium = defaultTypography.headlineMedium.copy(fontFamily = AppFontFamily),
    headlineSmall = defaultTypography.headlineSmall.copy(fontFamily = AppFontFamily),

    titleLarge = defaultTypography.titleLarge.copy(fontFamily = AppFontFamily, fontWeight = FontWeight.Bold, fontSize = 18.sp),
    titleMedium = defaultTypography.titleMedium.copy(fontFamily = AppFontFamily),
    titleSmall = defaultTypography.titleSmall.copy(fontFamily = AppFontFamily),

    bodyLarge = defaultTypography.bodyLarge.copy(fontFamily = AppFontFamily, fontSize = 14.sp),
    bodyMedium = defaultTypography.bodyMedium.copy(fontFamily = AppFontFamily),
    bodySmall = defaultTypography.bodySmall.copy(fontFamily = AppFontFamily),

    labelLarge = defaultTypography.labelLarge.copy(fontFamily = AppFontFamily),
    labelMedium = defaultTypography.labelMedium.copy(fontFamily = AppFontFamily, fontSize = 12.sp),
    labelSmall = defaultTypography.labelSmall.copy(fontFamily = AppFontFamily)
)