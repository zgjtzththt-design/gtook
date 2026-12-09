package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Cable
import androidx.compose.material.icons.rounded.Headphones
import androidx.compose.material.icons.rounded.Inventory2
import androidx.compose.material.icons.rounded.PhoneAndroid
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.data.model.GameCatalog
import com.example.data.model.PhoneDesign
import com.example.ui.theme.ConsoleBorder
import com.example.ui.theme.ConsoleCarbon
import com.example.ui.theme.ConsoleCarbonElevated
import com.example.ui.theme.StudioAmberBright
import com.example.ui.theme.StudioMintBright
import kotlin.math.cos
import kotlin.math.sin

enum class PreviewMode(val labelAr: String) {
    FRONT("الشاشة"),
    BACK("الكاميرا واللون"),
    BOX("العلبة والملحقات")
}

@Composable
fun CompanyLogoEmblem(
    logoId: String,
    tint: Color,
    modifier: Modifier = Modifier,
    size: Dp = 44.dp
) {
    Canvas(modifier = modifier.size(size)) {
        drawCompanyEmblem(logoId, tint, Offset(this.size.width / 2f, this.size.height / 2f), this.size.minDimension * 0.42f)
    }
}

private fun DrawScope.drawCompanyEmblem(
    logoId: String,
    tint: Color,
    center: Offset,
    radius: Float
) {
    when (logoId) {
        "NOVA" -> {
            val path = Path().apply {
                for (i in 0 until 8) {
                    val angle = i * Math.PI / 4.0
                    val r = if (i % 2 == 0) radius else radius * 0.42f
                    val x = center.x + (r * cos(angle)).toFloat()
                    val y = center.y + (r * sin(angle)).toFloat()
                    if (i == 0) moveTo(x, y) else lineTo(x, y)
                }
                close()
            }
            drawPath(path, tint)
            drawCircle(Color.Black.copy(alpha = 0.35f), radius * 0.22f, center)
        }
        "PRISM" -> {
            val path = Path().apply {
                moveTo(center.x, center.y - radius)
                lineTo(center.x + radius * 0.9f, center.y + radius * 0.78f)
                lineTo(center.x - radius * 0.9f, center.y + radius * 0.78f)
                close()
            }
            drawPath(path, tint, style = Stroke(width = radius * 0.22f))
            drawCircle(tint, radius * 0.22f, Offset(center.x, center.y + radius * 0.2f))
        }
        "ORBIT" -> {
            drawCircle(tint, radius * 0.42f, center)
            drawOval(
                color = tint,
                topLeft = Offset(center.x - radius, center.y - radius * 0.45f),
                size = Size(radius * 2f, radius * 0.9f),
                style = Stroke(width = radius * 0.16f)
            )
        }
        "SHIELD" -> {
            val path = Path().apply {
                moveTo(center.x, center.y - radius)
                lineTo(center.x + radius * 0.85f, center.y - radius * 0.55f)
                lineTo(center.x + radius * 0.7f, center.y + radius * 0.35f)
                lineTo(center.x, center.y + radius)
                lineTo(center.x - radius * 0.7f, center.y + radius * 0.35f)
                lineTo(center.x - radius * 0.85f, center.y - radius * 0.55f)
                close()
            }
            drawPath(path, tint.copy(alpha = 0.25f))
            drawPath(path, tint, style = Stroke(width = radius * 0.18f))
            drawCircle(tint, radius * 0.22f, center)
        }
        "APEX" -> {
            val path = Path().apply {
                moveTo(center.x - radius * 0.9f, center.y + radius * 0.6f)
                lineTo(center.x - radius * 0.2f, center.y - radius * 0.85f)
                lineTo(center.x + radius * 0.15f, center.y + radius * 0.1f)
                lineTo(center.x + radius * 0.5f, center.y - radius * 0.45f)
                lineTo(center.x + radius * 0.95f, center.y + radius * 0.6f)
            }
            drawPath(path, tint, style = Stroke(width = radius * 0.24f, cap = StrokeCap.Round))
        }
        "HEX" -> {
            val path = Path().apply {
                for (i in 0 until 6) {
                    val angle = (i * 60.0 - 30.0) * Math.PI / 180.0
                    val x = center.x + (radius * cos(angle)).toFloat()
                    val y = center.y + (radius * sin(angle)).toFloat()
                    if (i == 0) moveTo(x, y) else lineTo(x, y)
                }
                close()
            }
            drawPath(path, tint, style = Stroke(width = radius * 0.2f))
            drawCircle(tint, radius * 0.35f, center)
        }
        "WAVE" -> {
            val path = Path().apply {
                moveTo(center.x - radius, center.y)
                cubicTo(
                    center.x - radius * 0.4f, center.y - radius,
                    center.x + radius * 0.4f, center.y + radius,
                    center.x + radius, center.y
                )
            }
            drawPath(path, tint, style = Stroke(width = radius * 0.26f, cap = StrokeCap.Round))
            drawCircle(tint.copy(alpha = 0.6f), radius * 0.22f, Offset(center.x, center.y - radius * 0.55f))
        }
        else -> {
            val path = Path().apply {
                moveTo(center.x - radius * 0.9f, center.y - radius * 0.5f)
                lineTo(center.x, center.y + radius * 0.25f)
                lineTo(center.x + radius * 0.9f, center.y - radius * 0.5f)
                lineTo(center.x, center.y + radius * 0.85f)
                close()
            }
            drawPath(path, tint)
        }
    }
}

