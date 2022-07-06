package com.example.warehouse

import android.content.Context
import android.content.SharedPreferences
import android.view.autofill.AutofillValue
import retrofit2.http.Url

class SharedPref(private val context: Context) {

    private val pref: SharedPreferences = context.getSharedPreferences("data0", Context.MODE_PRIVATE)

    private val editor = pref.edit()

    fun setData(data: Boolean) {
        editor.putBoolean("key",data)
    }

    fun getData() = pref.getBoolean("key",false);

    fun setUrl(url:String){
        editor.putString("url",url)
    }

    fun getUrl() = pref.getString("url","");
}