package com.example.warehouse.network

import retrofit2.http.GET
import retrofit2.http.POST

class Contents {
        companion object {
            const val BASE_URL = "http://192.168.1.99:8095/"
            const val GET_PRODUCT = "wareHouse/product/get"
            const val POST_PRODUCT = "wareHouse/product/create"
            const val API_KEY = "Authorization: c4a1643d-2b58-4e0c-bbcc-ad07f90eceb3"
        }
}