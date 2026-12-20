package com.example.core.designSystem.theme.scheme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ProvidableCompositionLocal
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import com.example.core.designSystem.theme.set.BackgroundColorSet
import com.example.core.designSystem.theme.set.ColorSet
import com.example.core.designSystem.theme.set.NavigationBarColorSet
import com.example.core.designSystem.theme.set.SkeletonColorSet
import com.example.core.designSystem.theme.set.TextColorSet
import com.example.core.designSystem.theme.set.TextFieldColorSet
import com.example.core.designSystem.theme.token.ColorToken

/**
 * 글씨 색 : gray900
 */

@Immutable
object ColorSetSchemes {
    val LightColor = ColorScheme(
        grey = ColorSet(
            mainBackground = ColorToken.lightGrey700,
            main = ColorToken.white,
            subBackground = ColorToken.lightGreyOpacity100,
            sub = ColorToken.lightGreyOpacity600
        ),
        blue = ColorSet(
            mainBackground = ColorToken.lightBlue500,
            main = ColorToken.white,
            subBackground = ColorToken.lightBlue100,
            sub = ColorToken.lightBlue600
        ),
        red = ColorSet(
            mainBackground = ColorToken.lightRed500,
            main = ColorToken.white,
            subBackground = ColorToken.lightRed100,
            sub = ColorToken.lightRed600
        ),
        orange = ColorSet(
            mainBackground = ColorToken.lightOrange500,
            main = ColorToken.white,
            subBackground = ColorToken.lightOrange100,
            sub = ColorToken.lightOrange600
        ),
        yellow = ColorSet(
            mainBackground = ColorToken.lightYellow500,
            main = ColorToken.white,
            subBackground = ColorToken.lightYellow100,
            sub = ColorToken.lightYellow600
        ),
        green = ColorSet(
            mainBackground = ColorToken.lightGreen500,
            main = ColorToken.white,
            subBackground = ColorToken.lightGreen100,
            sub = ColorToken.lightGreen600
        ),
        teal = ColorSet(
            mainBackground = ColorToken.lightTeal500,
            main = ColorToken.white,
            subBackground = ColorToken.lightTeal100,
            sub = ColorToken.lightTeal600
        ),
        purple = ColorSet(
            mainBackground = ColorToken.lightPurple500,
            main = ColorToken.white,
            subBackground = ColorToken.lightPurple100,
            sub = ColorToken.lightPurple600
        ),
        text = TextColorSet(
            main = ColorToken.lightGreyOpacity800,
            sub = ColorToken.lightGrey600
        ),
        buttonLoader = ColorToken.white,
        background = BackgroundColorSet(
            background = ColorToken.lightBackground,
            loading = ColorToken.lightBlue500,
            loadingBackground = ColorToken.lightGreyOpacity900
        ),
        navigationBar = NavigationBarColorSet(
            background = ColorToken.lightBackground,
            outline = ColorToken.lightGrey500,
            selectedIcon = ColorToken.lightGreyOpacity900,
            unselectedIcon = ColorToken.lightGrey500,
            selectedText = ColorToken.lightGreyOpacity900,
            unselectedText = ColorToken.lightGrey500
        ),
        textField = TextFieldColorSet(
            main =ColorToken.lightGreyOpacity800,
            disabled = ColorToken.lightGrey600,
            error = ColorToken.lightRed600,
            container = ColorToken.lightGrey100,
            icon = ColorToken.lightGrey600,
            placeholder = ColorToken.lightGrey600
        ),
        skeleton = SkeletonColorSet(
            background = ColorToken.lightGrey200,
            highlight = ColorToken.lightGrey100
        ),


        grey50 = ColorToken.lightGrey50,
        grey100 = ColorToken.lightGrey100,
        grey200 = ColorToken.lightGrey200,
        grey300 = ColorToken.lightGrey300,
        grey400 = ColorToken.lightGrey400,
        grey500 = ColorToken.lightGrey500,
        grey600 = ColorToken.lightGrey600,
        grey700 = ColorToken.lightGrey700,
        grey800 = ColorToken.lightGrey800,
        grey900 = ColorToken.lightGrey900,

        greyOpacity50 = ColorToken.lightGreyOpacity50,
        greyOpacity100 = ColorToken.lightGreyOpacity100,
        greyOpacity200 = ColorToken.lightGreyOpacity200,
        greyOpacity300 = ColorToken.lightGreyOpacity300,
        greyOpacity400 = ColorToken.lightGreyOpacity400,
        greyOpacity500 = ColorToken.lightGreyOpacity500,
        greyOpacity600 = ColorToken.lightGreyOpacity600,
        greyOpacity700 = ColorToken.lightGreyOpacity700,
        greyOpacity800 = ColorToken.lightGreyOpacity800,
        greyOpacity900 = ColorToken.lightGreyOpacity900,

        blue50 = ColorToken.lightBlue50,
        blue100 = ColorToken.lightBlue100,
        blue200 = ColorToken.lightBlue200,
        blue300 = ColorToken.lightBlue300,
        blue400 = ColorToken.lightBlue400,
        blue500 = ColorToken.lightBlue500,
        blue600 = ColorToken.lightBlue600,
        blue700 = ColorToken.lightBlue700,
        blue800 = ColorToken.lightBlue800,
        blue900 = ColorToken.lightBlue900,

        red50 = ColorToken.lightRed50,
        red100 = ColorToken.lightRed100,
        red200 = ColorToken.lightRed200,
        red300 = ColorToken.lightRed300,
        red400 = ColorToken.lightRed400,
        red500 = ColorToken.lightRed500,
        red600 = ColorToken.lightRed600,
        red700 = ColorToken.lightRed700,
        red800 = ColorToken.lightRed800,
        red900 = ColorToken.lightRed900,

        orange50 = ColorToken.lightOrange50,
        orange100 = ColorToken.lightOrange100,
        orange200 = ColorToken.lightOrange200,
        orange300 = ColorToken.lightOrange300,
        orange400 = ColorToken.lightOrange400,
        orange500 = ColorToken.lightOrange500,
        orange600 = ColorToken.lightOrange600,
        orange700 = ColorToken.lightOrange700,
        orange800 = ColorToken.lightOrange800,
        orange900 = ColorToken.lightOrange900,

        yellow50 = ColorToken.lightYellow50,
        yellow100 = ColorToken.lightYellow100,
        yellow200 = ColorToken.lightYellow200,
        yellow300 = ColorToken.lightYellow300,
        yellow400 = ColorToken.lightYellow400,
        yellow500 = ColorToken.lightYellow500,
        yellow600 = ColorToken.lightYellow600,
        yellow700 = ColorToken.lightYellow700,
        yellow800 = ColorToken.lightYellow800,
        yellow900 = ColorToken.lightYellow900,

        green50 = ColorToken.lightGreen50,
        green100 = ColorToken.lightGreen100,
        green200 = ColorToken.lightGreen200,
        green300 = ColorToken.lightGreen300,
        green400 = ColorToken.lightGreen400,
        green500 = ColorToken.lightGreen500,
        green600 = ColorToken.lightGreen600,
        green700 = ColorToken.lightGreen700,
        green800 = ColorToken.lightGreen800,
        green900 = ColorToken.lightGreen900,

        teal50 = ColorToken.lightTeal50,
        teal100 = ColorToken.lightTeal100,
        teal200 = ColorToken.lightTeal200,
        teal300 = ColorToken.lightTeal300,
        teal400 = ColorToken.lightTeal400,
        teal500 = ColorToken.lightTeal500,
        teal600 = ColorToken.lightTeal600,
        teal700 = ColorToken.lightTeal700,
        teal800 = ColorToken.lightTeal800,
        teal900 = ColorToken.lightTeal900,

        purple50 = ColorToken.lightPurple50,
        purple100 = ColorToken.lightPurple100,
        purple200 = ColorToken.lightPurple200,
        purple300 = ColorToken.lightPurple300,
        purple400 = ColorToken.lightPurple400,
        purple500 = ColorToken.lightPurple500,
        purple600 = ColorToken.lightPurple600,
        purple700 = ColorToken.lightPurple700,
        purple800 = ColorToken.lightPurple800,
        purple900 = ColorToken.lightPurple900,
    )

