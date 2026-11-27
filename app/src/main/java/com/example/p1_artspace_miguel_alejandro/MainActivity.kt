package com.example.p1_artspace_miguel_alejandro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.p1_artspace_miguel_alejandro.ui.theme.P1_ArtSpace_Miguel_AlejandroTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            P1_ArtSpace_Miguel_AlejandroTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    estructura(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun estructura(modifier: Modifier = Modifier) {
    Column(modifier = Modifier.fi) { }

    Row(
        modifier = Modifier
            .fillMaxWidth()
    ) {
        Text(text = "ola ola pasa pasa")
    }

}
