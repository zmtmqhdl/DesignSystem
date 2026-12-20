package com.example.core.designSystem.component

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.core.designSystem.animation.skeletonAnimation
import com.example.core.designSystem.core.DSPreview
import com.example.core.designSystem.icon.Close
import com.example.core.designSystem.theme.DSTheme
import com.example.core.designSystem.theme.scheme.ColorSet
import com.example.core.util.extension.conditional

enum class IconButtonVariant {
    CLEAR,
    FILL,
    BORDER
}

/**
 * Displays a tappable button that uses an icon instead of a text label.
 *
 * Use [boxSize] to set the button container size and [iconWidth] and [iconHeight] to set the icon
 * size. Provide [ariaLabel] so accessibility services can describe the button's action.
 *
 * @param modifier Modifier applied to the button container.
 * @param icon Vector asset displayed inside the button.
 * @param onClick Action invoked when the button is tapped.
 * @param boxSize Width and height of the button container.
 * @param iconWidth Width of the icon.
 * @param iconHeight Height of the icon.
 * @param variant Chooses the clear, filled, or bordered appearance.
 * @param colorSet Color set used for the button background, border, and icon.
 * @param ariaLabel Accessibility description announced for the button.
 * @param isLoading Whether to show the skeleton loading appearance and disable taps.
 */
@Composable
fun DSIconButton(
    modifier: Modifier = Modifier,
    icon: ImageVector,
    onClick: () -> Unit,
    boxSize: Dp = DSTheme.dimension.dimension48,
    iconWidth: Dp = DSTheme.dimension.dimension24,
    iconHeight: Dp = DSTheme.dimension.dimension24,
    variant: IconButtonVariant = IconButtonVariant.CLEAR,
    colorSet: ColorSet = DSTheme.color.grey,
    ariaLabel: String,
    isLoading: Boolean = false
) {
    val corner = DSTheme.dimension.dimension8
    val iconButtonShape = RoundedCornerShape(corner)
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val pushedSize = 0.9f
    val dimColor = DSTheme.color.greyOpacity900

    val scale by animateFloatAsState(
        targetValue = if (isPressed && !isLoading) pushedSize else 1f,
        animationSpec = tween(durationMillis = 100, easing = FastOutSlowInEasing)
    )

    val overlayAlpha by animateFloatAsState(
        targetValue = if (isPressed && !isLoading) 0.12f else 0f,
        animationSpec = tween(durationMillis = 80, easing = FastOutSlowInEasing),
    )

    Box(
        modifier = modifier
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .size(boxSize)
            .conditional(
                condition = variant == IconButtonVariant.FILL && !isLoading
            ) {
                background(
                    color = colorSet.subBackgroundColor,
                    shape = iconButtonShape
                )
            }
            .conditional(
                condition = variant == IconButtonVariant.BORDER && !isLoading
            ) {
                border(
                    width = 1.dp,
                    color = colorSet.subBackgroundColor,
                    shape = iconButtonShape
                )
            }
            .drawWithContent {
                drawContent()
                if (overlayAlpha > 0f) {
                    drawRoundRect(
                        color = dimColor.copy(overlayAlpha),
                        cornerRadius = CornerRadius(
                            x = corner.toPx(),
                            y = corner.toPx()
                        )
                    )
                }
            }
            .clip(iconButtonShape)
            .skeletonAnimation(isLoading)
            .clickable(
                enabled = !isLoading,
                role = Role.Button,
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick,
            ),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = ariaLabel,
            modifier = Modifier
                .conditional(isLoading) { alpha(0f) }
                .width(iconWidth)
                .height(iconHeight),
            tint = colorSet.subColor
        )
    }
}


@DSPreview
@Composable
private fun DSIconButtonPreview() {
    DSTheme {
        DSIconButton(
            icon = Close,
            colorSet = DSTheme.color.grey,
            variant = IconButtonVariant.BORDER,
            onClick = { },
            ariaLabel = "DSIconButtonPreview"
        )
    }
}