package com.irvansutresna.portfolio.ui.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

// Brand Palette — Indigo + Cyan + Emerald + Amber
val Indigo80 = Color(0xFFA5B4FC)
val Indigo60 = Color(0xFF818CF8)
val Indigo40 = Color(0xFF6366F1)
val Indigo30 = Color(0xFF4F46E5)

val Cyan80 = Color(0xFFA5F3FC)
val Cyan60 = Color(0xFF22D3EE)
val Cyan40 = Color(0xFF06B6D4)

val Amber80 = Color(0xFFFDE68A)
val Amber60 = Color(0xFFFBBF24)
val Amber40 = Color(0xFFF59E0B)

val Emerald80 = Color(0xFFA7F3D0)
val Emerald60 = Color(0xFF34D399)
val Emerald40 = Color(0xFF10B981)

val DarkBackground = Color(0xFF090D16)
val DarkSurface = Color(0xFF111827)
val DarkSurfaceVariant = Color(0xFF1E293B)
val DarkBorder = Color(0xFF334155)

val LightBackground = Color(0xFFF6F8FC)
val LightSurface = Color(0xFFFFFFFF)
val LightSurfaceVariant = Color(0xFFEEF2F8)
val LightBorder = Color(0xFFE2E8F0)

// Semantic Accents
val SuccessGreen = Emerald40
val SuccessGreenDark = Emerald60
val ExperienceTimeline = Indigo40
val ExperienceTimelineDark = Indigo80

// Gradients
val PrimaryGradient = Brush.horizontalGradient(listOf(Indigo40, Cyan40))
val VibrantGradient = Brush.linearGradient(listOf(Indigo30, Indigo40, Cyan40))
val AccentGradient = Brush.horizontalGradient(listOf(Cyan40, Amber40))
val EmeraldGradient = Brush.horizontalGradient(listOf(Emerald40, Cyan40))
