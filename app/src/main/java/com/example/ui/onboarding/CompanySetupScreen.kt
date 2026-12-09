package com.example.ui.onboarding

import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.MonetizationOn
import androidx.compose.material.icons.rounded.PlayArrow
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.GameCatalog
import com.example.ui.components.CompanyLogoEmblem
import com.example.ui.components.GameBevelButton
import com.example.ui.components.GameBlueprintBackground
import com.example.ui.components.GameInlineInput
import com.example.ui.components.HudResourcePill
import com.example.ui.components.StudioCardPanel
import com.example.ui.theme.ConsoleBorder
import com.example.ui.theme.ConsoleCarbon
import com.example.ui.theme.ConsoleCarbonElevated
import com.example.ui.theme.InkLight
import com.example.ui.theme.InkMuted
import com.example.ui.theme.StudioBorder
import com.example.ui.theme.StudioCardMuted
import com.example.ui.theme.StudioMintBright

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CompanySetupScreen(
    isBusy: Boolean,
    onCreateCompany: (name: String, logoId: String, brandColorHex: String, strategyId: String) -> Unit
) {
    var companyName by remember { mutableStateOf("نوفا تيك") }
    var selectedLogoId by remember { mutableStateOf(GameCatalog.companyLogos.first().id) }
    var selectedColorHex by remember { mutableStateOf(GameCatalog.brandColors.first().hex) }
    var selectedStrategyId by remember { mutableStateOf(GameCatalog.strategies.first().id) }

    val activeBrandColor = remember(selectedColorHex) { GameCatalog.colorFromHex(selectedColorHex) }
    val nameSuggestions = listOf("نوفا تيك", "سما فون", "أفق", "تيتانيوم", "قمة")
    val isNameValid = companyName.trim().length in 2..40

    GameBlueprintBackground(accentColor = activeBrandColor) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // LEFT GAME CREST PEDESTAL (34%)
            Surface(
                color = ConsoleCarbon,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .weight(0.35f)
                    .fillMaxHeight()
                    .border(1.dp, ConsoleBorder, RoundedCornerShape(16.dp))
            ) {
                Box(modifier = Modifier.fillMaxSize()) {
                    Image(
                        painter = painterResource(id = R.drawable.img_studio_hero_1796816645725),
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxSize()
                            .clip(RoundedCornerShape(16.dp))
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(Color(0xCC0C111C), Color(0xEC101624))
                                )
                            )
                    )

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(12.dp),
                        verticalArrangement = Arrangement.SpaceBetween,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                color = activeBrandColor.copy(alpha = 0.2f),
                                shape = RoundedCornerShape(7.dp),
                                modifier = Modifier.border(1.dp, activeBrandColor.copy(alpha = 0.55f), RoundedCornerShape(7.dp))
                            ) {
                                Text(
                                    text = "لعبة جديدة",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = InkLight,
                                    modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                                )
                            }
                            HudResourcePill(
                                icon = Icons.Rounded.MonetizationOn,
                                value = "$250K",
                                accent = StudioMintBright
                            )
                        }

                        Spacer(modifier = Modifier.height(6.dp))

                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(64.dp)
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(ConsoleCarbonElevated)
                                    .border(2.dp, activeBrandColor, RoundedCornerShape(16.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                CompanyLogoEmblem(
                                    logoId = selectedLogoId,
                                    tint = activeBrandColor,
                                    size = 38.dp
                                )
                            }

                            Text(
                                text = companyName.ifBlank { "اسم شركتك" },
                                style = MaterialTheme.typography.titleLarge,
                                color = InkLight,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = GameCatalog.strategies.firstOrNull { it.id == selectedStrategyId }?.titleAr ?: "",
                                style = MaterialTheme.typography.labelMedium,
                                color = activeBrandColor
                            )
                        }

                        Spacer(modifier = Modifier.height(6.dp))

                        GameBevelButton(
                            text = "ابدأ اللعب",
                            accentColor = activeBrandColor,
                            icon = Icons.Rounded.PlayArrow,
                            enabled = isNameValid,
                            isBusy = isBusy,
                            testTag = "create_company_button",
                            onClick = {
                                onCreateCompany(
                                    companyName.trim(),
                                    selectedLogoId,
                                    selectedColorHex,
                                    selectedStrategyId
                                )
                            },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }

            // RIGHT COMPACT GAME SETUP CONSOLE (66%)
            Column(
                modifier = Modifier
                    .weight(0.65f)
                    .fillMaxHeight()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Compact Name + Color Panel
                StudioCardPanel(
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = PaddingValues(10.dp)
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(7.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            GameInlineInput(
                                value = companyName,
                                onValueChange = { if (it.length <= 40) companyName = it },
                                placeholder = "اسم الشركة...",
                                accentColor = activeBrandColor,
                                testTag = "company_name_input",
                                modifier = Modifier.weight(1f)
                            )
                            Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                                GameCatalog.brandColors.forEach { option ->
                                    val selected = option.hex == selectedColorHex
                                    Box(
                                        modifier = Modifier
                                            .size(26.dp)
                                            .clip(CircleShape)
                                            .background(option.color)
                                            .border(
                                                if (selected) 2.dp else 1.dp,
                                                if (selected) Color.White else Color.Transparent,
                                                CircleShape
                                            )
                                            .clickable { selectedColorHex = option.hex }
                                            .testTag("brand_color_${option.hex}"),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        if (selected) {
                                            Icon(
                                                imageVector = Icons.Rounded.Check,
                                                contentDescription = option.labelAr,
                                                tint = Color.White,
                                                modifier = Modifier.size(13.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(5.dp),
                            verticalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            nameSuggestions.forEach { suggestion ->
                                val selected = companyName == suggestion
                                Surface(
                                    color = if (selected) activeBrandColor.copy(alpha = 0.2f) else StudioCardMuted,
                                    shape = RoundedCornerShape(7.dp),
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(7.dp))
                                        .border(
                                            1.dp,
                                            if (selected) activeBrandColor else StudioBorder,
                                            RoundedCornerShape(7.dp)
                                        )
                                        .clickable { companyName = suggestion }
                                ) {
                                    Text(
                                        text = suggestion,
                                        style = MaterialTheme.typography.labelMedium,
                                        color = if (selected) activeBrandColor else InkMuted,
                                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                // Compact 4x2 Mini Crest Grid
                StudioCardPanel(
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = PaddingValues(10.dp)
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = "الشعار",
                            style = MaterialTheme.typography.labelLarge,
                            color = InkLight
                        )
                        GameCatalog.companyLogos.chunked(4).forEach { rowLogos ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                rowLogos.forEach { logo ->
                                    val selected = logo.id == selectedLogoId
                                    Surface(
                                        color = if (selected) activeBrandColor.copy(alpha = 0.18f) else StudioCardMuted,
                                        shape = RoundedCornerShape(9.dp),
                                        modifier = Modifier
                                            .weight(1f)
                                            .clip(RoundedCornerShape(9.dp))
                                            .border(
                                                if (selected) 1.5.dp else 1.dp,
                                                if (selected) activeBrandColor else StudioBorder,
                                                RoundedCornerShape(9.dp)
                                            )
                                            .clickable { selectedLogoId = logo.id }
                                            .testTag("logo_option_${logo.id.lowercase()}")
                                    ) {
                                        Column(
                                            modifier = Modifier.padding(vertical = 6.dp, horizontal = 4.dp),
                                            horizontalAlignment = Alignment.CenterHorizontally,
                                            verticalArrangement = Arrangement.spacedBy(2.dp)
                                        ) {
                                            CompanyLogoEmblem(
                                                logoId = logo.id,
                                                tint = if (selected) activeBrandColor else InkMuted,
                                                size = 20.dp
                                            )
                                            Text(
                                                text = logo.labelAr,
                                                style = MaterialTheme.typography.labelMedium,
                                                color = if (selected) activeBrandColor else InkLight,
                                                fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
                                                textAlign = TextAlign.Center,
                                                maxLines = 1
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                // Compact 2x2 Strategy Cards
                StudioCardPanel(
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = PaddingValues(10.dp)
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = "تخصص الشركة",
                            style = MaterialTheme.typography.labelLarge,
                            color = InkLight
                        )
                        GameCatalog.strategies.chunked(2).forEach { pair ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                pair.forEach { strategy ->
                                    val selected = strategy.id == selectedStrategyId
                                    Surface(
                                        color = if (selected) activeBrandColor.copy(alpha = 0.16f) else StudioCardMuted,
                                        shape = RoundedCornerShape(9.dp),
                                        modifier = Modifier
                                            .weight(1f)
                                            .clip(RoundedCornerShape(9.dp))
                                            .border(
                                                if (selected) 1.5.dp else 1.dp,
                                                if (selected) activeBrandColor else StudioBorder,
                                                RoundedCornerShape(9.dp)
                                            )
                                            .clickable { selectedStrategyId = strategy.id }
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
                                                    text = strategy.titleAr,
                                                    style = MaterialTheme.typography.titleSmall,
                                                    color = if (selected) activeBrandColor else InkLight,
                                                    maxLines = 1
                                                )
                                                Text(
                                                    text = "+${strategy.startingFans}",
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = activeBrandColor
                                                )
                                            }
                                            Text(
                                                text = strategy.subtitleAr,
                                                style = MaterialTheme.typography.labelMedium,
                                                color = InkMuted,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
