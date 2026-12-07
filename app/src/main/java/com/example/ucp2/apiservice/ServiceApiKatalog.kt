package com.example.ucp2.apiservice

import com.example.ucp2.modeldata.*
import retrofit2.Response
import retrofit2.http.*

interface ServiceApiKatalog {

    @POST("api/v1/auth/login")
    suspend fun login(@Body request: LoginRequest): Response<LoginResponse>

    @GET("api/v1/hewan")
    suspend fun getKatalog(@Query("search") search: String? = null): Response<ListKatalogResponse>

    @GET("api/v1/hewan/{id}")
    suspend fun getSatuKatalog(@Path("id") id: Int): Response<KatalogResponse>

    @POST("api/v1/hewan")
    suspend fun postKatalog(@Body dataKatalog: DataKatalog): Response<Void>

    @PUT("api/v1/hewan/{id}")
    suspend fun editKatalog(@Path("id") id: Int, @Body dataKatalog: DataKatalog): Response<Void>

    @DELETE("api/v1/hewan/{id}")
    suspend fun deleteKatalog(@Path("id") id: Int): Response<Void>
}