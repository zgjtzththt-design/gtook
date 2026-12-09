package com.example.ui

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.model.CompanyProfile
import com.example.data.model.LaunchReport
import com.example.data.model.PhoneDesign
import com.example.data.model.PhoneSimulationEngine
import com.example.data.model.QuarterReport
import com.example.data.repository.GameRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

sealed interface UiState<out T> {
    data object Loading : UiState<Nothing>
    data class Success<T>(val data: T) : UiState<T>
    data class Error(val message: String) : UiState<Nothing>
}

class GameViewModel(
    private val repository: GameRepository
) : ViewModel() {

    val companyState: StateFlow<UiState<CompanyProfile?>> = repository.observeCompany()
        .map<CompanyProfile?, UiState<CompanyProfile?>> { UiState.Success(it) }
        .catch { error ->
            if (error is CancellationException) throw error
            Log.w(TAG, "Error observing company", error)
            emit(UiState.Error(error.message ?: "تعذر تحميل بيانات الشركة"))
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS),
            initialValue = UiState.Loading
        )

    val phonesState: StateFlow<UiState<List<PhoneDesign>>> = repository.observePhones()
        .map<List<PhoneDesign>, UiState<List<PhoneDesign>>> { UiState.Success(it) }
        .catch { error ->
            if (error is CancellationException) throw error
            Log.w(TAG, "Error observing phones", error)
            emit(UiState.Error(error.message ?: "تعذر تحميل قائمة الهواتف"))
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS),
            initialValue = UiState.Loading
        )

    private val _isDesigningPhone = MutableStateFlow(false)
    val isDesigningPhone: StateFlow<Boolean> = _isDesigningPhone.asStateFlow()

    private val _studioDraft = MutableStateFlow(defaultDraft())
    val studioDraft: StateFlow<PhoneDesign> = _studioDraft.asStateFlow()

    private val _isBusy = MutableStateFlow(false)
    val isBusy: StateFlow<Boolean> = _isBusy.asStateFlow()

    private val _statusMessage = MutableStateFlow<String?>(null)
    val statusMessage: StateFlow<String?> = _statusMessage.asStateFlow()

    private val _launchReport = MutableStateFlow<LaunchReport?>(null)
    val launchReport: StateFlow<LaunchReport?> = _launchReport.asStateFlow()

    private val _quarterReport = MutableStateFlow<QuarterReport?>(null)
    val quarterReport: StateFlow<QuarterReport?> = _quarterReport.asStateFlow()

    fun openStudioForNewPhone(company: CompanyProfile, existingCount: Int) {
        val suggestedName = "${company.name.take(12)} X${existingCount + 1}"
        val baseDraft = defaultDraft(name = suggestedName)
        val eval = PhoneSimulationEngine.evaluate(baseDraft)
        _studioDraft.value = baseDraft.copy(
            unitCost = eval.unitCost,
            sellingPrice = eval.recommendedPrice,
            overallScore = eval.overallScore.toLong()
        )
        _isDesigningPhone.value = true
    }

    fun closeStudio() {
        _isDesigningPhone.value = false
    }

    fun updateDraft(transform: (PhoneDesign) -> PhoneDesign) {
        val updated = transform(_studioDraft.value)
        val eval = PhoneSimulationEngine.evaluate(updated)
        _studioDraft.value = updated.copy(
            unitCost = eval.unitCost,
            overallScore = eval.overallScore.toLong(),
            criticSummary = eval.criticSummary
        )
    }

    fun applyRecommendedPrice() {
        val eval = PhoneSimulationEngine.evaluate(_studioDraft.value)
        _studioDraft.value = _studioDraft.value.copy(sellingPrice = eval.recommendedPrice)
    }

    fun createCompany(
        name: String,
        logoId: String,
        brandColorHex: String,
        focusStrategy: String
    ) {
        if (_isBusy.value) return
        viewModelScope.launch {
            _isBusy.value = true
            val result = repository.createCompany(name, logoId, brandColorHex, focusStrategy)
            _isBusy.value = false
            result.onFailure {
                _statusMessage.value = it.localizedMessage ?: "فشل إنشاء الشركة"
            }
        }
    }

    fun updateCompanyBrand(
        company: CompanyProfile,
        name: String,
        logoId: String,
        brandColorHex: String,
        focusStrategy: String
    ) {
        if (_isBusy.value) return
        viewModelScope.launch {
            _isBusy.value = true
            val result = repository.updateCompanyBrand(company, name, logoId, brandColorHex, focusStrategy)
            _isBusy.value = false
            result.onSuccess {
                _statusMessage.value = "تم تحديث هوية الشركة بنجاح"
            }.onFailure {
                _statusMessage.value = it.localizedMessage ?: "تعذر تحديث الشركة"
            }
        }
    }

    fun launchCurrentDraft(company: CompanyProfile) {
        if (_isBusy.value) return
        val draft = _studioDraft.value
        if (draft.name.trim().length < 2) {
            _statusMessage.value = "أدخل اسم الهاتف (حرفان على الأقل)"
            return
        }
        viewModelScope.launch {
            _isBusy.value = true
            val result = repository.launchPhone(company, draft)
            _isBusy.value = false
            result.onSuccess { report ->
                _launchReport.value = report
                _isDesigningPhone.value = false
            }.onFailure {
                _statusMessage.value = it.localizedMessage ?: "فشل إطلاق الهاتف"
            }
        }
    }

    fun simulateNextQuarter(company: CompanyProfile, phones: List<PhoneDesign>) {
        if (_isBusy.value) return
        viewModelScope.launch {
            _isBusy.value = true
            val result = repository.simulateMarketQuarter(company, phones)
            _isBusy.value = false
            result.onSuccess { report ->
                _quarterReport.value = report
            }.onFailure {
                _statusMessage.value = it.localizedMessage ?: "تعذر محاكاة الربع المالي"
            }
        }
    }

    fun unlockTech(company: CompanyProfile, techId: String, costUsd: Long) {
        if (_isBusy.value) return
        viewModelScope.launch {
            _isBusy.value = true
            val result = repository.unlockTech(company, techId, costUsd)
            _isBusy.value = false
            result.onSuccess {
                _statusMessage.value = "تم تطوير التقنية الجديدة وفتحها في الاستوديو!"
            }.onFailure {
                _statusMessage.value = it.localizedMessage ?: "تعذر تطوير التقنية"
            }
        }
    }

    fun togglePhoneMarketStatus(phone: PhoneDesign) {
        if (_isBusy.value) return
        viewModelScope.launch {
            _isBusy.value = true
            val result = repository.togglePhoneMarketStatus(phone)
            _isBusy.value = false
            result.onFailure {
                _statusMessage.value = it.localizedMessage ?: "تعذر تحديث حالة الهاتف"
            }
        }
    }

    fun resetCompany() {
        if (_isBusy.value) return
        viewModelScope.launch {
            _isBusy.value = true
            val result = repository.resetCompanyProgress()
            _isBusy.value = false
            result.onSuccess {
                _studioDraft.value = defaultDraft()
                _isDesigningPhone.value = false
            }.onFailure {
                _statusMessage.value = it.localizedMessage ?: "تعذر إعادة ضبط الشركة"
            }
        }
    }

    fun dismissLaunchReport() {
        _launchReport.value = null
    }

    fun dismissQuarterReport() {
        _quarterReport.value = null
    }

    fun clearStatusMessage() {
        _statusMessage.value = null
    }

    private fun defaultDraft(name: String = "Nova X1"): PhoneDesign {
        val base = PhoneDesign(
            name = name,
            tier = "MIDRANGE",
            bodyMaterial = "ALUMINUM",
            colorId = "CYAN_TITAN",
            screenType = "AMOLED_FHD",
            refreshRateHz = 120L,
            cutoutStyle = "PUNCH_HOLE",
            processorId = "VOLTSNAP_6",
            ramGb = 8L,
            storageGb = 256L,
            cameraId = "DUAL_50MP",
            osId = "OPEN_PHONE_OS",
            batteryMah = 5000L,
            chargingWatts = 45L,
            supports5g = true,
            waterResistance = "IP67",
            wirelessCharging = false,
            underDisplayFingerprint = true,
            stereoDolby = true,
            headphoneJack = false,
            nfcSupport = true,
            vaporCooling = false,
            boxStyle = "STANDARD",
            accCharger = true,
            accBraidedCable = true,
            accCase = true,
            accEarbuds = false,
            accStickers = true
        )
        val eval = PhoneSimulationEngine.evaluate(base)
        return base.copy(
            unitCost = eval.unitCost,
            sellingPrice = eval.recommendedPrice,
            overallScore = eval.overallScore.toLong(),
            criticSummary = eval.criticSummary
        )
    }

    private companion object {
        const val TAG = "GameViewModel"
        const val STOP_TIMEOUT_MILLIS = 5000L
    }
}
