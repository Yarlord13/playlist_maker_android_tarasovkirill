package com.tacomo.playlist_maker_android_tarasovkirill.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.tacomo.playlist_maker_android_tarasovkirill.R
import com.tacomo.playlist_maker_android_tarasovkirill.ui.common.PlaceholderScreen
import com.tacomo.playlist_maker_android_tarasovkirill.ui.main.MainScreen
import com.tacomo.playlist_maker_android_tarasovkirill.ui.search.SearchScreen
import com.tacomo.playlist_maker_android_tarasovkirill.ui.search.SearchViewModel
import com.tacomo.playlist_maker_android_tarasovkirill.ui.settings.SettingsScreen

@Composable
fun PlaylistHost(
    navController: NavHostController,
    searchViewModel: SearchViewModel,
    modifier: Modifier = Modifier,
) {
    fun navigateTo(screen: Screen) {
        navController.navigate(screen.route)
    }

    fun navigateBack() {
        navController.popBackStack()
    }

    NavHost(
        navController = navController,
        startDestination = Screen.MAIN.route,
        modifier = modifier,
    ) {
        composable(Screen.MAIN.route) {
            MainScreen(
                onSearchClick = { navigateTo(Screen.SEARCH) },
                onPlaylistsClick = { navigateTo(Screen.PLAYLISTS) },
                onFavoritesClick = { navigateTo(Screen.FAVORITES) },
                onSettingsClick = { navigateTo(Screen.SETTINGS) },
            )
        }
        composable(Screen.SEARCH.route) {
            SearchScreen(
                onBackClick = ::navigateBack,
                viewModel = searchViewModel,
            )
        }
        composable(Screen.SETTINGS.route) {
            SettingsScreen(onBackClick = ::navigateBack)
        }
        composable(Screen.PLAYLISTS.route) {
            PlaceholderScreen(
                title = stringResource(R.string.playlists),
                message = stringResource(R.string.playlists_stub),
                onBackClick = ::navigateBack,
            )
        }
        composable(Screen.FAVORITES.route) {
            PlaceholderScreen(
                title = stringResource(R.string.favorites),
                message = stringResource(R.string.favorites_stub),
                onBackClick = ::navigateBack,
            )
        }
    }
}
