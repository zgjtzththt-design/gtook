package com.example.ui.studio

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.model.CompanyProfile
import com.example.data.model.GameCatalog
import com.example.data.model.PhoneDesign
import com.example.data.model.PhoneEvaluation
import com.example.ui.components.GameInlineInput
import com.example.ui.components.StudioCardPanel
import com.example.ui.theme.ConsoleCarbonElevated
import com.example.ui.theme.InkLight
import com.example.ui.theme.InkMuted
import com.example.ui.theme.StudioAmber
import com.example.ui.theme.StudioBorder
import com.example.ui.theme.StudioCanvasDeep
import com.example.ui.theme.StudioCardMuted
import com.example.ui.theme.StudioEmerald
import kotlin.math.roundToLong

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun IdentityAndColorsSection(
    draft: PhoneDesign,
    company: CompanyProfile,
    brandColor: Color,
    onUpdate: ((PhoneDesign) -> PhoneDesign) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        StudioGroupCard(title = "الاسم والفئة") {
            Column(verticalArrangement = Arrangement.spacedBy(7.dp)) {
                GameInlineInput(
                    value = draft.name,
                    onValueChange = { value ->
                        if (value.length <= 50) onUpdate { it.copy(name = value) }
                    },
                    placeholder = "اسم الموديل...",
                    accentColor = brandColor,
                    testTag = "phone_name_input",
                    modifier = Modifier.fillMaxWidth()
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    val tiers = listOf(
                        "BUDGET" to "اقتصادي",
                        "MIDRANGE" to "متوسط",
                        "FLAGSHIP" to "رائد"
                    )
                    tiers.forEach { (id, label) ->
                        SelectablePill(
                            label = label,
                            selected = draft.tier == id,
                            accentColor = brandColor,
                            onClick = { onUpdate { it.copy(tier = id) } },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }

        StudioGroupCard(title = "اللون (${GameCatalog.findPhoneColor(draft.colorId).labelAr}) والخامة") {
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                GameCatalog.phoneColors.forEach { colorOpt ->
                    val selected = colorOpt.id == draft.colorId
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .width(58.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(if (selected) brandColor.copy(alpha = 0.16f) else Color.Transparent)
                            .clickable { onUpdate { it.copy(colorId = colorOpt.id) } }
                            .padding(vertical = 3.dp, horizontal = 2.dp)
                            .testTag("phone_color_${colorOpt.id.lowercase()}")
                    ) {
                        Box(
                            modifier = Modifier
                                .size(26.dp)
                                .clip(CircleShape)
                                .background(
                                    Brush.linearGradient(
                                        listOf(colorOpt.primaryColor, colorOpt.secondaryColor)
                                    )
                                )
                                .border(
                                    width = if (selected) 2.dp else 1.dp,
                                    color = if (selected) brandColor else StudioBorder,
                                    shape = CircleShape
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            if (selected) {
                                Icon(
                                    imageVector = Icons.Rounded.Check,
                                    contentDescription = colorOpt.labelAr,
                                    tint = if (colorOpt.id == "PEARL_WHITE" || colorOpt.id == "TITANIUM_SILVER") Color.Black else Color.White,
                                    modifier = Modifier.size(13.dp)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = colorOpt.labelAr,
                            style = MaterialTheme.typography.labelMedium,
                            color = if (selected) brandColor else InkMuted,
                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
                            textAlign = TextAlign.Center,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(6.dp))
            GameCatalog.bodyMaterials.chunked(2).forEach { pair ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 2.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    pair.forEach { mat ->
                        val unlocked = mat.requiredTechId == null || company.unlockedTechs.contains(mat.requiredTechId)
                        OptionSelectCard(
                            title = mat.labelAr,
                            subtitle = mat.subtitleAr,
                            costUsd = mat.costUsd,
                            selected = draft.bodyMaterial == mat.id,
                            locked = !unlocked,
                            accentColor = brandColor,
                            lockHint = "بحث تيتانيوم",
                            onClick = { if (unlocked) onUpdate { it.copy(bodyMaterial = mat.id) } },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ScreenSection(
    draft: PhoneDesign,
    company: CompanyProfile,
    brandColor: Color,
    onUpdate: ((PhoneDesign) -> PhoneDesign) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        StudioGroupCard(title = "لوحة الشاشة") {
            GameCatalog.screens.chunked(2).forEach { pair ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 2.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    pair.forEach { screen ->
                        val unlocked = screen.requiredTechId == null || company.unlockedTechs.contains(screen.requiredTechId)
                        OptionSelectCard(
                            title = screen.labelAr,
                            subtitle = screen.resolutionLabel,
                            costUsd = screen.costUsd,
                            selected = draft.screenType == screen.id,
                            locked = !unlocked,
                            accentColor = brandColor,
                            lockHint = "بحث R&D",
                            onClick = { if (unlocked) onUpdate { it.copy(screenType = screen.id) } },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }

        StudioGroupCard(title = "التردد والكاميرا الأمامية") {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                GameCatalog.refreshRates.forEach { hz ->
                    val locked = hz == 144L && !company.unlockedTechs.contains("TECH_LTPO")
                    SelectablePill(
                        label = if (locked) "${hz}Hz 🔒" else "${hz}Hz",
                        selected = draft.refreshRateHz == hz,
                        accentColor = brandColor,
                        onClick = { if (!locked) onUpdate { it.copy(refreshRateHz = hz) } },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
            Spacer(modifier = Modifier.height(6.dp))
            GameCatalog.cutouts.chunked(2).forEach { pair ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 2.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    pair.forEach { cutout ->
                        OptionSelectCard(
                            title = cutout.labelAr,
                            subtitle = "+${cutout.bezelBonus} جودة",
                            costUsd = cutout.costUsd,
                            selected = draft.cutoutStyle == cutout.id,
                            locked = false,
                            accentColor = brandColor,
                            onClick = { onUpdate { it.copy(cutoutStyle = cutout.id) } },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ProcessorAndMemorySection(
    draft: PhoneDesign,
    company: CompanyProfile,
    brandColor: Color,
    onUpdate: ((PhoneDesign) -> PhoneDesign) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        StudioGroupCard(title = "المعالج (SoC)") {
            GameCatalog.processors.chunked(2).forEach { pair ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 2.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    pair.forEach { cpu ->
                        val unlocked = cpu.requiredTechId == null || company.unlockedTechs.contains(cpu.requiredTechId)
                        OptionSelectCard(
                            title = cpu.nameAr,
                            subtitle = "${cpu.specLabel} • ${cpu.perfScore}⚡",
                            costUsd = cpu.costUsd,
                            selected = draft.processorId == cpu.id,
                            locked = !unlocked,
                            accentColor = brandColor,
                            lockHint = "افتحه من R&D",
                            onClick = {
                                if (unlocked) {
                                    onUpdate {
                                        it.copy(
                                            processorId = cpu.id,
                                            supports5g = if (cpu.native5g) it.supports5g else false
                                        )
                                    }
                                }
                            },
                            modifier = Modifier.weight(1f)
                        )
                    }
                    if (pair.size == 1) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }

        StudioGroupCard(title = "الذاكرة والبطارية (${draft.batteryMah} mAh)") {
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                GameCatalog.memoryOptions.forEach { mem ->
                    val selected = draft.ramGb == mem.ramGb && draft.storageGb == mem.storageGb
                    SelectablePill(
                        label = "${mem.label} ($${mem.costUsd})",
                        selected = selected,
                        accentColor = brandColor,
                        onClick = { onUpdate { it.copy(ramGb = mem.ramGb, storageGb = mem.storageGb) } }
                    )
                }
            }

            Slider(
                value = draft.batteryMah.toFloat(),
                onValueChange = { v ->
                    val rounded = ((v / 500f).roundToLong() * 500L).coerceIn(3500L, 6500L)
                    onUpdate { it.copy(batteryMah = rounded) }
                },
                valueRange = 3500f..6500f,
                steps = 5,
                colors = SliderDefaults.colors(
                    thumbColor = brandColor,
                    activeTrackColor = brandColor
                ),
                modifier = Modifier.fillMaxWidth()
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                listOf(18L, 45L, 67L, 120L).forEach { watts ->
                    SelectablePill(
                        label = "${watts}W",
                        selected = draft.chargingWatts == watts,
                        accentColor = brandColor,
                        onClick = { onUpdate { it.copy(chargingWatts = watts) } },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}

@Composable
fun CameraSection(
    draft: PhoneDesign,
    company: CompanyProfile,
    brandColor: Color,
    onUpdate: ((PhoneDesign) -> PhoneDesign) -> Unit
) {
    StudioGroupCard(title = "الكاميرات والعدسات") {
        GameCatalog.cameras.chunked(2).forEach { pair ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 2.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                pair.forEach { cam ->
                    val unlocked = cam.requiredTechId == null || company.unlockedTechs.contains(cam.requiredTechId)
                    OptionSelectCard(
                        title = cam.nameAr,
                        subtitle = "${cam.specLabel} • ${cam.cameraScore}📸",
                        costUsd = cam.costUsd,
                        selected = draft.cameraId == cam.id,
                        locked = !unlocked,
                        accentColor = brandColor,
                        lockHint = "بحث 200MP",
                        onClick = { if (unlocked) onUpdate { it.copy(cameraId = cam.id) } },
                        modifier = Modifier.weight(1f)
                    )
                }
                if (pair.size == 1) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
fun OsAndFeaturesSection(
    draft: PhoneDesign,
    company: CompanyProfile,
    brandColor: Color,
    onUpdate: ((PhoneDesign) -> PhoneDesign) -> Unit
) {
    val cpuSupports5g = GameCatalog.findProcessor(draft.processorId).native5g
    val ip68Unlocked = company.unlockedTechs.contains("TECH_IP68")

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        StudioGroupCard(title = "نظام التشغيل") {
            GameCatalog.operatingSystems.chunked(2).forEach { pair ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 2.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    pair.forEach { os ->
                        OptionSelectCard(
                            title = os.nameAr,
                            subtitle = os.descriptionAr,
                            costUsd = os.costUsd,
                            selected = draft.osId == os.id,
                            locked = false,
                            accentColor = brandColor,
                            onClick = { onUpdate { it.copy(osId = os.id) } },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }

        StudioGroupCard(title = "5G والماء والميزات") {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                SelectablePill(
                    label = "بدون عزل",
                    selected = draft.waterResistance == "NONE",
                    accentColor = brandColor,
                    onClick = { onUpdate { it.copy(waterResistance = "NONE") } },
                    modifier = Modifier.weight(1f)
                )
                SelectablePill(
                    label = "IP67 (+$12)",
                    selected = draft.waterResistance == "IP67",
                    accentColor = brandColor,
                    onClick = { onUpdate { it.copy(waterResistance = "IP67") } },
                    modifier = Modifier.weight(1f)
                )
                SelectablePill(
                    label = if (ip68Unlocked) "IP68 (+$22)" else "IP68 🔒",
                    selected = draft.waterResistance == "IP68",
                    accentColor = brandColor,
                    onClick = { if (ip68Unlocked) onUpdate { it.copy(waterResistance = "IP68") } },
                    modifier = Modifier.weight(1f)
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                FeatureToggleTile(
                    title = "دعم 5G (+$18)",
                    checked = draft.supports5g && cpuSupports5g,
                    enabled = cpuSupports5g,
                    accentColor = brandColor,
                    onCheckedChange = { v -> onUpdate { it.copy(supports5g = v) } },
                    modifier = Modifier.weight(1f),
                    testTag = "toggle_5g"
                )
                FeatureToggleTile(
                    title = "شحن لاسلكي (+$16)",
                    checked = draft.wirelessCharging,
                    accentColor = brandColor,
                    onCheckedChange = { v -> onUpdate { it.copy(wirelessCharging = v) } },
                    modifier = Modifier.weight(1f)
                )
            }
            Spacer(modifier = Modifier.height(5.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                FeatureToggleTile(
                    title = "بصمة شاشة (+$9)",
                    checked = draft.underDisplayFingerprint,
                    accentColor = brandColor,
                    onCheckedChange = { v -> onUpdate { it.copy(underDisplayFingerprint = v) } },
                    modifier = Modifier.weight(1f)
                )
                FeatureToggleTile(
                    title = "صوت Dolby (+$8)",
                    checked = draft.stereoDolby,
                    accentColor = brandColor,
                    onCheckedChange = { v -> onUpdate { it.copy(stereoDolby = v) } },
                    modifier = Modifier.weight(1f)
                )
            }
            Spacer(modifier = Modifier.height(5.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                FeatureToggleTile(
                    title = "تبريد بخار (+$14)",
                    checked = draft.vaporCooling,
                    accentColor = brandColor,
                    onCheckedChange = { v -> onUpdate { it.copy(vaporCooling = v) } },
                    modifier = Modifier.weight(1f)
                )
                FeatureToggleTile(
                    title = "NFC + 3.5mm (+$7)",
                    checked = draft.nfcSupport && draft.headphoneJack,
                    accentColor = brandColor,
                    onCheckedChange = { v -> onUpdate { it.copy(nfcSupport = v, headphoneJack = v) } },
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
fun BoxAndAccessoriesSection(
    draft: PhoneDesign,
    company: CompanyProfile,
    brandColor: Color,
    evaluation: PhoneEvaluation,
    onApplyRecommendedPrice: () -> Unit,
    onUpdate: ((PhoneDesign) -> PhoneDesign) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        StudioGroupCard(title = "العلبة والملحقات") {
            GameCatalog.boxStyles.chunked(2).forEach { pair ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 2.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    pair.forEach { box ->
                        val unlocked = box.requiredTechId == null || company.unlockedTechs.contains(box.requiredTechId)
                        OptionSelectCard(
                            title = box.nameAr,
                            subtitle = box.descriptionAr,
                            costUsd = box.costUsd,
                            selected = draft.boxStyle == box.id,
                            locked = !unlocked,
                            accentColor = brandColor,
                            lockHint = "بحث تغليف",
                            onClick = { if (unlocked) onUpdate { it.copy(boxStyle = box.id) } },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(6.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                FeatureToggleTile(
                    title = "شاحن سريع (+$14)",
                    checked = draft.accCharger,
                    accentColor = brandColor,
                    onCheckedChange = { v -> onUpdate { it.copy(accCharger = v) } },
                    modifier = Modifier.weight(1f),
                    testTag = "toggle_charger"
                )
                FeatureToggleTile(
                    title = "كابل مضفر (+$5)",
                    checked = draft.accBraidedCable,
                    accentColor = brandColor,
                    onCheckedChange = { v -> onUpdate { it.copy(accBraidedCable = v) } },
                    modifier = Modifier.weight(1f)
                )
            }
            Spacer(modifier = Modifier.height(5.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                FeatureToggleTile(
                    title = "غطاء حماية (+$6)",
                    checked = draft.accCase,
                    accentColor = brandColor,
                    onCheckedChange = { v -> onUpdate { it.copy(accCase = v) } },
                    modifier = Modifier.weight(1f)
                )
                FeatureToggleTile(
                    title = "سماعات (+$22)",
                    checked = draft.accEarbuds,
                    accentColor = brandColor,
                    onCheckedChange = { v -> onUpdate { it.copy(accEarbuds = v) } },
                    modifier = Modifier.weight(1f)
                )
            }
        }

        StudioGroupCard(title = "السعر ($${draft.sellingPrice})") {
            val profitPerUnit = draft.sellingPrice - evaluation.unitCost
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "الربح/قطعة: $${profitPerUnit}",
                    style = MaterialTheme.typography.labelLarge,
                    color = if (profitPerUnit > 0) StudioEmerald else MaterialTheme.colorScheme.error,
                    fontWeight = FontWeight.Bold
                )
                Surface(
                    color = ConsoleCarbonElevated,
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .border(1.dp, StudioAmber.copy(alpha = 0.6f), RoundedCornerShape(8.dp))
                        .clickable(onClick = onApplyRecommendedPrice)
                ) {
                    Text(
                        text = "المقترح $${evaluation.recommendedPrice}",
                        style = MaterialTheme.typography.labelMedium,
                        color = StudioAmber,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
                    )
                }
            }
            val minPrice = (evaluation.unitCost + 25L).coerceAtLeast(99L).toFloat()
            val maxPrice = (evaluation.unitCost * 2.6f).coerceAtLeast(minPrice + 200f)
            Slider(
                value = draft.sellingPrice.toFloat().coerceIn(minPrice, maxPrice),
                onValueChange = { v ->
                    val rounded = ((v / 10f).roundToLong() * 10L) - 1L
                    onUpdate { it.copy(sellingPrice = rounded.coerceAtLeast(59L)) }
                },
                valueRange = minPrice..maxPrice,
                colors = SliderDefaults.colors(
                    thumbColor = StudioAmber,
                    activeTrackColor = StudioAmber
                )
            )
        }
    }
}

@Composable
private fun StudioGroupCard(
    title: String,
    content: @Composable () -> Unit
) {
    StudioCardPanel(
        modifier = Modifier.fillMaxWidth(),
        contentPadding = PaddingValues(9.dp)
    ) {
        Column {
            Text(
                text = title,
                style = MaterialTheme.typography.labelLarge,
                color = InkLight,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(6.dp))
            content()
        }
    }
}

@Composable
private fun SelectablePill(
    label: String,
    selected: Boolean,
    accentColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        color = if (selected) accentColor else StudioCardMuted,
        shape = RoundedCornerShape(8.dp),
        modifier = modifier
            .clip(RoundedCornerShape(8.dp))
            .border(
                1.dp,
                if (selected) accentColor else StudioBorder,
                RoundedCornerShape(8.dp)
            )
            .clickable(onClick = onClick)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 6.dp)
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = if (selected) Color.White else InkLight,
                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun OptionSelectCard(
    title: String,
    subtitle: String,
    costUsd: Long,
    selected: Boolean,
    locked: Boolean,
    accentColor: Color,
    lockHint: String = "",
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        color = when {
            locked -> StudioCanvasDeep
            selected -> accentColor.copy(alpha = 0.16f)
            else -> StudioCardMuted
        },
        shape = RoundedCornerShape(9.dp),
        modifier = modifier
            .clip(RoundedCornerShape(9.dp))
            .border(
                if (selected) 1.5.dp else 1.dp,
                if (selected) accentColor else StudioBorder,
                RoundedCornerShape(9.dp)
            )
            .clickable(enabled = !locked, onClick = onClick)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.labelLarge,
                    color = if (locked) InkMuted else InkLight,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )
                Spacer(modifier = Modifier.width(4.dp))
                if (locked) {
                    Icon(
                        imageVector = Icons.Rounded.Lock,
                        contentDescription = "مقفل",
                        tint = StudioAmber,
                        modifier = Modifier.size(13.dp)
                    )
                } else {
                    Text(
                        text = if (costUsd == 0L) "مجاني" else "$$costUsd",
                        style = MaterialTheme.typography.labelSmall,
                        color = if (selected) accentColor else StudioAmber,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
            Text(
                text = if (locked) lockHint else subtitle,
                style = MaterialTheme.typography.labelMedium,
                color = if (locked) StudioAmber else InkMuted,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun FeatureToggleTile(
    title: String,
    checked: Boolean,
    enabled: Boolean = true,
    accentColor: Color,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    testTag: String? = null
) {
    Surface(
        color = if (checked && enabled) accentColor.copy(alpha = 0.16f) else StudioCardMuted,
        shape = RoundedCornerShape(9.dp),
        modifier = modifier
            .then(if (testTag != null) Modifier.testTag(testTag) else Modifier)
            .clip(RoundedCornerShape(9.dp))
            .border(
                if (checked && enabled) 1.5.dp else 1.dp,
                if (checked && enabled) accentColor else StudioBorder,
                RoundedCornerShape(9.dp)
            )
            .clickable(enabled = enabled) { onCheckedChange(!checked) }
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 7.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.labelMedium,
                color = if (enabled) InkLight else InkMuted,
                fontWeight = if (checked && enabled) FontWeight.Bold else FontWeight.Medium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(5.dp))
            Box(
                modifier = Modifier
                    .size(18.dp)
                    .clip(CircleShape)
                    .background(if (checked && enabled) accentColor else StudioCanvasDeep)
                    .border(
                        1.dp,
                        if (checked && enabled) accentColor else StudioBorder,
                        CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                if (checked && enabled) {
                    Icon(
                        imageVector = Icons.Rounded.Check,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(11.dp)
                    )
                }
            }
        }
    }
}
