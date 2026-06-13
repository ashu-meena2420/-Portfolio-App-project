package com.example.ashuportfolio.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.ashuportfolio.data.PortfolioRepository
import com.example.ashuportfolio.ui.components.AnimatedCard
import com.example.ashuportfolio.ui.components.SectionHeader
import com.example.ashuportfolio.ui.components.SkillProgressBar

@Composable
fun SkillsScreen() {
    val scrollState = rememberScrollState()
    val repository = remember { PortfolioRepository() }
    val skills = repository.getSkills()
    
    val groupedSkills = skills.groupBy { it.category }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(16.dp)
    ) {
        SectionHeader("My Skills")

        groupedSkills.forEach { (category, skillsInCategory) ->
            Text(
                text = category,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(top = 16.dp, bottom = 8.dp)
            )
            
            AnimatedCard {
                Column {
                    skillsInCategory.forEach { skill ->
                        SkillProgressBar(
                            skillName = skill.name,
                            progress = skill.progress
                        )
                    }
                }
            }
        }
        
        Spacer(modifier = Modifier.height(32.dp))
    }
}
