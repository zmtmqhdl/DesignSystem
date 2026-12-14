package com.example.core.designSystem.component

import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.keyframes
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.core.designSystem.core.DSPreview
import com.example.core.designSystem.theme.DSTheme
import com.example.core.designSystem.theme.scheme.ColorSet
import kotlinx.coroutines.launch

enum class DialogVariant {
    ALERT,
    CONFIRM
}

/**
 * Displays a modal dialog with a title, optional description, and action buttons.
 *
 * In [DialogVariant.CONFIRM], the cancel button is displayed only when both [cancelText] and
 * [onCancelClick] are provided. When either action label is longer than seven characters, the
 * buttons are arranged vertically.
 *
 * @param variant Chooses the dialog's action button layout.
 * @param isVisible Whether the dialog is shown.
 * @param title Main text displayed in the dialog.
 * @param description Optional supporting text displayed below the title.
 * @param onDismissRequest Called when dismissal by back press or outside tap is enabled.
 * @param confirmText Label for the confirm button.
 * @param onConfirmClick Called when the confirm button is tapped.
 * @param cancelText Optional label for the cancel button in [DialogVariant.CONFIRM].
 * @param onCancelClick Optional cancel action. The cancel button is shown only when this and
 * [cancelText] are both provided.
 * @param cancelButtonColorSet Color set used by the cancel button.
 * @param dismissOnBackPress Whether a back press dismisses the dialog. When disabled, the dialog
 * shakes in response.
 * @param dismissOnClickOutside Whether tapping outside dismisses the dialog. When disabled, the
 * dialog shakes in response.
 */
@Composable
fun DSDialog(
    variant: DialogVariant = DialogVariant.ALERT,
    isVisible: Boolean,
    title: String,
    description: String? = null,
    onDismissRequest: () -> Unit = {},
    confirmText: String,
    onConfirmClick: () -> Unit,
    cancelText: String? = null,
    onCancelClick: (() -> Unit)? = null,
    cancelButtonColorSet: ColorSet = DSTheme.color.red,
    dismissOnBackPress: Boolean = false,
    dismissOnClickOutside: Boolean = false,
) {
    val shape = DSTheme.shape.dialog
    val coroutineScope = rememberCoroutineScope()
    val shakeOffset = remember { Animatable(0f) }
    val shakeAnimation = keyframes {
        durationMillis = 350
        0f at 0
        (-3f) at 70
        3f at 140
        (-2f) at 210
        1f at 280
        0f at 350
    }

    val shakingDialog = {
        coroutineScope.launch {
            shakeOffset.animateTo(
                targetValue = 0f,
                animationSpec = shakeAnimation
            )
        }
    }

    if (isVisible) {
        Dialog(
            onDismissRequest = {},
            properties = DialogProperties(
                dismissOnBackPress = dismissOnBackPress,
                dismissOnClickOutside = dismissOnClickOutside,
            ),
            content = {
                BackHandler {
                    if (dismissOnBackPress) {
                        onDismissRequest()
                    } else {
                        shakingDialog()
                    }
                }

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                            onClick = {
                                if (dismissOnClickOutside) {
                                    onDismissRequest()
                                } else {
                                    shakingDialog()
                                }
                            }
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        modifier = Modifier
                            .offset {
                                IntOffset(
                                    x = shakeOffset.value.dp.roundToPx(),
                                    y = 0
                                )
                            }
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null,
                                onClick = {}
                            )
                            .background(
                                color = DSTheme.color.background.background,
                                shape = shape
                            )
                            .padding(DSTheme.dimension.dimension16)
                    ) {
                        Column(
                            modifier = Modifier.padding(horizontal = DSTheme.dimension.dimension6)
                        ) {
                            DSText(
                                text = title,
                                style = DSTheme.typography.typography4.bold,
                            )

                            description?.let {
                                Spacer(modifier = Modifier.height(DSTheme.dimension.dimension8))

                                DSText(
                                    text = it,
                                    style = DSTheme.typography.typography6.medium,
                                    color = DSTheme.color.text.sub
                                )
                            }

                            Spacer(modifier = Modifier.height(DSTheme.dimension.dimension32))
                        }

                        when (variant) {
                            DialogVariant.ALERT -> {
                                Box(
                                    modifier = Modifier.fillMaxWidth(),
                                    contentAlignment = Alignment.BottomEnd
                                ) {
                                    DSButton(
                                        text = confirmText,
                                        onClick = onConfirmClick,
                                        colorSet = DSTheme.color.blue
                                    )
                                }
                            }

                            DialogVariant.CONFIRM -> {
                                val stackButtons = (cancelText != null && cancelText.length > 7) || confirmText.length > 7

                                if (stackButtons) {
                                    DSButton(
                                        text = confirmText,
                                        onClick = onConfirmClick,
                                        colorSet = DSTheme.color.blue,
                                        size = ButtonSize.LARGE,
                                        modifier = Modifier.fillMaxWidth()
                                    )
                                    Column(
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        if (cancelText != null && onCancelClick != null) {
                                            Spacer(modifier = Modifier.height(DSTheme.dimension.dimension8))
                                            DSButton(
                                                text = cancelText,
                                                onClick = onCancelClick,
                                                colorSet = cancelButtonColorSet,
                                                variant = ButtonVariant.WEAK,
                                                size = ButtonSize.LARGE,
                                                modifier = Modifier.fillMaxWidth()
                                            )
                                        }
                                    }
                                } else {
                                    Row(
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        if (cancelText != null && onCancelClick != null) {
                                            DSButton(
                                                text = cancelText,
                                                onClick = onCancelClick,
                                                colorSet = cancelButtonColorSet,
                                                variant = ButtonVariant.WEAK,
                                                size = ButtonSize.LARGE,
                                                modifier = Modifier.weight(1f)
                                            )
                                            Spacer(modifier = Modifier.width(DSTheme.dimension.dimension8))
                                        }
                                        DSButton(
                                            text = confirmText,
                                            onClick = onConfirmClick,
                                            colorSet = DSTheme.color.blue,
                                            size = ButtonSize.LARGE,
                                            modifier = Modifier.weight(1f)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        )
    }
}


@DSPreview
@Composable
fun DSDialogPreview() {
    DSTheme {
        DSDialog(
            variant = DialogVariant.ALERT,
            isVisible = true,
            title = "Title",
            description = "Description",
            confirmText = "confirm",
            cancelText = "cancel",
            onConfirmClick = {},
            dismissOnClickOutside = true
        )
    }
}