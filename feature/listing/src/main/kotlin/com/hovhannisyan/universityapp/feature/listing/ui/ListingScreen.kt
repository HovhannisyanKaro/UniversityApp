package com.hovhannisyan.universityapp.feature.listing.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.hovhannisyan.universityapp.domain.model.University
import com.hovhannisyan.universityapp.feature.listing.ListingIntent
import com.hovhannisyan.universityapp.feature.listing.ListingState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListingScreen(
    state: ListingState,
    onIntent: (ListingIntent) -> Unit,
) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Universities · UAE") }) },
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
        ) {
            when {
                state.showContent -> UniversityList(
                    universities = state.universities,
                    onClick = { onIntent(ListingIntent.OnUniversityClick(it)) },
                )

                state.isLoading -> CircularProgressIndicator(Modifier.align(Alignment.Center))

                state.showError -> ErrorContent(
                    message = state.errorMessage.orEmpty(),
                    onRetry = { onIntent(ListingIntent.Retry) },
                    modifier = Modifier.align(Alignment.Center),
                )

                state.showEmpty -> Text(
                    text = "No universities found.",
                    modifier = Modifier.align(Alignment.Center),
                )
            }
        }
    }
}

@Composable
private fun UniversityList(
    universities: List<University>,
    onClick: (University) -> Unit,
) {
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        items(universities, key = { it.id }) { university ->
            UniversityRow(university = university, onClick = { onClick(university) })
            HorizontalDivider()
        }
    }
}

@Composable
private fun UniversityRow(
    university: University,
    onClick: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 14.dp),
    ) {
        Text(
            text = university.name,
            style = MaterialTheme.typography.bodyLarge,
        )
        val subtitle = university.stateProvince?.takeIf { it.isNotBlank() }
            ?: university.domains.firstOrNull()
        if (subtitle != null) {
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun ErrorContent(
    message: String,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Text(
            text = message,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.error,
        )
        Button(onClick = onRetry) { Text("Retry") }
    }
}
