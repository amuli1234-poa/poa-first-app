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
import com.rom.poa_firstapp.ui.theme.*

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
                        Text("Community Ride", fontSize = 22.sp, fontWeight = FontWeight.ExtraBold, color = primaryColor)
                        Text("Welcome back, Rider", fontSize = 12.sp, color = TextGray)
                    }
                },
                actions = {
                    IconButton(onClick = { /* Notifications */ }) {
                        Icon(Icons.Default.Notifications, contentDescription = null, tint = TextGray)
                    }
                    IconButton(onClick = { navController.navigate(ROUTES.PassengerProfile.name) }) {
                        Surface(
                            shape = CircleShape,
                            modifier = Modifier.size(36.dp),
                            color = primaryColor.copy(alpha = 0.1f)
                        ) {
                            Icon(Icons.Default.Person, contentDescription = "Profile", tint = primaryColor, modifier = Modifier.padding(6.dp))
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = BackgroundGray)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(BackgroundGray)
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
                    placeholder = { Text("Where are you going?", fontSize = 14.sp, color = TextGray) },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = primaryColor) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = primaryColor,
                        unfocusedBorderColor = Color.Transparent,
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White
                    ),
                    singleLine = true
                )
            }

            Text(
                text = "Available Rides Nearby",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = TextDark
                ),
                modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp)
            )

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(start = 24.dp, end = 24.dp, bottom = 24.dp)
            ) {
                items(availableRides) { ride ->
                    PassengerRideCard(ride, onInterestedClick = {
                        navController.navigate("${ROUTES.Chat.name}/${ride.isFree}")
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
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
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
                        modifier = Modifier.size(44.dp),
                        color = BackgroundGray
                    ) {
                        Icon(Icons.Default.Person, contentDescription = null, modifier = Modifier.padding(10.dp), tint = TextGray)
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(text = ride.driverName, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = TextDark)
                        Surface(
                            color = if (ride.isFree) SuccessBg else secondaryColor.copy(alpha = 0.1f),
                            shape = RoundedCornerShape(6.dp)
                        ) {
                            Text(
                                text = if (ride.isFree) "COMMUNITY" else "PAID RIDE",
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (ride.isFree) SuccessGreen else primaryColor
                            )
                        }
                    }
                }
                Text(
                    text = if (ride.isFree) "Free" else ride.price,
                    color = if (ride.isFree) SuccessGreen else primaryColor,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 18.sp
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.LocationOn, contentDescription = null, tint = primaryColor, modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = ride.destination, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = TextDark)
            }

            if (ride.description.isNotEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = ride.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = TextGray,
                    lineHeight = 20.sp
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = "🕒", fontSize = 12.sp)
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = ride.time, style = MaterialTheme.typography.bodySmall, color = TextGray)
                }
                
                Surface(
                    color = if (ride.seatsLeft > 1) SuccessBg else Color(0xFFFFEBEE),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = "${ride.seatsLeft} seats left",
                        style = MaterialTheme.typography.bodySmall,
                        color = if (ride.seatsLeft > 1) SuccessGreen else Color(0xFFC62828),
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = onInterestedClick,
                modifier = Modifier.fillMaxWidth().height(52.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = primaryColor)
            ) {
                Text(
                    text = "Interested in Ride",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
            }
        }
    }
}
