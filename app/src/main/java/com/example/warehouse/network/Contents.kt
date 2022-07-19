package com.example.warehouse.network

import retrofit2.http.GET
import retrofit2.http.POST

class Contents {
        companion object {
            const val BASE_URL = "http://192.168.1.99:8095/"
            const val GET_Bikes = "wareHouse/numBy/get"
            const val GET_Body = "wareHouse/body/get"
            const val GET_Back_Wheel= "wareHouse/backWheel/get"
            const val POST_body = "wareHouse/body/create"
            const val POST_Back_Wheel = "wareHouse/backWheel/create"
            const val POST_PRODUCT = "wareHouse/numBy/create"
            const val API_KEY = "Authorization: c4a1643d-2b58-4e0c-bbcc-ad07f90eceb3"
        }
}