    val DarkColor = ColorScheme(
        grey = ColorSet(
            mainBackground = ColorToken.darkGrey700,
            main = ColorToken.white,
            subBackground = ColorToken.darkGreyOpacity100,
            sub = ColorToken.darkGreyOpacity600
        ),
        blue = ColorSet(
            mainBackground = ColorToken.darkBlue500,
            main = ColorToken.white,
            subBackground = ColorToken.darkBlue100,
            sub = ColorToken.darkBlue600
        ),
        red = ColorSet(
            mainBackground = ColorToken.darkRed500,
            main = ColorToken.white,
            subBackground = ColorToken.darkRed100,
            sub = ColorToken.darkRed600
        ),
        orange = ColorSet(
            mainBackground = ColorToken.darkOrange500,
            main = ColorToken.white,
            subBackground = ColorToken.darkOrange100,
            sub = ColorToken.darkOrange600
        ),
        yellow = ColorSet(
            mainBackground = ColorToken.darkYellow500,
            main = ColorToken.white,
            subBackground = ColorToken.darkYellow100,
            sub = ColorToken.darkYellow600
        ),
        green = ColorSet(
            mainBackground = ColorToken.darkGreen500,
            main = ColorToken.white,
            subBackground = ColorToken.darkGreen100,
            sub = ColorToken.darkGreen600
        ),
        teal = ColorSet(
            mainBackground = ColorToken.darkTeal500,
            main = ColorToken.white,
            subBackground = ColorToken.darkTeal100,
            sub = ColorToken.darkTeal600
        ),
        purple = ColorSet(
            mainBackground = ColorToken.darkPurple500,
            main = ColorToken.white,
            subBackground = ColorToken.darkPurple100,
            sub = ColorToken.darkPurple600
        ),
        text = TextColorSet(
            main = ColorToken.darkGreyOpacity800,
            sub = ColorToken.darkGrey600,
        ),
        buttonLoader = ColorToken.white,
        background = BackgroundColorSet(
            background = ColorToken.darkBackground,
            loading = ColorToken.darkBlue500,
            loadingBackground = ColorToken.darkGreyOpacity900
        ),
        navigationBar = NavigationBarColorSet(
            background = ColorToken.darkBackground,
            outline = ColorToken.darkGrey500,
            selectedIcon = ColorToken.darkGreyOpacity900,
            unselectedIcon = ColorToken.darkGrey500,
            selectedText = ColorToken.darkGreyOpacity900,
            unselectedText = ColorToken.darkGrey500
        ),
        textField = TextFieldColorSet(
            main = ColorToken.darkGreyOpacity800,
            disabled = ColorToken.darkGrey600,
            error = ColorToken.darkRed600,
            container = ColorToken.darkGrey100,
            icon = ColorToken.darkGrey600,
            placeholder = ColorToken.darkGrey600
        ),
        skeleton = SkeletonColorSet(
            background = ColorToken.darkGrey800,
            highlight = ColorToken.darkGrey700
        ),

        grey50 = ColorToken.darkGrey50,
        grey100 = ColorToken.darkGrey100,
        grey200 = ColorToken.darkGrey200,
        grey300 = ColorToken.darkGrey300,
        grey400 = ColorToken.darkGrey400,
        grey500 = ColorToken.darkGrey500,
        grey600 = ColorToken.darkGrey600,
        grey700 = ColorToken.darkGrey700,
        grey800 = ColorToken.darkGrey800,
        grey900 = ColorToken.darkGrey900,

        greyOpacity50 = ColorToken.darkGreyOpacity50,
        greyOpacity100 = ColorToken.darkGreyOpacity100,
        greyOpacity200 = ColorToken.darkGreyOpacity200,
        greyOpacity300 = ColorToken.darkGreyOpacity300,
        greyOpacity400 = ColorToken.darkGreyOpacity400,
        greyOpacity500 = ColorToken.darkGreyOpacity500,
        greyOpacity600 = ColorToken.darkGreyOpacity600,
        greyOpacity700 = ColorToken.darkGreyOpacity700,
        greyOpacity800 = ColorToken.darkGreyOpacity800,
        greyOpacity900 = ColorToken.darkGreyOpacity900,

        blue50 = ColorToken.darkBlue50,
        blue100 = ColorToken.darkBlue100,
        blue200 = ColorToken.darkBlue200,
        blue300 = ColorToken.darkBlue300,
        blue400 = ColorToken.darkBlue400,
        blue500 = ColorToken.darkBlue500,
        blue600 = ColorToken.darkBlue600,
        blue700 = ColorToken.darkBlue700,
        blue800 = ColorToken.darkBlue800,
        blue900 = ColorToken.darkBlue900,

        red50 = ColorToken.darkRed50,
        red100 = ColorToken.darkRed100,
        red200 = ColorToken.darkRed200,
        red300 = ColorToken.darkRed300,
        red400 = ColorToken.darkRed400,
        red500 = ColorToken.darkRed500,
        red600 = ColorToken.darkRed600,
        red700 = ColorToken.darkRed700,
        red800 = ColorToken.darkRed800,
        red900 = ColorToken.darkRed900,

        orange50 = ColorToken.darkOrange50,
        orange100 = ColorToken.darkOrange100,
        orange200 = ColorToken.darkOrange200,
        orange300 = ColorToken.darkOrange300,
        orange400 = ColorToken.darkOrange400,
        orange500 = ColorToken.darkOrange500,
        orange600 = ColorToken.darkOrange600,
        orange700 = ColorToken.darkOrange700,
        orange800 = ColorToken.darkOrange800,
        orange900 = ColorToken.darkOrange900,

        yellow50 = ColorToken.darkYellow50,
        yellow100 = ColorToken.darkYellow100,
        yellow200 = ColorToken.darkYellow200,
        yellow300 = ColorToken.darkYellow300,
        yellow400 = ColorToken.darkYellow400,
        yellow500 = ColorToken.darkYellow500,
        yellow600 = ColorToken.darkYellow600,
        yellow700 = ColorToken.darkYellow700,
        yellow800 = ColorToken.darkYellow800,
        yellow900 = ColorToken.darkYellow900,

        green50 = ColorToken.darkGreen50,
        green100 = ColorToken.darkGreen100,
        green200 = ColorToken.darkGreen200,
        green300 = ColorToken.darkGreen300,
        green400 = ColorToken.darkGreen400,
        green500 = ColorToken.darkGreen500,
        green600 = ColorToken.darkGreen600,
        green700 = ColorToken.darkGreen700,
        green800 = ColorToken.darkGreen800,
        green900 = ColorToken.darkGreen900,

        teal50 = ColorToken.darkTeal50,
        teal100 = ColorToken.darkTeal100,
        teal200 = ColorToken.darkTeal200,
        teal300 = ColorToken.darkTeal300,
        teal400 = ColorToken.darkTeal400,
        teal500 = ColorToken.darkTeal500,
        teal600 = ColorToken.darkTeal600,
        teal700 = ColorToken.darkTeal700,
        teal800 = ColorToken.darkTeal800,
        teal900 = ColorToken.darkTeal900,

        purple50 = ColorToken.darkPurple50,
        purple100 = ColorToken.darkPurple100,
        purple200 = ColorToken.darkPurple200,
        purple300 = ColorToken.darkPurple300,
        purple400 = ColorToken.darkPurple400,
        purple500 = ColorToken.darkPurple500,
        purple600 = ColorToken.darkPurple600,
        purple700 = ColorToken.darkPurple700,
        purple800 = ColorToken.darkPurple800,
        purple900 = ColorToken.darkPurple900,
    )
}

