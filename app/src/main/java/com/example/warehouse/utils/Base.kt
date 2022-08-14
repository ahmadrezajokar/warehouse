package com.example.warehouse.utils

import android.content.Context
import android.content.Intent
import javax.inject.Singleton

@Singleton
open class Base {

     fun intentData(context: Context,classtwo:Class<*>):Intent{
        val intent = Intent(context,classtwo)
        context.startActivity(intent)
         return intent
    }
}