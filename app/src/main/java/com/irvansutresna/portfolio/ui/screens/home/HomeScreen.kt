package com.irvansutresna.portfolio.ui.screens.home

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Apps
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.CloudDownload
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.RocketLaunch
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.irvansutresna.portfolio.data.model.Portfolio
import com.irvansutresna.portfolio.data.model.Project
import com.irvansutresna.portfolio.data.model.StatHighlight
import com.irvansutresna.portfolio.ui.components.AnimatedEntrance
import com.irvansutresna.portfolio.ui.components.InitialsAvatar
import com.irvansutresna.portfolio.ui.components.MetaBadge
import com.irvansutresna.portfolio.ui.components.PortfolioCard
import com.irvansutresna.portfolio.ui.components.ProjectDetailBottomSheet
import com.irvansutresna.portfolio.ui.components.PulsingStatusBadge
import com.irvansutresna.portfolio.ui.components.SectionHeader
import com.irvansutresna.portfolio.ui.components.SkillLevelBar
import com.irvansutresna.portfolio.ui.components.StatCard
import com.irvansutresna.portfolio.ui.components.TechStackRow
import com.irvansutresna.portfolio.ui.components.bouncyClick
import com.irvansutresna.portfolio.ui.components.getProficiencyLabel
import com.irvansutresna.portfolio.ui.components.projectCategoryIcon
import com.irvansutresna.portfolio.ui.theme.Cyan40
import com.irvansutresna.portfolio.ui.theme.Indigo40
import com.irvansutresna.portfolio.ui.theme.PrimaryGradient
import com.irvansutresna.portfolio.ui.theme.VibrantGradient

