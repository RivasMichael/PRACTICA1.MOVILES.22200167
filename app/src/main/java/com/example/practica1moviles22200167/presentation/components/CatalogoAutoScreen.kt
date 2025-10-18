package com.example.practica1moviles22200167.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage
import java.text.NumberFormat

data class Car(
    val brand: String,
    val model: String,
    val price: Double,
    val imageUrl: String
)

class CatalogoAutoViewModel : ViewModel() {
    val cars = listOf(
        Car("Ferrari", "488 GTB", 250000.0, "https://i.pinimg.com/1200x/44/c3/e2/44c3e202c972538399b153892236d11f.jpg"),
        Car("Lamborghini", "Huracan", 200000.0, "https://i.pinimg.com/736x/dc/f1/6d/dcf16d578c420dc0faea58c107cd8cb3.jpg"),
        Car("Porsche", "911 Turbo S", 220000.0, "https://i.pinimg.com/736x/1c/eb/b4/1cebb4d227584ca25b848391b43e49f0.jpg"),
        Car("McLaren", "720S", 280000.0, "https://i.pinimg.com/736x/16/60/42/1660427072378f1797cdc482a906c62f.jpg"),
        Car("Aston Martin", "DB11", 210000.0, "https://i.pinimg.com/1200x/2f/f5/17/2ff517eb0a59f7ba4357efbdc60b03ad.jpg")
    )

    val totalCost = cars.sumOf { it.price }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CatalogoAutoScreen(
    navController: NavController,
    viewModel: CatalogoAutoViewModel = viewModel()
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Catálogo de Autos Deportivos") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Atrás")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(modifier = Modifier
            .padding(paddingValues)
            .fillMaxSize()) {
            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(viewModel.cars) { car ->
                    CarCard(car = car)
                }
            }
            TotalCost(totalCost = viewModel.totalCost)
        }
    }
}

@Composable
fun CarCard(car: Car) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = car.brand.uppercase(), style = MaterialTheme.typography.bodySmall, color = Color.Gray)
                Text(text = car.model, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                Text(
                    text = NumberFormat.getCurrencyInstance().format(car.price),
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color(0xFF388E3C) // dark green
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            AsyncImage(
                model = car.imageUrl,
                contentDescription = "${car.brand} ${car.model}",
                modifier = Modifier.size(120.dp),
                contentScale = ContentScale.Crop
            )
        }
    }
}

@Composable
fun TotalCost(totalCost: Double) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shadowElevation = 8.dp
    ) {
        Row(
            modifier = Modifier
                .padding(horizontal = 16.dp, vertical = 24.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Costo Total:",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = NumberFormat.getCurrencyInstance().format(totalCost),
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CatalogoAutoScreenPreview() {
    CatalogoAutoScreen(navController = rememberNavController())
}