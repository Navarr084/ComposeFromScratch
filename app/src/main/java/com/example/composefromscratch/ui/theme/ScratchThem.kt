package com.example.composefromscratch.ui.theme


import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.composefromscratch.R


internal val BluePrimary = Color(0xFF1F41BB)
internal val GrayText = Color(0xFF626262)
internal val GrayDark = Color(0xFF494949)
internal val InputBackground = Color(0xFFF1F4FF)
internal val SocialBackground = Color(0xFFECECEC)

private val Poppins =
    FontFamily(
        Font(R.font.poppins_medium, FontWeight.Medium),
        Font(R.font.poppins_bold, FontWeight.Bold),
        Font(R.font.poppins_extrabold, FontWeight.ExtraBold)
    )

private val ScratchColorScheme =
    lightColorScheme(
        primary = BluePrimary,
        onPrimary = Color.White,
        background = Color.White,
        onBackground = Color.Black,
        surface = Color.White,
        onSurface = Color.Black,
        error = Color(0xFFB3261E)
    )

private val ScratchTypography =
    Typography(
        titleLarge = TextStyle(
            fontFamily = Poppins,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 30.sp,
            lineHeight = 36.sp
        ),
        titleMedium = TextStyle(
            fontFamily = Poppins,
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
            lineHeight = 26.sp
        ),
        bodyLarge = TextStyle(
            fontFamily = Poppins,
            fontWeight = FontWeight.Medium,
            fontSize = 16.sp,
            lineHeight = 22.sp
        ),
        labelLarge = TextStyle(
            fontFamily = Poppins,
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
            lineHeight = 20.sp
        ),
        labelMedium = TextStyle(
            fontFamily = Poppins,
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp,
            lineHeight = 18.sp
        )
    )

@Composable
fun ComposeFromScratchTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = ScratchColorScheme,
        typography = ScratchTypography,
        content = content
    )
}