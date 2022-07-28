package com.example.warehouse.repository

import androidx.lifecycle.viewModelScope
import com.example.warehouse.network.RemoteData
import com.example.warehouse.model.Bikes
import com.example.warehouse.model.Model
import com.example.warehouse.network.BaseApiResponse
import com.example.warehouse.network.NetworkResult

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.launch
import javax.inject.Inject


class Repository @Inject constructor(
    private val remoteData: RemoteData,
) : BaseApiResponse() {
    fun getData(): Flow<NetworkResult<List<Bikes>>> {
        return flow<NetworkResult<List<Bikes>>> {
            emit(safeApiCall { remoteData.getBikes() })
        }.flowOn(Dispatchers.IO)
    }

    suspend fun create(bikes: Bikes) = remoteData.create(bikes)


    fun getBody(): Flow<NetworkResult<List<Model>>> {
        return flow<NetworkResult<List<Model>>> {
            emit(safeApiCall { remoteData.getBody() })
        }.flowOn(Dispatchers.IO)
    }

    suspend fun createBody(model: Model) = remoteData.createBody(model)
    suspend fun batchCreateBody(model: List<Model>) = remoteData.batchCreateBody(model)
    suspend fun createCommand(model: Model) = remoteData.createCommand(model)
    suspend fun createBackWheel(model: Model) = remoteData.createBackWheel(model)
    suspend fun createFrontWheel(model: Model) = remoteData.createFrontWheel(model)
    suspend fun createLock(model: Model) = remoteData.createLock(model)
    suspend fun createStirrup(model: Model) = remoteData.createStirrup(model)
    suspend fun createTheSaddle(model: Model) = remoteData.createTheSaddle(model)

}