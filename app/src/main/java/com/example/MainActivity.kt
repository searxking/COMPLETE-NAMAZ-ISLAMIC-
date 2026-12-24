package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.RadioButtonUnchecked
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.RadioButtonChecked
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.domain.model.PrayerCategory
import com.example.navigation.AppRoutes
import com.example.ui.screens.DuasScreen
import com.example.ui.screens.FavoritesScreen
import com.example.ui.screens.GlossaryScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.JanazaScreen
import com.example.ui.screens.KalmasScreen
import com.example.ui.screens.NamazListScreen
import com.example.ui.screens.NamazRulesScreen
import com.example.ui.screens.OnboardingScreen
import com.example.ui.screens.PrayerDetailScreen
import com.example.ui.screens.PurificationScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.TasbeehScreen
import com.example.ui.theme.CompleteNamazTheme
import com.example.ui.theme.EmeraldDeep
import com.example.ui.theme.EmeraldMid
import com.example.ui.theme.GoldBright
import com.example.ui.theme.GoldLight
import com.example.utils.LocalRecitationSpeaker
import com.example.viewmodel.MainViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val settings by viewModel.settings.collectAsStateWithLifecycle()
            CompleteNamazTheme(themeMode = settings.themeMode) {
                if (!settings.onboardingCompleted) {
                    OnboardingScreen(onGetStarted = { viewModel.completeOnboarding() })
                } else {
                    CompleteNamazAppShell(viewModel = viewModel)
                }
            }
        }
    }
}

