package com.example.ui.studio

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.CameraAlt
import androidx.compose.material.icons.rounded.Inventory2
import androidx.compose.material.icons.rounded.Memory
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.RocketLaunch
import androidx.compose.material.icons.rounded.Screenshot
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.R
import com.example.data.model.CompanyProfile
import com.example.data.model.GameCatalog
import com.example.data.model.LaunchReport
import com.example.data.model.PhoneDesign
import com.example.data.model.PhoneSimulationEngine
import com.example.ui.components.GameBevelButton
import com.example.ui.components.GameBlueprintBackground
import com.example.ui.components.GameHudBar
import com.example.ui.components.GameStatBar
import com.example.ui.components.PhoneStudioWorkbenchStage
import com.example.ui.components.PreviewMode
import com.example.ui.components.StudioCardPanel
import com.example.ui.theme.ConsoleCarbon
import com.example.ui.theme.ConsoleCarbonElevated
import com.example.ui.theme.InkLight
import com.example.ui.theme.InkMuted
import com.example.ui.theme.StudioAmber
import com.example.ui.theme.StudioAmberBright
import com.example.ui.theme.StudioBorder
import com.example.ui.theme.StudioCard
import com.example.ui.theme.StudioCardMuted
import com.example.ui.theme.StudioCobalt
import com.example.ui.theme.StudioCoral
import com.example.ui.theme.StudioEmerald

private enum class StudioCategory(
    val labelAr: String,
    val icon: ImageVector,
    val autoMode: PreviewMode
) {
    IDENTITY("الهيكل واللون", Icons.Rounded.Palette, PreviewMode.BACK),
    SCREEN("الشاشة", Icons.Rounded.Screenshot, PreviewMode.FRONT),
    PROCESSOR("المعالج", Icons.Rounded.Memory, PreviewMode.FRONT),
    CAMERA("الكاميرا", Icons.Rounded.CameraAlt, PreviewMode.BACK),
    OS_FEATURES("النظام والميزات", Icons.Rounded.Tune, PreviewMode.FRONT),
    BOX_ACCESSORIES("العلبة والسعر", Icons.Rounded.Inventory2, PreviewMode.BOX)
}