@Composable
fun PhoneStudioWorkbenchStage(
    phone: PhoneDesign,
    companyLogoId: String,
    brandColor: Color,
    previewMode: PreviewMode,
    onPreviewModeChange: (PreviewMode) -> Unit,
    modifier: Modifier = Modifier
) {
    val phoneColorOpt = GameCatalog.findPhoneColor(phone.colorId)
    val screenOpt = GameCatalog.findScreen(phone.screenType)
    val osOpt = GameCatalog.findOs(phone.osId)
    val cameraOpt = GameCatalog.findCamera(phone.cameraId)
    val boxOpt = GameCatalog.findBox(phone.boxStyle)

    val animatedPrimary by animateColorAsState(
        targetValue = phoneColorOpt.primaryColor,
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "bodyColor"
    )
    val animatedSecondary by animateColorAsState(
        targetValue = phoneColorOpt.secondaryColor,
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "bodySecondary"
    )

    Surface(
        color = ConsoleCarbon,
        shape = RoundedCornerShape(14.dp),
        modifier = modifier
            .border(1.dp, ConsoleBorder, RoundedCornerShape(14.dp))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            // Mode Tabs
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(ConsoleCarbonElevated, RoundedCornerShape(9.dp))
                    .padding(2.dp),
                horizontalArrangement = Arrangement.spacedBy(3.dp)
            ) {
                PreviewMode.entries.forEach { mode ->
                    val selected = mode == previewMode
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(7.dp))
                            .background(if (selected) brandColor else Color.Transparent)
                            .clickable { onPreviewModeChange(mode) }
                            .padding(vertical = 4.dp, horizontal = 3.dp)
                            .testTag("preview_mode_${mode.name.lowercase()}"),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = mode.labelAr,
                            style = MaterialTheme.typography.labelMedium,
                            color = if (selected) Color.White else Color(0xFF94A3B8),
                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                            maxLines = 1
                        )
                    }
                }
            }

            // Turntable Stage Canvas
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(
                        Brush.radialGradient(
                            colors = listOf(
                                brandColor.copy(alpha = 0.16f),
                                Color(0xFF060A12)
                            )
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                // Concentric holographic turntable platform rings
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val cx = size.width * 0.5f
                    val cy = size.height * 0.84f
                    drawOval(
                        color = brandColor.copy(alpha = 0.25f),
                        topLeft = Offset(cx - 88f, cy - 20f),
                        size = Size(176f, 40f),
                        style = Stroke(width = 2f)
                    )
                    drawOval(
                        color = brandColor.copy(alpha = 0.12f),
                        topLeft = Offset(cx - 120f, cy - 28f),
                        size = Size(240f, 56f),
                        style = Stroke(width = 1.5f)
                    )
                }

                when (previewMode) {
                    PreviewMode.FRONT -> {
                        FrontPhoneCanvas(
                            phone = phone,
                            rimColor = phoneColorOpt.rimColor,
                            wallpaperTop = osOpt.wallpaperTop,
                            wallpaperBottom = osOpt.wallpaperBottom,
                            screenGlow = screenOpt.accentGlow
                        )
                    }
                    PreviewMode.BACK -> {
                        BackPhoneCanvas(
                            phone = phone,
                            primaryColor = animatedPrimary,
                            secondaryColor = animatedSecondary,
                            rimColor = phoneColorOpt.rimColor,
                            lensCount = cameraOpt.lensCount,
                            companyLogoId = companyLogoId,
                            brandColor = brandColor
                        )
                    }
                    PreviewMode.BOX -> {
                        BoxAndAccessoriesPreview(
                            phone = phone,
                            boxColor = boxOpt.boxColor,
                            foilColor = boxOpt.foilColor,
                            companyLogoId = companyLogoId
                        )
                    }
                }

                Row(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(8.dp),
                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    if (phone.supports5g) {
                        StudioBadgePill(text = "5G", color = brandColor)
                    }
                    if (phone.waterResistance != "NONE") {
                        StudioBadgePill(text = phone.waterResistance, color = Color(0xFF38BDF8))
                    }
                }

                StudioBadgePill(
                    text = "${phone.refreshRateHz}Hz",
                    color = StudioAmberBright,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(8.dp)
                )
            }
        }
    }
}

