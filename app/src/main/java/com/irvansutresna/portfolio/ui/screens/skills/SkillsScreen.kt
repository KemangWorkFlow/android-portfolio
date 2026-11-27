package com.irvansutresna.portfolio.ui.screens.skills

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BugReport
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Storage
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.irvansutresna.portfolio.data.model.Skill
import com.irvansutresna.portfolio.data.model.SkillCategory
import com.irvansutresna.portfolio.ui.components.AnimatedEntrance
import com.irvansutresna.portfolio.ui.components.MetaBadge
import com.irvansutresna.portfolio.ui.components.PortfolioCard
import com.irvansutresna.portfolio.ui.components.SectionHeader
import com.irvansutresna.portfolio.ui.components.SkillLevelBar
import com.irvansutresna.portfolio.ui.components.bouncyClick
import com.irvansutresna.portfolio.ui.components.getProficiencyLabel
import com.irvansutresna.portfolio.ui.theme.PrimaryGradient
import com.irvansutresna.portfolio.ui.theme.VibrantGradient

/**
 * Layar skills: Ringkasan penguasaan, filter kategori interaktif, dan kartu skill animasi.
 */
@Composable
fun SkillsScreen(
    skillCategories: List<SkillCategory>,
    modifier: Modifier = Modifier,
) {
    val totalSkills = remember(skillCategories) { skillCategories.sumOf { it.skills.size } }
    val avgMastery = remember(skillCategories) {
        val all = skillCategories.flatMap { it.skills }
        if (all.isEmpty()) 0 else all.sumOf { it.level } / all.size
    }
    var selectedCategoryTitle by remember { mutableStateOf<String?>(null) }

    val visibleCategories = remember(skillCategories, selectedCategoryTitle) {
        if (selectedCategoryTitle == null) {
            skillCategories
        } else {
            skillCategories.filter { it.title == selectedCategoryTitle }
        }
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(top = 16.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
    ) {
        item {
            AnimatedEntrance(index = 0) {
                Column(Modifier.padding(horizontal = 16.dp)) {
                    SectionHeader(
                        title = "Technical Skills",
                        subtitle = "Keahlian & kompetensi teknis ($totalSkills skill)",
                        icon = Icons.Default.Code,
                    )
                    Spacer(Modifier.height(14.dp))
                    SkillsOverviewBanner(
                        totalSkills = totalSkills,
                        categoryCount = skillCategories.size,
                        avgMastery = avgMastery,
                    )
                }
            }
        }

        item {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                item {
                    FilterChip(
                        selected = selectedCategoryTitle == null,
                        onClick = { selectedCategoryTitle = null },
                        label = {
                            Text(
                                text = "Semua ($totalSkills)",
                                fontWeight = FontWeight.SemiBold,
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer,
                        ),
                    )
                }
                items(skillCategories, key = { it.title }) { category ->
                    FilterChip(
                        selected = selectedCategoryTitle == category.title,
                        onClick = {
                            selectedCategoryTitle = if (selectedCategoryTitle == category.title) {
                                null
                            } else {
                                category.title
                            }
                        },
                        label = {
                            Text("${category.title} (${category.skills.size})")
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer,
                        ),
                    )
                }
            }
        }

        items(visibleCategories, key = { it.title }) { category ->
            val categoryIndex = skillCategories.indexOfFirst { it.title == category.title }.coerceAtLeast(0)
            SkillCategoryCard(
                category = category,
                categoryIndex = categoryIndex,
                modifier = Modifier
                    .padding(horizontal = 16.dp)
                    .animateItem(),
            )
        }
    }
}

@Composable
private fun SkillsOverviewBanner(
    totalSkills: Int,
    categoryCount: Int,
    avgMastery: Int,
) {
    var targetAvg by remember { mutableIntStateOf(0) }
    LaunchedEffect(avgMastery) {
        targetAvg = avgMastery
    }
    val animatedAvg by animateIntAsState(
        targetValue = targetAvg,
        animationSpec = tween(durationMillis = 850, easing = FastOutSlowInEasing),
        label = "avgMastery",
    )

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(
            width = 1.dp,
            brush = Brush.horizontalGradient(
                listOf(
                    MaterialTheme.colorScheme.primary.copy(alpha = 0.25f),
                    MaterialTheme.colorScheme.secondary.copy(alpha = 0.2f),
                ),
            ),
        ),
        tonalElevation = 2.dp,
        shadowElevation = 2.dp,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            OverviewMetric(value = "$totalSkills", label = "Total Skill")
            OverviewMetric(value = "$categoryCount", label = "Bidang")
            OverviewMetric(value = "$animatedAvg%", label = "Rata-rata")
        }
    }
}

@Composable
private fun OverviewMetric(value: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = value,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.ExtraBold,
            color = MaterialTheme.colorScheme.primary,
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Composable
private fun SkillCategoryCard(
    category: SkillCategory,
    categoryIndex: Int,
    modifier: Modifier = Modifier,
) {
    var expanded by remember { mutableStateOf(true) }
    val chevronRotation by animateFloatAsState(
        targetValue = if (expanded) 180f else 0f,
        label = "skillChevron",
    )

    val categoryIcon: ImageVector = when (categoryIndex) {
        0 -> Icons.Default.Code
        1 -> Icons.Default.Palette
        2 -> Icons.Default.Storage
        3 -> Icons.Default.BugReport
        else -> Icons.Default.Build
    }

    PortfolioCard(modifier = modifier) {
        Column(
            modifier = Modifier
                .padding(18.dp)
                .animateContentSize(),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .bouncyClick { expanded = !expanded },
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Box(
                    modifier = Modifier
                        .size(42.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(VibrantGradient),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = categoryIcon,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(20.dp),
                    )
                }
                Column(Modifier.weight(1f)) {
                    Text(
                        text = category.title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                    )
                    Text(
                        text = "${category.skills.size} skill dikuasai",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                Icon(
                    imageVector = Icons.Default.ExpandMore,
                    contentDescription = if (expanded) "Tutup kategori" else "Buka kategori",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.rotate(chevronRotation),
                )
            }

            AnimatedVisibility(visible = expanded) {
                Column {
                    Spacer(Modifier.height(18.dp))
                    category.skills.forEachIndexed { index, skill ->
                        SkillRow(skill = skill)
                        if (index != category.skills.lastIndex) {
                            Spacer(Modifier.height(14.dp))
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SkillRow(
    skill: Skill,
    modifier: Modifier = Modifier,
) {
    val badgeContainer = when {
        skill.level >= 90 -> MaterialTheme.colorScheme.tertiaryContainer
        skill.level >= 80 -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f)
        else -> MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f)
    }
    val badgeContent = when {
        skill.level >= 90 -> MaterialTheme.colorScheme.onTertiaryContainer
        skill.level >= 80 -> MaterialTheme.colorScheme.onPrimaryContainer
        else -> MaterialTheme.colorScheme.onSecondaryContainer
    }

    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = skill.name,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f),
            )
            Spacer(Modifier.width(8.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                MetaBadge(
                    text = getProficiencyLabel(skill.level),
                    containerColor = badgeContainer,
                    contentColor = badgeContent,
                )
                MetaBadge(
                    text = "${skill.yearsUsed} thn",
                    containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f),
                )
                Text(
                    text = "${skill.level}%",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.primary,
                )
            }
        }
        Spacer(Modifier.height(8.dp))
        SkillLevelBar(level = skill.level, height = 7.dp)
    }
}
