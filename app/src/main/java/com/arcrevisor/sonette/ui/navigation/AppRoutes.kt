package com.arcrevisor.sonette.ui.navigation

import kotlinx.serialization.Serializable

// Main Scaffold
@Serializable object MainRoute

// Main Scaffold Subscreens
@Serializable object HomeTab
@Serializable object SearchTab
@Serializable object LibraryTab

// Static Scaffolds
@Serializable object SettingsRoute
@Serializable object AccountRoute
@Serializable object ListeningHistoryRoute

// Dyanmic Scaffolds
@Serializable data class AlbumRoute(val albumId: String)
@Serializable data class ArtistRoute(val artistId: String)
