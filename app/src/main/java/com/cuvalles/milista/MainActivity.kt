package com.cuvalles.milista

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.cuvalles.milista.ui.theme.MilistaTheme

class MainActivity : ComponentActivity() {

    private val personas = arrayListOf(
        Data("Juan Perez", "Programador Web", 94),
        Data("Miguel Guzman", "Diseñador Web", 100),
        Data("Jonathan Avalos", "Contador", 35),
        Data("Juan Solano", "Programador Web", 54),
        Data("Miguel Nuñez", "Diseñador Web", 95),
        Data("Jonathan Perez", "Contador", 35)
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
            .height(400.dp)
    ) {
        item {
            Text(
                text = "Personal",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(16.dp)
            )
        }

        items(personas) { item ->

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 6.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFE3F2FD)
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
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
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    val samplePersonas = listOf(
        Data("Juan Perez", "Programador Web", 94)
    )
    MilistaTheme {
        Column {
            RowLazy()
            myColum(personas = samplePersonas)
        }
    }
}