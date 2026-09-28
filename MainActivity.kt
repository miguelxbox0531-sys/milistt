package com.cuvalles.milista

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.cuvalles.milista.ui.theme.MilistaTheme

class MainActivity : ComponentActivity() {

    private val personas = arrayListOf(
        Data("Anthony Gomez", "Programador Web", 94, R.drawable.fotoa),
        Data("Miguel Berumen", "Diseñador Web", 100, R.drawable.fotom),
        Data("Juan Ibarra", "Contador", 35, R.drawable.fotoj),
        Data("Jony Berumen", "Programador Web", 54, R.drawable.fotou),
        Data("Miguel Nuñez", "Diseñador Web", 95, R.drawable.foto5),
        Data("Jonathan Perez", "Contador", 35, R.drawable.foto6)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MilistaTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(
                        modifier = Modifier.padding(paddingValues = innerPadding)
                    ) {

                        RowLazy()

                        myColum(personas = personas)
                    }
                }
            }
        }
    }
}

@Composable
fun myColum(
    modifier: Modifier = Modifier,
    personas: List<Data>
) {
    LazyColumn(
        modifier = modifier
            .fillMaxWidth()
            .height(500.dp)
    ) {
        item {
            Text(
                text = "Personal",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(16.dp)
            )
        }

        items(items = personas) { item ->
            TarjetaAnimada(item = item)
        }
    }
}

@Composable
fun TarjetaAnimada(item: Data) {
    var isExpanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp)
            .animateContentSize(),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFE3F2FD)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(id = item.imagen),
                    contentDescription = "Foto de perfil",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(50.dp)
                        .clip(CircleShape)
                )

                Spacer(modifier = Modifier.width(16.dp))

                Column {
                    Text(
                        text = item.nombre,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF0D47A1)
                    )
                    Text(
                        text = item.description,
                        color = Color.DarkGray
                    )
                    Text(
                        text = "Likes: ${item.likes}",
                        color = Color(0xFF2E7D32),
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(onClick = { isExpanded = !isExpanded }) {
                Text(if (isExpanded) "Ocultar Detalles" else "Mostrar Detalles")
            }

            AnimatedVisibility(visible = isExpanded) {
                Column {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Estudiante de Tecnologías de la Información. Miembro del equipo de desarrollo.",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.Gray
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    val samplePersonas = listOf(
        Data("Juan Perez", "Programador Web", 94, R.drawable.foto1)
    )
    MilistaTheme {
        Column {
            RowLazy()
            myColum(personas = samplePersonas)
        }
    }
}