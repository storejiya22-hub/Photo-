package com.example.ui.components

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

@Composable
fun ExportDialog(
    isExporting: Boolean,
    successMessage: String?,
    onDismiss: () -> Unit
) {
    if (isExporting) {
        AlertDialog(
            onDismissRequest = {},
            title = { Text("Rendering 4K Ultra HD") },
            text = {
                androidx.compose.foundation.layout.Row(
                    verticalAlignment = androidx.compose.ui.Alignment.CenterVertically,
                    horizontalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(16.dp)
                ) {
                    CircularProgressIndicator(color = MaterialTheme.colorScheme.secondary)
                    Text("Applying AI enhancements and rendering 3840x2160 pixels...")
                }
            },
            confirmButton = {}
        )
    }

    if (successMessage != null) {
        AlertDialog(
            onDismissRequest = onDismiss,
            title = { Text("Export Complete") },
            text = { Text(successMessage) },
            confirmButton = {
                TextButton(onClick = onDismiss) {
                    Text("OK", color = MaterialTheme.colorScheme.primary)
                }
            }
        )
    }
}
