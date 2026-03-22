package com.example.modernappjetpackcompose.data.local

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore("onboarding_prefs")

class OnboardingPreference(private val context: Context) {

    private val key = booleanPreferencesKey("onboarding_completed")

    val isCompleted = context.dataStore.data
        .map { prefs -> prefs[key] ?: false }

    suspend fun setCompleted() {
        context.dataStore.edit { prefs -> prefs[key] = true }
    }
}