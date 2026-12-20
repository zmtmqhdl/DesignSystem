package com.example.core.designSystem.theme.set

import androidx.compose.runtime.Immutable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp

@Immutable
data class FontStyleSet(
    val light: TextStyle,
    val regular: TextStyle,
    val medium: TextStyle,
    val semiBold: TextStyle,
    val bold: TextStyle
)

fun textStyle(
    fontSize: TextUnit,
    maxFontSize: TextUnit,
    lineHeight: TextUnit,
    weight: FontWeight,
    fontRes: Int
): TextStyle {
    return TextStyle(
        fontFamily = FontFamily(Font(fontRes)),
        fontSize = fontSize.value.coerceAtMost(maxFontSize.value).sp,
        fontWeight = weight,
        lineHeight = lineHeight
    )
}