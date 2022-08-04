package com.example.warehouse.network

import com.example.warehouse.model.Bikes
import com.example.warehouse.model.Model
import com.example.warehouse.model.User
import javax.inject.Inject

class RemoteData @Inject constructor(private val api: Api) {

    suspend fun getBikes() = api.get()
    suspend fun create(bikes: Bikes) = api.create(bikes)
    suspend fun createBody(model: Model) = api.createBody(model)
    suspend fun createBatchBody(model: List<Model>) = api.createBatchBody(model)
    suspend fun batchCreateBody(model: List<Model>) = api.batchCreateBody(model)
    suspend fun createCommand(model: Model) = api.createCommand(model)
    suspend fun createBackWheel(model: Model) = api.createBackWheel(model)
    suspend fun createFrontWheel(model: Model) = api.createFrontWheel(model)
    suspend fun createLock(model: Model) = api.createLock(model)
    suspend fun createStirrup(model: Model) = api.createStirrup(model)
    suspend fun createTheSaddle(model: Model) = api.createTheSaddle(model)
    suspend fun createUser(user: User) = api.createUser(user)
    suspend fun getUser() = api.getUser()
    suspend fun getUserCodMli(codeMli:String) = api.getUserCodeMli(codeMli)
    suspend fun updateUser(user: User,codeMli:String) = api.updateUser(user,codeMli)
}