package com.example.ui.dashboard

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Business
import androidx.compose.material.icons.rounded.Dashboard
import androidx.compose.material.icons.rounded.PhoneAndroid
import androidx.compose.material.icons.rounded.Science
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.model.CompanyProfile
import com.example.data.model.GameCatalog
import com.example.data.model.PhoneDesign
import com.example.data.model.QuarterReport
import com.example.ui.components.GameBevelButton
import com.example.ui.components.GameBlueprintBackground
import com.example.ui.components.GameHudBar
import com.example.ui.components.StudioCardPanel
import com.example.ui.theme.ConsoleBorder
import com.example.ui.theme.ConsoleCarbon
import com.example.ui.theme.ConsoleCarbonElevated
import com.example.ui.theme.InkLight
import com.example.ui.theme.InkLightMuted
import com.example.ui.theme.InkMuted
import com.example.ui.theme.StudioAmber
import com.example.ui.theme.StudioBorder
import com.example.ui.theme.StudioCardMuted
import com.example.ui.theme.StudioEmerald
import java.text.NumberFormat
import java.util.Locale

private enum class DashboardTab(val labelAr: String, val icon: ImageVector) {
    HQ("المقر", Icons.Rounded.Dashboard),
    PORTFOLIO("الأجهزة", Icons.Rounded.PhoneAndroid),
    RESEARCH("الأبحاث", Icons.Rounded.Science),
    COMPANY("الشركة", Icons.Rounded.Business)
}

@Composable
fun MainGameScreen(
    company: CompanyProfile,
    phones: List<PhoneDesign>,
    isBusy: Boolean,
    quarterReport: QuarterReport?,
    onDismissQuarterReport: () -> Unit,
    onSimulateQuarter: () -> Unit,
    onOpenStudio: () -> Unit,
    onTogglePhoneMarket: (PhoneDesign) -> Unit,
    onUnlockTech: (String, Long) -> Unit,
    onUpdateBrand: (String, String, String, String) -> Unit,
    onResetCompany: () -> Unit
) {
    var currentTab by remember { mutableStateOf(DashboardTab.HQ) }
    BackHandler(enabled = currentTab != DashboardTab.HQ) {
        currentTab = DashboardTab.HQ
    }
    val brandColor = remember(company.brandColorHex) { GameCatalog.colorFromHex(company.brandColorHex) }
    val numFmt = remember { NumberFormat.getIntegerInstance(Locale.US) }

    GameBlueprintBackground(accentColor = brandColor) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            GameHudBar(
                company = company,
                brandColor = brandColor
            )

            Row(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // Compact Left Game Dock
                Surface(
                    color = ConsoleCarbon,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .width(102.dp)
                        .fillMaxHeight()
                        .border(1.dp, ConsoleBorder, RoundedCornerShape(14.dp))
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(6.dp),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .verticalScroll(rememberScrollState()),
                            verticalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            DashboardTab.entries.forEach { tab ->
                                val selected = currentTab == tab
                                Surface(
                                    color = if (selected) brandColor else ConsoleCarbonElevated.copy(alpha = 0.5f),
                                    shape = RoundedCornerShape(9.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(9.dp))
                                        .clickable { currentTab = tab }
                                        .testTag("nav_tab_${tab.name.lowercase()}")
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 8.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Icon(
                                            imageVector = tab.icon,
                                            contentDescription = tab.labelAr,
                                            tint = if (selected) Color.White else InkLightMuted,
                                            modifier = Modifier.size(15.dp)
                                        )
                                        Text(
                                            text = tab.labelAr,
                                            style = MaterialTheme.typography.labelMedium,
                                            color = if (selected) Color.White else InkLight,
                                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                            maxLines = 1
                                        )
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(5.dp))

                        GameBevelButton(
                            text = "صمّم",
                            accentColor = brandColor,
                            icon = Icons.Rounded.Add,
                            testTag = "fab_new_phone",
                            onClick = onOpenStudio,
                            contentPadding = PaddingValues(horizontal = 6.dp, vertical = 7.dp),
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }

                // Main Command Viewport
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                ) {
                    when (currentTab) {
                        DashboardTab.HQ -> MarketHqTab(
                            company = company,
                            phones = phones,
                            brandColor = brandColor,
                            isBusy = isBusy,
                            onSimulateQuarter = onSimulateQuarter,
                            onOpenNewPhoneStudio = onOpenStudio
                        )
                        DashboardTab.PORTFOLIO -> PortfolioTab(
                            phones = phones,
                            brandColor = brandColor,
                            onToggleMarket = onTogglePhoneMarket
                        )
                        DashboardTab.RESEARCH -> ResearchLabTab(
                            company = company,
                            brandColor = brandColor,
                            isBusy = isBusy,
                            onUnlockTech = onUnlockTech
                        )
                        DashboardTab.COMPANY -> CompanySettingsTab(
                            company = company,
                            isBusy = isBusy,
                            onUpdateBrand = onUpdateBrand,
                            onResetCompany = onResetCompany
                        )
                    }
                }
            }
        }
    }

    if (quarterReport != null) {
        Dialog(
            onDismissRequest = onDismissQuarterReport,
            properties = DialogProperties(usePlatformDefaultWidth = false)
        ) {
            StudioCardPanel(
                modifier = Modifier
                    .widthIn(max = 440.dp)
                    .fillMaxWidth(0.76f),
                contentPadding = PaddingValues(14.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "نتائج الربع Q${quarterReport.quarter} • سنة ${quarterReport.year}",
                        style = MaterialTheme.typography.titleLarge,
                        color = brandColor,
                        fontWeight = FontWeight.Bold
                    )
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("المبيعات:", color = InkMuted, style = MaterialTheme.typography.bodyMedium)
                        Text("${numFmt.format(quarterReport.totalUnitsSold)} هاتف", color = InkLight, fontWeight = FontWeight.Bold)
                    }
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("الإيرادات:", color = InkMuted, style = MaterialTheme.typography.bodyMedium)
                        Text("$${numFmt.format(quarterReport.totalRevenue)}", color = InkLight, fontWeight = FontWeight.Bold)
                    }
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("صافي الربح:", color = InkMuted, style = MaterialTheme.typography.bodyMedium)
                        Text(
                            "$${numFmt.format(quarterReport.totalProfit)}",
                            color = if (quarterReport.totalProfit >= 0) StudioEmerald else MaterialTheme.colorScheme.error,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Surface(
                        color = StudioCardMuted,
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, StudioBorder, RoundedCornerShape(8.dp))
                    ) {
                        Text(
                            text = "الموجة القادمة: ${quarterReport.newTrendTitle}",
                            style = MaterialTheme.typography.labelMedium,
                            color = StudioAmber,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(8.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(2.dp))
                    GameBevelButton(
                        text = "متابعة",
                        accentColor = brandColor,
                        onClick = onDismissQuarterReport,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    }
}
