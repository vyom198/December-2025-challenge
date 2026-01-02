package com.vs.wintermagicseries.holidayGiftOrder.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.core.graphics.drawable.toBitmap
import com.vs.wintermagicseries.R
import com.vs.wintermagicseries.holidayGiftOrder.StarData
import com.vs.wintermagicseries.ui.theme.LinearBlue

@Composable
fun Banner() {
    Card(modifier = Modifier
        .fillMaxWidth()
        .height(112.dp),
        shape = RoundedCornerShape(12.dp),

        ){
        val context = LocalContext.current
        val starBitmap = context.getDrawable(R.drawable.ice)?.toBitmap()?.asImageBitmap()
        Column(modifier = Modifier.fillMaxSize().background(
            brush = LinearBlue
        ).drawBehind{


            val stars = listOf(
                StarData(center = Offset(size.width * 0.04f, size.height * 0.13f), size = 74f),
                StarData(center = Offset(size.width * 0.02f, size.height* 0.92f), size = 74f),
                StarData(center = Offset(size.width * 0.1f, size.height * 0.5f), size = 60f),
                StarData(center = Offset(size.width * 0.27f, size.height * 0.2f), size = 90f),


                StarData(center = Offset(size.width * 0.65f, size.height * 0.16f), size = 53f),
                StarData(center = Offset(size.width * 0.97f, size.height * 0.25f), size = 112f),
                StarData(center = Offset(size.width * 0.8f, size.height * 0.4f), size = 54f),
                StarData(center = Offset(size.width * 0.9f, size.height * 0.8f), size = 74f),
            )

            stars.forEach { star ->

                starBitmap?.let {
                    drawImage(
                        image =it ,
                        dstOffset = IntOffset( // ← ADD THIS!
                            (star.center.x - star.size / 2).toInt(), // Center X
                            (star.center.y - star.size / 2).toInt()  // Center Y
                        ),
                        dstSize = IntSize(star.size.toInt(), star.size.toInt()),
                        colorFilter = ColorFilter.tint(
                            color = Color.White
                        )
                    )
                }
            }


        }, verticalArrangement = Arrangement.Center ,
            horizontalAlignment = Alignment.CenterHorizontally) {

            IconButton(
                onClick = {},
                modifier = Modifier.size(44.dp).background(
                    color= MaterialTheme.colorScheme.onPrimary,
                    shape = CircleShape,

                    ),
                enabled = false
            ) {
                Icon(painter = painterResource(R.drawable.gift), contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                )
            }

            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Festive Order Form",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onPrimary
            )

        }



    }




}