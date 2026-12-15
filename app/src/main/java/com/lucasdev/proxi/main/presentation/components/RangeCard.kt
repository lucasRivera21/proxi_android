package com.lucasdev.proxi.main.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.lucasdev.proxi.R
import com.lucasdev.proxi.core.presentation.components.CustomButton
import kotlin.math.roundToInt


@Composable
fun RangeCard(
    modifier: Modifier,
    radius: Float,
    onValueChange: (Float) -> Unit,
    onCreateReminder: () -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = modifier
    ) {
        // Change Range
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .dropShadow(
                    shape = RoundedCornerShape(16.dp),
                    shadow = Shadow(
                        radius = 10.dp,
                        spread = 6.dp,
                        color = Color(0x40000000),
                        offset = DpOffset(x = 4.dp, 4.dp)
                    )
                )
                .background(
                    colorResource(R.color.surface),
                    RoundedCornerShape(16.dp)
                )
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    "Rango de notificacion",
                    color = colorResource(R.color.on_surface),
                    fontSize = 16.sp
                )

                Text(
                    "${radius.toInt()} m",
                    color = colorResource(R.color.primary),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Slider(
                value = radius,
                onValueChange = {
                    val value = (it / 100f).roundToInt() * 100f
                    onValueChange(value)
                },
                valueRange = 100f..5000f,
                colors = SliderDefaults.colors(
                    thumbColor = colorResource(R.color.primary),
                    activeTrackColor = colorResource(R.color.primary),
                    activeTickColor = colorResource(R.color.primary_container),
                    inactiveTickColor = colorResource(R.color.primary),
                    inactiveTrackColor = colorResource(R.color.primary_container)
                )
            )

            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("100 m", color = colorResource(R.color.on_surface))
                Text("5 km", color = colorResource(R.color.on_surface))
            }
        }

        //Bottom Space
        CustomButton(text = "Nuevo recordatorio") {
            onCreateReminder()
        }
    }
}