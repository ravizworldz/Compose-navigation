package com.example.mytestapp

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ItemDetailScreen(name: String?) {

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Items Detail", color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primary))
        },
        content = { innerPadding ->
            Text(text = "Name: $name",
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
            modifier = Modifier.fillMaxSize().padding(innerPadding))
        })
}