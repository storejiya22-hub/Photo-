package com.example.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.components.*

@Composable
fun ProStudioScreen(viewModel: EditorViewModel = viewModel()) {
    val state by viewModel.state.collectAsState()
    var currentTab by remember { mutableStateOf(EditTab.ADJUST) }

    val hasImage = state.selectedImageUri != null || state.samplePhotoId != null

    BackHandler(enabled = hasImage) {
        viewModel.selectSamplePhoto(0) // resets to none / picker
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        if (!hasImage) {
            Box(modifier = Modifier.padding(innerPadding).fillMaxSize()) {
                ImagePickerScreen(
                    onSelectSample = { sampleId -> viewModel.selectSamplePhoto(sampleId) },
                    onSelectUri = { uri -> viewModel.selectImage(uri) }
                )
            }
        } else {
            Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize()
            ) {
                TopBar(
                    onBack = { viewModel.selectSamplePhoto(0) },
                    onReset = { viewModel.resetAdjustments() },
                    onExport4K = { viewModel.export4K() }
                )

                EditorCanvas(
                    state = state,
                    onMakeDslr = { viewModel.makeDslrPhoto() }
                )

                Spacer(modifier = Modifier.height(8.dp))

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .background(MaterialTheme.colorScheme.surface)
                ) {
                    when (currentTab) {
                        EditTab.ADJUST -> AdjustPanel(
                            state = state,
                            onExposureChange = viewModel::updateExposure,
                            onContrastChange = viewModel::updateContrast,
                            onSaturationChange = viewModel::updateSaturation,
                            onTemperatureChange = viewModel::updateTemperature,
                            onSharpnessChange = viewModel::updateSharpness,
                            onVignetteChange = viewModel::updateVignette
                        )
                        EditTab.RETOUCH -> AiRetouchPanel(
                            state = state,
                            onSkinSmoothChange = viewModel::updateSkinSmooth,
                            onLightingEnhanceChange = viewModel::updateLightingEnhance,
                            onHdrBoostChange = viewModel::updateHdrBoost,
                            onEyePopChange = viewModel::updateEyePop
                        )
                        EditTab.BACKGROUND -> AiBackgroundPanel(
                            state = state,
                            onSelectMode = viewModel::setBackgroundMode
                        )
                        EditTab.FILTERS -> FilterPanel(
                            state = state,
                            onSelectFilter = viewModel::setActiveFilter
                        )
                        EditTab.AI_CRITIQUE -> AiCritiquePanel(
                            state = state,
                            onAnalyze = viewModel::analyzePhotoWithGemini
                        )
                    }
                }

                BottomToolbar(
                    currentTab = currentTab,
                    onTabSelected = { currentTab = it }
                )
            }
        }

        ExportDialog(
            isExporting = state.isExporting,
            successMessage = state.exportSuccessMessage,
            onDismiss = viewModel::dismissExportMessage
        )
    }
}
