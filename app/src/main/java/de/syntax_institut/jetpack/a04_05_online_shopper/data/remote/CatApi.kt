package de.syntax_institut.jetpack.a04_05_online_shopper.data.remote

// app/src/main/java/de/syntax_institut/jetpack/a04_05_online_shopper/data/remote/CatApi.kt
// CatApi
//
// Created by Arjang Khademi on 18.07.2026
/*
  ╔════════════════════════════════════════════════════════╗
  ║  █████╗ ██████╗      ██╗ ██╗  ██╗ ███╗   ██╗  ██████╗  ║
  ║ ██╔══██╗██╔══██╗     ██║ ██║  ██║ ████╗  ██║ ██╔════╝  ║
  ║ ███████║██████╔╝     ██║ ███████║ ██╔██╗ ██║ ██║  ███╗ ║
  ║ ██╔══██║██╔══██╗██   ██║ ╚════██║ ██║╚██╗██║ ██║   ██║ ║
  ║ ██║  ██║██║  ██║╚█████╔╝      ██║ ██║ ╚████║ ╚██████╔╝ ║
  ║ ╚═╝  ╚═╝╚═╝  ╚═╝ ╚════╝       ╚═╝ ╚═╝  ╚═══╝  ╚═════╝  ║
  ╚═════════════════════════════════════════ [ DEV TAG ] ══╝
*/

// TODO: ╔══ [ OnlineShopper ] ══╗
// TODO: ║       CatApi.kt       ║
// TODO: ╚═══════════════════════╝

import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import de.syntax_institut.jetpack.a04_05_online_shopper.data.model.CatImage
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Query


// TODO: ┏━ TASK #4.5 | #651
// TODO: ┗━ Cat API mit API Key

// Hier steht API für Katzenbilder
interface CatApiService {
    @GET("images/search")
    suspend fun getCatImages(
        @Header("x-api-key") apiKey: String,
        @Query("limit") limit: Int = 1
    ): Response<List<CatImage>>
}


// Hier baut Retrofit Cat API Zugriff
object CatApi {
    private const val BASE_URL = "https://api.thecatapi.com/v1/"

    private val moshi = Moshi.Builder()
        .add(KotlinJsonAdapterFactory())
        .build()

    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(loggingInterceptor)
        .build()

    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(okHttpClient)
        .addConverterFactory(MoshiConverterFactory.create(moshi))
        .build()

    val retrofitService: CatApiService by lazy {
        retrofit.create(CatApiService::class.java)
    }
}