@Composable
fun PhoneStudioScreen(
    company: CompanyProfile,
    draft: PhoneDesign,
    isFirstPhone: Boolean,
    isBusy: Boolean,
    onUpdateDraft: ((PhoneDesign) -> PhoneDesign) -> Unit,
    onApplyRecommendedPrice: () -> Unit,
    onLaunchPhone: () -> Unit,
    onBack: (() -> Unit)?
) {
    if (onBack != null) {
        BackHandler(onBack = onBack)
    }

    var selectedCategory by remember { mutableStateOf(StudioCategory.IDENTITY) }
    var previewMode by remember { mutableStateOf(PreviewMode.BACK) }

    val evaluation = remember(draft) { PhoneSimulationEngine.evaluate(draft) }
    val brandColor = remember(company.brandColorHex) { GameCatalog.colorFromHex(company.brandColorHex) }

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
                brandColor = brandColor,
                trailingContent = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Surface(
                            color = ConsoleCarbonElevated,
                            shape = RoundedCornerShape(7.dp),
                            modifier = Modifier.border(1.dp, brandColor.copy(alpha = 0.5f), RoundedCornerShape(7.dp))
                        ) {
                            Text(
                                text = if (isFirstPhone) "الهاتف الأول" else "تصميم جديد",
                                style = MaterialTheme.typography.labelSmall,
                                color = InkLight,
                                maxLines = 1,
                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                            )
                        }
                        if (onBack != null) {
                            IconButton(onClick = onBack, modifier = Modifier.size(28.dp)) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                    contentDescription = "رجوع",
                                    tint = InkLight,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    }
                }
            )

            // Main Two-Pane Game Workbench
            Row(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // LEFT WORKBENCH STAGE (34%)
                Column(
                    modifier = Modifier
                        .weight(0.34f)
                        .fillMaxHeight(),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    PhoneStudioWorkbenchStage(
                        phone = draft,
                        companyLogoId = company.logoId,
                        brandColor = brandColor,
                        previewMode = previewMode,
                        onPreviewModeChange = { previewMode = it },
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth()
                    )

                    StudioCardPanel(
                        modifier = Modifier.fillMaxWidth(),
                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 6.dp)
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "⭐ ${evaluation.overallScore}/100",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = StudioAmber,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "$${evaluation.unitCost} ➔ $${draft.sellingPrice}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = brandColor,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                GameStatBar("أداء", evaluation.perfScore, brandColor, Modifier.weight(1f))
                                GameStatBar("شاشة", evaluation.displayScore, StudioCobalt, Modifier.weight(1f))
                                GameStatBar("كاميرا", evaluation.cameraScore, StudioAmber, Modifier.weight(1f))
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                GameStatBar("ميزات", evaluation.featuresScore, StudioEmerald, Modifier.weight(1f))
                                GameStatBar("علبة", evaluation.packagingScore, StudioCoral, Modifier.weight(1f))
                            }
                        }
                    }

                    GameBevelButton(
                        text = "إطلاق للسوق",
                        accentColor = brandColor,
                        icon = Icons.Rounded.RocketLaunch,
                        enabled = draft.name.trim().length >= 2,
                        isBusy = isBusy,
                        testTag = "launch_phone_button",
                        onClick = onLaunchPhone,
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                // RIGHT COMPACT GAME INVENTORY (66%)
                Column(
                    modifier = Modifier
                        .weight(0.66f)
                        .fillMaxHeight(),
                    verticalArrangement = Arrangement.spacedBy(7.dp)
                ) {
                    // Mini Arcade Tab Rail
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        StudioCategory.entries.forEach { cat ->
                            val selected = cat == selectedCategory
                            Surface(
                                color = if (selected) brandColor else StudioCard,
                                shape = RoundedCornerShape(9.dp),
                                modifier = Modifier
                                    .clip(RoundedCornerShape(9.dp))
                                    .border(
                                        1.dp,
                                        if (selected) brandColor else StudioBorder,
                                        RoundedCornerShape(9.dp)
                                    )
                                    .clickable {
                                        selectedCategory = cat
                                        previewMode = cat.autoMode
                                    }
                                    .testTag("studio_tab_${cat.name.lowercase()}")
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 9.dp, vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                                ) {
                                    Icon(
                                        imageVector = cat.icon,
                                        contentDescription = cat.labelAr,
                                        tint = if (selected) Color.White else InkMuted,
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Text(
                                        text = cat.labelAr,
                                        style = MaterialTheme.typography.labelMedium,
                                        color = if (selected) Color.White else InkLight,
                                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                        maxLines = 1
                                    )
                                }
                            }
                        }
                    }

                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        when (selectedCategory) {
                            StudioCategory.IDENTITY -> IdentityAndColorsSection(draft, company, brandColor, onUpdateDraft)
                            StudioCategory.SCREEN -> ScreenSection(draft, company, brandColor, onUpdateDraft)
                            StudioCategory.PROCESSOR -> ProcessorAndMemorySection(draft, company, brandColor, onUpdateDraft)
                            StudioCategory.CAMERA -> CameraSection(draft, company, brandColor, onUpdateDraft)
                            StudioCategory.OS_FEATURES -> OsAndFeaturesSection(draft, company, brandColor, onUpdateDraft)
                            StudioCategory.BOX_ACCESSORIES -> BoxAndAccessoriesSection(
                                draft = draft,
                                company = company,
                                brandColor = brandColor,
                                evaluation = evaluation,
                                onApplyRecommendedPrice = onApplyRecommendedPrice,
                                onUpdate = onUpdateDraft
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun LaunchReportDialog(
    report: LaunchReport,
    onDismiss: () -> Unit
) {
    val rank = when {
        report.phone.overallScore >= 90 -> "S"
        report.phone.overallScore >= 80 -> "A"
        report.phone.overallScore >= 68 -> "B"
        else -> "C"
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        StudioCardPanel(
            modifier = Modifier
                .widthIn(max = 620.dp)
                .fillMaxWidth(0.84f),
            contentPadding = PaddingValues(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .weight(0.44f)
                        .height(190.dp)
                        .clip(RoundedCornerShape(12.dp))
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img_launch_stage_1796816645919),
                        contentDescription = "منصة الإطلاق",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                    Surface(
                        color = ConsoleCarbon,
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(8.dp)
                            .border(1.dp, StudioAmberBright, RoundedCornerShape(8.dp))
                    ) {
                        Text(
                            text = "رتبة $rank • ${report.phone.overallScore}/100",
                            style = MaterialTheme.typography.labelMedium,
                            color = StudioAmberBright,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                }

                Column(
                    modifier = Modifier.weight(0.56f),
                    verticalArrangement = Arrangement.spacedBy(7.dp)
                ) {
                    Text(
                        text = "إطلاق ${report.phone.name}",
                        style = MaterialTheme.typography.titleLarge,
                        color = InkLight,
                        fontWeight = FontWeight.Bold
                    )
                    Surface(
                        color = StudioCardMuted,
                        shape = RoundedCornerShape(9.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, StudioBorder, RoundedCornerShape(9.dp))
                    ) {
                        Text(
                            text = report.phone.criticSummary,
                            style = MaterialTheme.typography.bodyMedium,
                            color = InkLight,
                            modifier = Modifier.padding(8.dp)
                        )
                    }
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("المبيعات", color = InkMuted, style = MaterialTheme.typography.bodyMedium)
                        Text("${report.initialUnits} وحدة", color = InkLight, fontWeight = FontWeight.Bold)
                    }
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("صافي الربح", color = InkMuted, style = MaterialTheme.typography.bodyMedium)
                        Text(
                            "$${report.initialProfit}",
                            color = if (report.initialProfit >= 0) StudioEmerald else MaterialTheme.colorScheme.error,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("معجبون جدد", color = InkMuted, style = MaterialTheme.typography.bodyMedium)
                        Text("+${report.fansGained}", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                    }

                    Spacer(modifier = Modifier.height(2.dp))
                    GameBevelButton(
                        text = "متابعة اللعب",
                        accentColor = MaterialTheme.colorScheme.primary,
                        onClick = onDismiss,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    }
}
