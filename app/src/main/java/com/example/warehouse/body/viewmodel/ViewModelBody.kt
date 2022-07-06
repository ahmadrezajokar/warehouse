package com.example.warehouse.body.viewmodel

import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.warehouse.Application
import com.example.warehouse.body.Body
import com.example.warehouse.body.repository.RepositoryBody
import com.example.warehouse.network.NetworkResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class ViewModelBody @Inject constructor
    (
    private val repositoryBody: RepositoryBody
) : ViewModel(){
    private val _response: MutableLiveData<NetworkResult<Body>> = MutableLiveData()
    val response: MutableLiveData<NetworkResult<Body>> = _response
    fun fetchBodyResponse() = viewModelScope.launch(Dispatchers.IO) {
            repositoryBody.getData().collect { values ->
                _response.value = values
            }
        }
}