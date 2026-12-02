package com.vanshtyagi.findit.data.local

import android.content.Context
import android.content.SharedPreferences
import com.google.gson.Gson
import com.vanshtyagi.findit.data.remote.UserDto

/**
 * Persists the signed-in user's JWT token and profile across app restarts.
 * Item caching is handled reactively by Room ([FindItDatabase] / [ItemDao]).
 */
class LocalCacheManager(context: Context) {

    private val prefs: SharedPreferences =
        context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    private val gson = Gson()

    fun getUserSession(): Pair<String, UserDto>? {
        val token = prefs.getString(KEY_USER_TOKEN, null) ?: return null
        val userJson = prefs.getString(KEY_CURRENT_USER, null) ?: return null
        return try {
            val user = gson.fromJson(userJson, UserDto::class.java) ?: return null
            token to user
        } catch (_: Exception) {
            null
        }
    }

    fun saveUserSession(token: String, user: UserDto) {
        try {
            prefs.edit()
                .putString(KEY_USER_TOKEN, token)
                .putString(KEY_CURRENT_USER, gson.toJson(user))
                .apply()
        } catch (_: Exception) {
            // Ignore serialization failures.
        }
    }

    fun updateCachedUser(user: UserDto) {
        if (prefs.getString(KEY_USER_TOKEN, null) == null) return
        try {
            prefs.edit()
                .putString(KEY_CURRENT_USER, gson.toJson(user))
                .apply()
        } catch (_: Exception) {
            // Ignore serialization failures.
        }
    }

    fun clearUserSession() {
        prefs.edit()
            .remove(KEY_USER_TOKEN)
            .remove(KEY_CURRENT_USER)
            .apply()
    }

    private companion object {
        const val PREFS_NAME = "findit_cache_prefs"
        const val KEY_USER_TOKEN = "user_token"
        const val KEY_CURRENT_USER = "current_user"
    }
}
