package com.vs.wintermagicseries.holidayCashbackActivation

import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.input.OffsetMapping
import androidx.compose.ui.text.input.TransformedText

fun creditCard(text : AnnotatedString): TransformedText{

    val trimmed = if (text.text.length >= 16) text.text.substring(0..15) else text.text
    var out = ""
    for (i in trimmed.indices) {
        out += trimmed[i]
        if (i % 4 == 3 && i != 15) out += " "
    }

    val creditCardOffsetTranslator =
        object : OffsetMapping {
            override fun originalToTransformed(offset: Int): Int {
                if (offset <= 3) return offset
                if (offset <= 7) return offset + 1
                if (offset <= 11) return offset + 2
                if (offset <= 16) return offset + 3
                return 19
            }

            override fun transformedToOriginal(offset: Int): Int {
                if (offset <= 4) return offset
                if (offset <= 9) return offset - 1
                if (offset <= 14) return offset - 2
                if (offset <= 19) return offset - 3
                return 16
            }
        }

    return TransformedText(AnnotatedString(out), creditCardOffsetTranslator)
}

fun checkLuhn(cardNo: String): Boolean {
    var nSum = 0
    var isSecond = false


    for (i in cardNo.length - 1 downTo 0) {
        val d = cardNo[i].digitToInt()
        var digit = d

        if (isSecond) {
            digit *= 2
        }


        nSum += digit / 10
        nSum += digit % 10

        isSecond = !isSecond
    }

    return nSum % 10 != 0
}