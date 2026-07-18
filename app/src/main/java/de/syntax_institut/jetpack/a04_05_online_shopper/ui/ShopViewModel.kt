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
import de.syntax_institut.jetpack.a04_05_online_shopper.data.model.Product
import de.syntax_institut.jetpack.a04_05_online_shopper.data.remote.FakeStoreApi
import kotlinx.coroutines.launch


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

    init {
        loadProducts()
    }

    // Hier lädt App Artikel beim Start
    private fun loadProducts() {
        viewModelScope.launch {
            try {
                products = FakeStoreApi.retrofitService.getArticles()
            } catch (exception: Exception) {
                errorMessage = "Bitte prüfe deine Internetverbindung und versuche es später erneut."
            } finally {
                isLoading = false
            }
        }
    }

    // TODO: ┏━ TASK #2.4 | #642
    // TODO: ┗━ Fehlerbehandlung einrichten

    // Hier schließt User Fehlermeldung
    fun dismissError() {
        errorMessage = null
    }
}