@Composable
private fun StudioBadgePill(
    text: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        color = color.copy(alpha = 0.16f),
        shape = RoundedCornerShape(8.dp),
        modifier = modifier.border(1.dp, color.copy(alpha = 0.5f), RoundedCornerShape(8.dp))
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            color = color,
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
        )
    }
}

@Composable
private fun FrontPhoneCanvas(
    phone: PhoneDesign,
    rimColor: Color,
    wallpaperTop: Color,
    wallpaperBottom: Color,
    screenGlow: Color
) {
    BoxWithConstraints(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize().padding(vertical = 4.dp)) {
        val phoneHeight = minOf(172.dp, maxHeight * 0.92f).coerceAtLeast(72.dp)
        val phoneWidth = phoneHeight * (96f / 172f)
        Canvas(modifier = Modifier.size(width = phoneWidth, height = phoneHeight)) {
            val w = size.width
            val h = size.height
            drawRoundRect(
                color = rimColor,
                topLeft = Offset.Zero,
                size = Size(w, h),
                cornerRadius = CornerRadius(w * 0.22f, w * 0.22f)
            )
            val bezel = if (phone.cutoutStyle == "FULL_EDGE") 3.5f else 6f
            drawRoundRect(
                color = Color(0xFF05080E),
                topLeft = Offset(2.5f, 2.5f),
                size = Size(w - 5f, h - 5f),
                cornerRadius = CornerRadius(w * 0.19f, w * 0.19f)
            )
            drawRoundRect(
                brush = Brush.linearGradient(
                    colors = listOf(wallpaperTop, screenGlow.copy(alpha = 0.55f), wallpaperBottom)
                ),
                topLeft = Offset(bezel, bezel),
                size = Size(w - bezel * 2, h - bezel * 2),
                cornerRadius = CornerRadius(w * 0.16f, w * 0.16f)
            )
            when (phone.cutoutStyle) {
                "DROP_NOTCH" -> drawRoundRect(Color.Black, Offset(w * 0.42f, bezel), Size(w * 0.16f, h * 0.08f), CornerRadius(6f, 6f))
                "PUNCH_HOLE" -> drawCircle(Color.Black, w * 0.05f, Offset(w * 0.5f, bezel + h * 0.06f))
                "DYNAMIC_PILL" -> drawRoundRect(Color.Black, Offset(w * 0.34f, bezel + h * 0.04f), Size(w * 0.32f, h * 0.06f), CornerRadius(6f, 6f))
                else -> drawCircle(Color.White.copy(alpha = 0.15f), w * 0.03f, Offset(w * 0.5f, bezel + h * 0.06f))
            }
            if (phone.underDisplayFingerprint) {
                drawCircle(screenGlow.copy(alpha = 0.45f), w * 0.11f, Offset(w * 0.5f, h * 0.80f), style = Stroke(width = 2.2f))
            }
        }
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(bottom = phoneHeight * 0.14f)
        ) {
            Text(
                text = "09:41",
                style = MaterialTheme.typography.titleSmall,
                color = Color.White.copy(alpha = 0.92f),
                fontWeight = FontWeight.Bold
            )
            Text(
                text = GameCatalog.findOs(phone.osId).nameAr.take(10),
                style = MaterialTheme.typography.labelSmall,
                color = Color.White.copy(alpha = 0.72f)
            )
        }
    }
}

