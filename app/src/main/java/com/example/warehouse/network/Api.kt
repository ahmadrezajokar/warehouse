package com.example.warehouse.network

import com.example.warehouse.Bikes
import retrofit2.Response
import retrofit2.http.*
import com.example.warehouse.Body


interface Api {

        @GET(Contents.GET_Bikes)
        suspend fun get(): Response<List<Bikes>>

        @POST(Contents.POST_PRODUCT)
        suspend fun create(@retrofit2.http.Body bikes: Bikes?): Response<Bikes?>


        @GET(Contents.GET_Body)
        suspend fun getBody(): Response<List<Body>>

        @POST(Contents.POST_body)
        suspend fun createBody(@retrofit2.http.Body body: Body?): Response<Body?>

}