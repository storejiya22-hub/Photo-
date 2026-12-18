package com.example.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ui.EditorState

@Composable
fun AiRetouchPanel(
    state: EditorState,
    onSkinSmoothChange: (Float) -> Unit,
    onLightingEnhanceChange: (Float) -> Unit,
    onHdrBoostChange: (Float) -> Unit,
    onEyePopChange: (Float) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 8.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(imageVector = Icons.Default.AutoAwesome, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "AI Portrait & Pro Retouching",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )
        }
        Spacer(modifier = Modifier.height(16.dp))

        SliderItem(label = "AI Skin Smoothing", value = state.skinSmooth, range = 0f..1f, onValueChange = onSkinSmoothChange)
        SliderItem(label = "AI Smart Lighting", value = state.lightingEnhance, range = 0f..1f, onValueChange = onLightingEnhanceChange)
        SliderItem(label = "AI HDR 4K Boost", value = state.hdrBoost, range = 0f..1f, onValueChange = onHdrBoostChange)
        SliderItem(label = "AI Eye & Smile Pop", value = state.eyePop, range = 0f..1f, onValueChange = onEyePopChange)
    }
}
