package com.example.warehouse.repository

import com.example.warehouse.network.RemoteData
import com.example.warehouse.Products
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
     fun getData(): Flow<NetworkResult<List<Products>>> {
        return flow<NetworkResult<List<Products>>> {
            emit(safeApiCall { remoteData.getBody() })
        }.flowOn(Dispatchers.IO)
    }

    suspend fun create(products: Products) = remoteData.create(products)

}