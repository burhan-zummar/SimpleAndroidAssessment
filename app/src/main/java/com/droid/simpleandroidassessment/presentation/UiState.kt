package com.droid.simpleandroidassessment.presentation

data class UiState(
    val input: String = "",
    val isLoading: Boolean = false,
    val resultText: String? = null,
    val errorText: String? = null
)
