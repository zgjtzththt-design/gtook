package com.example.ui.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.TrendingUp
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.DeleteForever
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.FastForward
import androidx.compose.material.icons.rounded.Science
import androidx.compose.material.icons.rounded.WifiTethering
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.model.CompanyProfile
import com.example.data.model.GameCatalog
import com.example.data.model.PhoneDesign
import com.example.ui.components.CompanyLogoEmblem
import com.example.ui.components.GameBevelButton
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
import java.text.NumberFormat
import java.util.Locale

@Composable
fun MarketHqTab(
    company: CompanyProfile,
    phones: List<PhoneDesign>,
    brandColor: Color,
    isBusy: Boolean,
    onSimulateQuarter: () -> Unit,
    onOpenNewPhoneStudio: () -> Unit
) {
    val trend = GameCatalog.findTrend(company.marketTrend)
    val activePhones = phones.filter { it.activeOnMarket }
    val numFmt = remember { NumberFormat.getIntegerInstance(Locale.US) }

    Row(
        modifier = Modifier.fillMaxSize(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // Left Command Column
        Column(
            modifier = Modifier
                .weight(0.42f)
                .fillMaxHeight()
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                KpiCard(
                    title = "المبيعات",
                    value = "$${numFmt.format(company.totalRevenue)}",
                    icon = Icons.AutoMirrored.Rounded.TrendingUp,
                    accent = StudioEmerald,
                    modifier = Modifier.weight(1f)
                )
                KpiCard(
                    title = "الأرباح",
                    value = "$${numFmt.format(company.totalProfit)}",
                    icon = Icons.AutoMirrored.Rounded.TrendingUp,
                    accent = if (company.totalProfit >= 0) brandColor else MaterialTheme.colorScheme.error,
                    modifier = Modifier.weight(1f)
                )
            }

            StudioCardPanel(
                modifier = Modifier.fillMaxWidth(),
                borderColor = StudioAmber.copy(alpha = 0.55f),
                contentPadding = PaddingValues(10.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.WifiTethering,
                            contentDescription = null,
                            tint = StudioAmber,
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = "موجة السوق",
                            style = MaterialTheme.typography.labelSmall,
                            color = StudioAmber,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Text(
                        text = trend.titleAr,
                        style = MaterialTheme.typography.titleSmall,
                        color = InkLight,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = trend.descriptionAr,
                        style = MaterialTheme.typography.bodyMedium,
                        color = InkMuted,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            GameBevelButton(
                text = "محاكاة الربع القادم",
                accentColor = brandColor,
                icon = Icons.Rounded.FastForward,
                enabled = activePhones.isNotEmpty(),
                isBusy = isBusy,
                testTag = "simulate_quarter_button",
                onClick = onSimulateQuarter,
                modifier = Modifier.fillMaxWidth()
            )

            Surface(
                color = ConsoleCarbonElevated,
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .border(1.dp, StudioBorder, RoundedCornerShape(10.dp))
                    .clickable(onClick = onOpenNewPhoneStudio)
                    .testTag("new_phone_hq_button")
            ) {
                Row(
                    modifier = Modifier.padding(vertical = 8.dp, horizontal = 10.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Rounded.Add, contentDescription = null, tint = brandColor, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(5.dp))
                    Text("إطلاق هاتف جديد", style = MaterialTheme.typography.labelLarge, color = InkLight, fontWeight = FontWeight.Bold)
                }
            }
        }

        // Right Active Lineup
        Column(
            modifier = Modifier
                .weight(0.58f)
                .fillMaxHeight()
        ) {
            Text(
                text = "الهواتف النشطة (${activePhones.size})",
                style = MaterialTheme.typography.titleSmall,
                color = InkLight,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 6.dp)
            )
            if (activePhones.isEmpty()) {
                StudioCardPanel(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "لا توجد هواتف نشطة حالياً.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = InkMuted
                    )
                }
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(7.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(activePhones, key = { it.id }) { phone ->
                        PhoneSummaryCard(
                            phone = phone,
                            brandColor = brandColor,
                            onToggleMarket = null
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun PortfolioTab(
    phones: List<PhoneDesign>,
    brandColor: Color,
    onToggleMarket: (PhoneDesign) -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {
        Text(
            text = "كتالوج الأجهزة (${phones.size})",
            style = MaterialTheme.typography.titleSmall,
            color = InkLight,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 6.dp)
        )
        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val useTwoColumns = maxWidth >= 500.dp
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                if (useTwoColumns) {
                    items(phones.chunked(2)) { pair ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            pair.forEach { phone ->
                                PhoneSummaryCard(
                                    phone = phone,
                                    brandColor = brandColor,
                                    onToggleMarket = { onToggleMarket(phone) },
                                    modifier = Modifier.weight(1f)
                                )
                            }
                            if (pair.size == 1) {
                                Spacer(modifier = Modifier.weight(1f))
                            }
                        }
                    }
                } else {
                    items(phones, key = { it.id }) { phone ->
                        PhoneSummaryCard(
                            phone = phone,
                            brandColor = brandColor,
                            onToggleMarket = { onToggleMarket(phone) }
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun PhoneSummaryCard(
    phone: PhoneDesign,
    brandColor: Color,
    onToggleMarket: (() -> Unit)?,
    modifier: Modifier = Modifier
) {
    val numFmt = remember { NumberFormat.getIntegerInstance(Locale.US) }
    val colorOpt = GameCatalog.findPhoneColor(phone.colorId)
    val cpu = GameCatalog.findProcessor(phone.processorId)
    val cam = GameCatalog.findCamera(phone.cameraId)
    val os = GameCatalog.findOs(phone.osId)

    StudioCardPanel(
        modifier = modifier.fillMaxWidth(),
        contentPadding = PaddingValues(9.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Box(
                        modifier = Modifier
                            .size(14.dp)
                            .clip(CircleShape)
                            .background(colorOpt.primaryColor)
                            .border(1.dp, StudioBorder, CircleShape)
                    )
                    Column {
                        Text(
                            text = phone.name,
                            style = MaterialTheme.typography.titleSmall,
                            color = InkLight,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "${cpu.nameAr} • ${cam.nameAr}",
                            style = MaterialTheme.typography.labelMedium,
                            color = InkMuted,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
                Spacer(modifier = Modifier.width(4.dp))
                Surface(
                    color = StudioAmber.copy(alpha = 0.16f),
                    shape = RoundedCornerShape(6.dp)
                ) {
                    Text(
                        text = "${phone.overallScore}/100",
                        style = MaterialTheme.typography.labelSmall,
                        color = StudioAmber,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
            }

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                SpecTag("${phone.ramGb}/${phone.storageGb}G")
                SpecTag("${phone.refreshRateHz}Hz")
                SpecTag(os.nameAr)
                if (phone.supports5g) SpecTag("5G")
                if (phone.waterResistance != "NONE") SpecTag(phone.waterResistance)
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("مباع: ${numFmt.format(phone.unitsSold)}", style = MaterialTheme.typography.labelMedium, color = InkLight)
                Text("$${phone.sellingPrice}", style = MaterialTheme.typography.labelMedium, color = brandColor, fontWeight = FontWeight.Bold)
                Text(
                    "ربح: $${numFmt.format(phone.netProfit)}",
                    style = MaterialTheme.typography.labelMedium,
                    color = if (phone.netProfit >= 0) StudioEmerald else MaterialTheme.colorScheme.error,
                    fontWeight = FontWeight.Bold
                )
            }

            if (onToggleMarket != null) {
                Surface(
                    color = ConsoleCarbonElevated,
                    shape = RoundedCornerShape(7.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(7.dp))
                        .border(1.dp, StudioBorder, RoundedCornerShape(7.dp))
                        .clickable(onClick = onToggleMarket)
                ) {
                    Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(vertical = 5.dp)) {
                        Text(
                            text = if (phone.activeOnMarket) "سحب من السوق" else "إعادة طرح",
                            style = MaterialTheme.typography.labelMedium,
                            color = if (phone.activeOnMarket) MaterialTheme.colorScheme.error else brandColor,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SpecTag(text: String) {
    Surface(
        color = StudioCanvasDeep,
        shape = RoundedCornerShape(5.dp)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            color = InkMuted,
            maxLines = 1,
            modifier = Modifier.padding(horizontal = 5.dp, vertical = 2.dp)
        )
    }
}

@Composable
fun ResearchLabTab(
    company: CompanyProfile,
    brandColor: Color,
    isBusy: Boolean,
    onUnlockTech: (techId: String, costUsd: Long) -> Unit
) {
    val numFmt = remember { NumberFormat.getIntegerInstance(Locale.US) }

    Column(modifier = Modifier.fillMaxSize()) {
        Text(
            text = "الأبحاث (${company.unlockedTechs.size - 2}/${GameCatalog.researchTechs.size})",
            style = MaterialTheme.typography.titleSmall,
            color = InkLight,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 6.dp)
        )
        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val useTwoColumns = maxWidth >= 480.dp
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                val rows = if (useTwoColumns) GameCatalog.researchTechs.chunked(2) else GameCatalog.researchTechs.map { listOf(it) }
                items(rows) { pair ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        pair.forEach { tech ->
                            val unlocked = company.unlockedTechs.contains(tech.id)
                            val canAfford = company.cash >= tech.costUsd

                            StudioCardPanel(
                                modifier = Modifier.weight(1f),
                                borderColor = if (unlocked) StudioEmerald.copy(alpha = 0.65f) else StudioBorder,
                                contentPadding = PaddingValues(9.dp)
                            ) {
                                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = tech.categoryAr,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = brandColor,
                                            fontWeight = FontWeight.Bold
                                        )
                                        if (unlocked) {
                                            Row(
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(3.dp)
                                            ) {
                                                Icon(Icons.Rounded.CheckCircle, contentDescription = "مفتوح", tint = StudioEmerald, modifier = Modifier.size(14.dp))
                                                Text("مكتمل", style = MaterialTheme.typography.labelSmall, color = StudioEmerald)
                                            }
                                        } else {
                                            Text(
                                                text = "$${numFmt.format(tech.costUsd)}",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = if (canAfford) StudioAmber else InkMuted,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    }

                                    Text(
                                        text = tech.titleAr,
                                        style = MaterialTheme.typography.labelLarge,
                                        color = InkLight,
                                        fontWeight = FontWeight.Bold,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Text(
                                        text = tech.descriptionAr,
                                        style = MaterialTheme.typography.labelMedium,
                                        color = InkMuted,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )

                                    if (!unlocked) {
                                        Surface(
                                            color = if (canAfford && !isBusy) brandColor else ConsoleCarbonElevated,
                                            shape = RoundedCornerShape(7.dp),
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .clip(RoundedCornerShape(7.dp))
                                                .clickable(enabled = canAfford && !isBusy) {
                                                    onUnlockTech(tech.id, tech.costUsd)
                                                }
                                        ) {
                                            Row(
                                                modifier = Modifier.padding(vertical = 5.dp),
                                                horizontalArrangement = Arrangement.Center,
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Rounded.Science,
                                                    contentDescription = null,
                                                    tint = if (canAfford) Color.White else InkMuted,
                                                    modifier = Modifier.size(13.dp)
                                                )
                                                Spacer(modifier = Modifier.width(4.dp))
                                                Text(
                                                    text = if (canAfford) "تطوير" else "رصيد غير كافٍ",
                                                    style = MaterialTheme.typography.labelMedium,
                                                    color = if (canAfford) Color.White else InkMuted,
                                                    fontWeight = FontWeight.Bold
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (useTwoColumns && pair.size == 1) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CompanySettingsTab(
    company: CompanyProfile,
    isBusy: Boolean,
    onUpdateBrand: (name: String, logoId: String, colorHex: String, strategyId: String) -> Unit,
    onResetCompany: () -> Unit
) {
    var editName by remember(company.name) { mutableStateOf(company.name) }
    var editLogo by remember(company.logoId) { mutableStateOf(company.logoId) }
    var editColorHex by remember(company.brandColorHex) { mutableStateOf(company.brandColorHex) }
    var showResetDialog by remember { mutableStateOf(false) }

    val activeColor = GameCatalog.colorFromHex(editColorHex)

    Row(
        modifier = Modifier.fillMaxSize(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        StudioCardPanel(
            modifier = Modifier
                .weight(0.62f)
                .fillMaxHeight(),
            contentPadding = PaddingValues(10.dp)
        ) {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text("هوية الشركة", style = MaterialTheme.typography.titleSmall, color = InkLight, fontWeight = FontWeight.Bold)
                GameInlineInput(
                    value = editName,
                    onValueChange = { if (it.length <= 40) editName = it },
                    placeholder = "اسم الشركة...",
                    accentColor = activeColor,
                    modifier = Modifier.fillMaxWidth()
                )
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    GameCatalog.companyLogos.forEach { logo ->
                        val selected = logo.id == editLogo
                        Surface(
                            color = if (selected) activeColor.copy(alpha = 0.2f) else StudioCardMuted,
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .border(1.dp, if (selected) activeColor else StudioBorder, RoundedCornerShape(8.dp))
                                .clickable { editLogo = logo.id }
                                .padding(6.dp)
                        ) {
                            CompanyLogoEmblem(logoId = logo.id, tint = if (selected) activeColor else InkMuted, size = 20.dp)
                        }
                    }
                }
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    GameCatalog.brandColors.forEach { opt ->
                        val selected = opt.hex == editColorHex
                        Box(
                            modifier = Modifier
                                .size(26.dp)
                                .clip(CircleShape)
                                .background(opt.color)
                                .border(if (selected) 2.dp else 1.dp, if (selected) Color.White else StudioBorder, CircleShape)
                                .clickable { editColorHex = opt.hex },
                            contentAlignment = Alignment.Center
                        ) {
                            if (selected) {
                                Icon(Icons.Rounded.Check, contentDescription = null, tint = Color.White, modifier = Modifier.size(13.dp))
                            }
                        }
                    }
                }
                GameBevelButton(
                    text = "حفظ",
                    accentColor = activeColor,
                    icon = Icons.Rounded.Edit,
                    enabled = editName.trim().length in 2..40,
                    isBusy = isBusy,
                    onClick = { onUpdateBrand(editName.trim(), editLogo, editColorHex, company.focusStrategy) },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

        StudioCardPanel(
            modifier = Modifier
                .weight(0.38f)
                .fillMaxHeight(),
            contentPadding = PaddingValues(10.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("حملة جديدة", style = MaterialTheme.typography.titleSmall, color = InkLight, fontWeight = FontWeight.Bold)
                    Text(
                        text = "إعادة بدء المسيرة من الصفر وتأسيس شركة جديدة.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = InkMuted
                    )
                }

                Surface(
                    color = MaterialTheme.colorScheme.error.copy(alpha = 0.14f),
                    shape = RoundedCornerShape(9.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(9.dp))
                        .border(1.dp, MaterialTheme.colorScheme.error.copy(alpha = 0.6f), RoundedCornerShape(9.dp))
                        .clickable { showResetDialog = true }
                ) {
                    Row(
                        modifier = Modifier.padding(vertical = 8.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Rounded.DeleteForever, contentDescription = null, tint = MaterialTheme.colorScheme.error, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(5.dp))
                        Text("بدء شركة جديدة", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.error, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title = { Text("بدء شركة جديدة؟") },
            text = { Text("سيتم حذف الشركة الحالية والهواتف المصممة لتتمكن من تأسيس شركة جديدة من الصفر.") },
            confirmButton = {
                Button(
                    onClick = {
                        showResetDialog = false
                        onResetCompany()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                ) {
                    Text("نعم، ابدأ من جديد")
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetDialog = false }) {
                    Text("إلغاء")
                }
            }
        )
    }
}

@Composable
private fun KpiCard(
    title: String,
    value: String,
    icon: ImageVector,
    accent: Color,
    modifier: Modifier = Modifier
) {
    StudioCardPanel(
        modifier = modifier,
        borderColor = accent.copy(alpha = 0.45f),
        contentPadding = PaddingValues(9.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Icon(imageVector = icon, contentDescription = null, tint = accent, modifier = Modifier.size(13.dp))
                Text(text = title, style = MaterialTheme.typography.labelMedium, color = InkMuted, maxLines = 1)
            }
            Text(
                text = value,
                style = MaterialTheme.typography.titleSmall,
                color = InkLight,
                fontWeight = FontWeight.Bold,
                maxLines = 1
            )
        }
    }
}