/**
 * Layar beranda: Hero Profil dinamis, Statistik animasi, Ringkasan interaktif,
 * Skill Utama, dan Proyek Unggulan dengan detail modal bottom sheet.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    portfolio: Portfolio,
    onOpenUrl: (String) -> Unit,
    onNavigateToProjects: () -> Unit,
    onNavigateToSkills: () -> Unit,
    onNavigateToProfile: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var selectedProject by remember { mutableStateOf<Project?>(null) }

    if (selectedProject != null) {
        ProjectDetailBottomSheet(
            project = selectedProject!!,
            onDismissRequest = { selectedProject = null },
            onLinkClick = onOpenUrl,
        )
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(top = 8.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp),
    ) {
        item {
            AnimatedEntrance(index = 0) {
                HeroHeader(
                    portfolio = portfolio,
                    onContactClick = onNavigateToProfile,
                    onExploreProjectsClick = onNavigateToProjects,
                )
            }
        }

        item {
            AnimatedEntrance(index = 1) {
                Column(Modifier.padding(horizontal = 16.dp)) {
                    SectionHeader(
                        title = "Statistik Utama",
                        subtitle = "Pencapaian profesional secara sepintas",
                        icon = Icons.Default.Star,
                    )
                    Spacer(Modifier.height(14.dp))
                    StatsGrid(stats = portfolio.stats)
                }
            }
        }

        item {
            AnimatedEntrance(index = 2) {
                AboutSection(summary = portfolio.profile.summary)
            }
        }

        item {
            AnimatedEntrance(index = 3) {
                Column {
                    SectionHeader(
                        title = "Skill Utama",
                        subtitle = "Teknologi yang paling dikuasai",
                        icon = Icons.Default.Build,
                        modifier = Modifier.padding(horizontal = 16.dp),
                        trailing = {
                            TextButton(onClick = onNavigateToSkills) {
                                Text("Semua", fontWeight = FontWeight.SemiBold)
                                Spacer(Modifier.width(4.dp))
                                Icon(
                                    Icons.AutoMirrored.Filled.ArrowForward,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp),
                                )
                            }
                        },
                    )
                    Spacer(Modifier.height(12.dp))
                    val highlightedSkills = remember(portfolio.skillCategories) {
                        portfolio.skillCategories
                            .flatMap { it.skills }
                            .sortedByDescending { it.level }
                            .take(6)
                    }
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        items(highlightedSkills, key = { it.name }) { skill ->
                            Surface(
                                modifier = Modifier.bouncyClick(onClick = onNavigateToSkills),
                                shape = RoundedCornerShape(18.dp),
                                color = MaterialTheme.colorScheme.surface,
                                border = BorderStroke(
                                    1.dp,
                                    MaterialTheme.colorScheme.outline.copy(alpha = 0.14f),
                                ),
                                tonalElevation = 2.dp,
                                shadowElevation = 1.dp,
                            ) {
                                Column(
                                    modifier = Modifier
                                        .width(168.dp)
                                        .padding(14.dp),
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically,
                                    ) {
                                        MetaBadge(
                                            text = getProficiencyLabel(skill.level),
                                            containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
                                            contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                        )
                                        Text(
                                            text = "${skill.level}%",
                                            style = MaterialTheme.typography.labelMedium,
                                            fontWeight = FontWeight.ExtraBold,
                                            color = MaterialTheme.colorScheme.primary,
                                        )
                                    }
                                    Spacer(Modifier.height(10.dp))
                                    Text(
                                        text = skill.name,
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                    )
                                    Spacer(Modifier.height(2.dp))
                                    Text(
                                        text = "${skill.yearsUsed} thn pengalaman",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                    Spacer(Modifier.height(10.dp))
                                    SkillLevelBar(level = skill.level, height = 6.dp)
                                }
                            }
                        }
                    }
                }
            }
        }

        item {
            AnimatedEntrance(index = 4) {
                Column(Modifier.padding(horizontal = 16.dp)) {
                    SectionHeader(
                        title = "Proyek Unggulan",
                        subtitle = "Ketuk kartu untuk melihat detail lengkap",
                        icon = Icons.Default.RocketLaunch,
                    )
                }
            }
        }

        items(portfolio.projects.take(2), key = { it.name }) { project ->
            FeaturedProjectCard(
                project = project,
                onClick = { selectedProject = project },
                modifier = Modifier.padding(horizontal = 16.dp),
            )
        }

        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                contentAlignment = Alignment.Center,
            ) {
                OutlinedButton(
                    onClick = onNavigateToProjects,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text("Lihat Semua Proyek", fontWeight = FontWeight.SemiBold)
                    Spacer(Modifier.width(8.dp))
                    Icon(
                        Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp),
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun HeroHeader(
    portfolio: Portfolio,
    onContactClick: () -> Unit,
    onExploreProjectsClick: () -> Unit,
) {
    val transition = rememberInfiniteTransition(label = "heroMesh")
    val orbShift by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 5500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "orbShift",
    )

    val primaryGlow = MaterialTheme.colorScheme.primary
    val secondaryGlow = MaterialTheme.colorScheme.secondary

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp),
        shape = RoundedCornerShape(28.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(
            width = 1.dp,
            brush = Brush.linearGradient(
                listOf(
                    primaryGlow.copy(alpha = 0.35f),
                    secondaryGlow.copy(alpha = 0.25f),
                    MaterialTheme.colorScheme.outline.copy(alpha = 0.12f),
                ),
            ),
        ),
        tonalElevation = 4.dp,
        shadowElevation = 4.dp,
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            // Ambient animated mesh glow
            Canvas(
                modifier = Modifier
                    .matchParentSize(),
            ) {
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            Indigo40.copy(alpha = 0.16f),
                            Color.Transparent,
                        ),
                        center = Offset(
                            x = size.width * (0.15f + 0.18f * orbShift),
                            y = size.height * (0.15f + 0.1f * orbShift),
                        ),
                        radius = size.width * 0.65f,
                    ),
                    radius = size.width * 0.65f,
                    center = Offset(
                        x = size.width * (0.15f + 0.18f * orbShift),
                        y = size.height * (0.15f + 0.1f * orbShift),
                    ),
                )
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            Cyan40.copy(alpha = 0.14f),
                            Color.Transparent,
                        ),
                        center = Offset(
                            x = size.width * (0.88f - 0.18f * orbShift),
                            y = size.height * (0.78f - 0.14f * orbShift),
                        ),
                        radius = size.width * 0.55f,
                    ),
                    radius = size.width * 0.55f,
                    center = Offset(
                        x = size.width * (0.88f - 0.18f * orbShift),
                        y = size.height * (0.78f - 0.14f * orbShift),
                    ),
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 22.dp, vertical = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                PulsingStatusBadge(text = portfolio.profile.availability)
                Spacer(Modifier.height(18.dp))

                InitialsAvatar(
                    initials = portfolio.profile.initials,
                    size = 94.dp,
                    showStatusDot = true,
                )
                Spacer(Modifier.height(16.dp))
                Text(
                    text = portfolio.profile.fullName,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center,
                )
                Spacer(Modifier.height(6.dp))
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(PrimaryGradient)
                        .padding(horizontal = 14.dp, vertical = 6.dp),
                ) {
                    Text(
                        text = portfolio.profile.role,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                    )
                }
                Spacer(Modifier.height(12.dp))
                Text(
                    text = portfolio.profile.tagline,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                )
                Spacer(Modifier.height(16.dp))
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    MetaBadge(
                        text = portfolio.profile.location,
                        icon = Icons.Default.LocationOn,
                        containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f),
                    )
                    MetaBadge(
                        text = "${portfolio.profile.yearsOfExperience}+ Tahun Pengalaman",
                        icon = Icons.Default.Work,
                        containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f),
                    )
                }
                Spacer(Modifier.height(20.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Button(
                        onClick = onContactClick,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(14.dp),
                    ) {
                        Icon(Icons.Default.Email, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text("Kontak", fontWeight = FontWeight.Bold)
                    }
                    OutlinedButton(
                        onClick = onExploreProjectsClick,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(14.dp),
                    ) {
                        Icon(Icons.Default.RocketLaunch, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text("Proyek", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
private fun AboutSection(summary: String) {
    var expanded by remember { mutableStateOf(false) }

    Column(Modifier.padding(horizontal = 16.dp)) {
        SectionHeader(
            title = "Tentang Saya",
            subtitle = "Filosofi & latar belakang kerja",
            icon = Icons.Default.Person,
        )
        Spacer(Modifier.height(14.dp))
        PortfolioCard(onClick = { expanded = !expanded }) {
            Column(
                modifier = Modifier
                    .padding(18.dp)
                    .animateContentSize(),
            ) {
                Text(
                    text = summary,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = if (expanded) Int.MAX_VALUE else 4,
                    overflow = TextOverflow.Ellipsis,
                )
                Spacer(Modifier.height(10.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = if (expanded) "Ringkas" else "Baca selengkapnya",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.primary,
                    )
                    Spacer(Modifier.width(4.dp))
                    Icon(
                        imageVector = if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(18.dp),
                    )
                }
            }
        }
    }
}

@Composable
private fun StatsGrid(
    stats: List<StatHighlight>,
    modifier: Modifier = Modifier,
) {
    val statIcons = listOf(
        Icons.Default.Work,
        Icons.Default.RocketLaunch,
        Icons.Default.Apps,
        Icons.Default.CloudDownload,
    )

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            stats.take(2).forEachIndexed { index, stat ->
                StatCard(
                    value = stat.value,
                    label = stat.label,
                    icon = statIcons.getOrElse(index) { Icons.Default.Star },
                    modifier = Modifier.weight(1f),
                )
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            stats.drop(2).take(2).forEachIndexed { index, stat ->
                StatCard(
                    value = stat.value,
                    label = stat.label,
                    icon = statIcons.getOrElse(index + 2) { Icons.Default.Star },
                    modifier = Modifier.weight(1f),
                )
            }
        }
    }
}

@Composable
private fun FeaturedProjectCard(
    project: Project,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    PortfolioCard(
        modifier = modifier,
        onClick = onClick,
    ) {
        Column(Modifier.padding(18.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(VibrantGradient),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = projectCategoryIcon(project.category),
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(22.dp),
                    )
                }
                Column(Modifier.weight(1f)) {
                    Text(
                        text = project.name,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                    )
                    Text(
                        text = project.tagline,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                MetaBadge(text = project.year)
            }

            Spacer(Modifier.height(12.dp))

            Text(
                text = project.description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis,
            )

            Spacer(Modifier.height(14.dp))

            TechStackRow(techStack = project.techStack)

            Spacer(Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                MetaBadge(
                    text = project.category.label,
                    containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                    contentColor = MaterialTheme.colorScheme.onTertiaryContainer,
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Text(
                        text = "Detail",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary,
                    )
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(14.dp),
                    )
                }
            }
        }
    }
}
