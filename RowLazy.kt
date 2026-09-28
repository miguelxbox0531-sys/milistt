package com.cuvalles.milista

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun RowLazy() {
    val diasSemana = listOf("Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo")


    var diaSeleccionado by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {
        Text(
            text = "Días de la semana",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(diasSemana) { dia ->
                val esSeleccionado = dia == diaSeleccionado


                val backgroundColor by animateColorAsState(
                    targetValue = if (esSeleccionado) Color(0xFFFFB74D) else MaterialTheme.colorScheme.primaryContainer,
                    label = "ColorAnimation"
                )

                Card(
                    colors = CardDefaults.cardColors(containerColor = backgroundColor),
                    modifier = Modifier.clickable {
                        diaSeleccionado = dia
                    }
                ) {
                    Text(
                        text = dia,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                        color = if (esSeleccionado) Color.Black else Color.Unspecified
                    )
                }
            }
        }
    }
}