package com.arcrevisor.sonette

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalGridApi
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LibraryMusic
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.outlined.Circle
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.LibraryMusic
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.arcrevisor.sonette.models.HomeViewModel
import com.arcrevisor.sonette.models.PlayerViewModel
import com.arcrevisor.sonette.ui.components.MiniPlayer
import com.arcrevisor.sonette.ui.screens.scaffolds.AccountScreen
import com.arcrevisor.sonette.ui.screens.scaffolds.ListeningHistoryScreen
import com.arcrevisor.sonette.ui.screens.scaffolds.SettingsScreen
import com.arcrevisor.sonette.ui.screens.screens.HomeScreen
import com.arcrevisor.sonette.ui.screens.screens.LibraryScreen
import com.arcrevisor.sonette.ui.screens.screens.SearchScreen
import com.arcrevisor.sonette.ui.theme.AppTypography
import com.arcrevisor.sonette.ui.theme.CascadiaMonoFontFamily
import com.arcrevisor.sonette.ui.theme.SonetteTheme
import com.arcrevisor.sonette.ui.theme.loadImageBitmapFromUrl
import com.materialkolor.PaletteStyle
import dagger.hilt.android.AndroidEntryPoint

object Screen {
    // Main Scaffold Subscreens
    const val HOME = "home"
    const val SEARCH = "search"
    const val LIBRARY = "library"

    // Seperate Scaffolds & Their Screens
    const val SETTINGS = "settings"
    // Settings Subscreens
    /*
    const val Appearance = "appearance"
    const val Playback = "playback"
    const val LyricBehaviour = "lyric_behaviour"
    const val Network = "network"
    */

    const val ACCOUNT = "account"

    const val LISTENING_HISTORY = "listening_history"
}


