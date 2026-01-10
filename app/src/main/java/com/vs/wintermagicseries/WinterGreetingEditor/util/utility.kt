package com.vs.wintermagicseries.WinterGreetingEditor.util



import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.ui.Modifier

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.input.OffsetMapping
import androidx.compose.ui.text.input.TransformedText
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.vs.wintermagicseries.ui.theme.WinterColors

fun Modifier.giveBackground(selected : String) : Modifier  {
   return when(selected){
        "Golden Eve" -> this.background(brush = WinterColors.goldenEve)
        "Snowy Night" -> this.background(brush = WinterColors.SnowyNight)
        "Evergreen Wish" -> this.background(color = WinterColors.Green)
        "Frosty Light" -> this.background(color = WinterColors.FrostyLight)

       else ->  this
   }
}
fun annotatedStringTransformation(annotatedString: AnnotatedString): VisualTransformation {
    return VisualTransformation { original ->
        TransformedText(
            text = annotatedString,
            offsetMapping = OffsetMapping.Identity
        )
    }
}
fun Modifier.giveBorder(selected : String) : Modifier  {
    return when(selected){
        "Snowy Night" -> this.border(
            width = 1.dp,
            color = androidx.compose.ui.graphics.Color.White ,
            shape = androidx.compose.foundation.shape.RoundedCornerShape(16.dp)
        )
        "Evergreen Wish" ->this.border(
            width = 1.dp,
            color =  Color(0xffF7E6C7) ,
            shape = androidx.compose.foundation.shape.RoundedCornerShape(16.dp)
        )
        "Frosty Light" ->this.border(
            width = 1.dp,
            color = androidx.compose.ui.graphics.Color.Black ,
            shape = androidx.compose.foundation.shape.RoundedCornerShape(16.dp)
        )

        else ->  this
    }
}