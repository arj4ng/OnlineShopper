package de.syntax_institut.jetpack.a04_05_online_shopper.ui

// app/src/main/java/de/syntax_institut/jetpack/a04_05_online_shopper/ui/ShopViewModel.kt
// ShopViewModel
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
// TODO: ║    ShopViewModel.kt   ║
// TODO: ╚═══════════════════════╝

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import de.syntax_institut.jetpack.a04_05_online_shopper.BuildConfig
import de.syntax_institut.jetpack.a04_05_online_shopper.data.model.Product
import de.syntax_institut.jetpack.a04_05_online_shopper.data.remote.CatApi
import de.syntax_institut.jetpack.a04_05_online_shopper.data.remote.FakeStoreApi
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.io.IOException


// TODO: ┏━ TASK #2.2 | #640
// TODO: ┗━ UI und ViewModel erstellen

// Hier hält ViewModel geladene Artikel
class ShopViewModel : ViewModel() {
    var products by mutableStateOf<List<Product>>(emptyList())
        private set

    var isLoading by mutableStateOf(true)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    var limitInput by mutableStateOf("")
        private set

    var selectedCategoryName by mutableStateOf("Alles")
        private set

    var catImageUrl by mutableStateOf("")
        private set

    init {
        loadProducts()
        loadCatImage()
    }

    // Hier lädt App Artikel beim Start
    private fun loadProducts(
        limit: Int? = null,
        category: String? = null
    ) {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null

            try {
                // TODO: ┏━ TASK #3.4 | #646
                // TODO: ┗━ Ladeanimation hinzufügen

                // Hier bleibt Ladeanimation kurz sichtbar
                delay(1000)

                val response = if (limit == null) {
                    if (category == null) {
                        FakeStoreApi.retrofitService.getArticles()
                    } else {
                        FakeStoreApi.retrofitService.getArticlesByCategory(category)
                    }
                } else {
                    FakeStoreApi.retrofitService.getArticlesByLimit(limit)
                }

                // TODO: ┏━ TASK #3.3 | #645
                // TODO: ┗━ HTTP Status Codes

                // Hier prüft App HTTP Antwort
                if (response.isSuccessful) {
                    products = response.body() ?: emptyList()
                } else {
                    errorMessage = getErrorMessage(response.code())
                }
            } catch (exception: IOException) {
                errorMessage = "Bitte prüfe deine Internetverbindung und versuche es später erneut."
            } catch (exception: Exception) {
                errorMessage = "Ein unerwarteter Fehler ist aufgetreten. Bitte versuche es später erneut."
            } finally {
                isLoading = false
            }
        }
    }

    // TODO: ┏━ TASK #4.2 | #648
    // TODO: ┗━ UI Updaten: Limit festlegen

    // Hier lädt App Artikel mit Limit
    fun updateLimit(input: String) {
        val onlyNumbers = input.filter { it.isDigit() }
        limitInput = onlyNumbers

        val limit = onlyNumbers.toIntOrNull()

        if (limit != null && limit > 0) {
            loadProducts(limit)
        }
    }

    // TODO: ┏━ TASK #4.4 | #650
    // TODO: ┗━ UI updaten: Kategorie auswählen

    // Hier lädt App gewählte Kategorie
    fun updateCategory(categoryName: String) {
        selectedCategoryName = categoryName

        when (categoryName) {
            "Herrenmode" -> loadProducts(category = "men's clothing")
            "Frauenmode" -> loadProducts(category = "women's clothing")
            "Schmuck" -> loadProducts(category = "jewelery")
            "Elektronische Geräte" -> loadProducts(category = "electronics")
            else -> loadProducts()
        }
    }

    // TODO: ┏━ TASK #4.5 | #651
    // TODO: ┗━ Cat API mit API Key

    // Hier lädt App Katzenbild
    private fun loadCatImage() {
        viewModelScope.launch {
            try {
                val response = CatApi.retrofitService.getCatImages(
                    apiKey = BuildConfig.CAT_API_KEY
                )

                if (response.isSuccessful) {
                    catImageUrl = response.body()?.firstOrNull()?.url.orEmpty()
                }
            } catch (exception: Exception) {
                catImageUrl = ""
            }
        }
    }

    // Hier übersetzt App Status Codes
    private fun getErrorMessage(statusCode: Int): String {
        return when (statusCode) {
            400 -> "Die Anfrage konnte nicht verarbeitet werden."
            401 -> "Du bist nicht angemeldet. Bitte melde dich erneut an."
            403 -> "Du hast dafür keine Berechtigung."
            404 -> "Die Artikel wurden nicht gefunden."
            in 500..599 -> "Auf dem Server ist etwas schiefgelaufen. Bitte versuche es später erneut."
            else -> "Artikel konnten nicht geladen werden. Bitte versuche es später erneut."
        }
    }

    // TODO: ┏━ TASK #2.4 | #642
    // TODO: ┗━ Fehlerbehandlung einrichten

    // Hier schließt User Fehlermeldung
    fun dismissError() {
        errorMessage = null
    }
}
