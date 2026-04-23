package com.rom.poa_firstapp.ui.screen.passenger

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.rom.poa_firstapp.ui.navigation.ROUTES
import com.rom.poa_firstapp.ui.theme.tertiaryColor

data class AvailableRide(
    val id: String,
    val driverName: String,
    val destination: String,
    val description: String,
    val time: String,
    val price: String,
    val seatsLeft: Int,
    val isFree: Boolean = false
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PassengerHomeScreen(navController: NavHostController) {
    var searchQuery by remember { mutableStateOf("") }
    
    val availableRides = remember {
        listOf(
            AvailableRide(
                "1", "John Doe", "Nairobi to Vihiga",
                "Traveling home for the weekend, anyone interested in sharing the ride?",
                "10:30 AM", "Ksh 200", 2, isFree = false
            ),
            AvailableRide(
                "2", "Jane Smith", "Westlands to CBD",
                "Daily commute, usually have space for two more.",
                "08:00 AM", "Free", 3, isFree = true
            ),
            AvailableRide(
                "3", "Mike Ross", "Kilimani to Airport",
                "Heading to the airport, can pick anyone on the way.",
                "04:15 PM", "Ksh 150", 1, isFree = false
            )
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Column {
                        Text("Community Ride", fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = tertiaryColor)
                        Text("Welcome back, Rider", fontSize = 12.sp, color = Color.Gray)
                    }
                },
                actions = {
                    IconButton(onClick = { /* Notifications */ }) {
                        Icon(Icons.Default.Notifications, contentDescription = null, tint = Color.Gray)
                    }
                    IconButton(onClick = { navController.navigate(ROUTES.PassengerProfile.name) }) {
                        Surface(
                            shape = CircleShape,
                            modifier = Modifier.size(32.dp),
                            color = tertiaryColor.copy(alpha = 0.1f)
                        ) {
                            Icon(Icons.Default.Person, contentDescription = "Profile", tint = tertiaryColor, modifier = Modifier.padding(4.dp))
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(Color(0xFFF8F9FA))
        ) {
            // Search Bar Area
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 16.dp)
            ) {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("Where are you going?", fontSize = 14.sp) },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = tertiaryColor) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = tertiaryColor,
                        unfocusedBorderColor = Color.Transparent,
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White
                    ),
                    singleLine = true
                )
            }

            Text(
                text = "Available Rides Nearby",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp)
            )

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(start = 24.dp, end = 24.dp, bottom = 24.dp)
            ) {
                items(availableRides) { ride ->
                    PassengerRideCard(ride, onInterestedClick = {
                        navController.navigate(ROUTES.Chat.name)
                    })
                }
            }
        }
    }
}

@Composable
fun PassengerRideCard(ride: AvailableRide, onInterestedClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        shape = CircleShape,
                        modifier = Modifier.size(40.dp),
                        color = Color(0xFFF1F3F4)
                    ) {
                        Icon(Icons.Default.Person, contentDescription = null, modifier = Modifier.padding(8.dp), tint = Color.Gray)
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(text = ride.driverName, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        Surface(
                            color = if (ride.isFree) Color(0xFFE8F5E9) else Color(0xFFE3F2FD),
                            shape = RoundedCornerShape(4.dp)
                        ) {
                            Text(
                                text = if (ride.isFree) "FREE" else "PAID",
                                modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp),
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (ride.isFree) Color(0xFF2E7D32) else Color(0xFF1976D2)
                            )
                        }
                    }
                }
                Text(text = ride.price, color = tertiaryColor, fontWeight = FontWeight.ExtraBold, fontSize = 18.sp)
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.LocationOn, contentDescription = null, tint = tertiaryColor, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = ride.destination, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
            }

            if (ride.description.isNotEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = ride.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.DarkGray,
                    lineHeight = 18.sp
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = "🕒", fontSize = 12.sp)
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = ride.time, style = MaterialTheme.typography.bodySmall, color = Color.Gray)
                }
                
                Surface(
                    color = if (ride.seatsLeft > 1) Color(0xFFE8F5E9) else Color(0xFFFFEBEE),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = "${ride.seatsLeft} seats left",
                        style = MaterialTheme.typography.bodySmall,
                        color = if (ride.seatsLeft > 1) Color(0xFF2E7D32) else Color(0xFFC62828),
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = onInterestedClick,
                modifier = Modifier.fillMaxWidth().height(48.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = tertiaryColor)
            ) {
                Text("Join Ride", fontWeight = FontWeight.Bold)
            }
        }
    }
}
