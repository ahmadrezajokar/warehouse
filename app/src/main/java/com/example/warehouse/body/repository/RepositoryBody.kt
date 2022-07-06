package com.example.warehouse.body.repository

import com.example.warehouse.network.RemoteData
import com.example.warehouse.body.Body
import com.example.warehouse.network.BaseApiResponse
import com.example.warehouse.network.NetworkResult

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject


class RepositoryBody @Inject  constructor(
    private val remoteData: RemoteData
) : BaseApiResponse() {
     fun getData(): Flow<NetworkResult<Body>> {
        return flow<NetworkResult<Body>> {
            emit(safeApiCall { remoteData.getBody() })
        }.flowOn(Dispatchers.IO)
    }
}