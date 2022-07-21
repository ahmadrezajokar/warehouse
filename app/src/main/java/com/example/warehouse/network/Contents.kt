package com.example.warehouse.network

import com.example.warehouse.SharedPref
import kotlin.coroutines.coroutineContext

class Contents {
    companion object {
            const val BASE_URL = "http://192.168.1.99:8095/"
            const val GET_Bikes = "wareHouse/bikes/get"
            const val GET_Body = "wareHouse/body/get"
            const val POST_Body = "wareHouse/body/create"
            const val POST_Back_Wheel = "wareHouse/backWheel/create"
            const val POST_Command = "wareHouse/command/create"
            const val POST_bikes = "wareHouse/bikes/create"
            const val API_KEY = "Authorization: c4a1643d-2b58-4e0c-bbcc-ad07f90eceb3"
        }

}