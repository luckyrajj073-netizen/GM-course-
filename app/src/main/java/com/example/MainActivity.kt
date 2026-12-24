package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Help
import androidx.compose.material.icons.automirrored.outlined.HelpOutline
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.outlined.Dashboard
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.PlayCircle
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.CourseCatalog
import com.example.ui.CourseViewModel
import com.example.ui.screens.CourseListScreen
import com.example.ui.screens.DashboardScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LessonPlayerScreen
import com.example.ui.screens.PricingScreen
import com.example.ui.screens.SupportScreen
import com.example.ui.theme.CreatorRed
import com.example.ui.theme.GMCourseTheme

object Routes {
    const val HOME = "home"
    const val COURSES = "courses"
    const val DASHBOARD = "dashboard"
    const val SUPPORT = "support"
    const val PRICING = "pricing"
    const val LESSON = "lesson/{lessonId}"

    fun lessonRoute(lessonId: String) = "lesson/$lessonId"
}

private data class TopLevelDestination(
    val route: String,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
)

private val topLevelDestinations = listOf(
    TopLevelDestination(
        route = Routes.HOME,
        labelRes = R.string.nav_home,
        selectedIcon = Icons.Filled.Home,
        unselectedIcon = Icons.Outlined.Home,
    ),
    TopLevelDestination(
        route = Routes.COURSES,
        labelRes = R.string.nav_courses,
        selectedIcon = Icons.Filled.PlayCircle,
        unselectedIcon = Icons.Outlined.PlayCircle,
    ),
    TopLevelDestination(
        route = Routes.DASHBOARD,
        labelRes = R.string.nav_dashboard,
        selectedIcon = Icons.Filled.Dashboard,
        unselectedIcon = Icons.Outlined.Dashboard,
    ),
    TopLevelDestination(
        route = Routes.SUPPORT,
        labelRes = R.string.nav_support,
        selectedIcon = Icons.AutoMirrored.Filled.Help,
        unselectedIcon = Icons.AutoMirrored.Outlined.HelpOutline,
    ),
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GMCourseTheme {
                GMCourseApp()
            }
        }
    }
}

