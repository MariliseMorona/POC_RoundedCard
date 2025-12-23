package com.cultiviit.poc_cardrounded

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.cultiviit.poc_cardrounded.ui.theme.AppColors
import com.cultiviit.poc_cardrounded.ui.theme.POC_CardRoundedTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            POC_CardRoundedTheme {
                CardViewScreen()
            }
        }
    }
}

@Composable
fun CardViewScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.Background)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            ProvideCardStyle(style = CardStyleType.Filled) {
                CardView(
                    modifier = Modifier.size(width = 171.dp, height = 155.dp),
                    icon = Icons.Default.Star,
                    onClick = { }
                ) {
                    ServicesCardView()
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CardViewScreenPreview() {
    POC_CardRoundedTheme {
        CardViewScreen()
    }
}