@OptIn(ExperimentalGridApi::class, ExperimentalMaterial3Api::class)
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.POST_NOTIFICATIONS), 101)
            }
        }

        setContent {
            val context = LocalContext.current
            val playerViewModel: PlayerViewModel = hiltViewModel()
            val currentSong by playerViewModel.currentSong.collectAsStateWithLifecycle()
            var songCoverBitmap by remember { mutableStateOf<ImageBitmap?>(null) }

            LaunchedEffect(currentSong?.imageUri) {
                songCoverBitmap = loadImageBitmapFromUrl(
                    context = context,
                    imageUrl = currentSong?.imageUri
                )
            }

            SonetteTheme(
                // Uses the playing song's cover art if loaded, otherwise falls back to R.drawable.sctw
                image = songCoverBitmap ?: ImageBitmap.imageResource(id = R.drawable.sctw),
                content = {
                    RootNavigation(modifier = Modifier.fillMaxSize())
                },
                overrideDarkTheme = true,
                style = PaletteStyle.Fidelity,
                typo = AppTypography
            )
        }
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RootNavigation(modifier: Modifier) {
    val navController = rememberNavController()
    val playerViewModel: PlayerViewModel = hiltViewModel()
    val homeViewModel: HomeViewModel = hiltViewModel()

    NavHost(
        navController = navController,
        startDestination = "main_content",
        modifier = modifier.background(MaterialTheme.colorScheme.background)
    ) {
        composable("main_content") {
            MainScaffold(
                modifier = Modifier,
                rootNavController = navController,
                playerViewModel = playerViewModel,
                homeViewModel = homeViewModel
            )
        }

        composable(Screen.SETTINGS) {
            SettingsScreen(Modifier, onBack = { navController.popBackStack() })
        }
        composable(Screen.ACCOUNT) {
            AccountScreen(Modifier, onBack = { navController.popBackStack() })
        }
        composable(Screen.LISTENING_HISTORY) {
            ListeningHistoryScreen(Modifier, onBack = { navController.popBackStack() })
        }
    }
}
@OptIn(ExperimentalGridApi::class, ExperimentalMaterial3Api::class)
@Composable
fun MainScaffold(
    modifier: Modifier,
    rootNavController: NavController,
    playerViewModel: PlayerViewModel,
    homeViewModel: HomeViewModel
) {
    // Inner destination controller tracking home, search, and library states independently
    val localTabController = rememberNavController()
    val navBackStackEntry by localTabController.currentBackStackEntryAsState()
    val currentTabRoute = navBackStackEntry?.destination?.route ?: Screen.HOME

    Scaffold(
        modifier = modifier
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding(),
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.clickable{
                            if (currentTabRoute != Screen.HOME) {
                                localTabController.navigate(Screen.HOME) {
                                    // Pops back to the initial dashboard state to avoid messy backstack piling
                                    popUpTo(Screen.HOME) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        }
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.sonette_icon),
                            contentDescription = "App Logo",
                            modifier = Modifier.size(32.dp).offset(y = (-1).dp)
                        )

                        Spacer(modifier = Modifier.width(2.dp))

                        Text(
                             text = "Sonette",
                             fontFamily = CascadiaMonoFontFamily,
                             fontWeight = FontWeight.Bold
                        )
                    }
                },
                actions = {
                    IconButton(onClick = {
                        rootNavController.navigate(Screen.LISTENING_HISTORY)
                    }) {
                        Icon(
                            imageVector = Icons.Outlined.Circle,
                            contentDescription = "Listening History",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }

                    IconButton(onClick = {
                        rootNavController.navigate(Screen.ACCOUNT)
                    }) {
                        Icon(
                            imageVector = Icons.Outlined.AccountCircle,
                            contentDescription = "Account",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                    IconButton(onClick = {
                        rootNavController.navigate(Screen.SETTINGS)
                    }) {
                        Icon(
                            imageVector = Icons.Outlined.Settings,
                            contentDescription = "Settings",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                },
                modifier = Modifier.height(64.dp)
            )
        },
        bottomBar = {
            Column(
                modifier = modifier.background(Color.Transparent).fillMaxWidth()
            ) {
                MiniPlayer(
                    modifier = modifier
                        .padding(bottom = 16.dp, start = 16.dp, end = 16.dp) ,
                    playerViewModel = playerViewModel,
                    onMiniPlayerClick = { /* Implement */ },
                )
                NavigationBar(
                    modifier = Modifier.height(96.dp)
                ) {
                    val tabs = listOf(
                        Triple(Screen.HOME, Icons.Filled.Home, Icons.Outlined.Home),
                        Triple(Screen.SEARCH, Icons.Filled.Search, Icons.Outlined.Search),
                        Triple(Screen.LIBRARY, Icons.Filled.LibraryMusic, Icons.Outlined.LibraryMusic)
                    )

                    tabs.forEach { (route, filledIcon, outlinedIcon) ->
                        val isSelected = currentTabRoute == route
                        NavigationBarItem(
                            selected = isSelected,
                            onClick = {
                                if (currentTabRoute != route) {
                                    localTabController.navigate(route) {
                                        popUpTo(Screen.HOME) { saveState = true }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                }
                            },
                            label = null,
                            alwaysShowLabel = false,
                            icon = {
                                Icon(
                                    imageVector = if (isSelected) filledIcon else outlinedIcon,
                                    contentDescription = "$route Icon",
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            }
                        )
                    }
                }
            }
        }
    ) {
        innerPadding ->
        Box(
            modifier = Modifier.fillMaxSize()
        ) {

            NavHost(
                navController = localTabController,
                startDestination = Screen.HOME,
                modifier = Modifier.padding(top = innerPadding.calculateTopPadding(), bottom = 96.dp)
            ) {
                composable(Screen.HOME) { HomeScreen(modifier = Modifier, homeViewModel = homeViewModel) }
                composable(Screen.SEARCH) { SearchScreen(modifier = Modifier, playerViewModel = playerViewModel) }
                composable(Screen.LIBRARY) { LibraryScreen(modifier = Modifier, playerViewModel = playerViewModel) }
            }
        }
    }
}
