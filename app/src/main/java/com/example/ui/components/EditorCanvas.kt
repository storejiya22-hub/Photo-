package com.example.ui.components

import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.ui.BackgroundMode
import com.example.ui.EditorState
import com.example.ui.PhotoFilter

@Composable
fun EditorCanvas(
    state: EditorState,
    onMakeDslr: () -> Unit
) {
    val imageUrl = when {
        state.selectedImageUri != null -> state.selectedImageUri.toString()
        state.samplePhotoId != null -> samplePhotos.find { it.id == state.samplePhotoId }?.url ?: samplePhotos[0].url
        else -> samplePhotos[0].url
    }

    val bgModifier = when (state.backgroundMode) {
        BackgroundMode.STUDIO_WHITE -> Modifier.background(Color.White)
        BackgroundMode.NEON_CYBERPUNK -> Modifier.background(Color(0xFF2A0845))
        BackgroundMode.SUNSET_GOLD -> Modifier.background(Color(0xFF8B4513))
        BackgroundMode.CINEMATIC_MOODY -> Modifier.background(Color(0xFF0F172A))
        else -> Modifier.background(MaterialTheme.colorScheme.surfaceVariant)
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight(0.52f)
            .padding(16.dp)
            .clip(RoundedCornerShape(20.dp))
            .then(bgModifier),
        contentAlignment = Alignment.Center
    ) {
        AsyncImage(
            model = imageUrl,
            contentDescription = "Editing Canvas",
            modifier = Modifier
                .fillMaxSize()
                .clip(RoundedCornerShape(20.dp)),
            contentScale = ContentScale.Crop
        )

        // Filter / effect badge overlay
        if (state.activeFilter != PhotoFilter.NORMAL || state.backgroundMode != BackgroundMode.ORIGINAL) {
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(12.dp)
                    .background(MaterialTheme.colorScheme.background.copy(alpha = 0.8f), RoundedCornerShape(8.dp))
                    .padding(horizontal = 10.dp, vertical = 6.dp)
            ) {
                Text(
                    text = buildString {
                        if (state.activeFilter != PhotoFilter.NORMAL) append(state.activeFilter.title)
                        if (state.activeFilter != PhotoFilter.NORMAL && state.backgroundMode != BackgroundMode.ORIGINAL) append(" • ")
                        if (state.backgroundMode != BackgroundMode.ORIGINAL) append(state.backgroundMode.title)
                    },
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }

        // 1-Click DSLR Magic Button floating at bottom center of canvas
        Button(
            onClick = onMakeDslr,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(16.dp)
                .testTag("one_click_dslr_button"),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ),
            shape = RoundedCornerShape(24.dp),
            elevation = ButtonDefaults.buttonElevation(defaultElevation = 8.dp)
        ) {
            Icon(imageVector = Icons.Default.AutoAwesome, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "✨ 1-Click DSLR Pro",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
