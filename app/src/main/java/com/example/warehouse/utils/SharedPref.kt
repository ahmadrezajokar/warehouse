package com.example.warehouse.utils

import android.content.Context
import android.content.SharedPreferences
import com.example.warehouse.Application
import javax.inject.Inject


class SharedPref @Inject constructor(application: Application) {

    private val preferences: SharedPreferences =
        application.getSharedPreferences("pref", Context.MODE_PRIVATE)


    fun saveData(name: String, anInt: Int) {
        var editor = preferences.edit()
        editor.putString("name", name)
        editor.putInt("anInt", anInt)
        editor.apply()
    }

    fun savePosition(users: Int){
        var editor = preferences.edit()
        editor.putInt("users", users)
    }
    fun findNameDataBody() = preferences.getString("name", "")
    fun findAnIntDataBody() = preferences.getInt("anInt", 0)
    fun findPosition() = preferences.getInt("users", 0)
}