@Composable
private fun BackPhoneCanvas(
    phone: PhoneDesign,
    primaryColor: Color,
    secondaryColor: Color,
    rimColor: Color,
    lensCount: Int,
    companyLogoId: String,
    brandColor: Color
) {
    BoxWithConstraints(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize().padding(vertical = 4.dp)) {
        val phoneHeight = minOf(172.dp, maxHeight * 0.92f).coerceAtLeast(72.dp)
        val phoneWidth = phoneHeight * (96f / 172f)
        Canvas(modifier = Modifier.size(width = phoneWidth, height = phoneHeight)) {
            val w = size.width
            val h = size.height
            drawRoundRect(rimColor, Offset.Zero, Size(w, h), CornerRadius(w * 0.22f, w * 0.22f))
            drawRoundRect(
                brush = Brush.linearGradient(listOf(primaryColor, secondaryColor), Offset.Zero, Offset(w, h)),
                topLeft = Offset(3f, 3f),
                size = Size(w - 6f, h - 6f),
                cornerRadius = CornerRadius(w * 0.19f, w * 0.19f)
            )
            drawRoundRect(
                color = Color.White.copy(alpha = 0.14f),
                topLeft = Offset(w * 0.09f, w * 0.09f),
                size = Size(w * 0.25f, h - w * 0.18f),
                cornerRadius = CornerRadius(w * 0.13f, w * 0.13f)
            )
            val pad = w * 0.13f
            val islandW = if (lensCount >= 3) w * 0.45f else w * 0.29f
            val islandH = when (lensCount) {
                1 -> h * 0.16f
                2 -> h * 0.24f
                else -> h * 0.26f
            }
            drawRoundRect(Color(0xFF0A0F18).copy(alpha = 0.9f), Offset(pad, pad), Size(islandW, islandH), CornerRadius(w * 0.12f, w * 0.12f))
            drawRoundRect(rimColor.copy(alpha = 0.6f), Offset(pad, pad), Size(islandW, islandH), CornerRadius(w * 0.12f, w * 0.12f), style = Stroke(width = 1.5f))

            val lensPositions = when (lensCount) {
                1 -> listOf(Offset(pad + islandW * 0.5f, pad + islandH * 0.5f))
                2 -> listOf(Offset(pad + islandW * 0.5f, pad + islandH * 0.30f), Offset(pad + islandW * 0.5f, pad + islandH * 0.70f))
                3 -> listOf(
                    Offset(pad + islandW * 0.32f, pad + islandH * 0.30f),
                    Offset(pad + islandW * 0.32f, pad + islandH * 0.70f),
                    Offset(pad + islandW * 0.72f, pad + islandH * 0.50f)
                )
                else -> listOf(
                    Offset(pad + islandW * 0.30f, pad + islandH * 0.30f),
                    Offset(pad + islandW * 0.70f, pad + islandH * 0.30f),
                    Offset(pad + islandW * 0.30f, pad + islandH * 0.70f),
                    Offset(pad + islandW * 0.70f, pad + islandH * 0.70f)
                )
            }
            val lensR = w * 0.085f
            lensPositions.forEach { pos ->
                drawCircle(Color(0xFF1E293B), lensR, pos)
                drawCircle(Color(0xFF020617), lensR * 0.65f, pos)
                drawCircle(Color(0xFF38BDF8).copy(alpha = 0.7f), lensR * 0.25f, Offset(pos.x - lensR * 0.2f, pos.y - lensR * 0.2f))
            }
            drawCircle(Color(0xFFFFF3C4), w * 0.028f, Offset(pad + islandW - w * 0.07f, pad + w * 0.07f))

            drawCompanyEmblem(companyLogoId, Color.White.copy(alpha = 0.88f), Offset(w * 0.5f, h * 0.56f), w * 0.14f)

            if (phone.wirelessCharging) {
                drawCircle(brandColor.copy(alpha = 0.3f), w * 0.26f, Offset(w * 0.5f, h * 0.56f), style = Stroke(width = 1.6f))
            }
        }
    }
}

