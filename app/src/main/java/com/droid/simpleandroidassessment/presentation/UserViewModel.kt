package com.droid.simpleandroidassessment.presentation

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.droid.simpleandroidassessment.data.ApiResult
import com.droid.simpleandroidassessment.domain.ApiRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UserViewModel @Inject constructor(
    private val userRepository: ApiRepository,
) : ViewModel() {

    var uiState = mutableStateOf(UiState())
        private set

    fun onValueChange(value: String) {
        uiState.value = uiState.value.copy(
            input = value,
            errorText = null,
            resultText = null
        )
    }

    fun fetchPost() {
        val userId = uiState.value.input.trim()

        if (userId.isEmpty()) {
            uiState.value = uiState.value.copy(
                isLoading = false,
                errorText = "Please enter a valid user id!",
                resultText = null
            )
            return
        }

        val intUserId = userId.toIntOrNull()
        if (intUserId == null || intUserId <= 0) {
            uiState.value = uiState.value.copy(
                isLoading = false,
                errorText = "User id should be a positive number!",
                resultText = null
            )
            return
        }

        uiState.value = uiState.value.copy(
            isLoading = true,
            errorText = null,
            resultText = null
        )

        viewModelScope.launch {
            val result = userRepository.fetchUserData(userId)
            when (result) {
                is ApiResult.Success -> {
                    val data = result.data
                    uiState.value = uiState.value.copy(
                        isLoading = false,
                        errorText = null,
                        resultText = "${data.title}\n${data.body}"
                    )
                }

                is ApiResult.Error -> {
                    uiState.value = uiState.value.copy(
                        isLoading = false,
                        errorText = result.message,
                        resultText = null
                    )
                }
            }
        }
    }
}