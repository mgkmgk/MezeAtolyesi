package com.mezeatolyesi.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.google.android.gms.ads.MobileAds
import com.mezeatolyesi.app.ads.InterstitialAdHelper
import com.mezeatolyesi.app.ui.screens.HomeScreen
import com.mezeatolyesi.app.ui.screens.MezeDetailScreen
import com.mezeatolyesi.app.ui.screens.WelcomeScreen
import com.mezeatolyesi.app.ui.screens.WorkshopScreen
import com.mezeatolyesi.app.ui.theme.MezeAtolyesiTheme
import com.mezeatolyesi.app.ui.viewmodel.MezeViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        MobileAds.initialize(this)
        InterstitialAdHelper.preload(this)
        enableEdgeToEdge()
        setContent {
            MezeAtolyesiTheme {
                val navController = rememberNavController()
                val viewModel: MezeViewModel = viewModel()
                val uiState by viewModel.uiState.collectAsState()

                NavHost(
                    navController = navController,
                    startDestination = "welcome"
                ) {
                    composable("welcome") {
                        WelcomeScreen(
                            totalRecipesCount = uiState.allMezes.size,
                            onStartApp = {
                                navController.navigate("home") {
                                    popUpTo("welcome") { inclusive = true }
                                }
                            }
                        )
                    }

                    composable("home") {
                        HomeScreen(
                            uiState = uiState,
                            onSelectCategory = viewModel::selectCategory,
                            onToggleQuickTag = viewModel::toggleQuickTag,
                            onSearchChange = viewModel::updateSearchQuery,
                            onToggleFavorite = viewModel::toggleFavorite,
                            onTogglePantryIngredient = viewModel::togglePantryIngredient,
                            onClearPantry = viewModel::clearPantry,
                            onOpenMeze = { id -> navController.navigate("detail/$id") }
                        )
                    }

                    composable(
                        route = "detail/{mezeId}",
                        arguments = listOf(navArgument("mezeId") { type = NavType.StringType })
                    ) { backStackEntry ->
                        val mezeId = backStackEntry.arguments?.getString("mezeId") ?: return@composable
                        val meze = viewModel.getMezeById(mezeId) ?: return@composable
                        MezeDetailScreen(
                            meze = meze,
                            isFavorite = meze.id in uiState.favoriteIds,
                            onToggleFavorite = { viewModel.toggleFavorite(meze.id) },
                            onBack = { navController.popBackStack() },
                            onStartWorkshop = { navController.navigate("workshop/${meze.id}") }
                        )
                    }

                    composable(
                        route = "workshop/{mezeId}",
                        arguments = listOf(navArgument("mezeId") { type = NavType.StringType })
                    ) { backStackEntry ->
                        val mezeId = backStackEntry.arguments?.getString("mezeId") ?: return@composable
                        val meze = viewModel.getMezeById(mezeId) ?: return@composable
                        WorkshopScreen(
                            meze = meze,
                            onFinish = {
                                InterstitialAdHelper.showOnWorkshopComplete(this@MainActivity) {
                                    navController.popBackStack()
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}