@Composable
private fun BoxAndAccessoriesPreview(
    phone: PhoneDesign,
    boxColor: Color,
    foilColor: Color,
    companyLogoId: String
) {
    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val boxHeight = minOf(140.dp, maxHeight * 0.86f).coerceAtLeast(68.dp)
        val boxWidth = boxHeight * (88f / 140f)
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 10.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(
                modifier = Modifier
                    .width(boxWidth)
                    .height(boxHeight)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Brush.linearGradient(listOf(boxColor, boxColor.copy(alpha = 0.7f))))
                    .border(1.5.dp, foilColor.copy(alpha = 0.8f), RoundedCornerShape(12.dp))
                    .padding(6.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Icon(Icons.Rounded.Inventory2, contentDescription = null, tint = foilColor, modifier = Modifier.size(12.dp))
                    CompanyLogoEmblem(logoId = companyLogoId, tint = foilColor, size = minOf(34.dp, boxHeight * 0.3f))
                    Text(
                        text = phone.name.ifBlank { "Nova X1" },
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1
                    )
                }
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                AccessoryChipRow(Icons.Rounded.PhoneAndroid, "الهاتف", true)
                AccessoryChipRow(Icons.Rounded.Bolt, "شاحن ${phone.chargingWatts}W", phone.accCharger)
                AccessoryChipRow(Icons.Rounded.Cable, "كابل مضفر", phone.accBraidedCable)
                AccessoryChipRow(Icons.Rounded.Security, "كفر حماية", phone.accCase)
                AccessoryChipRow(Icons.Rounded.Headphones, "سماعات", phone.accEarbuds)
                AccessoryChipRow(Icons.Rounded.Style, "ملصقات", phone.accStickers)
            }
        }
    }
}

@Composable
private fun AccessoryChipRow(icon: ImageVector, label: String, included: Boolean) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(5.dp)) {
        Box(
            modifier = Modifier
                .size(16.dp)
                .clip(CircleShape)
                .background(if (included) StudioMintBright.copy(alpha = 0.24f) else Color.White.copy(alpha = 0.08f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (included) StudioMintBright else Color.White.copy(alpha = 0.35f),
                modifier = Modifier.size(10.dp)
            )
        }
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = if (included) Color.White else Color.White.copy(alpha = 0.35f),
            maxLines = 1
        )
    }
}
