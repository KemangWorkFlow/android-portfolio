package com.irvansutresna.portfolio.ui.screens.profile

import androidx.compose.animation.animateColorAsState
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.OpenInNew
import androidx.compose.material.icons.filled.AlternateEmail
import androidx.compose.material.icons.filled.BrightnessAuto
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.ContactPage
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.WorkOutline
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.irvansutresna.portfolio.data.model.Certification
import com.irvansutresna.portfolio.data.model.Education
import com.irvansutresna.portfolio.data.model.Portfolio
import com.irvansutresna.portfolio.data.model.SocialLink
import com.irvansutresna.portfolio.ui.components.AnimatedEntrance
import com.irvansutresna.portfolio.ui.components.InitialsAvatar
import com.irvansutresna.portfolio.ui.components.MetaBadge
import com.irvansutresna.portfolio.ui.components.PortfolioCard
import com.irvansutresna.portfolio.ui.components.PulsingStatusBadge
import com.irvansutresna.portfolio.ui.components.SectionHeader
import com.irvansutresna.portfolio.ui.components.bouncyClick
import com.irvansutresna.portfolio.ui.theme.PrimaryGradient
import com.irvansutresna.portfolio.ui.theme.ThemeMode
import com.irvansutresna.portfolio.ui.theme.VibrantGradient

/**
 * Layar profil: Biodata lengkap, pengaturan tema segmented, kontak dengan copy-to-clipboard,
 * media sosial, pendidikan, dan sertifikasi.
 */
@Composable
fun ProfileScreen(
    portfolio: Portfolio,
    currentThemeMode: ThemeMode,
    onThemeModeSelected: (ThemeMode) -> Unit,
    onLinkClick: (SocialLink) -> Unit,
    onShowMessage: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val profile = portfolio.profile
    @Suppress("DEPRECATION")
    val clipboardManager = LocalClipboardManager.current

    fun copyToClipboard(label: String, value: String) {
        clipboardManager.setText(AnnotatedString(value))
        onShowMessage("$label disalin ke clipboard")
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp),
    ) {
        item {
            AnimatedEntrance(index = 0) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(26.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(
                        width = 1.dp,
                        brush = Brush.linearGradient(
                            listOf(
                                MaterialTheme.colorScheme.primary.copy(alpha = 0.28f),
                                MaterialTheme.colorScheme.secondary.copy(alpha = 0.2f),
                            ),
                        ),
                    ),
                    tonalElevation = 3.dp,
                    shadowElevation = 3.dp,
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        InitialsAvatar(
                            initials = profile.initials,
                            size = 96.dp,
                            showStatusDot = true,
                        )
                        Spacer(Modifier.height(14.dp))
                        Text(
                            text = profile.fullName,
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.ExtraBold,
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = profile.role,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.SemiBold,
                        )
                        Spacer(Modifier.height(12.dp))
                        PulsingStatusBadge(text = profile.availability)
                    }
                }
            }
        }

        item {
            AnimatedEntrance(index = 1) {
                Column {
                    SectionHeader(
                        title = "Tema Tampilan",
                        subtitle = "Pilih mode tampilan favorit Anda",
                        icon = Icons.Default.Palette,
                    )
                    Spacer(Modifier.height(12.dp))
                    ThemeSegmentedSelector(
                        currentThemeMode = currentThemeMode,
                        onThemeModeSelected = onThemeModeSelected,
                    )
                }
            }
        }

        item {
            AnimatedEntrance(index = 2) {
                Column {
                    SectionHeader(
                        title = "Informasi Kontak",
                        subtitle = "Ketuk untuk menghubungi atau salin info",
                        icon = Icons.Default.ContactPage,
                    )
                    Spacer(Modifier.height(12.dp))
                    ContactRow(
                        icon = Icons.Default.Email,
                        label = "Email",
                        value = profile.email,
                        onCopy = { copyToClipboard("Email", profile.email) },
                        onClick = {
                            onLinkClick(SocialLink("Email", profile.email, "mailto:${profile.email}"))
                        },
                    )
                    Spacer(Modifier.height(10.dp))
                    ContactRow(
                        icon = Icons.Default.Phone,
                        label = "Telepon / WhatsApp",
                        value = profile.phone,
                        onCopy = { copyToClipboard("Nomor telepon", profile.phone) },
                        onClick = {
                            onLinkClick(
                                SocialLink(
                                    "Phone",
                                    profile.phone,
                                    "tel:${profile.phone.filter { it.isDigit() || it == '+' }}",
                                ),
                            )
                        },
                    )
                    Spacer(Modifier.height(10.dp))
                    ContactRow(
                        icon = Icons.Default.LocationOn,
                        label = "Domisili",
                        value = profile.location,
                        onCopy = { copyToClipboard("Domisili", profile.location) },
                        onClick = null,
                    )
                }
            }
        }

        item {
            AnimatedEntrance(index = 3) {
                Column {
                    SectionHeader(
                        title = "Media Sosial & Platform",
                        subtitle = "Temukan portofolio & aktivitas di jaringan lain",
                        icon = Icons.Default.Share,
                    )
                    Spacer(Modifier.height(12.dp))
                    portfolio.socialLinks.forEachIndexed { index, link ->
                        SocialRow(link = link, onClick = { onLinkClick(link) })
                        if (index != portfolio.socialLinks.lastIndex) {
                            Spacer(Modifier.height(10.dp))
                        }
                    }
                }
            }
        }

        item {
            SectionHeader(
                title = "Pendidikan",
                subtitle = "Latar belakang akademik & formal",
                icon = Icons.Default.School,
            )
        }

        items(portfolio.educations) { education ->
            EducationCard(education)
        }

        item {
            SectionHeader(
                title = "Sertifikasi",
                subtitle = "Lisensi & sertifikat kompetensi profesional",
                icon = Icons.Default.Verified,
            )
        }

        items(portfolio.certifications) { certification ->
            CertificationCard(certification)
        }
    }
}

