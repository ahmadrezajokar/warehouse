package com.example.warehouse.network

import com.example.warehouse.Products
import javax.inject.Inject

class RemoteData @Inject constructor(private val api: Api) {

    suspend fun getBody() = api.get()
    suspend fun create(products: Products) = api.create(products)
}