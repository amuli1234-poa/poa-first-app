package com.rom.poa_firstapp.ui.screen.onboarding

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import coil3.compose.AsyncImage
import com.rom.poa_firstapp.ui.navigation.ROUTES
import com.rom.poa_firstapp.ui.theme.BackgroundGray
import com.rom.poa_firstapp.ui.theme.TextDark
import com.rom.poa_firstapp.ui.theme.primaryColor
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
            description = "Connecting pedestrians with private car owners for a smarter, community-driven commute."
        ),
        OnboardingItem(
            imageUrl = "https://images.pexels.com/photos/35440180/pexels-photo-35440180.jpeg",
            title = "Fair & Transparent",
            description = "Set your price, agree with drivers, and enjoy a hassle-free trip with no hidden costs."
        ),
        OnboardingItem(
            imageUrl = "https://images.pexels.com/photos/12246946/pexels-photo-12246946.jpeg",
            title = "Safe Community",
            description = "Travel with trusted car owners from your community. Safe, affordable, and easy."
        )
    )

    val pagerState = rememberPagerState(pageCount = { onboardingItems.size })

    LaunchedEffect(Unit) {
        while (true) {
            yield()
            delay(5000)
            val nextPage = (pagerState.currentPage + 1) % onboardingItems.size
            pagerState.animateScrollToPage(nextPage)
        }
    }

    Box(modifier = Modifier.fillMaxSize().background(BackgroundGray)) {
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
                
                // Gradient Overlay for readability
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.8f)),
                                startY = 400f
                            )
                        )
                )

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
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White,
                            letterSpacing = 1.sp
                        ),
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = onboardingItems[page].description,
                        style = MaterialTheme.typography.bodyLarge.copy(
                            color = Color.White.copy(alpha = 0.9f),
                            lineHeight = 26.sp
                        ),
                        textAlign = TextAlign.Center
                    )
                }
            }
        }

        // Improved Pager Indicators
        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 140.dp),
            horizontalArrangement = Arrangement.Center
        ) {
            repeat(onboardingItems.size) { iteration ->
                val isSelected = pagerState.currentPage == iteration
                Box(
                    modifier = Modifier
                        .padding(4.dp)
                        .clip(CircleShape)
                        .background(if (isSelected) Color.White else Color.White.copy(alpha = 0.3f))
                        .size(if (isSelected) 12.dp else 8.dp)
                )
            }
        }

        // Action Button
        Button(
            onClick = { navController.navigate(ROUTES.Login.name) },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 48.dp)
                .fillMaxWidth(0.85f)
                .height(56.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = primaryColor)
        ) {
            Text(
                text = "Get Started",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            )
        }
    }
}
