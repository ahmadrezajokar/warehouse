package com.example.warehouse.network

import com.example.warehouse.model.Bikes
import com.example.warehouse.model.Documents
import retrofit2.Response
import retrofit2.http.*
import com.example.warehouse.model.Model
import com.example.warehouse.model.User
import okhttp3.ResponseBody


interface Api {

    @Headers(Contents.API_KEY)
    @GET(Contents.GET_BIKES)
    suspend fun get(): Response<List<Bikes>>

    @Headers(Contents.API_KEY)
    @POST(Contents.POST_BIKES)
    suspend fun create(
        @retrofit2.http.Body bikes: Bikes?,
    ): Response<Bikes?>

    @Headers(Contents.API_KEY)
    @GET(Contents.GET_USER)
    suspend fun getUser(): Response<List<User>>

    @Headers(Contents.API_KEY)
    @GET(Contents.GET_USER_CodeMile)
    suspend fun getUserCodeMli(@Path("codeMili") codeMli: String): Response<List<User>>

    @Headers(Contents.API_KEY)
    @GET(Contents.POST_BIKES_GET_NU)
    suspend fun getNumberBikes(@Path("numberBikes") numberBikes: Long): Response<List<Bikes>>

    @Headers(Contents.API_KEY)
    @POST(Contents.POST_BODY)
    suspend fun createBody(
        @retrofit2.http.Body model: Model?,
    ): Response<Model?>


    @Headers(Contents.API_KEY)
    @POST(Contents.POST_BATH_BODY)
    suspend fun batchCreateBody(@retrofit2.http.Body model: Array<List<Model>?>,
    ): Response<List<Model>?>

    @Headers(Contents.API_KEY)
    @POST(Contents.POST_COMMAND)
    suspend fun createCommand(
        @retrofit2.http.Body model: Model?,
    ): Response<Model?>

    @Headers(Contents.API_KEY)
    @POST(Contents.POST_BACKWHEEL)
    suspend fun createBackWheel(
        @retrofit2.http.Body model: Model?,
    ): Response<Model?>

    @Headers(Contents.API_KEY)
    @POST(Contents.POST_FRONTWHEEL)
    suspend fun createFrontWheel(
        @retrofit2.http.Body model: Model?,
    ): Response<Model?>

    @Headers(Contents.API_KEY)
    @POST(Contents.POST_LOCK)
    suspend fun createLock(
        @retrofit2.http.Body model: Model?,
    ): Response<Model?>


    @Headers(Contents.API_KEY)
    @POST(Contents.POST_STIRRUP)
    suspend fun createStirrup(
        @retrofit2.http.Body model: Model?,
    ): Response<Model?>

    @Headers(Contents.API_KEY)
    @POST(Contents.POST_SADDLE)
    suspend fun createTheSaddle(
        @retrofit2.http.Body model: Model?,
    ): Response<Model?>


    @Headers(Contents.API_KEY)
    @POST(Contents.POST_USER)
    suspend fun createUser(
        @Body user: User?,
    ): Response<User?>


    @Headers(Contents.API_KEY)
    @POST(Contents.POST_USER_U)
    suspend fun updateUser(@Body user: User, @Path("codeMli") codeMli: String): Response<User>


    @Headers(Contents.API_KEY)
    @POST(Contents.POST_BATH_COMMAND)
    suspend fun batchCreateCommand(
        @retrofit2.http.Body model: List<Model>?,
    ): Response<List<Model>?>

    @Headers(Contents.API_KEY)
    @POST(Contents.POST_BATH_backWheel)
    suspend fun batchCreateBackWheel(
        @retrofit2.http.Body model: List<Model>?,
    ): Response<List<Model>?>

    @Headers(Contents.API_KEY)
    @POST(Contents.POST_BATH_frontWheel)
    suspend fun batchCreateFrontWheel(
        @retrofit2.http.Body model: List<Model>?,
    ): Response<List<Model>?>

    @Headers(Contents.API_KEY)
    @POST(Contents.POST_BATH_lock)
    suspend fun batchCreateLock(
        @retrofit2.http.Body model: List<Model>?,
    ): Response<List<Model>?>

    @Headers(Contents.API_KEY)
    @POST(Contents.POST_BATH_stirrup)
    suspend fun batchCreateStirrup(
        @retrofit2.http.Body model: List<Model>?,
    ): Response<List<Model>?>

    @Headers(Contents.API_KEY)
    @POST(Contents.POST_BATH_saddle)
    suspend fun batchCreateSaddle(
        @retrofit2.http.Body model: List<Model>?,
    ): Response<List<Model>?>

    @Headers(Contents.API_KEY)
    @POST(Contents.POST_DOCUMENTS)
    suspend fun createDocuments(@retrofit2.http.Body model: Documents?): Response<Documents?>


}