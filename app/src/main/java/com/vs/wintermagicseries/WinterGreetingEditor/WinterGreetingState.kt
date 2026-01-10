package com.vs.wintermagicseries.WinterGreetingEditor

import androidx.compose.ui.text.input.TextFieldValue

data class WinterGreetingState(
    val textFieldValue: TextFieldValue = TextFieldValue(""),
    val isBold: Boolean = false,
    val isItalic: Boolean = false,
    val isUnderline: Boolean = false
)