@Composable
private fun ThemeSegmentedSelector(
    currentThemeMode: ThemeMode,
    onThemeModeSelected: (ThemeMode) -> Unit,
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.14f)),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(6.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            ThemeMode.entries.forEach { mode ->
                val isSelected = mode == currentThemeMode
                val modeIcon = when (mode) {
                    ThemeMode.SYSTEM -> Icons.Default.BrightnessAuto
                    ThemeMode.LIGHT -> Icons.Default.LightMode
                    ThemeMode.DARK -> Icons.Default.DarkMode
                }
                val containerColor by animateColorAsState(
                    targetValue = if (isSelected) {
                        MaterialTheme.colorScheme.primary
                    } else {
                        Color.Transparent
                    },
                    animationSpec = tween(250),
                    label = "themeSegmentBg",
                )
                val contentColor by animateColorAsState(
                    targetValue = if (isSelected) {
                        MaterialTheme.colorScheme.onPrimary
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    },
                    animationSpec = tween(250),
                    label = "themeSegmentFg",
                )

                Surface(
                    modifier = Modifier
                        .weight(1f)
                        .bouncyClick { onThemeModeSelected(mode) },
                    shape = RoundedCornerShape(14.dp),
                    color = containerColor,
                ) {
                    Row(
                        modifier = Modifier.padding(vertical = 10.dp, horizontal = 8.dp),
                        horizontalArrangement = Arrangement.spacedBy(6.dp, Alignment.CenterHorizontally),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(
                            imageVector = modeIcon,
                            contentDescription = null,
                            tint = contentColor,
                            modifier = Modifier.size(16.dp),
                        )
                        Text(
                            text = mode.shortLabel,
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                            color = contentColor,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ContactRow(
    icon: ImageVector,
    label: String,
    value: String,
    onCopy: () -> Unit,
    onClick: (() -> Unit)?,
) {
    val modifier = if (onClick != null) {
        Modifier
            .fillMaxWidth()
            .bouncyClick(onClick = onClick)
    } else {
        Modifier.fillMaxWidth()
    }

    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.14f)),
        tonalElevation = 1.dp,
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(PrimaryGradient),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(20.dp),
                )
            }
            Column(Modifier.weight(1f)) {
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Text(
                    text = value,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold,
                )
            }
            IconButton(
                onClick = onCopy,
                modifier = Modifier.size(34.dp),
            ) {
                Icon(
                    imageVector = Icons.Default.ContentCopy,
                    contentDescription = "Salin $label",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(16.dp),
                )
            }
            if (onClick != null) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.OpenInNew,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(16.dp),
                )
            }
        }
    }
}

@Composable
private fun SocialRow(
    link: SocialLink,
    onClick: () -> Unit,
) {
    val platformIcon = when (link.platform.lowercase()) {
        "github" -> Icons.Default.Code
        "linkedin" -> Icons.Default.WorkOutline
        "instagram" -> Icons.Default.CameraAlt
        "email" -> Icons.Default.AlternateEmail
        else -> Icons.Default.Public
    }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .bouncyClick(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.14f)),
        tonalElevation = 1.dp,
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(MaterialTheme.colorScheme.secondaryContainer),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = platformIcon,
                    contentDescription = link.platform,
                    tint = MaterialTheme.colorScheme.onSecondaryContainer,
                    modifier = Modifier.size(20.dp),
                )
            }
            Column(Modifier.weight(1f)) {
                Text(
                    text = link.platform,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Text(
                    text = link.handle,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold,
                )
            }
            Icon(
                imageVector = Icons.AutoMirrored.Filled.OpenInNew,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(16.dp),
            )
        }
    }
}

@Composable
private fun EducationCard(
    education: Education,
    modifier: Modifier = Modifier,
) {
    PortfolioCard(modifier = modifier) {
        Column(Modifier.padding(18.dp)) {
            Row(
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
                        imageVector = Icons.Default.School,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(20.dp),
                    )
                }
                Column(Modifier.weight(1f)) {
                    Text(
                        text = education.degree,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                    )
                    Text(
                        text = education.institution,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.SemiBold,
                    )
                }
            }
            Spacer(Modifier.height(10.dp))
            MetaBadge(
                text = "${education.field} · ${education.period}",
                containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f),
            )
            Spacer(Modifier.height(10.dp))
            Text(
                text = education.description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun CertificationCard(
    certification: Certification,
    modifier: Modifier = Modifier,
) {
    PortfolioCard(modifier = modifier) {
        Row(
            modifier = Modifier.padding(18.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(MaterialTheme.colorScheme.tertiaryContainer),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = Icons.Default.Verified,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onTertiaryContainer,
                    modifier = Modifier.size(22.dp),
                )
            }
            Column(Modifier.weight(1f)) {
                Text(
                    text = certification.name,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                )
                Spacer(Modifier.height(4.dp))
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = "${certification.issuer} · ${certification.year}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    if (!certification.credentialId.isNullOrBlank()) {
                        MetaBadge(text = certification.credentialId)
                    }
                }
            }
        }
    }
}
