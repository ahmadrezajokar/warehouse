package com.example.warehouse.network

import com.example.warehouse.model.Bikes
import retrofit2.Response
import retrofit2.http.*
import com.example.warehouse.model.Model


interface Api {

    @Headers(Contents.API_KEY)
    @GET(Contents.GET_Bikes)
    suspend fun get(): Response<List<Bikes>>

    @Headers(Contents.API_KEY)
    @POST(Contents.POST_bikes)
    suspend fun create(
        @retrofit2.http.Body bikes: Bikes?,
    ): Response<Bikes?>

    @Headers(Contents.API_KEY)
    @GET(Contents.GET_Body)
    suspend fun getBody(): Response<List<Model>>

    @Headers(Contents.API_KEY)
    @POST(Contents.POST_Body)
    suspend fun createBody(
        @retrofit2.http.Body model: Model?,
    ): Response<Model?>

    @Headers(Contents.API_KEY)
    @POST(Contents.POST_BatchBody)
    suspend fun batchCreateBody(
        @retrofit2.http.Body model: List<Model>?,
    ): Response<List<Model>?>

    @Headers(Contents.API_KEY)
    @POST(Contents.POST_Command)
    suspend fun createCommand(
        @retrofit2.http.Body model: Model?,
    ): Response<Model?>

    @Headers(Contents.API_KEY)
    @POST(Contents.POST_Back_Wheel)
    suspend fun createBackWheel(
        @retrofit2.http.Body model: Model?,
    ): Response<Model?>

    @Headers(Contents.API_KEY)
    @POST(Contents.POST_FrontWheel)
    suspend fun createFrontWheel(
        @retrofit2.http.Body model: Model?,
    ): Response<Model?>

    @Headers(Contents.API_KEY)
    @POST(Contents.POST_Lock)
    suspend fun createLock(
        @retrofit2.http.Body model: Model?,
    ): Response<Model?>


    @Headers(Contents.API_KEY)
    @POST(Contents.Post_STIRRUP)
    suspend fun createStirrup(
        @retrofit2.http.Body model: Model?,
    ): Response<Model?>

    @Headers(Contents.API_KEY)
    @POST(Contents.POST_Saddle)
    suspend fun createTheSaddle(
        @retrofit2.http.Body model: Model?,
    ): Response<Model?>

}