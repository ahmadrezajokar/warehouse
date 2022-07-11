package com.example.warehouse.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.warehouse.Products
import com.example.warehouse.repository.Repository
import com.example.warehouse.network.NetworkResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class viewModel @Inject constructor
    (
    private val repository: Repository
) : ViewModel(){
    private val _response: MutableLiveData<NetworkResult<List<Products>>> = MutableLiveData()
    val response: MutableLiveData<NetworkResult<List<Products>>> = _response
    fun fetchResponse() = viewModelScope.launch {
            repository.getData().collect{ values -> _response.value = values }
    }

    fun create(products: Products) = viewModelScope.launch {
        repository.create(products)
    }
}