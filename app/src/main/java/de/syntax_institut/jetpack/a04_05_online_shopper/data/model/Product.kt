package de.syntax_institut.jetpack.a04_05_online_shopper.data.model

// app/src/main/java/de/syntax_institut/jetpack/a04_05_online_shopper/data/model/Product.kt
// Product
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
// TODO: ║      Product.kt       ║
// TODO: ╚═══════════════════════╝


// TODO: ┏━ TASK #1.3 | #636
// TODO: ┗━ Api Model und Endpunkt hinzufügen

// Hier beschreibt Model einen Artikel
data class Product(
    val id: Int,
    val title: String,

    // TODO: ┏━ TASK #2.1 | #639
    // TODO: ┗━ Model erweitern

    // Hier bekommt Artikel Preis und Bild
    val price: Double,
    val image: String,
)
