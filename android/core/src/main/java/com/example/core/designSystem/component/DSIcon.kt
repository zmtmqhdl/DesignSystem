package com.example.core.designSystem.component

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.Dp
import com.example.core.designSystem.animation.skeletonAnimation
import com.example.core.designSystem.core.DSPreview
import com.example.core.designSystem.icon.Search
import com.example.core.designSystem.theme.DSTheme

/**
 * Displays an icon centered inside a box.
 *
 * Use [boxSize] to set the container size and [iconWidth] and [iconHeight] to set the icon size.
 * Provide [ariaLabel] so accessibility services can describe the icon.
 *
 * @param modifier Modifier applied to the icon container.
 * @param icon Vector asset displayed inside the container.
 * @param boxSize Width and height of the icon container.
 * @param iconWidth Width of the icon.
 * @param iconHeight Height of the icon.
 * @param color Tint applied to the icon.
 * @param ariaLabel Accessibility description announced for the icon.
 * @param isLoading Whether to show the skeleton loading appearance.
 */
@Composable
fun DSIcon(
    modifier: Modifier = Modifier,
    icon: ImageVector,
    boxSize: Dp = DSTheme.dimension.dimension32,
    iconWidth: Dp = DSTheme.dimension.dimension24,
    iconHeight: Dp = DSTheme.dimension.dimension24,
    color: Color = DSTheme.color.grey700,
    ariaLabel: String,
    isLoading: Boolean = false
) {
    Box(
        modifier = modifier
            .size(boxSize)
            .skeletonAnimation(isLoading),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = ariaLabel,
            modifier = Modifier
                .width(iconWidth)
                .height(iconHeight),
            tint = color
        )
    }
}

@DSPreview
@Composable
fun DSIconPreview() {
    DSTheme {
        DSIcon(
            icon = Search,
            ariaLabel = "DSIconPreview"
        )
    }
}