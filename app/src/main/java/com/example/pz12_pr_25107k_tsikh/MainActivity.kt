package com.example.pz12_pr_25107k_tsikh

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.pz12_pr_25107k_tsikh.ui.MovieNavHost
import com.example.pz12_pr_25107k_tsikh.ui.theme.PZ12pr25107ktsikhTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            PZ12pr25107ktsikhTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    MovieNavHost()
                }
            }
        }
    }
}