@Immutable
class ColorScheme(
    val grey: ColorSet,
    val blue: ColorSet,
    val red: ColorSet,
    val orange: ColorSet,
    val yellow: ColorSet,
    val green: ColorSet,
    val teal: ColorSet,
    val purple: ColorSet,
    val buttonLoader: Color,
    val text: TextColorSet,
    val background: BackgroundColorSet,
    val navigationBar: NavigationBarColorSet,
    val textField: TextFieldColorSet,
    val skeleton: SkeletonColorSet,

    val grey50: Color,
    val grey100: Color,
    val grey200: Color,
    val grey300: Color,
    val grey400: Color,
    val grey500: Color,
    val grey600: Color,
    val grey700: Color,
    val grey800: Color,
    val grey900: Color,

    val greyOpacity50: Color,
    val greyOpacity100: Color,
    val greyOpacity200: Color,
    val greyOpacity300: Color,
    val greyOpacity400: Color,
    val greyOpacity500: Color,
    val greyOpacity600: Color,
    val greyOpacity700: Color,
    val greyOpacity800: Color,
    val greyOpacity900: Color,

    val blue50: Color,
    val blue100: Color,
    val blue200: Color,
    val blue300: Color,
    val blue400: Color,
    val blue500: Color,
    val blue600: Color,
    val blue700: Color,
    val blue800: Color,
    val blue900: Color,

    val red50: Color,
    val red100: Color,
    val red200: Color,
    val red300: Color,
    val red400: Color,
    val red500: Color,
    val red600: Color,
    val red700: Color,
    val red800: Color,
    val red900: Color,

    val orange50: Color,
    val orange100: Color,
    val orange200: Color,
    val orange300: Color,
    val orange400: Color,
    val orange500: Color,
    val orange600: Color,
    val orange700: Color,
    val orange800: Color,
    val orange900: Color,

    val yellow50: Color,
    val yellow100: Color,
    val yellow200: Color,
    val yellow300: Color,
    val yellow400: Color,
    val yellow500: Color,
    val yellow600: Color,
    val yellow700: Color,
    val yellow800: Color,
    val yellow900: Color,

    val green50: Color,
    val green100: Color,
    val green200: Color,
    val green300: Color,
    val green400: Color,
    val green500: Color,
    val green600: Color,
    val green700: Color,
    val green800: Color,
    val green900: Color,

    val teal50: Color,
    val teal100: Color,
    val teal200: Color,
    val teal300: Color,
    val teal400: Color,
    val teal500: Color,
    val teal600: Color,
    val teal700: Color,
    val teal800: Color,
    val teal900: Color,

    val purple50: Color,
    val purple100: Color,
    val purple200: Color,
    val purple300: Color,
    val purple400: Color,
    val purple500: Color,
    val purple600: Color,
    val purple700: Color,
    val purple800: Color,
    val purple900: Color,
)

val LocalColors: ProvidableCompositionLocal<ColorScheme> = staticCompositionLocalOf {
    error("LocalColor not provided")
}