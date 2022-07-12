package com.example.warehouse.network

import com.example.warehouse.Bikes
import com.example.warehouse.Body
import javax.inject.Inject

class RemoteData @Inject constructor(private val api: Api) {

    suspend fun getBikes() = api.get()
    suspend fun create(bikes: Bikes) = api.create(bikes)
    suspend fun createBody(body: Body) = api.createBody(body)

    suspend fun getBody() = api.getBody()
}