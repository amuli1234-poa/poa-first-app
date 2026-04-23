package com.rom.poa_firstapp.ui.screen.driver

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.rom.poa_firstapp.ui.navigation.ROUTES
import com.rom.poa_firstapp.ui.theme.*

data class PostedRide(
    val id: String,
    val destination: String,
    val time: String,
    val price: String,
    val passengersCount: Int,
    val isFree: Boolean = false
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DriverHomeScreen(navController: NavHostController) {
    val mockRides = remember {
        listOf(
            PostedRide("1", "CBD - Nairobi", "10:30 AM", "Ksh 200", 2, isFree = false),
            PostedRide("2", "Westlands", "02:00 PM", "Free", 1, isFree = true),
            PostedRide("3", "Kilimani", "04:00 PM", "Ksh 150", 0, isFree = false)
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Column {
                        Text("Driver Dashboard", fontSize = 22.sp, fontWeight = FontWeight.ExtraBold, color = primaryColor)
                        Text("Manage your active rides", fontSize = 12.sp, color = TextGray)
                    }
                },
                actions = {
                    IconButton(onClick = { navController.navigate(ROUTES.DriverProfile.name) }) {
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
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { navController.navigate(ROUTES.PostRide.name) },
                containerColor = primaryColor,
                contentColor = Color.White,
                icon = { Icon(Icons.Default.Add, contentDescription = null) },
                text = { Text("Post a Ride", fontWeight = FontWeight.Bold) },
                shape = RoundedCornerShape(16.dp),
                elevation = FloatingActionButtonDefaults.elevation(defaultElevation = 0.dp)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(BackgroundGray)
                .padding(horizontal = 24.dp)
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            if (mockRides.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("No rides posted yet.", color = TextGray)
                }
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    contentPadding = PaddingValues(bottom = 100.dp)
                ) {
                    items(mockRides) { ride ->
                        DriverRideCard(ride)
                    }
                }
            }
        }
    }
}

@Composable
fun DriverRideCard(ride: PostedRide) {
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
                Surface(
                    color = if (ride.isFree) SuccessBg else primaryColor.copy(alpha = 0.1f),
                    shape = RoundedCornerShape(6.dp)
                ) {
                    Text(
                        text = if (ride.isFree) "COMMUNITY" else "PAID RIDE",
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (ride.isFree) SuccessGreen else primaryColor
                    )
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
                Text(text = ride.destination, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = TextDark)
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = "🕒", fontSize = 12.sp)
                Spacer(modifier = Modifier.width(6.dp))
                Text(text = "Departure: ${ride.time}", color = TextGray, fontSize = 14.sp)
            }
            
            HorizontalDivider(
                modifier = Modifier.padding(vertical = 16.dp), 
                thickness = 1.dp, 
                color = BackgroundGray
            )
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${ride.passengersCount} passengers interested",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextGray,
                    fontWeight = FontWeight.Medium
                )
                
                Text(
                    text = "View Details",
                    color = primaryColor,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
