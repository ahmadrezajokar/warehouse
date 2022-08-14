package com.example.warehouse.network

import com.example.warehouse.model.Bikes
import com.example.warehouse.model.Documents
import com.example.warehouse.model.Model
import com.example.warehouse.model.User
import javax.inject.Inject

class RemoteData @Inject constructor(private val api: Api) {

    suspend fun getBikes() = api.get()
    suspend fun create(bikes: Bikes) = api.create(bikes)
    suspend fun createBody(model: Model) = api.createBody(model)
    suspend fun batchCreateBody(model: Array<List<Model>?>) = api.batchCreateBody(model)
    suspend fun createCommand(model: Model) = api.createCommand(model)
    suspend fun createBackWheel(model: Model) = api.createBackWheel(model)
    suspend fun createFrontWheel(model: Model) = api.createFrontWheel(model)
    suspend fun createLock(model: Model) = api.createLock(model)
    suspend fun createStirrup(model: Model) = api.createStirrup(model)
    suspend fun createTheSaddle(model: Model) = api.createTheSaddle(model)
    suspend fun createUser(user: User) = api.createUser(user)
    suspend fun getUser() = api.getUser()
    suspend fun getUserCodMli(codeMli:String) = api.getUserCodeMli(codeMli)
    suspend fun getNumberBikes(numberBikes:Long) = api.getNumberBikes(numberBikes)
    suspend fun updateUser(user: User,codeMli:String) = api.updateUser(user,codeMli)

    suspend fun batchCreateCommand(model: List<Model>) = api.batchCreateCommand(model)
    suspend fun batchCreateBackWheel(model: List<Model>) = api.batchCreateBackWheel(model)
    suspend fun batchCreateFrontWheel(model: List<Model>) = api.batchCreateFrontWheel(model)
    suspend fun batchCreateLock(model: List<Model>) = api.batchCreateLock(model)
    suspend fun batchCreateStirrup(model: List<Model>) = api.batchCreateStirrup(model)
    suspend fun batchCreateSaddle(model: List<Model>) = api.batchCreateSaddle(model)
    suspend fun createDocuments(model: Documents) = api.createDocuments(model)

}