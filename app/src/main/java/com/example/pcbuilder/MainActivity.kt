package com.example.pcbuilder

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.pcbuilder.ui.theme.PCBuilderTheme

data class Component(
    val name: String,
    val type: String,
    val price: Int
)

val allComponents = listOf(
    Component("AMD Ryzen 5 7600", "CPU", 200),
    Component("Intel Core i5-14600K", "CPU", 260),
    Component("NVIDIA GeForce RTX 4060", "GPU", 320),
    Component("AMD Radeon RX 7800 XT", "GPU", 520),
    Component("Kingston Fury 16 GB DDR5", "RAM", 70),
    Component("Corsair Vengeance 32 GB DDR5", "RAM", 120),
    Component("Samsung 990 EVO 1 TB", "SSD", 90),
    Component("Seagate Barracuda 2 TB", "HDD", 65)
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PCBuilderTheme {
                ComponentListScreen()
            }
        }
    }
}

@Composable
fun ComponentListScreen() {
    var searchText by remember { mutableStateOf("") }
    var sortByPrice by remember { mutableStateOf(false) }

    val filteredComponents = allComponents.filter {
        it.name.contains(searchText, ignoreCase = true)
    }

    val shownComponents = if (sortByPrice) {
        filteredComponents.sortedBy { it.price }
    } else {
        filteredComponents.sortedBy { it.name }
    }

    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            Text("PC Builder", style = MaterialTheme.typography.headlineMedium)

            OutlinedTextField(
                value = searchText,
                onValueChange = { searchText = it },
                label = { Text("Pretraži po nazivu") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = { sortByPrice = false }) {
                    Text("Po nazivu")
                }
                Button(onClick = { sortByPrice = true }) {
                    Text("Po cijeni")
                }
            }

            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(shownComponents) { component ->
                    ComponentCard(component)
                }
            }
        }
    }
}

@Composable
fun ComponentCard(component: Component) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(component.name, style = MaterialTheme.typography.titleMedium)
            Text("${component.type} · ${component.price} €")
        }
    }
}