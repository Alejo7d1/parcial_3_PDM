package com.pdmcourse2026.basictemplate.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VoteScreen(
    onNavigateToResults: () -> Unit,
    viewModel: VoteViewModel = viewModel(factory = VoteViewModel.Factory)
) {
    val questions by viewModel.questions.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val selectedOptions by viewModel.selectedOptions.collectAsState()
    val error by viewModel.error.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Voto Masivo") },
                actions = {
                    Button(onClick = { viewModel.refresh() }) {
                        Text("recargar")
                    }
                }
            )
        },
        bottomBar = {
            Button(
                onClick = { viewModel.submitVotes(onNavigateToResults) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                enabled = selectedOptions.size == questions.size && questions.isNotEmpty() && !isLoading
            ) {
                Text(if (isLoading) "Enviando..." else "Votar")
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            if (isLoading) {
                LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
            }
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                if (error != null && questions.isEmpty()) {
                    item {
                        Text("Error: $error", color = MaterialTheme.colorScheme.error)
                    }
                }
                items(questions) { question ->
                    QuestionItem(
                        question = question,
                        selectedOptionId = selectedOptions[question.id],
                        onOptionSelected = { optionId ->
                            viewModel.onOptionSelected(question.id, optionId)
                        }
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
}

@Composable
fun QuestionItem(
    question: com.pdmcourse2026.basictemplate.data.model.Question,
    selectedOptionId: Int?,
    onOptionSelected: (Int) -> Unit
) {
    Card {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = question.text, style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))
            Column(Modifier.selectableGroup()) {
                question.options.forEach { option ->
                    Row(
                        Modifier
                            .fillMaxWidth()
                            .height(56.dp)
                            .selectable(
                                selected = (option.id == selectedOptionId),
                                onClick = { onOptionSelected(option.id) },
                                role = Role.RadioButton
                            )
                            .padding(horizontal = 16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = (option.id == selectedOptionId),
                            onClick = null
                        )
                        Text(
                            text = option.value,
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier.padding(start = 16.dp)
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ResultScreen(
    onBack: () -> Unit,
    viewModel: VoteViewModel = viewModel(factory = VoteViewModel.Factory)
) {
    val questions by viewModel.questions.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()
    val selectedOptions by viewModel.selectedOptions.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Resultados") },
                navigationIcon = {
                    Button(onClick = onBack) {
                        Text("volver")
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            if (isLoading) {
                LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
            }
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                if (error != null && questions.isEmpty()) {
                    item {
                        Text("Error: $error", color = MaterialTheme.colorScheme.error)
                    }
                }
                items(questions) { question ->
                    ResultItem(
                        question = question,
                        userSelectedOptionId = selectedOptions[question.id]
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                }
                item {
                    Button(
                        onClick = onBack,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Nuevo")
                    }
                }
            }
        }
    }
}

@Composable
fun ResultItem(
    question: com.pdmcourse2026.basictemplate.data.model.Question,
    userSelectedOptionId: Int?
) {
    val sortedOptions = question.options.sortedByDescending { it.votes }
    val maxVotes = sortedOptions.firstOrNull()?.votes?.coerceAtLeast(1) ?: 1

    Card {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = question.text, style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))
            sortedOptions.forEach { option ->
                val isSelected = option.id == userSelectedOptionId
                Column(modifier = Modifier.padding(vertical = 4.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = option.value,
                            style = if (isSelected) MaterialTheme.typography.bodyLarge.copy(color = MaterialTheme.colorScheme.primary) else MaterialTheme.typography.bodyLarge
                        )
                        Text(text = "${option.votes} votos")
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .background(MaterialTheme.colorScheme.surfaceVariant)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(if (maxVotes > 0) option.votes.toFloat() / maxVotes else 0f)
                                .height(8.dp)
                                .background(if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondary)
                        )
                    }
                }
            }
        }
    }
}
