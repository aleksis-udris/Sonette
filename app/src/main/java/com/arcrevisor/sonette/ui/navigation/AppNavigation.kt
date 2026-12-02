package com.arcrevisor.sonette.ui.navigation

import androidx.compose.foundation.background
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.arcrevisor.sonette.MainScaffold
import com.arcrevisor.sonette.models.AlbumViewModel
import com.arcrevisor.sonette.models.ArtistViewModel
import com.arcrevisor.sonette.models.HomeViewModel
import com.arcrevisor.sonette.models.PlayerViewModel
import com.arcrevisor.sonette.ui.screens.scaffolds.AccountScreen
import com.arcrevisor.sonette.ui.screens.scaffolds.AlbumScaffold
import com.arcrevisor.sonette.ui.screens.scaffolds.ArtistScaffold
import com.arcrevisor.sonette.ui.screens.scaffolds.ListeningHistoryScreen
import com.arcrevisor.sonette.ui.screens.scaffolds.SettingsScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RootNavigation(modifier: Modifier) {
    val navController = rememberNavController()
    val playerViewModel: PlayerViewModel = hiltViewModel()
    val homeViewModel: HomeViewModel = hiltViewModel()

    NavHost(
        navController = navController,
        startDestination = MainRoute,
        modifier = modifier.background(MaterialTheme.colorScheme.background)
    ) {
        composable<MainRoute> {
            MainScaffold(
                modifier = Modifier,
                rootNavController = navController,
                playerViewModel = playerViewModel,
                homeViewModel = homeViewModel
            )
        }

        composable<SettingsRoute> {
            SettingsScreen(Modifier, onBack = { navController.popBackStack() })
        }

        composable<AccountRoute> {
            AccountScreen(Modifier, onBack = { navController.popBackStack() })
        }

        composable<ListeningHistoryRoute> {
            ListeningHistoryScreen(Modifier, onBack = { navController.popBackStack() })
        }

        composable<AlbumRoute> {
            val albumViewModel: AlbumViewModel = hiltViewModel()
            AlbumScaffold(
                modifier = Modifier,
                albumViewModel = albumViewModel,
                onBack = { navController.popBackStack() }
            )
        }

        composable<ArtistRoute> {
            val artistViewModel: ArtistViewModel = hiltViewModel()
            ArtistScaffold(
                modifier = Modifier,
                artistViewModel = artistViewModel,
                onBack = { navController.popBackStack() }
            )
        }
    }
}