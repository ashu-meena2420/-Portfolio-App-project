package com.example.ashuportfolio.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.ashuportfolio.ui.components.AnimatedCard
import com.example.ashuportfolio.ui.components.PrimaryButton
import com.example.ashuportfolio.ui.components.SecondaryButton
import kotlinx.coroutines.delay

@Composable
fun HomeScreen() {
    val scrollState = rememberScrollState()

    val avatarGradient = Brush.linearGradient(
        colors = listOf(
            MaterialTheme.colorScheme.primary.copy(alpha = 0.2f),
            MaterialTheme.colorScheme.tertiary.copy(alpha = 0.4f)
        )
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(32.dp))
        
        // Lottie Animation Profile (Using a free developer animation URL)
        val composition by com.airbnb.lottie.compose.rememberLottieComposition(
            com.airbnb.lottie.compose.LottieCompositionSpec.Url("https://assets-v2.lottiefiles.com/a/9e3a6a90-1175-11ee-85db-fb366f44d9f6/mZlZ0R1R1V.json")
        )
        val progress by com.airbnb.lottie.compose.animateLottieCompositionAsState(
            composition,
            iterations = com.airbnb.lottie.compose.LottieConstants.IterateForever
        )

        Box(
            modifier = Modifier
                .size(160.dp)
                .clip(CircleShape)
                .background(avatarGradient),
            contentAlignment = Alignment.Center
        ) {
            com.airbnb.lottie.compose.LottieAnimation(
                composition = composition,
                progress = { progress },
                modifier = Modifier.size(140.dp)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        val nameGradient = Brush.linearGradient(
            colors = listOf(MaterialTheme.colorScheme.primary, MaterialTheme.colorScheme.tertiary)
        )

        Text(
            text = "Hi, I'm Ashu Meena \uD83D\uDC4B",
            style = TextStyle(
                brush = nameGradient,
                fontSize = MaterialTheme.typography.displayMedium.fontSize,
                fontFamily = MaterialTheme.typography.displayMedium.fontFamily
            ),
            fontWeight = FontWeight.ExtraBold,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "B.Tech Computer Science Student",
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
        )

        Spacer(modifier = Modifier.height(16.dp))

        AnimatedTypingText()

        Spacer(modifier = Modifier.height(40.dp))

        val context = androidx.compose.ui.platform.LocalContext.current

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            PrimaryButton(
                text = "Contact Me",
                onClick = { 
                    val intent = android.content.Intent(android.content.Intent.ACTION_SENDTO).apply {
                        data = android.net.Uri.parse("mailto:ashu.meena@example.com")
                    }
                    context.startActivity(intent)
                },
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(16.dp))
            SecondaryButton(
                text = "Download Resume",
                onClick = { 
                    val request = android.app.DownloadManager.Request(android.net.Uri.parse("https://www.w3.org/WAI/ER/tests/xhtml/testfiles/resources/pdf/dummy.pdf"))
                    request.setTitle("Ashu_Meena_Resume.pdf")
                    request.setDescription("Downloading Resume")
                    request.setNotificationVisibility(android.app.DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
                    request.setDestinationInExternalPublicDir(android.os.Environment.DIRECTORY_DOWNLOADS, "Ashu_Meena_Resume.pdf")
                    val downloadManager = context.getSystemService(android.content.Context.DOWNLOAD_SERVICE) as android.app.DownloadManager
                    downloadManager.enqueue(request)
                },
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(48.dp))

        // Statistics Cards
        Row(modifier = Modifier.fillMaxWidth()) {
            StatCard(title = "Projects", value = "10+", icon = Icons.Default.Build, modifier = Modifier.weight(1f))
            Spacer(modifier = Modifier.width(16.dp))
            StatCard(title = "Certifications", value = "6+", icon = Icons.Default.Star, modifier = Modifier.weight(1f))
        }
        Spacer(modifier = Modifier.height(16.dp))
        Row(modifier = Modifier.fillMaxWidth()) {
            StatCard(title = "Internships", value = "1+", icon = Icons.Default.Person, modifier = Modifier.weight(1f))
            Spacer(modifier = Modifier.width(16.dp))
            StatCard(title = "Technologies", value = "15+", icon = Icons.Default.ThumbUp, modifier = Modifier.weight(1f))
        }
        
        Spacer(modifier = Modifier.height(32.dp))
    }
}

@OptIn(ExperimentalTextApi::class)
@Composable
fun AnimatedTypingText() {
    val titles = listOf(
        "Web Developer",
        "AI Enthusiast",
        "Problem Solver",
        "Future DevOps Engineer"
    )
    var currentTitleIndex by remember { mutableIntStateOf(0) }
    var displayedText by remember { mutableStateOf("") }
    var isDeleting by remember { mutableStateOf(false) }

    LaunchedEffect(currentTitleIndex, isDeleting) {
        val currentTitle = titles[currentTitleIndex]
        if (!isDeleting) {
            if (displayedText.length < currentTitle.length) {
                delay(100)
                displayedText = currentTitle.substring(0, displayedText.length + 1)
            } else {
                delay(2000)
                isDeleting = true
            }
        } else {
            if (displayedText.isNotEmpty()) {
                delay(50)
                displayedText = displayedText.substring(0, displayedText.length - 1)
            } else {
                isDeleting = false
                currentTitleIndex = (currentTitleIndex + 1) % titles.size
            }
        }
    }

    val textGradient = Brush.linearGradient(
        colors = listOf(
            MaterialTheme.colorScheme.primary,
            MaterialTheme.colorScheme.tertiary
        )
    )

    Text(
        text = "$displayedText|",
        style = TextStyle(
            brush = textGradient,
            fontSize = MaterialTheme.typography.titleLarge.fontSize,
            fontFamily = MaterialTheme.typography.titleLarge.fontFamily
        ),
        fontWeight = FontWeight.Bold,
        textAlign = TextAlign.Center
    )
}

@Composable
fun StatCard(title: String, value: String, icon: ImageVector, modifier: Modifier = Modifier) {
    AnimatedCard(modifier = modifier) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = MaterialTheme.colorScheme.tertiary,
                modifier = Modifier.size(28.dp)
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                textAlign = TextAlign.Center
            )
        }
    }
}
