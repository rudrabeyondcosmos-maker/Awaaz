package com.awaaz.app.ui.screens.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.weight
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.awaaz.app.R
import com.awaaz.app.ui.components.BigButton
import com.awaaz.app.ui.components.BigOutlinedButton
import com.awaaz.app.ui.theme.AwaazTheme

@Composable
fun HomeScreen(
    onStartSession: () -> Unit,
    onViewProgress: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Spacer(Modifier.weight(1f))
        Text(
            text = stringResource(R.string.home_greeting),
            style = MaterialTheme.typography.headlineMedium,
        )
        Spacer(Modifier.weight(1f))
        BigButton(
            text = stringResource(R.string.home_start_session),
            onClick = onStartSession,
        )
        BigOutlinedButton(
            text = stringResource(R.string.home_view_progress),
            onClick = onViewProgress,
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun HomePreview() {
    AwaazTheme { HomeScreen(onStartSession = {}, onViewProgress = {}) }
}
