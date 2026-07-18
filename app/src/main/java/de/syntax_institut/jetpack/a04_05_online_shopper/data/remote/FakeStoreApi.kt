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

import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory


// TODO: ┏━ TASK #1.2 | #635
// TODO: ┗━ Api Grundgerüst erstellen

// Hier steht Grundgerüst für API Anfragen
interface FakeStoreApiService


// Hier baut Retrofit Zugriff zur API
object FakeStoreApi {
    private const val BASE_URL = "https://fakestoreapi.com/"

    private val moshi = Moshi.Builder()
        .add(KotlinJsonAdapterFactory())
        .build()

    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(MoshiConverterFactory.create(moshi))
        .build()

    val retrofitService: FakeStoreApiService by lazy {
        retrofit.create(FakeStoreApiService::class.java)
    }
}
