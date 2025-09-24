package com.samridhi.newproject.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.samridhi.newproject.alias.AppFont

private val DarkColorScheme = darkColorScheme(
    primary = Purple80,
    secondary = PurpleGrey80,
    tertiary = Pink80
)

private val LightColorScheme = lightColorScheme(
    primary = Purple40,
    secondary = PurpleGrey40,
    tertiary = Pink40

    /* Other default colors to override
    background = Color(0xFFFFFBFE),
    surface = Color(0xFFFFFBFE),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F),
    */
)

object Fonts {
    val poppinsBold = FontFamily(
        Font(AppFont.poppins_bold, FontWeight.Bold)
    )

    val poppinsRegular = FontFamily(
        Font(AppFont.poppins_regular, FontWeight.Normal)
    )

    val poppinsMedium = FontFamily(
        Font(AppFont.poppins_medium, FontWeight.Medium)
    )
    val poppinsSemiBold = FontFamily(
        Font(AppFont.poppins_semibold, FontWeight.SemiBold)
    )
    val poppinsLight = FontFamily(
        Font(AppFont.poppins_light, FontWeight.Light)
    )
}

val Typography.ht1: TextStyle
    get() = TextStyle(
        fontFamily = Fonts.poppinsBold,
        fontSize = 28.sp,
        color = lightBlack
    )

val Typography.subTitle: TextStyle
    get() = TextStyle(
        fontFamily = Fonts.poppinsRegular,
        fontSize = 14.sp,
        color = black70
    )

val Typography.label: TextStyle
    get() = TextStyle(
        fontFamily = Fonts.poppinsMedium,
        fontSize = 14.sp,
        color = black70
    )

val Typography.m1: TextStyle
    get() = TextStyle(
        fontFamily = Fonts.poppinsLight,
        fontSize = 11.sp,
        color = lightBlack
    )
val Typography.ht2: TextStyle
    get() = TextStyle(
        fontFamily = Fonts.poppinsSemiBold,
        fontSize = 14.sp,
        color = gray70
    )