package com.example.learninglanguages.data.datastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "liked_members")

@Singleton
class LikedMembersDataStore @Inject constructor(
    @ApplicationContext private val context: Context
) {
    val likedMemberIds: Flow<Set<String>> = context.dataStore.data
        .map { preferences ->
            preferences[LIKED_MEMBERS_KEY] ?: emptySet()
        }

    suspend fun toggleLike(memberId: Int) {
        context.dataStore.edit { preferences ->
            val currentLiked = preferences[LIKED_MEMBERS_KEY] ?: emptySet()
            val memberIdStr = memberId.toString()
            val newLiked = if (currentLiked.contains(memberIdStr)) {
                currentLiked - memberIdStr
            } else {
                currentLiked + memberIdStr
            }
            preferences[LIKED_MEMBERS_KEY] = newLiked
        }
    }

    companion object{
        private val LIKED_MEMBERS_KEY = stringSetPreferencesKey("liked_member_ids")
    }
}
