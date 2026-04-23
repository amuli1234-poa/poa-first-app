package com.rom.poa_firstapp.ui.screen.trip

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.rom.poa_firstapp.ui.navigation.ROUTES
import com.rom.poa_firstapp.ui.theme.*

@Composable
fun TripSummaryScreen(navController: NavHostController) {
    var rating by remember { mutableIntStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundGray)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(60.dp))

        Surface(
            shape = CircleShape,
            color = SuccessGreen.copy(alpha = 0.1f),
            modifier = Modifier.size(100.dp)
        ) {
            Icon(
                imageVector = Icons.Default.CheckCircle,
                contentDescription = null,
                tint = SuccessGreen,
                modifier = Modifier.padding(20.dp)
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "Trip Completed!",
            fontSize = 28.sp,
            fontWeight = FontWeight.ExtraBold,
            color = TextDark,
            letterSpacing = (-0.5).sp
        )

        Text(
            text = "Thank you for riding with us. Your payment has been processed.",
            textAlign = TextAlign.Center,
            color = TextGray,
            lineHeight = 22.sp,
            modifier = Modifier.padding(top = 12.dp, start = 16.dp, end = 16.dp)
        )

        Spacer(modifier = Modifier.height(48.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
        ) {
            Column(
                modifier = Modifier.padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Total Amount Paid", fontSize = 14.sp, color = TextGray, fontWeight = FontWeight.Medium)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Ksh 200.00", fontSize = 36.sp, fontWeight = FontWeight.ExtraBold, color = primaryColor)
            }
        }

        Spacer(modifier = Modifier.height(48.dp))

        Text(
            text = "How was your journey?",
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp,
            color = TextDark
        )
        
        Row(
            modifier = Modifier.padding(vertical = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            repeat(5) { index ->
                val isSelected = index < rating
                IconButton(
                    onClick = { rating = index + 1 },
                    modifier = Modifier.size(44.dp)
                ) {
                    Icon(
                        imageVector = if (isSelected) Icons.Default.Star else Icons.Outlined.Star,
                        contentDescription = null,
                        tint = if (isSelected) Color(0xFFFFC107) else Color.LightGray,
                        modifier = Modifier.size(32.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = { 
                navController.navigate(ROUTES.PassengerHome.name) {
                    popUpTo(ROUTES.PassengerHome.name) { inclusive = true }
                }
            },
            modifier = Modifier.fillMaxWidth().height(58.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = primaryColor)
        ) {
            Text("Back to Home", fontSize = 17.sp, fontWeight = FontWeight.Bold)
        }
        
        Spacer(modifier = Modifier.height(24.dp))
    }
}
