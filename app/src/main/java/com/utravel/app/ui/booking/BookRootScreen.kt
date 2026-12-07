package com.utravel.app.ui.booking

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.*
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.utravel.app.data.model.Flight
import com.utravel.app.data.model.Hotel
import com.utravel.app.data.repository.MockTravelRepository
import com.utravel.app.ui.theme.BlueBrand
import com.utravel.app.ui.theme.CoralBrand

@Composable
fun BookRootScreen(
    navController: NavHostController,
    viewModel: BookingViewModel = viewModel(factory = BookingViewModelFactory())
) {
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("Flights", "Hotels")

    Column(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        TabRow(
            selectedTabIndex = selectedTab,
            containerColor = BlueBrand,
            contentColor = Color.White,
            indicator = { tabPositions ->
                TabRowDefaults.SecondaryIndicator(
                    Modifier.tabIndicatorOffset(tabPositions[selectedTab]),
                    color = CoralBrand
                )
            }
        ) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    text = { Text(title, fontWeight = FontWeight.Bold) }
                )
            }
        }

        when (selectedTab) {
            0 -> FlightSearchScreen(viewModel)
            1 -> HotelSearchScreen(viewModel)
        }
    }
}

@Composable
fun FlightSearchScreen(viewModel: BookingViewModel) {
    val flights by viewModel.flights.collectAsState()
    var origin by remember { mutableStateOf("") }
    var destination by remember { mutableStateOf("") }

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text("Search Flights", style = MaterialTheme.typography.titleMedium, color = BlueBrand)
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = origin,
                onValueChange = { 
                    origin = it
                    viewModel.updateOriginFilter(it)
                },
                label = { Text("From (Origin)") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = destination,
                onValueChange = { 
                    destination = it
                    viewModel.updateDestinationFilter(it)
                },
                label = { Text("To (Destination)") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            Spacer(modifier = Modifier.height(16.dp))
        }
        items(flights) { flight ->
            FlightCard(flight)
        }
    }
}

@Composable
fun FlightCard(flight: Flight) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(flight.airline, fontWeight = FontWeight.Bold, color = BlueBrand)
                Text("$${flight.basePrice}", fontWeight = FontWeight.ExtraBold, fontSize = 18.sp, color = CoralBrand)
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(flight.origin.id, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    Text(flight.origin.city, style = MaterialTheme.typography.bodySmall)
                }
                
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.weight(1f)) {
                    Text(flight.durationFormatted, style = MaterialTheme.typography.labelSmall)
                    HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp), color = Color.LightGray)
                    Text(flight.stopsLabel, style = MaterialTheme.typography.labelSmall, color = Color.Gray)
                }
                
                Column(horizontalAlignment = Alignment.End, modifier = Modifier.weight(1f)) {
                    Text(flight.destination.id, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    Text(flight.destination.city, style = MaterialTheme.typography.bodySmall)
                }
            }
        }
    }
}

@Composable
fun HotelSearchScreen(viewModel: BookingViewModel) {
    val hotels by viewModel.hotels.collectAsState()

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text("Top Rated Hotels", style = MaterialTheme.typography.titleMedium, color = BlueBrand)
        }
        items(hotels) { hotel ->
            HotelCard(hotel)
        }
    }
}

@Composable
fun HotelCard(hotel: Hotel) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            // Placeholder for image
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .background(Color.LightGray, RoundedCornerShape(8.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.LocationOn, contentDescription = null, tint = Color.Gray)
            }
            
            Spacer(modifier = Modifier.width(12.dp))
            
            Column(modifier = Modifier.weight(1f)) {
                Text(hotel.name, fontWeight = FontWeight.Bold, maxLines = 1)
                Text("${hotel.city}, ${hotel.country}", style = MaterialTheme.typography.bodySmall, color = Color.Gray)
                Spacer(modifier = Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("★ ${hotel.starRating}", color = Color(0xFFFFB300), fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("${hotel.guestScore} / 10", style = MaterialTheme.typography.labelSmall)
                }
            }
            
            Column(horizontalAlignment = Alignment.End) {
                Text("from", style = MaterialTheme.typography.labelSmall)
                Text("$${hotel.startingPricePerNight.toInt()}", fontWeight = FontWeight.Bold, color = CoralBrand, fontSize = 18.sp)
                Text("/night", style = MaterialTheme.typography.labelSmall)
            }
        }
    }
}

@Suppress("UNCHECKED_CAST")
class BookingViewModelFactory : androidx.lifecycle.ViewModelProvider.Factory {
    override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
        return BookingViewModel(MockTravelRepository()) as T
    }
}
