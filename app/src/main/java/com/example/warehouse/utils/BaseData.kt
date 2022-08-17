package com.example.warehouse.utils

import android.content.Context
import android.content.Intent
import javax.inject.Singleton

@Singleton
open class BaseData {
     fun intent(classStart: Context, classFinish:Class<*>):Intent{
        val intent = Intent(classStart,classFinish)
         classStart.startActivity(intent)
         return intent
    }


}