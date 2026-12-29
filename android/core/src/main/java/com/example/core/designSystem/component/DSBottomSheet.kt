package com.example.core.designSystem.component

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.ModalBottomSheetProperties
import androidx.compose.material3.SheetValue
import androidx.compose.material3.rememberBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.core.designSystem.core.DSPreview
import com.example.core.designSystem.theme.DSTheme
import com.example.core.designSystem.theme.set.ColorSet
import kotlinx.coroutines.launch

enum class BottomSheetVariant {
    CTA, DOUBLE_CTA
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DSBottomSheet(
    variant: BottomSheetVariant = BottomSheetVariant.CTA,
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
    val scope = rememberCoroutineScope()
    val navigationBarPadding = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()
    val sheetState = rememberBottomSheetState(
        initialValue = SheetValue.Hidden,
        enabledValues = setOf(
            SheetValue.Hidden,
            SheetValue.Expanded
        )
    )
    val actionAfterDismiss = { action: () -> Unit ->
        scope.launch {
            sheetState.hide()
            action()
        }
    }

    LaunchedEffect(isVisible) {
        if (isVisible) sheetState.show() else sheetState.hide()
    }

    ModalBottomSheet(
        onDismissRequest = {},
        sheetState = sheetState,
        modifier = Modifier
            .shake(shakeState)
            .padding(horizontal = 8.dp)
            .padding(bottom = 8.dp + navigationBarPadding),
        shape = DSTheme.shape.bottomSheet,
        dragHandle = {
            Column {
                Spacer(Modifier.height(12.dp))

                Box(
                    modifier = Modifier
                        .width(48.dp)
                        .height(4.dp)
                        .background(
                            color = DSTheme.color.grey200,
                            shape = DSTheme.shape.dragHandle
                        )
                )
            }
        },
        contentWindowInsets = { WindowInsets(0, 0, 0, 0) },
        properties = ModalBottomSheetProperties(
            shouldDismissOnBackPress = dismissOnBackPress,
            shouldDismissOnClickOutside = dismissOnClickOutside
        ),
        containerColor = DSTheme.color.background.background,
    ) {
        BackHandler {
            if (dismissOnBackPress) {
                actionAfterDismiss(onDismissRequest)
            } else {
                shakeState.shake()
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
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
                BottomSheetVariant.CTA -> {
                    DSButton(
                        modifier = Modifier.fillMaxWidth(),
                        text = confirmText,
                        onClick = { actionAfterDismiss(onConfirmClick) },
                        colorSet = DSTheme.color.blue
                    )
                }

                BottomSheetVariant.DOUBLE_CTA -> {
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


@DSPreview
@Composable
fun BottomSheetPreview() {
    DSTheme {
        DSBottomSheet(
            variant = BottomSheetVariant.CTA,
            title = "title",
            description = "description",
            confirmText = "confirm",
            onConfirmClick = {},
            cancelText = "cancel",
            onDismissRequest = {},
            isVisible = true
        )
    }
}