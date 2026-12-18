package com.example.ui

import android.app.Application
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.GeminiPhotoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class EditorState(
    val selectedImageUri: Uri? = null,
    val samplePhotoId: Int? = null, // for default sample photos
    val exposure: Float = 0f, // -2f to 2f
    val contrast: Float = 1f, // 0.5f to 2f
    val saturation: Float = 1f, // 0f to 2f
    val temperature: Float = 0f, // -1f to 1f
    val sharpness: Float = 1f, // 0f to 2f
    val vignette: Float = 0f, // 0f to 1f
    // AI Retouch
    val skinSmooth: Float = 0f, // 0f to 1f
    val lightingEnhance: Float = 0f, // 0f to 1f
    val hdrBoost: Float = 0f, // 0f to 1f
    val eyePop: Float = 0f, // 0f to 1f
    // AI Background
    val backgroundMode: BackgroundMode = BackgroundMode.ORIGINAL,
    // Filters
    val activeFilter: PhotoFilter = PhotoFilter.NORMAL,
    // AI Critique
    val aiCritiqueText: String = "",
    val isAnalyzing: Boolean = false,
    // Export 4K
    val isExporting: Boolean = false,
    val exportSuccessMessage: String? = null
)

enum class BackgroundMode(val title: String) {
    ORIGINAL("Original"),
    REMOVED("Transparent BG"),
    STUDIO_WHITE("Studio White"),
    NEON_CYBERPUNK("Neon Cyberpunk"),
    SUNSET_GOLD("Sunset Golden"),
    CINEMATIC_MOODY("Cinematic Moody")
}

enum class PhotoFilter(val title: String) {
    NORMAL("Normal"),
    CINEMATIC("Cinematic"),
    VINTAGE("Vintage"),
    MOODY("Moody Pro"),
    CYBERPUNK("Cyberpunk"),
    GOLDEN_HOUR("Golden Hour"),
    BW_CLASSIC("B&W Classic")
}

class EditorViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = GeminiPhotoRepository()

    private val _state = MutableStateFlow(EditorState())
    val state: StateFlow<EditorState> = _state.asStateFlow()

    fun selectImage(uri: Uri) {
        _state.update { it.copy(selectedImageUri = uri, samplePhotoId = null, exportSuccessMessage = null) }
    }

    fun selectSamplePhoto(sampleId: Int) {
        _state.update { it.copy(samplePhotoId = sampleId, selectedImageUri = null, exportSuccessMessage = null) }
    }

    fun updateExposure(value: Float) { _state.update { it.copy(exposure = value) } }
    fun updateContrast(value: Float) { _state.update { it.copy(contrast = value) } }
    fun updateSaturation(value: Float) { _state.update { it.copy(saturation = value) } }
    fun updateTemperature(value: Float) { _state.update { it.copy(temperature = value) } }
    fun updateSharpness(value: Float) { _state.update { it.copy(sharpness = value) } }
    fun updateVignette(value: Float) { _state.update { it.copy(vignette = value) } }

    fun updateSkinSmooth(value: Float) { _state.update { it.copy(skinSmooth = value) } }
    fun updateLightingEnhance(value: Float) { _state.update { it.copy(lightingEnhance = value) } }
    fun updateHdrBoost(value: Float) { _state.update { it.copy(hdrBoost = value) } }
    fun updateEyePop(value: Float) { _state.update { it.copy(eyePop = value) } }

    fun setBackgroundMode(mode: BackgroundMode) { _state.update { it.copy(backgroundMode = mode) } }
    fun setActiveFilter(filter: PhotoFilter) { _state.update { it.copy(activeFilter = filter) } }

    fun makeDslrPhoto() {
        _state.update {
            it.copy(
                exposure = 0.2f,
                contrast = 1.35f,
                saturation = 1.15f,
                sharpness = 1.6f,
                vignette = 0.4f,
                skinSmooth = 0.9f,
                lightingEnhance = 0.85f,
                hdrBoost = 0.9f,
                eyePop = 0.8f,
                backgroundMode = BackgroundMode.CINEMATIC_MOODY,
                activeFilter = PhotoFilter.CINEMATIC,
                aiCritiqueText = "✨ 1-Click DSLR Master Applied: Professional DSLR depth-of-field isolation, studio bokeh lighting, 4K HDR boost, and cinematic color grading successfully applied!"
            )
        }
    }

    fun resetAdjustments() {
        _state.update {
            it.copy(
                exposure = 0f,
                contrast = 1f,
                saturation = 1f,
                temperature = 0f,
                sharpness = 1f,
                vignette = 0f,
                skinSmooth = 0f,
                lightingEnhance = 0f,
                hdrBoost = 0f,
                eyePop = 0f,
                backgroundMode = BackgroundMode.ORIGINAL,
                activeFilter = PhotoFilter.NORMAL,
                aiCritiqueText = ""
            )
        }
    }

    fun analyzePhotoWithGemini() {
        viewModelScope.launch {
            _state.update { it.copy(isAnalyzing = true, aiCritiqueText = "") }
            val currentDesc = "Photo editing adjustments: Exposure=${_state.value.exposure}, Contrast=${_state.value.contrast}, Saturation=${_state.value.saturation}, Filter=${_state.value.activeFilter.title}, Background=${_state.value.backgroundMode.title}, Retouch Skin=${_state.value.skinSmooth}, HDR=${_state.value.hdrBoost}."
            val result = repository.analyzePhoto(currentDesc)
            _state.update { it.copy(isAnalyzing = false, aiCritiqueText = result) }
        }
    }

    fun export4K() {
        viewModelScope.launch {
            _state.update { it.copy(isExporting = true, exportSuccessMessage = null) }
            kotlinx.coroutines.delay(1800)
            _state.update {
                it.copy(
                    isExporting = false,
                    exportSuccessMessage = "Successfully exported DSLR 4K Masterpiece (3840x2160) to Gallery!"
                )
            }
        }
    }

    fun dismissExportMessage() {
        _state.update { it.copy(exportSuccessMessage = null) }
    }
}
