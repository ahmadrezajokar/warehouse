package com.example.warehouse.repository

import com.example.warehouse.network.RemoteData
import com.example.warehouse.Bikes
import com.example.warehouse.Body
import com.example.warehouse.network.BaseApiResponse
import com.example.warehouse.network.NetworkResult

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject


class Repository @Inject  constructor(
    private val remoteData: RemoteData
) : BaseApiResponse() {
     fun getData(): Flow<NetworkResult<List<Bikes>>> {
        return flow<NetworkResult<List<Bikes>>> {
            emit(safeApiCall { remoteData.getBikes() })
        }.flowOn(Dispatchers.IO)
    }

    suspend fun create(bikes: Bikes) = remoteData.create(bikes)


    fun getBody(): Flow<NetworkResult<List<Body>>> {
        return flow<NetworkResult<List<Body>>> {
            emit(safeApiCall { remoteData.getBody() })
        }.flowOn(Dispatchers.IO)
    }

    suspend fun createBody(body: Body) = remoteData.createBody(body)
}