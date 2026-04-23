package com.rom.poa_firstapp.ui.screen.chat

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.rom.poa_firstapp.ui.navigation.ROUTES
import com.rom.poa_firstapp.ui.theme.*
import kotlinx.coroutines.launch

data class ChatMessage(
    val sender: String,
    val message: String,
    val isMe: Boolean,
    val isOffer: Boolean = false
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatScreen(navController: NavHostController, isFreeRide: Boolean) {
    var messageText by remember { mutableStateOf("") }
    var showOfferDialog by remember { mutableStateOf(false) }
    var offerAmount by remember { mutableStateOf("") }
    val scrollState = rememberLazyListState()
    
    // Use the passed isFreeRide parameter
    val isFreeRideContext by remember { mutableStateOf(isFreeRide) } 
    var currentAgreedPrice by remember { mutableStateOf("Ksh 200") }
    
    val messages = remember {
        mutableStateListOf(
            ChatMessage("John", "Hello! I'm heading to Vihiga from Nairobi. Anyone interested?", false),
            ChatMessage("Me", "Hi! I'm interested. What's the arrangement?", true),
            if (isFreeRideContext) {
                ChatMessage("John", "I'm just looking for company on my way home.", false)
            } else {
                ChatMessage("John", "I'm looking for Ksh 200 for the fuel.", false)
            }
        )
    }

    // Scroll to bottom whenever a new message is added
    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) {
            scrollState.animateScrollToItem(messages.size - 1)
        }
    }

    if (showOfferDialog) {
        AlertDialog(
            onDismissRequest = { showOfferDialog = false },
            containerColor = Color.White,
            shape = RoundedCornerShape(24.dp),
            title = { Text("Make an Offer", fontWeight = FontWeight.Bold, color = TextDark) },
            text = {
                Column {
                    Text("Enter the price you're willing to pay for this ride.", color = TextGray)
                    Spacer(modifier = Modifier.height(20.dp))
                    OutlinedTextField(
                        value = offerAmount,
                        onValueChange = { offerAmount = it },
                        label = { Text("Your Price (Ksh)") },
                        prefix = { Text("Ksh ", color = primaryColor, fontWeight = FontWeight.Bold) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = primaryColor,
                            unfocusedBorderColor = Color.LightGray
                        )
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (offerAmount.isNotBlank()) {
                            messages.add(ChatMessage("Me", "Offered Ksh $offerAmount", true, isOffer = true))
                            currentAgreedPrice = "Ksh $offerAmount"
                            showOfferDialog = false
                            offerAmount = ""
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = primaryColor),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Send Offer", fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showOfferDialog = false }) {
                    Text("Cancel", color = TextGray)
                }
            }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Chat with John", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = TextDark)
                        Text(if (isFreeRideContext) "Community Ride" else "Paid Ride", fontSize = 12.sp, color = if (isFreeRideContext) SuccessGreen else primaryColor)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = TextDark)
                    }
                },
                actions = {
                    if (isFreeRideContext) {
                        Button(
                            onClick = { navController.navigate(ROUTES.TripActiveFree.name) },
                            colors = ButtonDefaults.buttonColors(containerColor = SuccessBg),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                            modifier = Modifier.padding(end = 8.dp),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Text("Join Free", color = SuccessGreen, fontWeight = FontWeight.ExtraBold, fontSize = 13.sp)
                        }
                    } else {
                        Button(
                            onClick = { navController.navigate(ROUTES.TripActive.name) },
                            colors = ButtonDefaults.buttonColors(containerColor = primaryColor.copy(alpha = 0.1f)),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                            modifier = Modifier.padding(end = 8.dp),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Text("Accept $currentAgreedPrice", color = primaryColor, fontWeight = FontWeight.ExtraBold, fontSize = 13.sp)
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(BackgroundGray)
        ) {
            LazyColumn(
                state = scrollState,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(top = 20.dp, bottom = 20.dp)
            ) {
                items(messages) { msg ->
                    ChatBubble(msg)
                }
            }

            Surface(
                color = Color.White,
                shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
                shadowElevation = 20.dp
            ) {
                Row(
                    modifier = Modifier
                        .windowInsetsPadding(WindowInsets.navigationBars)
                        .windowInsetsPadding(WindowInsets.ime)
                        .padding(horizontal = 16.dp, vertical = 16.dp)
                        .fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (!isFreeRideContext) {
                        IconButton(
                            onClick = { showOfferDialog = true },
                            modifier = Modifier.size(48.dp)
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = primaryColor.copy(alpha = 0.1f),
                                modifier = Modifier.fillMaxSize()
                            ) {
                                Icon(
                                    Icons.Default.ShoppingCart, 
                                    contentDescription = "Offer Price", 
                                    tint = primaryColor,
                                    modifier = Modifier.padding(12.dp)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                    }

                    OutlinedTextField(
                        value = messageText,
                        onValueChange = { messageText = it },
                        placeholder = { Text("Type a message...", fontSize = 15.sp, color = TextGray) },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(24.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color.Transparent,
                            unfocusedBorderColor = Color.Transparent,
                            focusedContainerColor = BackgroundGray,
                            unfocusedContainerColor = BackgroundGray
                        ),
                        maxLines = 4,
                        singleLine = false
                    )

                    Spacer(modifier = Modifier.width(12.dp))

                    FloatingActionButton(
                        onClick = {
                            if (messageText.isNotBlank()) {
                                messages.add(ChatMessage("Me", messageText, true))
                                messageText = ""
                            }
                        },
                        containerColor = primaryColor,
                        contentColor = Color.White,
                        shape = CircleShape,
                        modifier = Modifier.size(48.dp),
                        elevation = FloatingActionButtonDefaults.elevation(0.dp, 0.dp)
                    ) {
                        Icon(Icons.AutoMirrored.Filled.Send, contentDescription = "Send", modifier = Modifier.size(20.dp))
                    }
                }
            }
        }
    }
}

@Composable
fun ChatBubble(message: ChatMessage) {
    val bubbleColor = if (message.isOffer) {
        Color(0xFFFFECB3)
    } else if (message.isMe) {
        primaryColor
    } else {
        Color.White
    }

    val textColor = if (message.isOffer) {
        Color(0xFF827717)
    } else if (message.isMe) {
        Color.White
    } else {
        TextDark
    }

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = if (message.isMe) Alignment.End else Alignment.Start
    ) {
        Surface(
            color = bubbleColor,
            shape = RoundedCornerShape(
                topStart = 20.dp,
                topEnd = 20.dp,
                bottomStart = if (message.isMe) 20.dp else 4.dp,
                bottomEnd = if (message.isMe) 4.dp else 20.dp
            ),
            shadowElevation = if (message.isMe) 0.dp else 1.dp
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (message.isOffer) {
                    Icon(Icons.Default.ShoppingCart, contentDescription = null, tint = textColor, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                }
                Text(
                    text = message.message,
                    color = textColor,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
        Text(
            text = if (message.isMe) "10:45 AM" else message.sender,
            fontSize = 11.sp,
            color = TextGray,
            modifier = Modifier.padding(top = 4.dp, start = 8.dp, end = 8.dp)
        )
    }
}
