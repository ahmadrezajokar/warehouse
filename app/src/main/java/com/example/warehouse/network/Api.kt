package com.example.warehouse.network

import com.example.warehouse.Products
import retrofit2.Call
import retrofit2.Response
import retrofit2.http.*


interface Api {

        @GET(Contents.GET_PRODUCT)
        suspend fun get(): Response<List<Products>>

        @POST(Contents.POST_PRODUCT)
        suspend fun create(@Body products: Products?): Response<Products?>

}