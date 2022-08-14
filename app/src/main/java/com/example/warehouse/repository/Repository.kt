package com.example.warehouse.repository

import com.example.warehouse.network.RemoteData
import com.example.warehouse.model.Bikes
import com.example.warehouse.model.Documents
import com.example.warehouse.model.Model
import com.example.warehouse.model.User
import com.example.warehouse.network.BaseApiResponse
import com.example.warehouse.network.NetworkResult

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject


class Repository @Inject constructor(
    private val remoteData: RemoteData,
) : BaseApiResponse() {
    fun getData(): Flow<NetworkResult<List<Bikes>>> {
        return flow<NetworkResult<List<Bikes>>> {
            emit(safeApiCall { remoteData.getBikes() })
        }.flowOn(Dispatchers.IO)
    }

    fun getUserCodMli(codeMli: String): Flow<NetworkResult<List<User>>> {
        return flow<NetworkResult<List<User>>> {
            emit(safeApiCall { remoteData.getUserCodMli(codeMli) })
        }.flowOn(Dispatchers.IO)
    }
    fun getNumberBikes(numberBikes: Long): Flow<NetworkResult<List<Bikes>>> {
        return flow<NetworkResult<List<Bikes>>> {
            emit(safeApiCall { remoteData.getNumberBikes(numberBikes) })
        }.flowOn(Dispatchers.IO)
    }

    // suspend fun getUserCodMli(codeMli: String) = remoteData.getUserCodMli(codeMli)
    suspend fun create(bikes: Bikes) = remoteData.create(bikes)


    fun getUser(): Flow<NetworkResult<List<User>>> {
        return flow<NetworkResult<List<User>>> {
            emit(safeApiCall { remoteData.getUser() })
        }.flowOn(Dispatchers.IO)
    }

    suspend fun createBody(model: Model) = remoteData.createBody(model)
    suspend fun batchCreateBody(model: Array<List<Model>?>) = remoteData.batchCreateBody(model)
    suspend fun createCommand(model: Model) = remoteData.createCommand(model)
    suspend fun createBackWheel(model: Model) = remoteData.createBackWheel(model)
    suspend fun createFrontWheel(model: Model) = remoteData.createFrontWheel(model)
    suspend fun createLock(model: Model) = remoteData.createLock(model)
    suspend fun createStirrup(model: Model) = remoteData.createStirrup(model)
    suspend fun createTheSaddle(model: Model) = remoteData.createTheSaddle(model)
    suspend fun createUser(user: User) = remoteData.createUser(user)
    suspend fun updateUser(user: User,codeMli: String) = remoteData.updateUser(user,codeMli)
    suspend fun batchCreateCommand(model: List<Model>) = remoteData.batchCreateCommand(model)
    suspend fun batchCreateBackWheel(model: List<Model>) = remoteData.batchCreateBackWheel(model)
    suspend fun batchCreateFrontWheel(model: List<Model>) = remoteData.batchCreateFrontWheel(model)
    suspend fun batchCreateLock(model: List<Model>) = remoteData.batchCreateLock(model)
    suspend fun batchCreateStirrup(model: List<Model>) = remoteData.batchCreateStirrup(model)
    suspend fun batchCreateSaddle(model: List<Model>) = remoteData.batchCreateSaddle(model)
    suspend fun createDocuments(model: Documents) = remoteData.createDocuments(model)

}