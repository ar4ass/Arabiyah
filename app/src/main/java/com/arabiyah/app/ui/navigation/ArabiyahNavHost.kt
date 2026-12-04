package com.arabiyah.app.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.arabiyah.app.data.model.MaterialCategory
import com.arabiyah.app.data.model.UserAccount
import com.arabiyah.app.data.repository.AuthRepository
import com.arabiyah.app.data.repository.FirebaseAuthRepository
import com.arabiyah.app.ui.components.ArabiyahBottomNavBar
import com.arabiyah.app.ui.components.ArabiyahTab
import com.arabiyah.app.ui.screen.auth.LoginScreen
import com.arabiyah.app.ui.screen.auth.RegisterScreen
import com.arabiyah.app.ui.screen.dictionary.DictionaryScreen
import com.arabiyah.app.ui.screen.home.HomeScreen
import com.arabiyah.app.ui.screen.material.MaterialScreen
import com.arabiyah.app.ui.screen.profile.ProfileScreen
import com.arabiyah.app.ui.screen.quiz.QuizScreen
import com.arabiyah.app.viewmodel.AuthViewModel
import com.arabiyah.app.viewmodel.HomeViewModel

private object AppContainer {
    val authRepository: AuthRepository by lazy { FirebaseAuthRepository() }
}

/**
 * Root navigasi aplikasi Arabiyah yang memisahkan alur sebelum login (Auth)
 * dan alur sesudah login (Beranda, Materi, Kuis, Profil, serta Kamus).
 */
@Composable
fun ArabiyahApp(modifier: Modifier = Modifier) {
    val authRepository = AppContainer.authRepository
    val authViewModel: AuthViewModel = viewModel(
        factory = AuthViewModel.provideFactory { authRepository }
    )
    val currentUser by authViewModel.currentUser.collectAsStateWithLifecycle()

    val activeUser = currentUser
    if (activeUser == null) {
        AuthNavHost(
            authViewModel = authViewModel,
            modifier = modifier
        )
    } else {
        MainNavHost(
            user = activeUser,
            authRepository = authRepository,
            onLogoutClick = authViewModel::logout,
            modifier = modifier
        )
    }
}

@Composable
private fun AuthNavHost(
    authViewModel: AuthViewModel,
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()
    val uiState by authViewModel.uiState.collectAsStateWithLifecycle()

    NavHost(
        navController = navController,
        startDestination = ArabiyahRoutes.LOGIN,
        modifier = modifier
    ) {
        composable(ArabiyahRoutes.LOGIN) {
            LoginScreen(
                uiState = uiState,
                onEmailChange = authViewModel::onEmailChange,
                onPasswordChange = authViewModel::onPasswordChange,
                onLoginClick = authViewModel::login,
                onNavigateToRegister = {
                    authViewModel.clearErrors()
                    navController.navigate(ArabiyahRoutes.REGISTER) {
                        launchSingleTop = true
                    }
                }
            )
        }

        composable(ArabiyahRoutes.REGISTER) {
            RegisterScreen(
                uiState = uiState,
                onNameChange = authViewModel::onNameChange,
                onEmailChange = authViewModel::onEmailChange,
                onPasswordChange = authViewModel::onPasswordChange,
                onConfirmPasswordChange = authViewModel::onConfirmPasswordChange,
                onRegisterClick = authViewModel::register,
                onNavigateToLogin = {
                    authViewModel.clearErrors()
                    navController.popBackStack()
                }
            )
        }
    }
}

@Composable
private fun MainNavHost(
    user: UserAccount,
    authRepository: AuthRepository,
    onLogoutClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()
    val homeViewModel: HomeViewModel = viewModel(
        factory = HomeViewModel.provideFactory(authRepository)
    )
    val homeUiState by homeViewModel.uiState.collectAsStateWithLifecycle()

    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentTab = ArabiyahRoutes.tabForRoute(backStackEntry?.destination?.route)

    Scaffold(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = {
            if (currentTab != null) {
                ArabiyahBottomNavBar(
                    selectedTab = currentTab,
                    onTabSelected = { tab -> navController.navigateToTab(tab) }
                )
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = ArabiyahRoutes.HOME,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(ArabiyahRoutes.HOME) {
                HomeScreen(
                    uiState = homeUiState,
                    onOpenCategory = { category ->
                        navController.navigateToMaterialCategory(category.id)
                    },
                    onContinueLearning = { category ->
                        navController.navigateToMaterialCategory(category?.id)
                    },
                    onOpenDictionary = {
                        navController.navigate(ArabiyahRoutes.DICTIONARY) {
                            launchSingleTop = true
                        }
                    }
                )
            }

            composable(
                route = ArabiyahRoutes.MATERIAL,
                arguments = listOf(
                    navArgument(ArabiyahRoutes.MATERIAL_CATEGORY_ARG) {
                        type = NavType.StringType
                        nullable = true
                        defaultValue = null
                    }
                )
            ) { entry ->
                val categoryArg = entry.arguments?.getString(ArabiyahRoutes.MATERIAL_CATEGORY_ARG)
                var selectedCategoryId by rememberSaveable(categoryArg) {
                    mutableStateOf(categoryArg)
                }

                MaterialScreen(
                    selectedCategory = MaterialCategory.fromId(selectedCategoryId),
                    onSelectCategory = { selectedCategoryId = it?.id },
                    onOpenDictionary = {
                        navController.navigate(ArabiyahRoutes.DICTIONARY) {
                            launchSingleTop = true
                        }
                    }
                )
            }

            composable(ArabiyahRoutes.QUIZ) {
                QuizScreen()
            }

            composable(ArabiyahRoutes.PROFILE) {
                ProfileScreen(
                    user = user,
                    learningSummary = homeUiState.learningSummary,
                    onLogoutClick = onLogoutClick
                )
            }

            composable(ArabiyahRoutes.DICTIONARY) {
                DictionaryScreen(
                    onNavigateBack = { navController.popBackStack() }
                )
            }
        }
    }
}

private fun NavHostController.navigateToTab(tab: ArabiyahTab) {
    navigate(tab.route) {
        popUpTo(graph.findStartDestination().id) {
            saveState = true
        }
        launchSingleTop = true
        restoreState = true
    }
}

private fun NavHostController.navigateToMaterialCategory(categoryId: String?) {
    navigate(ArabiyahRoutes.materialRoute(categoryId)) {
        popUpTo(graph.findStartDestination().id) {
            saveState = false
        }
        launchSingleTop = true
    }
}
