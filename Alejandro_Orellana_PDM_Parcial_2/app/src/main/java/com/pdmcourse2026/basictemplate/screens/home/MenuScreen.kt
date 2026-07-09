package com.pdmcourse2026.basictemplate.screens.home

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MenuScreen(
    onNavigateToVotes: () -> Unit,
    onNavigateToOptions: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("RankeUCA") })
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Button(
                onClick = onNavigateToVotes,
                modifier = Modifier.fillMaxWidth(0.7f)
            ) {
                Text("Voto Masivo")
            }
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = onNavigateToOptions,
                modifier = Modifier.fillMaxWidth(0.7f)
            ) {
                Text("Administrar Opciones")
            }
        }
    }
}
