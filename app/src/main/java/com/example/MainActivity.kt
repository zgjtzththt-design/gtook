package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.data.local.AppDatabase
import com.example.data.repository.GameRepository
import com.example.ui.GameViewModel
import com.example.ui.UiState
import com.example.ui.dashboard.MainGameScreen
import com.example.ui.onboarding.CompanySetupScreen
import com.example.ui.studio.LaunchReportDialog
import com.example.ui.studio.PhoneStudioScreen
import com.example.ui.theme.PhoneForgeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                PhoneForgeTheme {
                    AppNavigation()
                }
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val viewModel: GameViewModel = viewModel(
        factory = viewModelFactory {
            initializer {
                val app = checkNotNull(this[APPLICATION_KEY])
                val dao = AppDatabase.getInstance(app).gameDao()
                GameViewModel(GameRepository(dao))
            }
        }
    )

    val companyState by viewModel.companyState.collectAsStateWithLifecycle()
    val phonesState by viewModel.phonesState.collectAsStateWithLifecycle()
    val isDesigningPhone by viewModel.isDesigningPhone.collectAsStateWithLifecycle()
    val studioDraft by viewModel.studioDraft.collectAsStateWithLifecycle()
    val isBusy by viewModel.isBusy.collectAsStateWithLifecycle()
    val statusMessage by viewModel.statusMessage.collectAsStateWithLifecycle()
    val launchReport by viewModel.launchReport.collectAsStateWithLifecycle()
    val quarterReport by viewModel.quarterReport.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }
    LaunchedEffect(statusMessage) {
        val msg = statusMessage
        if (msg != null) {
            snackbarHostState.showSnackbar(msg)
            viewModel.clearStatusMessage()
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        containerColor = MaterialTheme.colorScheme.background
    ) { _ ->
        when {
            companyState is UiState.Loading || phonesState is UiState.Loading -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(MaterialTheme.colorScheme.background),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
                        Text(
                            text = "جارٍ تجهيز استوديو الهواتف...",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    }
                }
            }

            companyState is UiState.Error || phonesState is UiState.Error -> {
                val errMsg = (companyState as? UiState.Error)?.message
                    ?: (phonesState as? UiState.Error)?.message
                    ?: "حدث خطأ غير متوقع"
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = errMsg,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }

            else -> {
                val company = (companyState as UiState.Success).data
                val phones = (phonesState as UiState.Success).data

                when {
                    company == null -> {
                        CompanySetupScreen(
                            isBusy = isBusy,
                            onCreateCompany = { name, logoId, colorHex, strategyId ->
                                viewModel.createCompany(name, logoId, colorHex, strategyId)
                            }
                        )
                    }

                    phones.isEmpty() || isDesigningPhone -> {
                        PhoneStudioScreen(
                            company = company,
                            draft = studioDraft,
                            isFirstPhone = phones.isEmpty(),
                            isBusy = isBusy,
                            onUpdateDraft = viewModel::updateDraft,
                            onApplyRecommendedPrice = viewModel::applyRecommendedPrice,
                            onLaunchPhone = { viewModel.launchCurrentDraft(company) },
                            onBack = if (phones.isNotEmpty()) viewModel::closeStudio else null
                        )
                    }

                    else -> {
                        MainGameScreen(
                            company = company,
                            phones = phones,
                            isBusy = isBusy,
                            quarterReport = quarterReport,
                            onDismissQuarterReport = viewModel::dismissQuarterReport,
                            onSimulateQuarter = { viewModel.simulateNextQuarter(company, phones) },
                            onOpenStudio = { viewModel.openStudioForNewPhone(company, phones.size) },
                            onTogglePhoneMarket = viewModel::togglePhoneMarketStatus,
                            onUnlockTech = { techId, cost -> viewModel.unlockTech(company, techId, cost) },
                            onUpdateBrand = { name, logoId, colorHex, strategy ->
                                viewModel.updateCompanyBrand(company, name, logoId, colorHex, strategy)
                            },
                            onResetCompany = { viewModel.resetCompany() }
                        )
                    }
                }
            }
        }
    }

    val currentLaunchReport = launchReport
    if (currentLaunchReport != null) {
        LaunchReportDialog(
            report = currentLaunchReport,
            onDismiss = viewModel::dismissLaunchReport
        )
    }
}