@Composable
fun GMCourseApp(
    viewModel: CourseViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    val showChrome = currentRoute in setOf(
        Routes.HOME,
        Routes.COURSES,
        Routes.DASHBOARD,
        Routes.SUPPORT,
    )

    fun navigateTopLevel(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    fun openLesson(lessonId: String) {
        viewModel.markLessonOpened(lessonId)
        navController.navigate(Routes.lessonRoute(lessonId))
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavRail = maxWidth >= 680.dp

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = MaterialTheme.colorScheme.background,
            contentWindowInsets = WindowInsets.safeDrawing,
            bottomBar = {
                if (showChrome && !useNavRail) {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surface,
                        tonalElevation = 3.dp,
                        windowInsets = WindowInsets.navigationBars,
                    ) {
                        topLevelDestinations.forEach { dest ->
                            val selected = currentRoute == dest.route
                            val label = stringResource(dest.labelRes)
                            NavigationBarItem(
                                selected = selected,
                                onClick = { navigateTopLevel(dest.route) },
                                modifier = Modifier.testTag("nav_${dest.route}"),
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = label,
                                    )
                                },
                                label = {
                                    Text(
                                        text = label,
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                        ),
                                        maxLines = 1,
                                    )
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = CreatorRed,
                                    selectedTextColor = CreatorRed,
                                    indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                ),
                            )
                        }
                    }
                }
            },
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
            ) {
                if (showChrome && useNavRail) {
                    NavigationRail(
                        modifier = Modifier
                            .fillMaxHeight()
                            .windowInsetsPadding(WindowInsets.navigationBars),
                        containerColor = MaterialTheme.colorScheme.surface,
                    ) {
                        Spacer(modifier = Modifier.height(16.dp))
                        topLevelDestinations.forEach { dest ->
                            val selected = currentRoute == dest.route
                            val label = stringResource(dest.labelRes)
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateTopLevel(dest.route) },
                                modifier = Modifier.testTag("rail_${dest.route}"),
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = label,
                                    )
                                },
                                label = {
                                    Text(
                                        text = label,
                                        style = MaterialTheme.typography.labelSmall,
                                        maxLines = 1,
                                    )
                                },
                                colors = NavigationRailItemDefaults.colors(
                                    selectedIconColor = CreatorRed,
                                    selectedTextColor = CreatorRed,
                                    indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                                ),
                            )
                        }
                    }
                }

                NavHost(
                    navController = navController,
                    startDestination = Routes.HOME,
                    modifier = Modifier.weight(1f),
                    enterTransition = { fadeIn() },
                    exitTransition = { fadeOut() },
                ) {
                    composable(Routes.HOME) {
                        HomeScreen(
                            uiState = uiState,
                            onJoinCourseClick = { navController.navigate(Routes.PRICING) },
                            onExploreCoursesClick = { navigateTopLevel(Routes.COURSES) },
                            onOpenLesson = { lesson ->
                                if (lesson.isFreePreview) openLesson(lesson.id)
                                else navController.navigate(Routes.PRICING)
                            },
                            onOpenSupport = { navigateTopLevel(Routes.SUPPORT) },
                        )
                    }

                    composable(Routes.COURSES) {
                        CourseListScreen(
                            uiState = uiState,
                            onFilterChange = viewModel::setFilter,
                            onSelectChapter = viewModel::selectChapter,
                            onOpenLesson = { lesson -> openLesson(lesson.id) },
                            onJoinCourseClick = { navController.navigate(Routes.PRICING) },
                        )
                    }

                    composable(Routes.DASHBOARD) {
                        DashboardScreen(
                            uiState = uiState,
                            onUpdateProfile = viewModel::updateProfile,
                            onOpenLesson = { lesson ->
                                if (lesson.isFreePreview) openLesson(lesson.id)
                                else navController.navigate(Routes.PRICING)
                            },
                            onOpenPricing = { navController.navigate(Routes.PRICING) },
                            onOpenSupport = { navigateTopLevel(Routes.SUPPORT) },
                            onOpenCourses = { navigateTopLevel(Routes.COURSES) },
                        )
                    }

                    composable(Routes.SUPPORT) {
                        SupportScreen(uiState = uiState)
                    }

                    composable(Routes.PRICING) {
                        PricingScreen(
                            profile = uiState.profile,
                            enrollmentRequest = uiState.enrollmentRequest,
                            showBackButton = true,
                            onBack = { navController.popBackStack() },
                            onSubmitRequest = viewModel::submitEnrollmentRequest,
                            onCancelRequest = viewModel::cancelEnrollmentRequest,
                        )
                    }

                    composable(
                        route = Routes.LESSON,
                        arguments = listOf(navArgument("lessonId") { type = NavType.StringType }),
                    ) { entry ->
                        val lessonId = entry.arguments?.getString("lessonId") ?: return@composable
                        val lesson = CourseCatalog.getLessonById(lessonId) ?: return@composable
                        val index = uiState.lessons.indexOfFirst { it.id == lesson.id }
                        val prevLesson = if (index > 0) uiState.lessons[index - 1] else null
                        val nextLesson = if (index in 0 until uiState.lessons.lastIndex) uiState.lessons[index + 1] else null
                        val progress = uiState.progressMap[lesson.id]

                        LessonPlayerScreen(
                            lesson = lesson,
                            isCompleted = uiState.completedLessonIds.contains(lesson.id),
                            initialSlideIndex = progress?.lastSlideIndex ?: 0,
                            checkedChecklistKeys = uiState.checkedChecklistKeys,
                            previousLesson = prevLesson,
                            nextLesson = nextLesson,
                            onBack = { navController.popBackStack() },
                            onToggleComplete = { viewModel.toggleLessonCompleted(lesson.id) },
                            onSaveSlide = { slideIdx -> viewModel.saveLastSlide(lesson.id, slideIdx) },
                            onToggleChecklistItem = { itemIdx, currentlyChecked ->
                                viewModel.toggleChecklistItem(lesson.id, itemIdx, currentlyChecked)
                            },
                            onOpenLesson = { target ->
                                navController.popBackStack()
                                openLesson(target.id)
                            },
                            onOpenPricing = { navController.navigate(Routes.PRICING) },
                        )
                    }
                }
            }
        }
    }
}
