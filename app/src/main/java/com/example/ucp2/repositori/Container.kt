package com.example.ucp2.repositori

import android.content.Context
import com.example.ucp2.apiservice.AuthInterceptor
import com.example.ucp2.apiservice.ServiceApiKatalog
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

interface ContainerApp {
    val tokenManager: TokenManager
    val repositoryAuth: RepositoryAuth
    val repositoryKatalog: RepositoryKatalog
}

class DefaultContainerApp(context: Context) : ContainerApp {
    // Emulator: 10.0.2.2 | HP fisik: IP laptop. Ganti PORT sesuai backend.
    private val baseUrl = "http://10.0.2.2:3000/"

    override val tokenManager = TokenManager(context)

    private val client = OkHttpClient.Builder()
        .addInterceptor(AuthInterceptor(tokenManager))
        .addInterceptor(HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        })
        .build()

    private val serviceApi: ServiceApiKatalog = Retrofit.Builder()
        .baseUrl(baseUrl)
        .client(client)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(ServiceApiKatalog::class.java)

    override val repositoryAuth = RepositoryAuth(serviceApi, tokenManager)
    override val repositoryKatalog: RepositoryKatalog = JaringanRepositoryKatalog(serviceApi)
}