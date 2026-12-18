package com.example.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ui.EditorState

@Composable
fun AdjustPanel(
    state: EditorState,
    onExposureChange: (Float) -> Unit,
    onContrastChange: (Float) -> Unit,
    onSaturationChange: (Float) -> Unit,
    onTemperatureChange: (Float) -> Unit,
    onSharpnessChange: (Float) -> Unit,
    onVignetteChange: (Float) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 8.dp)
    ) {
        Text(
            text = "Professional Color & Light Adjustments",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )
        Spacer(modifier = Modifier.height(16.dp))

        SliderItem(label = "Exposure", value = state.exposure, range = -2f..2f, onValueChange = onExposureChange)
        SliderItem(label = "Contrast", value = state.contrast, range = 0.5f..2f, onValueChange = onContrastChange)
        SliderItem(label = "Saturation", value = state.saturation, range = 0f..2f, onValueChange = onSaturationChange)
        SliderItem(label = "Temperature", value = state.temperature, range = -1f..1f, onValueChange = onTemperatureChange)
        SliderItem(label = "Sharpness", value = state.sharpness, range = 0f..2f, onValueChange = onSharpnessChange)
        SliderItem(label = "Vignette", value = state.vignette, range = 0f..1f, onValueChange = onVignetteChange)
    }
}

@Composable
fun SliderItem(
    label: String,
    value: Float,
    range: ClosedFloatingPointRange<Float>,
    onValueChange: (Float) -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = label, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface)
            Text(text = String.format("%.2f", value), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.primary)
        }
        Slider(
            value = value,
            onValueChange = onValueChange,
            valueRange = range,
            colors = SliderDefaults.colors(
                thumbColor = MaterialTheme.colorScheme.primary,
                activeTrackColor = MaterialTheme.colorScheme.primary
            )
        )
    }
}
