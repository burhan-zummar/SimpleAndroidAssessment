package com.droid.simpleandroidassessment

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.droid.simpleandroidassessment.data.ApiRepositoryImpl
import com.droid.simpleandroidassessment.data.NetworkModule
import com.droid.simpleandroidassessment.domain.ApiRepository
import com.droid.simpleandroidassessment.presentation.UserInputScreen
import com.droid.simpleandroidassessment.presentation.UserViewModel
import com.droid.simpleandroidassessment.ui.theme.SimpleAndroidAssessmentTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val apiService = NetworkModule.apiService
            val viewModel = remember {
                UserViewModel(ApiRepositoryImpl(apiService = apiService))
            }
            SimpleAndroidAssessmentTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    UserInputScreen(
                        modifier = Modifier
                            .padding(innerPadding),
                        viewModel = viewModel
                    )
                }
            }
        }
    }
}