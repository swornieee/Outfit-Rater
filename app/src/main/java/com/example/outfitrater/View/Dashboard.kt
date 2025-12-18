package com.example.outfitrater.View

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.outfitrater.ui.theme.OutfitRaterTheme

class Dashboard : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            OutfitRaterTheme {
                DashboardScreen()
            }
        }
    }
}

data class Outfit(val id: Int, val name: String, val rating: Float)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen() {
    val outfits = listOf(
        Outfit(1, "Summer Vibe", 4.5f),
        Outfit(2, "Winter Casual", 4.0f),
        Outfit(3, "Formal Evening", 5.0f),
        Outfit(4, "Gym Wear", 3.5f),
        Outfit(5, "Office Look", 4.2f),
        Outfit(6, "Date Night", 4.8f)
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Outfit Rater", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { /* TODO: Add new outfit */ }) {
                Icon(Icons.Default.Add, contentDescription = "Add Outfit")
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            Text(
                text = "My Dashboard",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(16.dp)
            )
            
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                contentPadding = PaddingValues(8.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(outfits) { outfit ->
                    OutfitCard(outfit)
                }
            }
        }
    }
}

@Composable
fun OutfitCard(outfit: Outfit) {
    Card(
        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
                    .padding(8.dp),
                contentAlignment = Alignment.Center
            ) {
                Text("📷", fontSize = 40.sp)
            }
            
            Column(modifier = Modifier.padding(8.dp)) {
                Text(text = outfit.name, fontWeight = FontWeight.Bold)
                Text(text = "Rating: ${outfit.rating} ⭐", style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DashboardPreview() {
    OutfitRaterTheme {
        DashboardScreen()
    }
}
