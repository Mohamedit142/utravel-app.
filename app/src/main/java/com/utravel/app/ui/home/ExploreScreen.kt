package com.utravel.app.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.utravel.app.ui.navigation.Screen
import com.utravel.app.ui.theme.BlueBrand
import com.utravel.app.ui.theme.CoralBrand

@Composable
fun ExploreScreen(navController: NavHostController) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        item {
            Text(
                text = "Where to next?",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = BlueBrand
            )
        }

        item {
            TravelBanner(onTravelClick = {
                navController.navigate(Screen.Travel.route)
            })
        }

        item {
            Text(
                text = "Flash Deals",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
        }

        items(3) {
            DealCard()
        }
    }
}

@Composable
fun TravelBanner(onTravelClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = BlueBrand)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text(
                text = "Travel Quiz",
                color = Color.White,
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = "Earn points for your next trip!",
                color = Color.White.copy(alpha = 0.8f),
                style = MaterialTheme.typography.bodyMedium
            )
            Spacer(modifier = Modifier.height(12.dp))
            Button(
                onClick = onTravelClick,
                colors = ButtonDefaults.buttonColors(containerColor = CoralBrand)
            ) {
                Text("Play Now")
            }
        }
    }
}

@Composable
fun DealCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text("Dubai to London", fontWeight = FontWeight.Bold)
                Text("Starting from $450", color = Color.Gray, fontSize = 14.sp)
            }
            Text("Save 20%", color = CoralBrand, fontWeight = FontWeight.Bold)
        }
    }
}
