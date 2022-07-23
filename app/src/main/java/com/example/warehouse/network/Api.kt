package com.example.warehouse.network

import com.example.warehouse.model.Bikes
import retrofit2.Response
import retrofit2.http.*
import com.example.warehouse.model.Model


interface Api {
        @GET(Contents.GET_Bikes)
        suspend fun get(): Response<List<Bikes>>

        @POST(Contents.POST_bikes)
        suspend fun create(@retrofit2.http.Body bikes: Bikes?): Response<Bikes?>


        @GET(Contents.GET_Body)
        suspend fun getBody(): Response<List<Model>>

        @POST(Contents.POST_Body)
        suspend fun createBody(@retrofit2.http.Body model: Model?): Response<Model?>

        @POST(Contents.POST_Command)
        suspend fun createCommand(@retrofit2.http.Body model: Model?): Response<Model?>

        @POST(Contents.POST_Back_Wheel)
        suspend fun createBackWheel(@retrofit2.http.Body model: Model?): Response<Model?>

}