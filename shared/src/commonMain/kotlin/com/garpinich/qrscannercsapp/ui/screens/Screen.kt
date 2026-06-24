package com.garpinich.qrscannercsapp.ui.screens

sealed class Screen {
    object Scanner : Screen()
    object History : Screen()
}