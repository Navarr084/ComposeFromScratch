package com.example.composefromscratch

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.composefromscratch.screens.MainScreen
import com.example.composefromscratch.ui.theme.ComposeFromScratchTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeFromScratchTheme {
                MainScreen(onOpenDetail = ::abrirDetail)
            }
        }
    }

    private fun abrirDetail() {
        startActivity(Intent(this, DetailActivity::class.java))
    }
}