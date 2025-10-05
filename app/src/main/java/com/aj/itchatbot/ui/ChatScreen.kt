package com.aj.itchatbot.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatScreen(viewModel: ChatViewModel = androidx.lifecycle.viewmodel.compose.viewModel()) {
    val ui = viewModel.ui.collectAsStateWithLifecycle().value
    val scroll = rememberScrollState()

    Scaffold(
        topBar = { CenterAlignedTopAppBar(title = { Text("IT/CS Chatbot") }) }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp)
        ) {
            OutlinedTextField(
                value = ui.prompt,
                onValueChange = { viewModel.onPromptChange(it) },
                label = { Text("Ask something (e.g., HTTP/3 vs HTTP/2)") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = false,
                minLines = 3
            )

            Spacer(Modifier.height(12.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = { viewModel.ask() },
                    enabled = !ui.isLoading
                ) { Text("Ask") }

                OutlinedButton(
                    onClick = { viewModel.planStudy() },
                    enabled = !ui.isLoading
                ) { Text("Study Plan") }
            }

            Spacer(Modifier.height(12.dp))

            if (ui.isLoading) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    CircularProgressIndicator(strokeWidth = 3.dp)
                    Text("Thinking...")
                }
            }

            ui.error?.let {
                Spacer(Modifier.height(8.dp))
                AssistChip(
                    onClick = { viewModel.clearError() },
                    label = { Text(it) }
                )
            }

            Spacer(Modifier.height(12.dp))

            Text(
                text = if (ui.answer.isBlank()) "Answer will appear here." else ui.answer,
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(scroll)
                    .fillMaxWidth(),
                textAlign = TextAlign.Start
            )
        }
    }
}