package com.awaaz.app.ui.screens.learning

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.weight
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.awaaz.app.R
import com.awaaz.app.data.model.TutorResult
import com.awaaz.app.ui.components.AudioPlaybackButton
import com.awaaz.app.ui.components.BigButton
import com.awaaz.app.ui.components.MicButton

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LearningLoopScreen(
    onBack: () -> Unit,
    viewModel: LearningLoopViewModel = viewModel(factory = LearningLoopViewModel.Factory),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.learning_prompt)) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
            )
        },
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            Text(
                text = stringResource(R.string.learning_mic_hint),
                style = MaterialTheme.typography.bodyLarge,
            )

            // Voice-in: SpeechRecognizer wiring lands in the "+ AI loop" phase.
            // For now the mic seeds a sample utterance so the loop is testable,
            // and the text field lets developers type any input.
            MicButton(
                onClick = { viewModel.onUtterance("Main angrezi seekhna chahta hoon") },
                active = state.result is TutorResult.Loading,
            )

            OutlinedTextField(
                value = state.spokenText,
                onValueChange = viewModel::onUtterance,
                modifier = Modifier.fillMaxWidth(),
                label = { Text(stringResource(R.string.learning_prompt)) },
                minLines = 2,
            )

            BigButton(
                text = stringResource(R.string.learning_next),
                onClick = viewModel::submit,
                enabled = state.spokenText.isNotBlank() &&
                    state.result !is TutorResult.Loading,
            )

            Spacer(Modifier.weight(1f, fill = false))

            ResultArea(
                result = state.result,
                onListen = { /* TextToSpeech wiring lands in "+ AI loop" phase */ },
                onNext = viewModel::next,
            )
        }
    }
}

@Composable
private fun ResultArea(
    result: TutorResult?,
    onListen: () -> Unit,
    onNext: () -> Unit,
) {
    when (result) {
        null -> Unit
        is TutorResult.Loading -> {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                CircularProgressIndicator()
                Spacer(Modifier.padding(8.dp))
                Text(
                    text = stringResource(R.string.learning_thinking),
                    style = MaterialTheme.typography.bodyLarge,
                )
            }
        }
        is TutorResult.Success -> {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer,
                ),
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Text(
                        text = result.response.correctedEnglish,
                        style = MaterialTheme.typography.titleLarge,
                    )
                    Text(
                        text = result.response.guidance,
                        style = MaterialTheme.typography.bodyLarge,
                    )
                    AudioPlaybackButton(
                        label = stringResource(R.string.learning_listen),
                        onClick = onListen,
                    )
                }
            }
            Spacer(Modifier.padding(4.dp))
            BigButton(text = stringResource(R.string.learning_next), onClick = onNext)
        }
        is TutorResult.Error -> {
            val message = when (result.kind) {
                TutorResult.ErrorKind.NETWORK -> stringResource(R.string.error_network)
                TutorResult.ErrorKind.GENERIC -> stringResource(R.string.error_generic)
            }
            Text(
                text = message,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.error,
            )
        }
    }
}
