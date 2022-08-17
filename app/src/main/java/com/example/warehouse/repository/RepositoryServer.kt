package com.example.warehouse.repository

import com.example.warehouse.network.RemoteData
import com.example.warehouse.model.Bikes
import com.example.warehouse.model.Documents
import com.example.warehouse.model.Model
import com.example.warehouse.model.Users
import com.example.warehouse.network.BaseApiResponse
import com.example.warehouse.network.NetworkResult

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject


class RepositoryServer @Inject constructor(
    private val remoteData: RemoteData,
) : BaseApiResponse() {
    fun findBikesAll(): Flow<NetworkResult<List<Bikes>>> {
        return flow<NetworkResult<List<Bikes>>> {
            emit(safeApiCall { remoteData.findBikesAll() })
        }.flowOn(Dispatchers.IO)
    }

    fun findNationalCodeByUsers(codeMli: String): Flow<NetworkResult<List<Users>>> {
        return flow<NetworkResult<List<Users>>> {
            emit(safeApiCall { remoteData.findNationalCodeByUsers(codeMli) })
        }.flowOn(Dispatchers.IO)
    }

    fun fetchResponseNumberBikes(numberBikes: Long): Flow<NetworkResult<List<Bikes>>> {
        return flow<NetworkResult<List<Bikes>>> {
            emit(safeApiCall { remoteData.findResponseNumberBikes(numberBikes) })
        }.flowOn(Dispatchers.IO)
    }

    suspend fun createBikes(bikes: Bikes) = remoteData.createBikes(bikes)

    fun findDataUserAll(): Flow<NetworkResult<List<Users>>> {
        return flow<NetworkResult<List<Users>>> {
            emit(safeApiCall { remoteData.findDataUserAll() })
        }.flowOn(Dispatchers.IO)
    }
    suspend fun createBody(model: Model) = remoteData.createBody(model)
    suspend fun createCommand(model: Model) = remoteData.createCommand(model)
    suspend fun createBackWheel(model: Model) = remoteData.createBackWheel(model)
    suspend fun createFrontWheel(model: Model) = remoteData.createFrontWheel(model)
    suspend fun createLock(model: Model) = remoteData.createLock(model)
    suspend fun createStirrup(model: Model) = remoteData.createStirrup(model)
    suspend fun createTheSaddle(model: Model) = remoteData.createTheSaddle(model)
    suspend fun createUser(users: Users) = remoteData.createUser(users)
    suspend fun updateUser(users: Users, nationalCode: String) = remoteData.updateUser(users, nationalCode)
    suspend fun batchCreateCommand(model: List<Model>) = remoteData.batchCreateCommand(model)
    suspend fun batchCreateBackWheel(model: List<Model>) = remoteData.batchCreateBackWheel(model)
    suspend fun batchCreateFrontWheel(model: List<Model>) = remoteData.batchCreateFrontWheel(model)
    suspend fun batchCreateLock(model: List<Model>) = remoteData.batchCreateLock(model)
    suspend fun batchCreateStirrup(model: List<Model>) = remoteData.batchCreateStirrup(model)
    suspend fun batchCreateSaddle(model: List<Model>) = remoteData.batchCreateSaddle(model)
    suspend fun createDocuments(documents: Documents) = remoteData.createDocuments(documents)
    suspend fun batchCreateBody(model: Array<List<Model>?>) = remoteData.batchCreateBody(model)

}