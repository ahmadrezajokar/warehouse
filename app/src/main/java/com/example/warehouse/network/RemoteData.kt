package com.example.warehouse.network

import com.example.warehouse.model.Bikes
import com.example.warehouse.model.Model
import javax.inject.Inject

class RemoteData @Inject constructor(private val api: Api) {

    suspend fun getBikes() = api.get()
    suspend fun create(bikes: Bikes) = api.create(bikes)
    suspend fun createBody(model: Model) = api.createBody(model)
    suspend fun createCommand(model: Model) = api.createCommand(model)
    suspend fun createBackWheel(model: Model) = api.createBackWheel(model)

    suspend fun getBody() = api.getBody()
}