package de.syntax_institut.jetpack.a04_05_online_shopper.data.remote

// app/src/main/java/de/syntax_institut/jetpack/a04_05_online_shopper/data/remote/FakeStoreApi.kt
// FakeStoreApi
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
// TODO: ║     FakeStoreApi.kt   ║
// TODO: ╚═══════════════════════╝

import de.syntax_institut.jetpack.a04_05_online_shopper.data.model.Product
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import kotlinx.coroutines.runBlocking
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query


// TODO: ┏━ TASK #1.2 | #635
// TODO: ┗━ Api Grundgerüst erstellen

// Hier steht Grundgerüst für API Anfragen
interface FakeStoreApiService {

    // TODO: ┏━ TASK #1.3 | #636
    // TODO: ┗━ Api Model und Endpunkt hinzufügen

    // Hier lädt API alle Artikel
    @GET("products")
    suspend fun getArticles(): Response<List<Product>>

    // TODO: ┏━ TASK #4.1 | #647
    // TODO: ┗━ API-Antwort limitieren

    // Hier lädt API begrenzte Artikel
    @GET("products")
    suspend fun getArticlesByLimit(@Query("limit") limit: Int): Response<List<Product>>

    // TODO: ┏━ TASK #4.3 | #649
    // TODO: ┗━ Produkte einer Kategorie auflisten

    // Hier lädt API Artikel einer Kategorie
    @GET("products/category/{category}")
    suspend fun getArticlesByCategory(@Path("category") category: String): Response<List<Product>>
}


// Hier baut Retrofit Zugriff zur API
object FakeStoreApi {
    private const val BASE_URL = "https://fakestoreapi.com/"

    private val moshi = Moshi.Builder()
        .add(KotlinJsonAdapterFactory())
        .build()

    // TODO: ┏━ TASK #2.3 | #641
    // TODO: ┗━ LoggingInterceptor einrichten

    // Hier loggt App API Anfragen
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

    val retrofitService: FakeStoreApiService by lazy {
        retrofit.create(FakeStoreApiService::class.java)
    }
}


// TODO: ┏━ TASK #1.3 | #636
// TODO: ┗━ Api Model und Endpunkt hinzufügen

// Hier testet main kurz die API
fun main() = runBlocking {
    val articles = FakeStoreApi.retrofitService.getArticlesByCategory("jewelery").body()
    println(articles)
}
