package com.example.ashuportfolio.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ashuportfolio.ui.components.AnimatedCard
import com.example.ashuportfolio.ui.components.SectionHeader

@Composable
fun AboutScreen(
    onNavigateToCertifications: () -> Unit,
    onNavigateToExperience: () -> Unit
) {
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(16.dp)
    ) {
        SectionHeader("About Me")

        AnimatedCard {
            Text(
                text = "Hello, I am Ashu Meena, a B.Tech Computer Science student passionate about technology, software development, artificial intelligence, and cloud computing. I enjoy building innovative solutions that solve real-world problems and continuously learning new technologies.",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f),
                lineHeight = 24.sp
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        SectionHeader("Education")

        AnimatedCard {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text(
                        text = "B.Tech Computer Science Engineering",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "Present",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        SectionHeader("Journey")
        TimelineItem("Started B.Tech CSE")
        TimelineItem("IBM SkillsBuild Learning")
        TimelineItem("AI/ML Internship")
        TimelineItem("Web Development Projects")
        TimelineItem("DevOps Learning Journey", isLast = true)

        Spacer(modifier = Modifier.height(24.dp))

        SectionHeader("Achievements & More")
        
        ListItemCard(
            title = "View Certifications",
            icon = Icons.Default.Star,
            onClick = onNavigateToCertifications
        )
        
        Spacer(modifier = Modifier.height(12.dp))
        
        ListItemCard(
            title = "View Experience",
            icon = Icons.AutoMirrored.Filled.ArrowForward,
            onClick = onNavigateToExperience
        )

        Spacer(modifier = Modifier.height(32.dp))
    }
}

@Composable
fun TimelineItem(text: String, isLast: Boolean = false) {
    val lineGradient = Brush.verticalGradient(
        colors = listOf(
            MaterialTheme.colorScheme.primary,
            MaterialTheme.colorScheme.tertiary
        )
    )

    Row(modifier = Modifier.fillMaxWidth()) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
                modifier = Modifier
                    .size(16.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primary)
            )
            if (!isLast) {
                Box(
                    modifier = Modifier
                        .width(2.dp)
                        .height(32.dp)
                        .background(lineGradient)
                )
            }
        }
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = text,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.padding(bottom = if (isLast) 0.dp else 16.dp)
        )
    }
}

@Composable
fun ListItemCard(title: String, icon: ImageVector, onClick: () -> Unit) {
    AnimatedCard(onClick = onClick) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Medium
            )
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary
            )
        }
    }
}
