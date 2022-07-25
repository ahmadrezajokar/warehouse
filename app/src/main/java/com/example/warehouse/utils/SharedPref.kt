package com.example.warehouse.utils

import android.content.Context
import android.content.SharedPreferences
import com.example.warehouse.Application
import javax.inject.Inject


class SharedPref @Inject constructor(application: Application) {

    private val preferences: SharedPreferences =
        application.getSharedPreferences("pref", Context.MODE_PRIVATE)


    fun saveDataBody(name: String, anInt: Int, users: Int) {
        var editor = preferences.edit()
        editor.putString("name", name)
        editor.putInt("anInt", anInt)
        editor.putInt("users", users)
        editor.apply()
    }

    fun findSDataBody() = preferences.getString("name", "")
    fun findAIDataBody() = preferences.getInt("anInt", 0)
    fun findUDataBody() = preferences.getInt("users", 0)


    fun save(name: String) {
        var editor = preferences.edit()
        editor.putString("url", name)
        editor.apply()
    }

    fun get() = preferences.getString("url", "")

}

