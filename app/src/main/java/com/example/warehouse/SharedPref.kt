package com.example.warehouse

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit
import java.lang.reflect.Array
import java.lang.reflect.Array.getInt
import javax.inject.Inject


class SharedPref @Inject constructor(application: Application) {

    private val preferences: SharedPreferences =
        application.getSharedPreferences("pref", Context.MODE_PRIVATE)


    var name: String
        get() = getString(this@SharedPref.name to "")
        set(value) = put(this@SharedPref.name to value)

    var abooleaan: Boolean
        get() = getBoolean(aboolean to false)
        set(value) = put(aboolean to value)

    var bikes: Int
        get() = getInt(this@SharedPref.bikes to 0)
        set(value) = put(this@SharedPref.bikes to value)

    private fun getInt(pair: Pair<Int, Int>): Int =
        preferences.getInt(pair.first.toString(), pair.second)

    private fun getString(pair: Pair<String, String>): String =
        preferences.getString(pair.first, pair.second) ?: pair.second

    private fun getBoolean(pair: Pair<Boolean, Boolean>): Boolean =
        preferences.getBoolean(pair.first.toString(), pair.second)

    private fun <T> put(data: Pair<T, T>) {
        when (data.second) {
            is String -> edit { putString(data.first.toString(), data.second as String) }
            is Int -> edit { putInt(data.first.toString(), data.second as Int) }
            is Long -> edit { putLong(data.first.toString(), data.second as Long) }
            is Float -> edit { putFloat(data.first.toString(), data.second as Float) }
            is Boolean -> edit { putBoolean(data.first.toString(), data.second as Boolean) }
        }
    }

    private fun edit(action: SharedPreferences.Editor.() -> Unit) =
        preferences.edit { action() }

    companion object {
        private const val name = "at"
        private const val aboolean = false
        private const val USER_FAMILY_NAME = "user_family_name"
        private const val USER_DISPLAY_NAME = "user_display_name"
        private const val USER_EMAIL_ADDRESS = "user_email_address"
        private const val USER_PHOTO_URL = "user_photo_url"
        private const val NIGHT_MODE_ENABLED = "night_mode_enabled"
        private const val bikes = 0
    }
}
