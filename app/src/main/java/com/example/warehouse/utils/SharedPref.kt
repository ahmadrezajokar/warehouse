package com.example.warehouse.utils

import android.content.Context
import android.content.SharedPreferences
import android.text.method.TextKeyListener.clear
import javax.inject.Inject


class SharedPref @Inject constructor(context: Context) {

    private val preferences: SharedPreferences =
        context.getSharedPreferences("pref", Context.MODE_PRIVATE)


    private val editor = preferences.edit()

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


    fun saveKeyAccount(a:Int){
        var editor = preferences.edit()
        editor.putInt("key", a)
        editor.apply()
    }

    fun findKeyAccount() = preferences.getInt("key", 0)


    fun saveNumberBikes(number: String? = null){
        number.let { editor.putString("number", it) }
        editor.apply()
    }

    fun findNumberBikes() = preferences.getString("number", null)

    fun saveIdUser(plus: String) {
        var editor = preferences.edit()
        editor.putString("idUser", plus)
        editor.apply()
    }

    fun findIdUser() = preferences.getString("idUser", "0")


    fun saveDataRegister(name: String? = null, lastName: String? = null, NationalCode: String? = null, Iemi: String? = null, phone: String? = null, password: String? = null) {
        var editor = preferences.edit()
        editor.putString("name", name)
        editor.putString("lastName", lastName)
        editor.putString("codeMli", NationalCode)
        editor.putString("Iemi", Iemi)
        editor.putString("phone", phone)
        editor.putString("password", password)
        editor.apply()
    }

    fun saveNumberSaveBikes(NumberSaveBikes:Int){
        editor.putInt("NumberSaveBikes",NumberSaveBikes)
        editor.apply()

    }
    fun findNameRegister() = preferences.getString("name", "")
    fun findLastNameRegister() = preferences.getString("lastName", "")
    fun findNationalCodeRegister() = preferences.getString("codeMli", "")
    fun findIemiRegister() = preferences.getString("Iemi", "")
    fun findPhoneRegister() = preferences.getString("phone", "")
    fun findPasswordRegister() = preferences.getString("password", "")
    fun findNumberSaveBikes() = preferences.getInt("NumberSaveBikes",0)
    fun saveidBikes(bikes: Long? = null) {
        var editor = preferences.edit()
        bikes?.let { editor.putLong("idBiles", it) }
        editor.apply()
    }
    fun findidBikes() = preferences.getLong("idBiles", 0)


//    fun clearNumberBikes(){
//        editor.clear()
//        editor.apply()
//    }
}

