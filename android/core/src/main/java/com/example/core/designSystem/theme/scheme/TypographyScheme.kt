package com.example.core.designSystem.theme.scheme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ProvidableCompositionLocal
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp
import com.example.core.R
import com.example.core.designSystem.theme.set.FontStyleSet
import com.example.core.designSystem.theme.set.textStyle
import com.example.core.designSystem.theme.token.FontSizeToken
import com.example.core.designSystem.theme.token.FontWeightToken
import com.example.core.designSystem.theme.token.LineHeightToken
import com.example.core.designSystem.theme.token.MaxFontSizeToken

/**
 * Light랑 SemiBold 추가 필요 (글씨체 자체)
 *
 * 기본 : Typography6Regular
 *
 */


@Immutable
data class TypographyScheme(
    val typography1: FontStyleSet,
    val subTypography1: FontStyleSet,
    val subTypography2: FontStyleSet,
    val subTypography3: FontStyleSet,
    val typography2: FontStyleSet,
    val subTypography4: FontStyleSet,
    val subTypography5: FontStyleSet,
    val subTypography6: FontStyleSet,
    val typography3: FontStyleSet,
    val subTypography7: FontStyleSet,
    val typography4: FontStyleSet,
    val subTypography8: FontStyleSet,
    val subTypography9: FontStyleSet,
    val typography5: FontStyleSet,
    val subTypography10: FontStyleSet,
    val typography6: FontStyleSet,
    val subTypography11: FontStyleSet,
    val typography7: FontStyleSet,
    val subTypography12: FontStyleSet,
    val subTypography13: FontStyleSet
)

