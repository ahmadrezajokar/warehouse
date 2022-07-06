package com.example.warehouse.network

import com.example.warehouse.body.Body
import kotlinx.coroutines.flow.Flow
import retrofit2.Response
import retrofit2.http.GET

interface Api {

        @GET(Contents.RANDOM_URL)
        fun getBody(): Response<Body>


}