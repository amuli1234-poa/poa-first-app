package com.rom.poa_firstapp.ui.screen.onboarding

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import coil3.compose.AsyncImage
import com.rom.poa_firstapp.ui.navigation.ROUTES
import kotlinx.coroutines.delay
import kotlinx.coroutines.yield

data class OnboardingItem(
    val imageUrl: String,
    val title: String,
    val description: String
)

@Composable
fun OnboardingScreen(navController: NavHostController, modifier: Modifier) {
    val onboardingItems = listOf(
        OnboardingItem(
            imageUrl = "https://images.pexels.com/photos/25749069/pexels-photo-25749069.jpeg",
            title = "Connect & Ride",
            description = "We connect pedestrians with private car owners so that they can travel together with an agreed amount."
        ),
        OnboardingItem(
            imageUrl = "https://images.pexels.com/photos/35440180/pexels-photo-35440180.jpeg",
            title = "Fair & Transparent",
            description = "Set your own price and find drivers who agree. No hidden fees, just simple ride sharing."
        ),
        OnboardingItem(
            imageUrl = "https://images.pexels.com/photos/12246946/pexels-photo-12246946.jpeg",
            title = "Safe Community",
            description = "Join a network of trusted car owners and travelers. Save costs and commute with ease."
        )
    )

    val pagerState = rememberPagerState(pageCount = { onboardingItems.size })

    // Auto-scroll logic: cycles through the pages every 5 seconds
    LaunchedEffect(Unit) {
        while (true) {
            yield()
            delay(5000)
            val nextPage = (pagerState.currentPage + 1) % onboardingItems.size
            pagerState.animateScrollToPage(nextPage)
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxSize()
        ) { page ->
            Box(modifier = Modifier.fillMaxSize()) {
                AsyncImage(
                    model = onboardingItems[page].imageUrl,
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
                
                // Overlay text on the image
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(bottom = 180.dp)
                        .padding(horizontal = 32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = onboardingItems[page].title,
                        style = MaterialTheme.typography.headlineLarge.copy(
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            shadow = Shadow(
                                color = Color.Black,
                                blurRadius = 8f
                            )
                        ),
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = onboardingItems[page].description,
                        style = MaterialTheme.typography.bodyLarge.copy(
                            color = Color.White,
                            shadow = Shadow(
                                color = Color.Black,
                                blurRadius = 4f
                            )
                        ),
                        textAlign = TextAlign.Center,
                        lineHeight = 24.sp
                    )
                }
            }
        }

        // Pager Indicators
        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 130.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            repeat(onboardingItems.size) { iteration ->
                val color = if (pagerState.currentPage == iteration) Color.White else Color.White.copy(alpha = 0.5f)
                Box(
                    modifier = Modifier
                        .padding(4.dp)
                        .clip(CircleShape)
                        .background(color)
                        .size(10.dp)
                )
            }
        }

        // Get Started Button
        Button(
            onClick = {navController.navigate(ROUTES.Login.name) },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 48.dp)
                .fillMaxWidth(0.8f)
        ) {
            Text(text = "Get Started")
        }
    }
}
