package com.example.learninglanguages

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.learninglanguages.ui.CommunityScreen
import com.example.learninglanguages.ui.CommunityViewModel
import com.example.learninglanguages.ui.theme.LearningLanguagesTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LearningLanguagesTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    val viewModel: CommunityViewModel = hiltViewModel()
                    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

                    CommunityScreen(
                        uiState = uiState,
                        onLikeClick = {
                            viewModel.toggleLike(it)
                        },
                        onLoadMore = {
                            viewModel.loadNextPage()
                        }
                    )
                }
            }
        }
    }
}
