package com.irvansutresna.portfolio.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Work
import androidx.compose.material.icons.outlined.Build
import androidx.compose.material.icons.outlined.Code
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Work
import androidx.compose.ui.graphics.vector.ImageVector

/**
 * Semua rute di aplikasi dalam satu tempat.
 */
object Destinations {
    const val HOME = "home"
    const val SKILLS = "skills"
    const val EXPERIENCE = "experience"
    const val PROJECTS = "projects"
    const val PROFILE = "profile"

    val bottomNavRoutes = setOf(HOME, SKILLS, EXPERIENCE, PROJECTS, PROFILE)
}

/**
 * Definisi item bottom navigation.
 */
enum class TopLevelDestination(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
) {
    HOME(Destinations.HOME, "Beranda", Icons.Filled.Home, Icons.Outlined.Home),
    SKILLS(Destinations.SKILLS, "Skills", Icons.Filled.Code, Icons.Outlined.Code),
    EXPERIENCE(Destinations.EXPERIENCE, "Karir", Icons.Filled.Work, Icons.Outlined.Work),
    PROJECTS(Destinations.PROJECTS, "Proyek", Icons.Filled.Build, Icons.Outlined.Build),
    PROFILE(Destinations.PROFILE, "Profil", Icons.Filled.Person, Icons.Outlined.Person),
}

/** Ikon back untuk top bar layar detail. */
val BackIcon: ImageVector = Icons.AutoMirrored.Filled.ArrowBack
