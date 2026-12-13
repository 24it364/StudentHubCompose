package com.example.studenthub.ui

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.studenthub.R
import com.example.studenthub.ResourceRepository

fun shareApp(context: Context) {
    val send = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, context.getString(R.string.share_text))
    }
    try {
        context.startActivity(Intent.createChooser(send, context.getString(R.string.share_chooser)))
    } catch (e: ActivityNotFoundException) {
        Toast.makeText(context, R.string.share_unavailable, Toast.LENGTH_SHORT).show()
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListScreen(onOpenDetail: (Int) -> Unit, onOpenAbout: () -> Unit) {
    val context = LocalContext.current
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Student Hub") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    actionIconContentColor = MaterialTheme.colorScheme.onPrimary
                ),
                actions = {
                    TextButton(onClick = onOpenAbout) {
                        Text("About", color = MaterialTheme.colorScheme.onPrimary)
                    }
                    TextButton(onClick = { shareApp(context) }) {
                        Text("Share", color = MaterialTheme.colorScheme.onPrimary)
                    }
                }
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->
        LazyColumn(
            modifier = Modifier.padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(ResourceRepository.resources, key = { it.id }) { resource ->
                ResourceCard(resource, onClick = { onOpenDetail(resource.id) })
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(resourceId: Int, onBack: () -> Unit) {
    val resource = ResourceRepository.findById(resourceId)
    AppScaffold(title = resource?.title ?: "Not found", onBack = onBack) {
        if (resource == null) {
            Text("Resource not found.", color = MaterialTheme.colorScheme.onBackground)
        } else {
            InfoSection("Category", resource.category)
            InfoSection("Summary", resource.shortDescription)
            InfoSection("Details", resource.fullDescription)
        }
    }
}

@Composable
fun AboutScreen(onBack: () -> Unit) {
    AppScaffold(title = "About", onBack = onBack) {
        InfoSection("Application", "Student Hub")
        InfoSection("Purpose", "Help students discover and read about useful study topics.")
        InfoSection("Developer", "Your Name (your.email@example.com)")
        InfoSection("Technologies", "Kotlin, Jetpack Compose, Material 3, Navigation Compose.")
    }
}

/** Shared scaffold with a back arrow, used by the detail and about screens. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AppScaffold(title: String, onBack: () -> Unit, content: @Composable ColumnScope.() -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(title) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->
        Column(
            Modifier.padding(padding).padding(16.dp).verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            content = content
        )
    }
}
