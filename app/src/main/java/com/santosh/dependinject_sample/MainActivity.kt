package com.santosh.dependinject_sample
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.activity.compose.setContent
import dagger.hilt.android.AndroidEntryPoint
import com.santosh.dependinject_sample.presentation.navigation.AppNavGraph
import com.santosh.dependinject_sample.ui.theme.DependInject_sampleTheme


@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DependInject_sampleTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                ) {
                    AppNavGraph()
                }
            }
        }

    }
}


