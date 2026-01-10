package com.vs.wintermagicseries.WinterGreetingEditor.components

import android.graphics.fonts.FontFamily
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.vs.wintermagicseries.R
import com.vs.wintermagicseries.ui.theme.Montserrat
import com.vs.wintermagicseries.ui.theme.WinterColors
import com.vs.wintermagicseries.ui.theme.bodyMediumForEditor

@Composable
fun FontFamilySelect(modifier: Modifier = Modifier,
                     list : List<String> = listOf("Montserrat" , "PT serif"),
                    ) {
    var selectedFont by  remember { mutableStateOf("") }
    var expanded by remember { mutableStateOf(false) }
    Row(modifier =  modifier.width(56.dp).background(
        color = if(selectedFont.isNotEmpty()) Color.LightGray.copy(alpha = 0.2f
        ) else Color.White,
    ).height(34.dp),
        verticalAlignment = Alignment.CenterVertically ,
        horizontalArrangement = Arrangement.SpaceBetween

        ) {
        if(selectedFont == "Montserrat"){
            Text(text = "Mnt", style = MaterialTheme.typography.bodySmall)
        }else if (selectedFont == "PT serif"){
            Text(text = "Ser", style = MaterialTheme.typography.bodySmall)
        }else {
            Icon(
                painter = painterResource(id = R.drawable.aa),
                contentDescription = null)
        }

        Icon(
            painter = painterResource(
                id = if (expanded) {
                    R.drawable.arrow_up
                } else {
                    R.drawable.arrow_down
                }
            ),
            tint = WinterColors.Text,
            contentDescription = null,
            modifier = Modifier.clickable {
                expanded = !expanded
            }
        )

    }
    DropdownMenu(
        expanded = expanded,
        onDismissRequest = { expanded = false },
        modifier = modifier.wrapContentSize().clip(
            shape = RoundedCornerShape(16.dp)
        ),
        shape = RoundedCornerShape(16.dp),
        offset = androidx.compose.ui.unit.DpOffset(y = 2.dp, x = 100.dp)
    ) {
        list.forEach { item ->
            DropdownMenuItem(
                text = {
                    Text(
                        text = item,
                        style = MaterialTheme.typography.bodySmall,
                        color = WinterColors.Text
                    )
                },
                onClick = {
                     selectedFont = item
                    expanded = false


                },

                )
        }


    }
}

@Composable
fun FontSizeSelect(modifier: Modifier = Modifier,
                     list : List<String> = listOf("Small" , "Medium","Large"),
) {
    var selectedsize by  remember { mutableStateOf("") }
    var expanded by remember { mutableStateOf(false) }
    Row(modifier =  modifier.width(56.dp).background(
        color = if(selectedsize.isNotEmpty()) Color.LightGray.copy(alpha = 0.2f
        ) else Color.White,
    ).height(34.dp).clip(RoundedCornerShape(20)),
        verticalAlignment = Alignment.CenterVertically ,
        horizontalArrangement = Arrangement.SpaceBetween

    ) {
        Icon(
            painter = painterResource(id = R.drawable.capital),
            contentDescription = null)

        Icon(
            painter = painterResource(
                id = if (expanded) {
                    R.drawable.arrow_up
                } else {
                    R.drawable.arrow_down
                }
            ),
            tint = WinterColors.Text,
            contentDescription = null,
            modifier = Modifier.clickable {
                expanded = !expanded
            }
        )

    }
    DropdownMenu(
        expanded = expanded,
        onDismissRequest = { expanded = false },
        modifier = modifier.wrapContentSize().clip(
            shape = RoundedCornerShape(16.dp)
        ),
        shape = RoundedCornerShape(16.dp),
        offset = androidx.compose.ui.unit.DpOffset(y = 2.dp, x = 140.dp)
    ) {
        list.forEach { item ->
            DropdownMenuItem(
                text = {
                    Text(
                        text = item,
                        style = MaterialTheme.typography.bodySmall,
                        color = WinterColors.Text
                    )
                },
                onClick = {
                    selectedsize = item
                    expanded = false


                },

                )
        }


    }
}

@Composable
fun ColorSelect(modifier: Modifier = Modifier,
                onArrowClick : ()-> Unit,
                expanded : Boolean,
                selectedcolor :Color ,

) {

    Row(modifier =  modifier.width(56.dp).height(34.dp).clip(RoundedCornerShape(20)),
        verticalAlignment = Alignment.CenterVertically ,


    ) {
        Box(modifier = Modifier.size(28.dp).border(
            width = 2.dp,
            color = Color.Black,
            shape = RoundedCornerShape(8.dp)
        ).clip(shape = RoundedCornerShape(8.dp)).background(color = selectedcolor))

        Icon(
            painter = painterResource(
                id = if (expanded) {
                    R.drawable.arrow_up
                } else {
                    R.drawable.arrow_down
                }
            ),
            tint = WinterColors.Text,
            contentDescription = null,
            modifier = Modifier.clickable {
                onArrowClick()
            }
        )

    }




}





