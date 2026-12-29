package com.example.core.designSystem.component

import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.core.designSystem.core.DSPreview
import com.example.core.designSystem.theme.DSTheme
import com.example.core.designSystem.theme.set.ColorSet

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
    onDismissRequest: () -> Unit,
    confirmText: String,
    onConfirmClick: () -> Unit,
    cancelText: String? = null,
    onCancelClick: (() -> Unit)? = null,
    cancelButtonColorSet: ColorSet = DSTheme.color.red,
    dismissOnBackPress: Boolean = false,
    dismissOnClickOutside: Boolean = false,
) {
    val shakeState = rememberShakeState()

    if (isVisible) {
        Dialog(
            onDismissRequest = {},
            properties = DialogProperties(
                dismissOnBackPress = dismissOnBackPress,
                dismissOnClickOutside = dismissOnClickOutside
            )
        ) {
            BackHandler {
                if (dismissOnBackPress) {
                    onDismissRequest()
                } else {
                    shakeState.shake()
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
                                shakeState.shake()
                            }
                        }
                    ),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    modifier = Modifier
                        .shake(shakeState)
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                            onClick = {}
                        )
                        .background(
                            color = DSTheme.color.background.background,
                            shape = DSTheme.shape.dialog
                        )
                        .padding(16.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(horizontal = 6.dp)
                    ) {
                        DSText(
                            text = title,
                            style = DSTheme.typography.typography4.bold,
                        )

                        description?.let {
                            Spacer(Modifier.height(8.dp))

                            DSText(
                                text = it,
                                style = DSTheme.typography.typography6.medium,
                                color = DSTheme.color.text.sub
                            )
                        }

                        Spacer(Modifier.height(20.dp))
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
                                if (cancelText != null && onCancelClick != null) {
                                    Spacer(Modifier.height(8.dp))
                                    DSButton(
                                        text = cancelText,
                                        onClick = onCancelClick,
                                        colorSet = cancelButtonColorSet,
                                        variant = ButtonVariant.WEAK,
                                        size = ButtonSize.LARGE,
                                        modifier = Modifier.fillMaxWidth()
                                    )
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
                                        Spacer(Modifier.width(8.dp))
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
    }
}


@DSPreview
@Composable
fun DSDialogPreview() {
    DSTheme {
        DSDialog(
            variant = DialogVariant.ALERT,
            isVisible = true,
            onDismissRequest = {},
            title = "Title",
            description = "Description",
            confirmText = "confirm",
            cancelText = "cancel",
            onConfirmClick = {},
            dismissOnClickOutside = true
        )
    }
}