@Composable
fun typography(): TypographyScheme {
    return remember {
        TypographyScheme(
            typography1 = FontStyleSet(
                light = textStyle(
                    fontSize = FontSizeToken.typography1,
                    maxFontSize = MaxFontSizeToken.typography1,
                    lineHeight = LineHeightToken.typography1,
                    weight = FontWeightToken.light,
                    fontRes = R.font.regular
                ),
                regular = textStyle(
                    fontSize = FontSizeToken.typography1,
                    maxFontSize = MaxFontSizeToken.typography1,
                    lineHeight = LineHeightToken.typography1,
                    weight = FontWeightToken.regular,
                    fontRes = R.font.regular
                ),
                medium = textStyle(
                    fontSize = FontSizeToken.typography1,
                    maxFontSize = MaxFontSizeToken.typography1,
                    lineHeight = LineHeightToken.typography1,
                    weight = FontWeightToken.medium,
                    fontRes = R.font.medium
                ),
                semiBold = textStyle(
                    fontSize = FontSizeToken.typography1,
                    maxFontSize = MaxFontSizeToken.typography1,
                    lineHeight = LineHeightToken.typography1,
                    weight = FontWeightToken.semiBold,
                    fontRes = R.font.bold
                ),
                bold = textStyle(
                    fontSize = FontSizeToken.typography1,
                    maxFontSize = MaxFontSizeToken.typography1,
                    lineHeight = LineHeightToken.typography1,
                    weight = FontWeightToken.bold,
                    fontRes = R.font.bold
                ),
            ),

            subTypography1 = FontStyleSet(
                light = textStyle(
                    fontSize = FontSizeToken.subTypography1,
                    maxFontSize = MaxFontSizeToken.subTypography1,
                    lineHeight = LineHeightToken.subTypography1,
                    weight = FontWeightToken.light,
                    fontRes = R.font.regular
                ),
                regular = textStyle(
                    fontSize = FontSizeToken.subTypography1,
                    maxFontSize = MaxFontSizeToken.subTypography1,
                    lineHeight = LineHeightToken.subTypography1,
                    weight = FontWeightToken.regular,
                    fontRes = R.font.regular
                ),
                medium = textStyle(
                    fontSize = FontSizeToken.subTypography1,
                    maxFontSize = MaxFontSizeToken.subTypography1,
                    lineHeight = LineHeightToken.subTypography1,
                    weight = FontWeightToken.medium,
                    fontRes = R.font.medium
                ),
                semiBold = textStyle(
                    fontSize = FontSizeToken.subTypography1,
                    maxFontSize = MaxFontSizeToken.subTypography1,
                    lineHeight = LineHeightToken.subTypography1,
                    weight = FontWeightToken.semiBold,
                    fontRes = R.font.bold
                ),
                bold = textStyle(
                    fontSize = FontSizeToken.subTypography1,
                    maxFontSize = MaxFontSizeToken.subTypography1,
                    lineHeight = LineHeightToken.subTypography1,
                    weight = FontWeightToken.bold,
                    fontRes = R.font.bold
                ),
            ),

            subTypography2 = FontStyleSet(
                light = textStyle(
                    fontSize = FontSizeToken.subTypography2,
                    maxFontSize = MaxFontSizeToken.subTypography2,
                    lineHeight = LineHeightToken.subTypography2,
                    weight = FontWeightToken.light,
                    fontRes = R.font.regular
                ),
                regular = textStyle(
                    fontSize = FontSizeToken.subTypography2,
                    maxFontSize = MaxFontSizeToken.subTypography2,
                    lineHeight = LineHeightToken.subTypography2,
                    weight = FontWeightToken.regular,
                    fontRes = R.font.regular
                ),
                medium = textStyle(
                    fontSize = FontSizeToken.subTypography2,
                    maxFontSize = MaxFontSizeToken.subTypography2,
                    lineHeight = LineHeightToken.subTypography2,
                    weight = FontWeightToken.medium,
                    fontRes = R.font.medium
                ),
                semiBold = textStyle(
                    fontSize = FontSizeToken.subTypography2,
                    maxFontSize = MaxFontSizeToken.subTypography2,
                    lineHeight = LineHeightToken.subTypography2,
                    weight = FontWeightToken.semiBold,
                    fontRes = R.font.bold
                ),
                bold = textStyle(
                    fontSize = FontSizeToken.subTypography2,
                    maxFontSize = MaxFontSizeToken.subTypography2,
                    lineHeight = LineHeightToken.subTypography2,
                    weight = FontWeightToken.bold,
                    fontRes = R.font.bold
                ),
            ),

            subTypography3 = FontStyleSet(
                light = textStyle(
                    fontSize = FontSizeToken.subTypography3,
                    maxFontSize = MaxFontSizeToken.subTypography3,
                    lineHeight = LineHeightToken.subTypography3,
                    weight = FontWeightToken.light,
                    fontRes = R.font.regular
                ),
                regular = textStyle(
                    fontSize = FontSizeToken.subTypography3,
                    maxFontSize = MaxFontSizeToken.subTypography3,
                    lineHeight = LineHeightToken.subTypography3,
                    weight = FontWeightToken.regular,
                    fontRes = R.font.regular
                ),
                medium = textStyle(
                    fontSize = FontSizeToken.subTypography3,
                    maxFontSize = MaxFontSizeToken.subTypography3,
                    lineHeight = LineHeightToken.subTypography3,
                    weight = FontWeightToken.medium,
                    fontRes = R.font.medium
                ),
                semiBold = textStyle(
                    fontSize = FontSizeToken.subTypography3,
                    maxFontSize = MaxFontSizeToken.subTypography3,
                    lineHeight = LineHeightToken.subTypography3,
                    weight = FontWeightToken.semiBold,
                    fontRes = R.font.bold
                ),
                bold = textStyle(
                    fontSize = FontSizeToken.subTypography3,
                    maxFontSize = MaxFontSizeToken.subTypography3,
                    lineHeight = LineHeightToken.subTypography3,
                    weight = FontWeightToken.bold,
                    fontRes = R.font.bold
                ),
            ),
            typography2 = FontStyleSet(
                light = textStyle(
                    fontSize = FontSizeToken.typography2,
                    maxFontSize = MaxFontSizeToken.typography2,
                    lineHeight = LineHeightToken.typography2,
                    weight = FontWeightToken.light,
                    fontRes = R.font.regular
                ),
                regular = textStyle(
                    fontSize = FontSizeToken.typography2,
                    maxFontSize = MaxFontSizeToken.typography2,
                    lineHeight = LineHeightToken.typography2,
                    weight = FontWeightToken.regular,
                    fontRes = R.font.regular
                ),
                medium = textStyle(
                    fontSize = FontSizeToken.typography2,
                    maxFontSize = MaxFontSizeToken.typography2,
                    lineHeight = LineHeightToken.typography2,
                    weight = FontWeightToken.medium,
                    fontRes = R.font.medium
                ),
                semiBold = textStyle(
                    fontSize = FontSizeToken.typography2,
                    maxFontSize = MaxFontSizeToken.typography2,
                    lineHeight = LineHeightToken.typography2,
                    weight = FontWeightToken.semiBold,
                    fontRes = R.font.bold
                ),
                bold = textStyle(
                    fontSize = FontSizeToken.typography2,
                    maxFontSize = MaxFontSizeToken.typography2,
                    lineHeight = LineHeightToken.typography2,
                    weight = FontWeightToken.bold,
                    fontRes = R.font.bold
                ),
            ),

            subTypography4 = FontStyleSet(
                light = textStyle(
                    fontSize = FontSizeToken.subTypography4,
                    maxFontSize = MaxFontSizeToken.subTypography4,
                    lineHeight = LineHeightToken.subTypography4,
                    weight = FontWeightToken.light,
                    fontRes = R.font.regular
                ),
                regular = textStyle(
                    fontSize = FontSizeToken.subTypography4,
                    maxFontSize = MaxFontSizeToken.subTypography4,
                    lineHeight = LineHeightToken.subTypography4,
                    weight = FontWeightToken.regular,
                    fontRes = R.font.regular
                ),
                medium = textStyle(
                    fontSize = FontSizeToken.subTypography4,
                    maxFontSize = MaxFontSizeToken.subTypography4,
                    lineHeight = LineHeightToken.subTypography4,
                    weight = FontWeightToken.medium,
                    fontRes = R.font.medium
                ),
                semiBold = textStyle(
                    fontSize = FontSizeToken.subTypography4,
                    maxFontSize = MaxFontSizeToken.subTypography4,
                    lineHeight = LineHeightToken.subTypography4,
                    weight = FontWeightToken.semiBold,
                    fontRes = R.font.bold
                ),
                bold = textStyle(
                    fontSize = FontSizeToken.subTypography4,
                    maxFontSize = MaxFontSizeToken.subTypography4,
                    lineHeight = LineHeightToken.subTypography4,
                    weight = FontWeightToken.bold,
                    fontRes = R.font.bold
                ),
            ),

            subTypography5 = FontStyleSet(
                light = textStyle(
                    fontSize = FontSizeToken.subTypography5,
                    maxFontSize = MaxFontSizeToken.subTypography5,
                    lineHeight = LineHeightToken.subTypography5,
                    weight = FontWeightToken.light,
                    fontRes = R.font.regular
                ),
                regular = textStyle(
                    fontSize = FontSizeToken.subTypography5,
                    maxFontSize = MaxFontSizeToken.subTypography5,
                    lineHeight = LineHeightToken.subTypography5,
                    weight = FontWeightToken.regular,
                    fontRes = R.font.regular
                ),
                medium = textStyle(
                    fontSize = FontSizeToken.subTypography5,
                    maxFontSize = MaxFontSizeToken.subTypography5,
                    lineHeight = LineHeightToken.subTypography5,
                    weight = FontWeightToken.medium,
                    fontRes = R.font.medium
                ),
                semiBold = textStyle(
                    fontSize = FontSizeToken.subTypography5,
                    maxFontSize = MaxFontSizeToken.subTypography5,
                    lineHeight = LineHeightToken.subTypography5,
                    weight = FontWeightToken.semiBold,
                    fontRes = R.font.bold
                ),
                bold = textStyle(
                    fontSize = FontSizeToken.subTypography5,
                    maxFontSize = MaxFontSizeToken.subTypography5,
                    lineHeight = LineHeightToken.subTypography5,
                    weight = FontWeightToken.bold,
                    fontRes = R.font.bold
                ),
            ),

            subTypography6 = FontStyleSet(
                light = textStyle(
                    fontSize = FontSizeToken.subTypography6,
                    maxFontSize = MaxFontSizeToken.subTypography6,
                    lineHeight = LineHeightToken.subTypography6,
                    weight = FontWeightToken.light,
                    fontRes = R.font.regular
                ),
                regular = textStyle(
                    fontSize = FontSizeToken.subTypography6,
                    maxFontSize = MaxFontSizeToken.subTypography6,
                    lineHeight = LineHeightToken.subTypography6,
                    weight = FontWeightToken.regular,
                    fontRes = R.font.regular
                ),
                medium = textStyle(
                    fontSize = FontSizeToken.subTypography6,
                    maxFontSize = MaxFontSizeToken.subTypography6,
                    lineHeight = LineHeightToken.subTypography6,
                    weight = FontWeightToken.medium,
                    fontRes = R.font.medium
                ),
                semiBold = textStyle(
                    fontSize = FontSizeToken.subTypography6,
                    maxFontSize = MaxFontSizeToken.subTypography6,
                    lineHeight = LineHeightToken.subTypography6,
                    weight = FontWeightToken.semiBold,
                    fontRes = R.font.bold
                ),
                bold = textStyle(
                    fontSize = FontSizeToken.subTypography6,
                    maxFontSize = MaxFontSizeToken.subTypography6,
                    lineHeight = LineHeightToken.subTypography6,
                    weight = FontWeightToken.bold,
                    fontRes = R.font.bold
                ),
            ),
            typography3 = FontStyleSet(
                light = textStyle(
                    fontSize = FontSizeToken.typography3,
                    maxFontSize = MaxFontSizeToken.typography3,
                    lineHeight = LineHeightToken.typography3,
                    weight = FontWeightToken.light,
                    fontRes = R.font.regular
                ),
                regular = textStyle(
                    fontSize = FontSizeToken.typography3,
                    maxFontSize = MaxFontSizeToken.typography3,
                    lineHeight = LineHeightToken.typography3,
                    weight = FontWeightToken.regular,
                    fontRes = R.font.regular
                ),
                medium = textStyle(
                    fontSize = FontSizeToken.typography3,
                    maxFontSize = MaxFontSizeToken.typography3,
                    lineHeight = LineHeightToken.typography3,
                    weight = FontWeightToken.medium,
                    fontRes = R.font.medium
                ),
                semiBold = textStyle(
                    fontSize = FontSizeToken.typography3,
                    maxFontSize = MaxFontSizeToken.typography3,
                    lineHeight = LineHeightToken.typography3,
                    weight = FontWeightToken.semiBold,
                    fontRes = R.font.bold
                ),
                bold = textStyle(
                    fontSize = FontSizeToken.typography3,
                    maxFontSize = MaxFontSizeToken.typography3,
                    lineHeight = LineHeightToken.typography3,
                    weight = FontWeightToken.bold,
                    fontRes = R.font.bold
                ),
            ),

            subTypography7 = FontStyleSet(
                light = textStyle(
                    fontSize = FontSizeToken.subTypography7,
                    maxFontSize = MaxFontSizeToken.subTypography7,
                    lineHeight = LineHeightToken.subTypography7,
                    weight = FontWeightToken.light,
                    fontRes = R.font.regular
                ),
                regular = textStyle(
                    fontSize = FontSizeToken.subTypography7,
                    maxFontSize = MaxFontSizeToken.subTypography7,
                    lineHeight = LineHeightToken.subTypography7,
                    weight = FontWeightToken.regular,
                    fontRes = R.font.regular
                ),
                medium = textStyle(
                    fontSize = FontSizeToken.subTypography7,
                    maxFontSize = MaxFontSizeToken.subTypography7,
                    lineHeight = LineHeightToken.subTypography7,
                    weight = FontWeightToken.medium,
                    fontRes = R.font.medium
                ),
                semiBold = textStyle(
                    fontSize = FontSizeToken.subTypography7,
                    maxFontSize = MaxFontSizeToken.subTypography7,
                    lineHeight = LineHeightToken.subTypography7,
                    weight = FontWeightToken.semiBold,
                    fontRes = R.font.bold
                ),
                bold = textStyle(
                    fontSize = FontSizeToken.subTypography7,
                    maxFontSize = MaxFontSizeToken.subTypography7,
                    lineHeight = LineHeightToken.subTypography7,
                    weight = FontWeightToken.bold,
                    fontRes = R.font.bold
                ),
            ),

            typography4 = FontStyleSet(
                light = textStyle(
                    fontSize = FontSizeToken.typography4,
                    maxFontSize = MaxFontSizeToken.typography4,
                    lineHeight = LineHeightToken.typography4,
                    weight = FontWeightToken.light,
                    fontRes = R.font.regular
                ),
                regular = textStyle(
                    fontSize = FontSizeToken.typography4,
                    maxFontSize = MaxFontSizeToken.typography4,
                    lineHeight = LineHeightToken.typography4,
                    weight = FontWeightToken.regular,
                    fontRes = R.font.regular
                ),
                medium = textStyle(
                    fontSize = FontSizeToken.typography4,
                    maxFontSize = MaxFontSizeToken.typography4,
                    lineHeight = LineHeightToken.typography4,
                    weight = FontWeightToken.medium,
                    fontRes = R.font.medium
                ),
                semiBold = textStyle(
                    fontSize = FontSizeToken.typography4,
                    maxFontSize = MaxFontSizeToken.typography4,
                    lineHeight = LineHeightToken.typography4,
                    weight = FontWeightToken.semiBold,
                    fontRes = R.font.bold
                ),
                bold = textStyle(
                    fontSize = FontSizeToken.typography4,
                    maxFontSize = MaxFontSizeToken.typography4,
                    lineHeight = LineHeightToken.typography4,
                    weight = FontWeightToken.bold,
                    fontRes = R.font.bold
                ),
            ),

            subTypography8 = FontStyleSet(
                light = textStyle(
                    fontSize = FontSizeToken.subTypography8,
                    maxFontSize = MaxFontSizeToken.subTypography8,
                    lineHeight = LineHeightToken.subTypography8,
                    weight = FontWeightToken.light,
                    fontRes = R.font.regular
                ),
                regular = textStyle(
                    fontSize = FontSizeToken.subTypography8,
                    maxFontSize = MaxFontSizeToken.subTypography8,
                    lineHeight = LineHeightToken.subTypography8,
                    weight = FontWeightToken.regular,
                    fontRes = R.font.regular
                ),
                medium = textStyle(
                    fontSize = FontSizeToken.subTypography8,
                    maxFontSize = MaxFontSizeToken.subTypography8,
                    lineHeight = LineHeightToken.subTypography8,
                    weight = FontWeightToken.medium,
                    fontRes = R.font.medium
                ),
                semiBold = textStyle(
                    fontSize = FontSizeToken.subTypography8,
                    maxFontSize = MaxFontSizeToken.subTypography8,
                    lineHeight = LineHeightToken.subTypography8,
                    weight = FontWeightToken.semiBold,
                    fontRes = R.font.bold
                ),
                bold = textStyle(
                    fontSize = FontSizeToken.subTypography8,
                    maxFontSize = MaxFontSizeToken.subTypography8,
                    lineHeight = LineHeightToken.subTypography8,
                    weight = FontWeightToken.bold,
                    fontRes = R.font.bold
                ),
            ),

            subTypography9 = FontStyleSet(
                light = textStyle(
                    fontSize = FontSizeToken.subTypography9,
                    maxFontSize = MaxFontSizeToken.subTypography9,
                    lineHeight = LineHeightToken.subTypography9,
                    weight = FontWeightToken.light,
                    fontRes = R.font.regular
                ),
                regular = textStyle(
                    fontSize = FontSizeToken.subTypography9,
                    maxFontSize = MaxFontSizeToken.subTypography9,
                    lineHeight = LineHeightToken.subTypography9,
                    weight = FontWeightToken.regular,
                    fontRes = R.font.regular
                ),
                medium = textStyle(
                    fontSize = FontSizeToken.subTypography9,
                    maxFontSize = MaxFontSizeToken.subTypography9,
                    lineHeight = LineHeightToken.subTypography9,
                    weight = FontWeightToken.medium,
                    fontRes = R.font.medium
                ),
                semiBold = textStyle(
                    fontSize = FontSizeToken.subTypography9,
                    maxFontSize = MaxFontSizeToken.subTypography9,
                    lineHeight = LineHeightToken.subTypography9,
                    weight = FontWeightToken.semiBold,
                    fontRes = R.font.bold
                ),
                bold = textStyle(
                    fontSize = FontSizeToken.subTypography9,
                    maxFontSize = MaxFontSizeToken.subTypography9,
                    lineHeight = LineHeightToken.subTypography9,
                    weight = FontWeightToken.bold,
                    fontRes = R.font.bold
                ),
            ),
            typography5 = FontStyleSet(
                light = textStyle(
                    fontSize = FontSizeToken.typography5,
                    maxFontSize = MaxFontSizeToken.typography5,
                    lineHeight = LineHeightToken.typography5,
                    weight = FontWeightToken.light,
                    fontRes = R.font.regular
                ),
                regular = textStyle(
                    fontSize = FontSizeToken.typography5,
                    maxFontSize = MaxFontSizeToken.typography5,
                    lineHeight = LineHeightToken.typography5,
                    weight = FontWeightToken.regular,
                    fontRes = R.font.regular
                ),
                medium = textStyle(
                    fontSize = FontSizeToken.typography5,
                    maxFontSize = MaxFontSizeToken.typography5,
                    lineHeight = LineHeightToken.typography5,
                    weight = FontWeightToken.medium,
                    fontRes = R.font.medium
                ),
                semiBold = textStyle(
                    fontSize = FontSizeToken.typography5,
                    maxFontSize = MaxFontSizeToken.typography5,
                    lineHeight = LineHeightToken.typography5,
                    weight = FontWeightToken.semiBold,
                    fontRes = R.font.bold
                ),
                bold = textStyle(
                    fontSize = FontSizeToken.typography5,
                    maxFontSize = MaxFontSizeToken.typography5,
                    lineHeight = LineHeightToken.typography5,
                    weight = FontWeightToken.bold,
                    fontRes = R.font.bold
                ),
            ),

            subTypography10 = FontStyleSet(
                light = textStyle(
                    fontSize = FontSizeToken.subTypography10,
                    maxFontSize = MaxFontSizeToken.subTypography10,
                    lineHeight = LineHeightToken.subTypography10,
                    weight = FontWeightToken.light,
                    fontRes = R.font.regular
                ),
                regular = textStyle(
                    fontSize = FontSizeToken.subTypography10,
                    maxFontSize = MaxFontSizeToken.subTypography10,
                    lineHeight = LineHeightToken.subTypography10,
                    weight = FontWeightToken.regular,
                    fontRes = R.font.regular
                ),
                medium = textStyle(
                    fontSize = FontSizeToken.subTypography10,
                    maxFontSize = MaxFontSizeToken.subTypography10,
                    lineHeight = LineHeightToken.subTypography10,
                    weight = FontWeightToken.medium,
                    fontRes = R.font.medium
                ),
                semiBold = textStyle(
                    fontSize = FontSizeToken.subTypography10,
                    maxFontSize = MaxFontSizeToken.subTypography10,
                    lineHeight = LineHeightToken.subTypography10,
                    weight = FontWeightToken.semiBold,
                    fontRes = R.font.bold
                ),
                bold = textStyle(
                    fontSize = FontSizeToken.subTypography10,
                    maxFontSize = MaxFontSizeToken.subTypography10,
                    lineHeight = LineHeightToken.subTypography10,
                    weight = FontWeightToken.bold,
                    fontRes = R.font.bold
                ),
            ),

            typography6 = FontStyleSet(
                light = textStyle(
                    fontSize = FontSizeToken.typography6,
                    maxFontSize = MaxFontSizeToken.typography6,
                    lineHeight = LineHeightToken.typography6,
                    weight = FontWeightToken.light,
                    fontRes = R.font.regular
                ),
                regular = textStyle(
                    fontSize = FontSizeToken.typography6,
                    maxFontSize = MaxFontSizeToken.typography6,
                    lineHeight = LineHeightToken.typography6,
                    weight = FontWeightToken.regular,
                    fontRes = R.font.regular
                ),
                medium = textStyle(
                    fontSize = FontSizeToken.typography6,
                    maxFontSize = MaxFontSizeToken.typography6,
                    lineHeight = LineHeightToken.typography6,
                    weight = FontWeightToken.medium,
                    fontRes = R.font.medium
                ),
                semiBold = textStyle(
                    fontSize = FontSizeToken.typography6,
                    maxFontSize = MaxFontSizeToken.typography6,
                    lineHeight = LineHeightToken.typography6,
                    weight = FontWeightToken.semiBold,
                    fontRes = R.font.bold
                ),
                bold = textStyle(
                    fontSize = FontSizeToken.typography6,
                    maxFontSize = MaxFontSizeToken.typography6,
                    lineHeight = LineHeightToken.typography6,
                    weight = FontWeightToken.bold,
                    fontRes = R.font.bold
                ),
            ),

            subTypography11 = FontStyleSet(
                light = textStyle(
                    fontSize = FontSizeToken.subTypography11,
                    maxFontSize = MaxFontSizeToken.subTypography11,
                    lineHeight = LineHeightToken.subTypography11,
                    weight = FontWeightToken.light,
                    fontRes = R.font.regular
                ),
                regular = textStyle(
                    fontSize = FontSizeToken.subTypography11,
                    maxFontSize = MaxFontSizeToken.subTypography11,
                    lineHeight = LineHeightToken.subTypography11,
                    weight = FontWeightToken.regular,
                    fontRes = R.font.regular
                ),
                medium = textStyle(
                    fontSize = FontSizeToken.subTypography11,
                    maxFontSize = MaxFontSizeToken.subTypography11,
                    lineHeight = LineHeightToken.subTypography11,
                    weight = FontWeightToken.medium,
                    fontRes = R.font.medium
                ),
                semiBold = textStyle(
                    fontSize = FontSizeToken.subTypography11,
                    maxFontSize = MaxFontSizeToken.subTypography11,
                    lineHeight = LineHeightToken.subTypography11,
                    weight = FontWeightToken.semiBold,
                    fontRes = R.font.bold
                ),
                bold = textStyle(
                    fontSize = FontSizeToken.subTypography11,
                    maxFontSize = MaxFontSizeToken.subTypography11,
                    lineHeight = LineHeightToken.subTypography11,
                    weight = FontWeightToken.bold,
                    fontRes = R.font.bold
                ),
            ),

            typography7 = FontStyleSet(
                light = textStyle(
                    fontSize = FontSizeToken.typography7,
                    maxFontSize = MaxFontSizeToken.typography7,
                    lineHeight = LineHeightToken.typography7,
                    weight = FontWeightToken.light,
                    fontRes = R.font.regular
                ),
                regular = textStyle(
                    fontSize = FontSizeToken.typography7,
                    maxFontSize = MaxFontSizeToken.typography7,
                    lineHeight = LineHeightToken.typography7,
                    weight = FontWeightToken.regular,
                    fontRes = R.font.regular
                ),
                medium = textStyle(
                    fontSize = FontSizeToken.typography7,
                    maxFontSize = MaxFontSizeToken.typography7,
                    lineHeight = LineHeightToken.typography7,
                    weight = FontWeightToken.medium,
                    fontRes = R.font.medium
                ),
                semiBold = textStyle(
                    fontSize = FontSizeToken.typography7,
                    maxFontSize = MaxFontSizeToken.typography7,
                    lineHeight = LineHeightToken.typography7,
                    weight = FontWeightToken.semiBold,
                    fontRes = R.font.bold
                ),
                bold = textStyle(
                    fontSize = FontSizeToken.typography7,
                    maxFontSize = MaxFontSizeToken.typography7,
                    lineHeight = LineHeightToken.typography7,
                    weight = FontWeightToken.bold,
                    fontRes = R.font.bold
                ),
            ),

            subTypography12 = FontStyleSet(
                light = textStyle(
                    fontSize = FontSizeToken.subTypography12,
                    maxFontSize = MaxFontSizeToken.subTypography12,
                    lineHeight = LineHeightToken.subTypography12,
                    weight = FontWeightToken.light,
                    fontRes = R.font.regular
                ),
                regular = textStyle(
                    fontSize = FontSizeToken.subTypography12,
                    maxFontSize = MaxFontSizeToken.subTypography12,
                    lineHeight = LineHeightToken.subTypography12,
                    weight = FontWeightToken.regular,
                    fontRes = R.font.regular
                ),
                medium = textStyle(
                    fontSize = FontSizeToken.subTypography12,
                    maxFontSize = MaxFontSizeToken.subTypography12,
                    lineHeight = LineHeightToken.subTypography12,
                    weight = FontWeightToken.medium,
                    fontRes = R.font.medium
                ),
                semiBold = textStyle(
                    fontSize = FontSizeToken.subTypography12,
                    maxFontSize = MaxFontSizeToken.subTypography12,
                    lineHeight = LineHeightToken.subTypography12,
                    weight = FontWeightToken.semiBold,
                    fontRes = R.font.bold
                ),
                bold = textStyle(
                    fontSize = FontSizeToken.subTypography12,
                    maxFontSize = MaxFontSizeToken.subTypography12,
                    lineHeight = LineHeightToken.subTypography12,
                    weight = FontWeightToken.bold,
                    fontRes = R.font.bold
                ),
            ),

            subTypography13 = FontStyleSet(
                light = textStyle(
                    fontSize = FontSizeToken.subTypography13,
                    maxFontSize = MaxFontSizeToken.subTypography13,
                    lineHeight = LineHeightToken.subTypography13,
                    weight = FontWeightToken.light,
                    fontRes = R.font.regular
                ),
                regular = textStyle(
                    fontSize = FontSizeToken.subTypography13,
                    maxFontSize = MaxFontSizeToken.subTypography13,
                    lineHeight = LineHeightToken.subTypography13,
                    weight = FontWeightToken.regular,
                    fontRes = R.font.regular
                ),
                medium = textStyle(
                    fontSize = FontSizeToken.subTypography13,
                    maxFontSize = MaxFontSizeToken.subTypography13,
                    lineHeight = LineHeightToken.subTypography13,
                    weight = FontWeightToken.medium,
                    fontRes = R.font.medium
                ),
                semiBold = textStyle(
                    fontSize = FontSizeToken.subTypography13,
                    maxFontSize = MaxFontSizeToken.subTypography13,
                    lineHeight = LineHeightToken.subTypography13,
                    weight = FontWeightToken.semiBold,
                    fontRes = R.font.bold
                ),
                bold = textStyle(
                    fontSize = FontSizeToken.subTypography13,
                    maxFontSize = MaxFontSizeToken.subTypography13,
                    lineHeight = LineHeightToken.subTypography13,
                    weight = FontWeightToken.bold,
                    fontRes = R.font.bold
                ),
            )
        )
    }
}

val LocalTypography: ProvidableCompositionLocal<TypographyScheme> = staticCompositionLocalOf {
    error("LocalTypography not provided")
}