private data class BottomNavTab(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

@Composable
private fun CompleteNamazAppShell(viewModel: MainViewModel) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val settings by viewModel.settings.collectAsStateWithLifecycle()
    val favorites by viewModel.favoriteEntries.collectAsStateWithLifecycle()
    val repo = viewModel.contentRepository

    val tabs = remember {
        listOf(
            BottomNavTab(AppRoutes.HOME, "Home", Icons.Rounded.Home, Icons.Outlined.Home, "nav_home"),
            BottomNavTab(AppRoutes.NAMAZ, "Namaz", Icons.AutoMirrored.Rounded.MenuBook, Icons.AutoMirrored.Outlined.MenuBook, "nav_namaz"),
            BottomNavTab(AppRoutes.KALMAS, "Kalmas", Icons.Rounded.AutoAwesome, Icons.Outlined.AutoAwesome, "nav_kalmas"),
            BottomNavTab(AppRoutes.DUAS, "Duas", Icons.Rounded.Favorite, Icons.Outlined.FavoriteBorder, "nav_duas"),
            BottomNavTab(AppRoutes.TASBEEH, "Tasbeeh", Icons.Rounded.RadioButtonChecked, Icons.Outlined.RadioButtonUnchecked, "nav_tasbeeh")
        )
    }

    val showChrome = currentRoute in AppRoutes.bottomNavRoutes
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(viewModel.speaker) {
        viewModel.speaker.statusMessages.collect { message ->
            snackbarHostState.showSnackbar(message)
        }
    }

    CompositionLocalProvider(LocalRecitationSpeaker provides viewModel.speaker) {
        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val useRail = maxWidth >= 840.dp

            Scaffold(
                contentWindowInsets = WindowInsets(0, 0, 0, 0),
                snackbarHost = {
                    SnackbarHost(
                        hostState = snackbarHostState,
                        modifier = Modifier
                            .windowInsetsPadding(WindowInsets.navigationBars)
                            .padding(bottom = if (showChrome && !useRail) 80.dp else 12.dp)
                    )
                }
            ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .consumeWindowInsets(innerPadding)
            ) {
                Row(modifier = Modifier.fillMaxSize()) {
                    if (showChrome && useRail) {
                        NavigationRail(
                            containerColor = MaterialTheme.colorScheme.surface,
                            windowInsets = WindowInsets.statusBars
                        ) {
                            tabs.forEach { tab ->
                                val selected = currentRoute == tab.route
                                NavigationRailItem(
                                    selected = selected,
                                    onClick = { navController.navigateTab(tab.route) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                            contentDescription = tab.label
                                        )
                                    },
                                    label = { Text(tab.label) },
                                    colors = NavigationRailItemDefaults.colors(
                                        selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                        selectedTextColor = MaterialTheme.colorScheme.primary,
                                        indicatorColor = MaterialTheme.colorScheme.primaryContainer
                                    ),
                                    modifier = Modifier.testTag(tab.testTag)
                                )
                            }
                        }
                    }

                    NavHost(
                        navController = navController,
                        startDestination = AppRoutes.HOME,
                        enterTransition = {
                            fadeIn(tween(280)) + slideIntoContainer(
                                AnimatedContentTransitionScope.SlideDirection.Start,
                                animationSpec = tween(320),
                                initialOffset = { it / 10 }
                            )
                        },
                        exitTransition = {
                            fadeOut(tween(220))
                        },
                        popEnterTransition = {
                            fadeIn(tween(260)) + slideIntoContainer(
                                AnimatedContentTransitionScope.SlideDirection.End,
                                animationSpec = tween(300),
                                initialOffset = { it / 10 }
                            )
                        },
                        popExitTransition = {
                            fadeOut(tween(200))
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        composable(AppRoutes.HOME) {
                            HomeScreen(
                                dailyPrayers = remember { repo.getPrayersByCategory(PrayerCategory.DAILY) },
                                settings = settings,
                                onNavigateNamaz = { navController.navigateTab(AppRoutes.NAMAZ) },
                                onNavigatePrayer = { navController.navigate(AppRoutes.prayerDetail(it)) },
                                onNavigateKalmas = { navController.navigateTab(AppRoutes.KALMAS) },
                                onNavigateJanaza = { navController.navigate(AppRoutes.JANAZA) },
                                onNavigatePurification = { navController.navigate(AppRoutes.PURIFICATION) },
                                onNavigateDuas = { navController.navigateTab(AppRoutes.DUAS) },
                                onNavigateTasbeeh = { navController.navigateTab(AppRoutes.TASBEEH) },
                                onNavigateRules = { navController.navigate(AppRoutes.NAMAZ_RULES) },
                                onNavigateGlossary = { navController.navigate(AppRoutes.GLOSSARY) },
                                onNavigateFavorites = { navController.navigate(AppRoutes.FAVORITES) },
                                onNavigateSettings = { navController.navigate(AppRoutes.SETTINGS) }
                            )
                        }

                        composable(AppRoutes.NAMAZ) {
                            NamazListScreen(
                                allPrayers = remember { repo.getAllPrayers() },
                                settings = settings,
                                onPrayerClick = { navController.navigate(AppRoutes.prayerDetail(it)) },
                                onToggleFavorite = viewModel::toggleFavorite,
                                onChangeGender = viewModel::setPrayerGender,
                                onOpenRules = { navController.navigate(AppRoutes.NAMAZ_RULES) },
                                modifier = Modifier.windowInsetsPadding(WindowInsets.statusBars)
                            )
                        }

                        composable(
                            route = AppRoutes.PRAYER_DETAIL,
                            arguments = listOf(navArgument("prayerId") { type = NavType.StringType })
                        ) { entry ->
                            val prayerId = entry.arguments?.getString("prayerId") ?: "fajr"
                            val prayer = remember(prayerId) {
                                repo.getPrayerById(prayerId) ?: repo.getAllPrayers().first()
                            }
                            val steps = remember(prayer.id) { repo.getStepsForPrayer(prayer.id) }
                            PrayerDetailScreen(
                                prayer = prayer,
                                steps = steps,
                                settings = settings,
                                onBack = { navController.popBackStack() },
                                onToggleFavorite = viewModel::toggleFavorite,
                                onChangeGender = viewModel::setPrayerGender
                            )
                        }

                        composable(AppRoutes.NAMAZ_RULES) {
                            NamazRulesScreen(
                                ruleGroups = remember { repo.getNamazRuleGroups() },
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(AppRoutes.KALMAS) {
                            KalmasScreen(
                                kalmas = remember { repo.getSixKalmas() },
                                settings = settings,
                                onToggleFavorite = viewModel::toggleFavorite,
                                modifier = Modifier.windowInsetsPadding(WindowInsets.statusBars)
                            )
                        }

                        composable(AppRoutes.JANAZA) {
                            JanazaScreen(
                                steps = remember { repo.getJanazaSteps() },
                                settings = settings,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(AppRoutes.PURIFICATION) {
                            PurificationScreen(
                                guides = remember { repo.getPurificationGuides() },
                                settings = settings,
                                onToggleFavorite = viewModel::toggleFavorite,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(AppRoutes.DUAS) {
                            DuasScreen(
                                duas = remember { repo.getAllDuas() },
                                categories = remember { repo.getDuaCategories() },
                                settings = settings,
                                onToggleFavorite = viewModel::toggleFavorite,
                                modifier = Modifier.windowInsetsPadding(WindowInsets.statusBars)
                            )
                        }

                        composable(AppRoutes.TASBEEH) {
                            TasbeehScreen(
                                presets = remember { repo.getTasbeehPresets() },
                                settings = settings,
                                onIncrement = viewModel::incrementTasbeeh,
                                onReset = viewModel::resetTasbeeh,
                                onSelectPreset = viewModel::selectTasbeehPreset,
                                onSetTarget = viewModel::setTasbeehTarget,
                                modifier = Modifier.windowInsetsPadding(WindowInsets.statusBars)
                            )
                        }

                        composable(AppRoutes.GLOSSARY) {
                            GlossaryScreen(
                                terms = remember { repo.getGlossaryTerms() },
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(AppRoutes.FAVORITES) {
                            FavoritesScreen(
                                favorites = favorites,
                                onOpenEntry = { route ->
                                    if (route in AppRoutes.bottomNavRoutes) navController.navigateTab(route)
                                    else navController.navigate(route)
                                },
                                onRemoveFavorite = viewModel::toggleFavorite,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(AppRoutes.SETTINGS) {
                            SettingsScreen(
                                settings = settings,
                                onBack = { navController.popBackStack() },
                                onThemeMode = viewModel::setThemeMode,
                                onPrimaryLanguage = viewModel::setPrimaryLanguage,
                                onPrayerGender = viewModel::setPrayerGender,
                                onShowArabic = viewModel::setShowArabic,
                                onShowUrdu = viewModel::setShowUrdu,
                                onShowRomanUrdu = viewModel::setShowRomanUrdu,
                                onShowEnglish = viewModel::setShowEnglish,
                                onFontScale = viewModel::setFontScale,
                                onHaptic = viewModel::setHapticFeedback
                            )
                        }
                    }
                }

                // Luxury Floating Emerald & Gold Bottom Pill Bar (safe insets!)
                if (showChrome && !useRail) {
                    FloatingEmeraldBottomBar(
                        tabs = tabs,
                        currentRoute = currentRoute,
                        onSelectTab = { navController.navigateTab(it) },
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .windowInsetsPadding(WindowInsets.navigationBars)
                            .padding(horizontal = 16.dp, vertical = 10.dp)
                    )
                }
            }
        }
    }
    }
}

@Composable
private fun FloatingEmeraldBottomBar(
    tabs: List<BottomNavTab>,
    currentRoute: String?,
    onSelectTab: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val barShape = RoundedCornerShape(30.dp)
    Box(
        modifier = modifier
            .fillMaxWidth()
            .widthIn(max = 520.dp)
            .shadow(elevation = 14.dp, shape = barShape, clip = false)
            .clip(barShape)
            .background(
                Brush.horizontalGradient(
                    listOf(EmeraldDeep, EmeraldMid.copy(alpha = 0.96f), EmeraldDeep)
                )
            )
            .border(
                width = 1.dp,
                brush = Brush.horizontalGradient(
                    listOf(
                        GoldLight.copy(alpha = 0.25f),
                        GoldBright.copy(alpha = 0.65f),
                        GoldLight.copy(alpha = 0.25f)
                    )
                ),
                shape = barShape
            )
            .padding(horizontal = 6.dp, vertical = 6.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            tabs.forEach { tab ->
                val selected = currentRoute == tab.route
                val tint by animateColorAsState(
                    targetValue = if (selected) GoldLight else Color.White.copy(alpha = 0.66f),
                    animationSpec = spring(stiffness = 400f),
                    label = "tabTint"
                )
                val indicatorWidth by animateDpAsState(
                    targetValue = if (selected) 20.dp else 0.dp,
                    animationSpec = spring(dampingRatio = 0.68f, stiffness = 420f),
                    label = "tabIndicator"
                )
                val bgColor by animateColorAsState(
                    targetValue = if (selected) GoldLight.copy(alpha = 0.16f) else Color.Transparent,
                    animationSpec = tween(220),
                    label = "tabPillBg"
                )

                val interactionSource = remember { MutableInteractionSource() }
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .height(54.dp)
                        .clip(RoundedCornerShape(22.dp))
                        .background(bgColor)
                        .clickable(
                            interactionSource = interactionSource,
                            indication = ripple(color = GoldLight),
                            onClick = { onSelectTab(tab.route) }
                        )
                        .testTag(tab.testTag),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                        contentDescription = tab.label,
                        tint = tint,
                        modifier = Modifier.size(21.dp)
                    )
                    Text(
                        text = tab.label,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                        color = tint,
                        maxLines = 1
                    )
                    Box(
                        modifier = Modifier
                            .padding(top = 2.dp)
                            .width(indicatorWidth)
                            .height(2.5.dp)
                            .background(GoldLight, CircleShape)
                    )
                }
            }
        }
    }
}

private fun NavHostController.navigateTab(route: String) {
    navigate(route) {
        popUpTo(graph.findStartDestination().id) {
            saveState = true
        }
        launchSingleTop = true
        restoreState = true
    }
}
