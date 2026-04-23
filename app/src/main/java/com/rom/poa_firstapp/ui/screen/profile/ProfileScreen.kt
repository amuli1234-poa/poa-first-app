package com.rom.poa_firstapp.ui.screen.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.rom.poa_firstapp.ui.theme.tertiaryColor

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DriverProfileScreen(navController: NavHostController) {
    var name by remember { mutableStateOf("John Doe") }
    var email by remember { mutableStateOf("john.doe@example.com") }
    var phone by remember { mutableStateOf("+254 712 345 678") }
    
    var carModel by remember { mutableStateOf("") }
    var plateNumber by remember { mutableStateOf("") }
    var carColor by remember { mutableStateOf("") }
    var licenseNumber by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Driver Profile") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { /* Save */ }) {
                        Icon(Icons.Default.Check, tint = tertiaryColor, contentDescription = "Save")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ProfileImageSection()

            Spacer(modifier = Modifier.height(32.dp))

            ProfileSectionTitle("Personal Information")
            ProfileTextField(value = name, onValueChange = { name = it }, label = "Full Name", icon = Icons.Default.Person)
            ProfileTextField(value = email, onValueChange = { email = it }, label = "Email Address", icon = Icons.Default.Email)
            ProfileTextField(value = phone, onValueChange = { phone = it }, label = "Phone Number", icon = Icons.Default.Phone)

            Spacer(modifier = Modifier.height(32.dp))

            ProfileSectionTitle("Vehicle Information")
            ProfileTextField(value = carModel, onValueChange = { carModel = it }, label = "Car Model", icon = Icons.Default.Info)
            ProfileTextField(value = plateNumber, onValueChange = { plateNumber = it }, label = "Plate Number", icon = Icons.AutoMirrored.Filled.List)
            ProfileTextField(value = carColor, onValueChange = { carColor = it }, label = "Car Color", icon = Icons.Default.Info)
            ProfileTextField(value = licenseNumber, onValueChange = { licenseNumber = it }, label = "Driving License Number", icon = Icons.Default.Lock)

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = { /* Update */ },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = tertiaryColor)
            ) {
                Text("Save Driver Details", fontWeight = FontWeight.Bold)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PassengerProfileScreen(navController: NavHostController) {
    var name by remember { mutableStateOf("Jane Doe") }
    var email by remember { mutableStateOf("jane.doe@example.com") }
    var phone by remember { mutableStateOf("+254 700 111 222") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Passenger Profile") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { /* Save */ }) {
                        Icon(Icons.Default.Check, tint = tertiaryColor, contentDescription = "Save")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ProfileImageSection()

            Spacer(modifier = Modifier.height(32.dp))

            ProfileSectionTitle("Personal Information")
            ProfileTextField(value = name, onValueChange = { name = it }, label = "Full Name", icon = Icons.Default.Person)
            ProfileTextField(value = email, onValueChange = { email = it }, label = "Email Address", icon = Icons.Default.Email)
            ProfileTextField(value = phone, onValueChange = { phone = it }, label = "Phone Number", icon = Icons.Default.Phone)

            Spacer(modifier = Modifier.height(40.dp))

            Button(
                onClick = { /* Update */ },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = tertiaryColor)
            ) {
                Text("Save Profile", fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun ProfileImageSection() {
    Box(
        modifier = Modifier
            .size(100.dp)
            .clip(CircleShape)
            .background(tertiaryColor.copy(alpha = 0.1f)),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            Icons.Default.Person,
            contentDescription = null,
            modifier = Modifier.size(60.dp),
            tint = tertiaryColor
        )
        Box(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .size(30.dp)
                .background(tertiaryColor, CircleShape)
                .padding(4.dp)
        ) {
            Icon(Icons.Default.Edit, contentDescription = null, tint = Color.White)
        }
    }
}

@Composable
fun ProfileSectionTitle(title: String) {
    Text(
        text = title,
        modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
        style = MaterialTheme.typography.titleMedium.copy(
            fontWeight = FontWeight.Bold,
            color = Color.DarkGray
        )
    )
}

@Composable
fun ProfileTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    icon: ImageVector
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        leadingIcon = { Icon(icon, contentDescription = null, tint = tertiaryColor) },
        modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
        shape = RoundedCornerShape(12.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = tertiaryColor,
            focusedLabelColor = tertiaryColor
        )
    )
}
