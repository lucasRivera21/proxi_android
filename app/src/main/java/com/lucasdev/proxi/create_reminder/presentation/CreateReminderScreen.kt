package com.lucasdev.proxi.create_reminder.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.lucasdev.proxi.R
import com.lucasdev.proxi.core.presentation.components.CustomButton
import com.lucasdev.proxi.core.presentation.components.CustomTextField
import com.lucasdev.proxi.create_reminder.domain.models.CreateReminderEvent
import com.lucasdev.proxi.create_reminder.domain.models.CreateReminderState
import kotlin.math.roundToInt

@Composable
fun CreateReminderScreen(
    paddingValues: PaddingValues,
    navController: NavHostController,
    vm: CreateReminderViewModel,
    placeName: String?,
    radius: Float
) {
    val state by vm.state.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colorResource(R.color.surface))
            .padding(paddingValues)
            .padding(horizontal = 16.dp, vertical = 24.dp)
    ) {
        Header(onBack = { navController.popBackStack() })

        Spacer(Modifier.size(24.dp))

        Body(
            modifier = Modifier.weight(1f),
            placeName = placeName,
            radius = radius,
            state = state,
            onTitleChange = { vm.onEvent(CreateReminderEvent.OnChangeTitle(it)) },
            onDescriptionChange = { vm.onEvent(CreateReminderEvent.OnChangeDescription(it)) })

        CustomButton(text = "Guardar recordatorio") {
            vm.onEvent(CreateReminderEvent.OnCreateReminder)
        }
    }
}

@Composable
private fun Header(onBack: () -> Unit) {
    Box(modifier = Modifier.fillMaxWidth()) {
        IconButton(
            onClick = {
                onBack()
            },
            modifier = Modifier.align(Alignment.CenterStart)
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_arrow_back),
                contentDescription = "Back",
                tint = colorResource(R.color.on_surface)
            )
        }

        Text(
            "Nuevo recordatorio",
            modifier = Modifier.align(Alignment.Center),
            color = colorResource(R.color.on_surface),
            fontSize = 18.sp, fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun Body(
    modifier: Modifier,
    placeName: String?,
    radius: Float,
    state: CreateReminderState,
    onTitleChange: (String) -> Unit = {},
    onDescriptionChange: (String) -> Unit = {}
) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp), modifier = modifier) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(colorResource(R.color.primary_container), RoundedCornerShape(16.dp))
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Box(
                modifier = Modifier
                    .background(colorResource(R.color.primary), shape = RoundedCornerShape(16.dp))
                    .padding(12.dp)
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_map_pin),
                    contentDescription = "Icon Map Pin",
                    tint = colorResource(R.color.on_primary)
                )
            }

            Column {
                Text(
                    placeName ?: "Seleccionado en el mapa",
                    color = colorResource(R.color.on_surface),
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 16.sp
                )

                Text(
                    "Notificar dentro de ${radius.roundToInt()} m",
                    fontWeight = FontWeight.Light,
                    fontSize = 12.sp
                )
            }
        }

        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            CustomTextField(
                label = "Titulo",
                value = state.title,
                isError = !state.isTitleValid,
                errorMessage = "El titulo no puede estar vacio"
            ) {
                onTitleChange(it)
            }
            CustomTextField(
                label = "Descripción",
                modifier = Modifier.height(150.dp),
                value = state.description, maxLines = Int.MAX_VALUE
            ) {
                onDescriptionChange(it)
            }
        }
    }
}