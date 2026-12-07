package com.utravel.app.ui.booking

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.utravel.app.data.model.Booking
import com.utravel.app.ui.theme.BlueBrand
import com.utravel.app.ui.theme.CoralBrand
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CheckoutScreen(
    navController: NavHostController,
    subtotal: Double,
    viewModel: BookingViewModel
) {
    var travelerName by remember { mutableStateOf("") }
    var redeemPoints by remember { mutableStateOf(false) }
    val pointsAvailable = 500 // Mocked available points
    val pointsToRedeem = if (redeemPoints) pointsAvailable else 0
    
    viewModel.setRedeemedPoints(pointsToRedeem)
    val finalPrice = viewModel.calculateFinalPrice(subtotal)
    val discount = Booking.discountValue(pointsToRedeem)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Checkout") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            Text("Traveler Details", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(16.dp))
            
            OutlinedTextField(
                value = travelerName,
                onValueChange = { travelerName = it },
                label = { Text("Primary Traveler Name") },
                modifier = Modifier.fillMaxWidth()
            )
            
            Spacer(modifier = Modifier.height(32.dp))
            
            Text("Travel Points Redemption", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Card(
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                colors = CardDefaults.cardColors(containerColor = BlueBrand.copy(alpha = 0.1f))
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Redeem $pointsAvailable points?", fontWeight = FontWeight.Bold)
                        Text("Save $${String.format(Locale.US, "%.2f", discount)} on this booking", style = MaterialTheme.typography.bodySmall)
                    }
                    Switch(
                        checked = redeemPoints,
                        onCheckedChange = { redeemPoints = it },
                        colors = SwitchDefaults.colors(checkedThumbColor = CoralBrand)
                    )
                }
            }
            
            Spacer(modifier = Modifier.weight(1f))
            
            HorizontalDivider()
            
            Row(
                modifier = Modifier.fillMaxWidth().padding(vertical = 24.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("Total Price")
                    Text("$${String.format(Locale.US, "%.2f", finalPrice)}", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold, color = BlueBrand)
                }
                Button(
                    onClick = { /* Process Booking */ },
                    modifier = Modifier.height(50.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = CoralBrand),
                    enabled = travelerName.isNotBlank()
                ) {
                    Text("Confirm & Pay")
                }
            }
        }
    }
}
