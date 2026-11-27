package com.irvansutresna.portfolio.ui

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.BrightnessAuto
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.irvansutresna.portfolio.data.model.SocialLink
import com.irvansutresna.portfolio.ui.components.ShimmerCardPlaceholder
import com.irvansutresna.portfolio.ui.navigation.Destinations
import com.irvansutresna.portfolio.ui.navigation.TopLevelDestination
import com.irvansutresna.portfolio.ui.screens.experience.ExperienceScreen
import com.irvansutresna.portfolio.ui.screens.home.HomeScreen
import com.irvansutresna.portfolio.ui.screens.profile.ProfileScreen
import com.irvansutresna.portfolio.ui.screens.projects.ProjectsScreen
import com.irvansutresna.portfolio.ui.screens.skills.SkillsScreen
import com.irvansutresna.portfolio.ui.theme.PortfolioTheme
import com.irvansutresna.portfolio.ui.theme.ThemeMode
import com.irvansutresna.portfolio.ui.theme.VibrantGradient
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PortfolioApp(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    viewModel: PortfolioViewModel = hiltViewModel(),
) {
    val uiState by viewModel.portfolio.collectAsStateWithLifecycle()
    val selectedCategory by viewModel.selectedCategory.collectAsStateWithLifecycle()
    val themeMode by viewModel.themeMode.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val haptic = LocalHapticFeedback.current
    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()

    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    fun navigateSingleTop(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.startDestinationId) { saveState = true }
            launchSingleTop = true
            restoreState = true
        }
    }

    PortfolioTheme(themeMode = themeMode) {
        Scaffold(
            modifier = modifier.fillMaxSize(),
            containerColor = MaterialTheme.colorScheme.background,
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            bottomBar = {
                PortfolioBottomBar(navController = navController)
            },
            topBar = {
                Column {
                    CenterAlignedTopAppBar(
                        title = {
                            val currentDest = TopLevelDestination.entries
                                .firstOrNull { it.route == currentRoute }
                            val titleText = currentDest?.label ?: "Portfolio"
                            AnimatedContent(
                                targetState = titleText,
                                transitionSpec = {
                                    (fadeIn(tween(220)) + slideInVertically { it / 3 }) togetherWith
                                        (fadeOut(tween(180)) + slideOutVertically { -it / 3 })
                                },
                                label = "topBarTitle",
                            ) { label ->
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Box(
                                        modifier = Modifier
                                            .size(22.dp)
                                            .clip(RoundedCornerShape(7.dp))
                                            .background(VibrantGradient),
                                        contentAlignment = Alignment.Center,
                                    ) {
                                        Text(
                                            text = "IS",
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.ExtraBold,
                                            color = Color.White,
                                        )
                                    }
                                    Spacer(Modifier.width(8.dp))
                                    Text(
                                        text = label,
                                        fontWeight = FontWeight.Bold,
                                        style = MaterialTheme.typography.titleMedium,
                                    )
                                }
                            }
                        },
                        navigationIcon = {
                            if (currentRoute != null && currentRoute !in Destinations.bottomNavRoutes) {
                                IconButton(onClick = { navController.popBackStack() }) {
                                    Icon(
                                        Icons.AutoMirrored.Filled.ArrowBack,
                                        contentDescription = "Kembali",
                                    )
                                }
                            }
                        },
                        actions = {
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f),
                                modifier = Modifier.padding(end = 8.dp),
                            ) {
                                IconButton(
                                    onClick = {
                                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                        viewModel.toggleThemeMode()
                                    },
                                    modifier = Modifier.size(38.dp),
                                ) {
                                    AnimatedContent(
                                        targetState = themeMode,
                                        transitionSpec = {
                                            (fadeIn(tween(220)) + scaleIn(initialScale = 0.8f)) togetherWith
                                                (fadeOut(tween(180)) + scaleOut(targetScale = 0.8f))
                                        },
                                        label = "themeIcon",
                                    ) { mode ->
                                        val (themeIcon, contentDesc) = when (mode) {
                                            ThemeMode.SYSTEM -> Icons.Default.BrightnessAuto to "Tema: Ikut Sistem"
                                            ThemeMode.LIGHT -> Icons.Default.LightMode to "Tema: Terang"
                                            ThemeMode.DARK -> Icons.Default.DarkMode to "Tema: Gelap"
                                        }
                                        Icon(
                                            imageVector = themeIcon,
                                            contentDescription = contentDesc,
                                            tint = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.size(20.dp),
                                        )
                                    }
                                }
                            }
                        },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = MaterialTheme.colorScheme.background,
                        ),
                    )
                    HorizontalDivider(
                        modifier = Modifier.fillMaxWidth(),
                        color = MaterialTheme.colorScheme.outline.copy(alpha = 0.12f),
                    )
                }
            },
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
            ) {
                when (val state = uiState) {
                    is PortfolioUiState.Loading -> {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(16.dp),
                        ) {
                            ShimmerCardPlaceholder()
                            ShimmerCardPlaceholder()
                            ShimmerCardPlaceholder()
                        }
                    }

                    is PortfolioUiState.Error -> {
                        Text(
                            text = state.message,
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier.align(Alignment.Center),
                        )
                    }

                    is PortfolioUiState.Success -> {
                        val portfolio = state.portfolio
                        NavHost(
                            navController = navController,
                            startDestination = Destinations.HOME,
                            modifier = Modifier.fillMaxSize(),
                            enterTransition = {
                                val fromIndex = routeIndex(initialState.destination.route)
                                val toIndex = routeIndex(targetState.destination.route)
                                val direction = if (toIndex >= fromIndex) {
                                    AnimatedContentTransitionScope.SlideDirection.Left
                                } else {
                                    AnimatedContentTransitionScope.SlideDirection.Right
                                }
                                slideIntoContainer(
                                    towards = direction,
                                    animationSpec = tween(300, easing = FastOutSlowInEasing),
                                    initialOffset = { it / 4 },
                                ) + fadeIn(tween(260))
                            },
                            exitTransition = {
                                val fromIndex = routeIndex(initialState.destination.route)
                                val toIndex = routeIndex(targetState.destination.route)
                                val direction = if (toIndex >= fromIndex) {
                                    AnimatedContentTransitionScope.SlideDirection.Left
                                } else {
                                    AnimatedContentTransitionScope.SlideDirection.Right
                                }
                                slideOutOfContainer(
                                    towards = direction,
                                    animationSpec = tween(260, easing = FastOutSlowInEasing),
                                    targetOffset = { it / 5 },
                                ) + fadeOut(tween(200))
                            },
                        ) {
                            composable(Destinations.HOME) {
                                HomeScreen(
                                    portfolio = portfolio,
                                    onOpenUrl = { url -> ExternalLinkHandler.open(context, url) },
                                    onNavigateToProjects = { navigateSingleTop(Destinations.PROJECTS) },
                                    onNavigateToSkills = { navigateSingleTop(Destinations.SKILLS) },
                                    onNavigateToProfile = { navigateSingleTop(Destinations.PROFILE) },
                                )
                            }

                            composable(Destinations.SKILLS) {
                                SkillsScreen(skillCategories = portfolio.skillCategories)
                            }

                            composable(Destinations.EXPERIENCE) {
                                ExperienceScreen(experiences = portfolio.experiences)
                            }

                            composable(Destinations.PROJECTS) {
                                ProjectsScreen(
                                    projects = portfolio.projects,
                                    selectedCategory = selectedCategory,
                                    onCategorySelected = viewModel::selectCategory,
                                    onOpenUrl = { url -> ExternalLinkHandler.open(context, url) },
                                )
                            }

                            composable(Destinations.PROFILE) {
                                ProfileScreen(
                                    portfolio = portfolio,
                                    currentThemeMode = themeMode,
                                    onThemeModeSelected = viewModel::setThemeMode,
                                    onLinkClick = { link: SocialLink ->
                                        ExternalLinkHandler.open(context, link.url)
                                    },
                                    onShowMessage = { msg ->
                                        coroutineScope.launch {
                                            snackbarHostState.currentSnackbarData?.dismiss()
                                            snackbarHostState.showSnackbar(msg)
                                        }
                                    },
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

private fun routeIndex(route: String?): Int {
    return TopLevelDestination.entries.indexOfFirst { it.route == route }.takeIf { it >= 0 } ?: 0
}
