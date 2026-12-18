package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.BlurOn
import androidx.compose.material.icons.filled.Brush
import androidx.compose.material.icons.filled.FilterHdr
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp

enum class EditTab {
    ADJUST, RETOUCH, BACKGROUND, FILTERS, AI_CRITIQUE
}

@Composable
fun BottomToolbar(
    currentTab: EditTab,
    onTabSelected: (EditTab) -> Unit
) {
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface,
        tonalElevation = 8.dp
    ) {
        NavigationBarItem(
            selected = currentTab == EditTab.ADJUST,
            onClick = { onTabSelected(EditTab.ADJUST) },
            icon = { Icon(Icons.Default.Tune, contentDescription = "Adjust") },
            label = { Text("Adjust") },
            modifier = Modifier.testTag("tab_adjust")
        )
        NavigationBarItem(
            selected = currentTab == EditTab.RETOUCH,
            onClick = { onTabSelected(EditTab.RETOUCH) },
            icon = { Icon(Icons.Default.Brush, contentDescription = "Retouch") },
            label = { Text("AI Retouch") },
            modifier = Modifier.testTag("tab_retouch")
        )
        NavigationBarItem(
            selected = currentTab == EditTab.BACKGROUND,
            onClick = { onTabSelected(EditTab.BACKGROUND) },
            icon = { Icon(Icons.Default.BlurOn, contentDescription = "Background") },
            label = { Text("AI BG") },
            modifier = Modifier.testTag("tab_background")
        )
        NavigationBarItem(
            selected = currentTab == EditTab.FILTERS,
            onClick = { onTabSelected(EditTab.FILTERS) },
            icon = { Icon(Icons.Default.FilterHdr, contentDescription = "Filters") },
            label = { Text("Filters") },
            modifier = Modifier.testTag("tab_filters")
        )
        NavigationBarItem(
            selected = currentTab == EditTab.AI_CRITIQUE,
            onClick = { onTabSelected(EditTab.AI_CRITIQUE) },
            icon = { Icon(Icons.Default.AutoAwesome, contentDescription = "AI Critique") },
            label = { Text("AI Studio") },
            modifier = Modifier.testTag("tab_ai_critique")
        )
    }
}
