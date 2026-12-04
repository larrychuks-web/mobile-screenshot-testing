package com.newsvisuallab

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.newsvisuallab.presentation.NewsFeedRoute
import com.newsvisuallab.presentation.NewsViewModel
import com.newsvisuallab.ui.theme.NewsVisualLabTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            NewsVisualLabTheme {
                NewsFeedRoute(viewModel = viewModel<NewsViewModel>())
            }
        }
    }
}
