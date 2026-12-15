package com.lucasdev.proxi.create_reminder.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.lucasdev.proxi.R
import com.lucasdev.proxi.core.presentation.components.CustomButton
import com.lucasdev.proxi.core.presentation.components.CustomTextField

@Composable
fun CreateReminderScreen(paddingValues: PaddingValues, navController: NavHostController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colorResource(R.color.surface))
            .padding(paddingValues)
            .padding(horizontal = 16.dp, vertical = 24.dp)
    ) {
        Header(onBack = { navController.popBackStack() })

        Spacer(Modifier.size(24.dp))

        Body(modifier = Modifier.weight(1f))

        CustomButton(text = "Guardar recordatorio") { }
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
private fun Body(modifier: Modifier) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp), modifier = modifier) {
        CustomTextField(label = "Titulo") { }
        CustomTextField(label = "Descripción", modifier = Modifier.height(150.dp)) { }
    }
}


@Preview
@Composable
fun CreateReminderScreenPreview() {
    val navController = NavHostController(LocalContext.current)
    CreateReminderScreen(PaddingValues(), navController)
}