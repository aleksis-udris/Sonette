package com.arcrevisor.sonette.data

import com.arcrevisor.sonette.R
import android.content.Context
import android.util.Log
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "song_metadata")

@Singleton
class SongMetadataRepo@Inject constructor(
    @ApplicationContext private val context: Context
) {
    companion object {
        val LAST_PLAYED_TITLE_KEY = stringPreferencesKey("last_played_title")
        val LAST_PLAYED_ARTISTS_KEY = stringPreferencesKey("last_played_artists")
        val LAST_PLAYED_COVER_ID_KEY = intPreferencesKey("last_played_cover")
        val LAST_PLAYED_POSITION_KEY = longPreferencesKey("last_played_position")
    }

    suspend fun saveLastPlayedSong(
        artists: List<String>,
        title: String,
        coverId: Int,
        position: Long
    ) {
        Log.println(Log.INFO, "SongRepo", "$artists $title $coverId")
        context.dataStore.edit { preferences ->
            preferences[LAST_PLAYED_ARTISTS_KEY] = artists.joinToString(separator = "|||")
            preferences[LAST_PLAYED_TITLE_KEY] = title
            preferences[LAST_PLAYED_COVER_ID_KEY] = coverId
            preferences[LAST_PLAYED_POSITION_KEY] = position
        }
    }

    val lastPlayedTitle: Flow<String?> = context.dataStore.data.map {
        preferences ->
        val ye = preferences[LAST_PLAYED_TITLE_KEY]
        Log.println(Log.INFO, "MiniPlayer", "$ye")
        ye
    }

    val lastPlayedArtists: Flow<List<String>> = context.dataStore.data.map {
        preferences ->
        val savedArtists = preferences[LAST_PLAYED_ARTISTS_KEY]?: ""
        val ye = if (!savedArtists.isEmpty()) savedArtists.split("|||") else emptyList()
        Log.println(Log.INFO, "MiniPlayer", "$ye")
        ye
    }

    val lastPlayedCover: Flow<Int?> = context.dataStore.data.map {
        preferences -> val ye = preferences[LAST_PLAYED_COVER_ID_KEY]?: R.drawable.no_cover_dark
        Log.println(Log.INFO, "MiniPlayer", "$ye")
        ye
    }

    val lastPlayerPosition: Flow<Long> = context.dataStore.data.map {
        preferences -> preferences[LAST_PLAYED_POSITION_KEY]?: 0
    }
}