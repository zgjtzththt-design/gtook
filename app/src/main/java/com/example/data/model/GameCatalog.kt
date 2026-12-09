package com.example.data.model

import androidx.compose.ui.graphics.Color
import kotlin.math.roundToInt
import kotlin.math.roundToLong

data class CompanyLogoOption(
    val id: String,
    val labelAr: String
)

data class BrandColorOption(
    val hex: String,
    val labelAr: String,
    val color: Color
)

data class StrategyOption(
    val id: String,
    val titleAr: String,
    val subtitleAr: String,
    val startingFans: Long
)

data class PhoneColorOption(
    val id: String,
    val labelAr: String,
    val primaryColor: Color,
    val secondaryColor: Color,
    val rimColor: Color
)

data class BodyMaterialOption(
    val id: String,
    val labelAr: String,
    val subtitleAr: String,
    val costUsd: Long,
    val durabilityBonus: Int,
    val requiredTechId: String? = null
)

data class ScreenOption(
    val id: String,
    val labelAr: String,
    val resolutionLabel: String,
    val costUsd: Long,
    val score: Int,
    val accentGlow: Color,
    val requiredTechId: String? = null
)

data class CutoutOption(
    val id: String,
    val labelAr: String,
    val costUsd: Long,
    val bezelBonus: Int
)

data class ProcessorOption(
    val id: String,
    val nameAr: String,
    val specLabel: String,
    val costUsd: Long,
    val perfScore: Int,
    val native5g: Boolean,
    val requiredTechId: String? = null
)

data class MemoryOption(
    val ramGb: Long,
    val storageGb: Long,
    val label: String,
    val costUsd: Long,
    val scoreBonus: Int
)

data class CameraOption(
    val id: String,
    val nameAr: String,
    val specLabel: String,
    val lensCount: Int,
    val costUsd: Long,
    val cameraScore: Int,
    val requiredTechId: String? = null
)

data class OsOption(
    val id: String,
    val nameAr: String,
    val descriptionAr: String,
    val costUsd: Long,
    val uxBonus: Int,
    val wallpaperTop: Color,
    val wallpaperBottom: Color
)

data class BoxStyleOption(
    val id: String,
    val nameAr: String,
    val descriptionAr: String,
    val costUsd: Long,
    val unboxingAppeal: Int,
    val ecoBonus: Int,
    val boxColor: Color,
    val foilColor: Color,
    val requiredTechId: String? = null
)

data class TechResearchItem(
    val id: String,
    val titleAr: String,
    val descriptionAr: String,
    val costUsd: Long,
    val categoryAr: String
)

data class MarketTrendOption(
    val id: String,
    val titleAr: String,
    val descriptionAr: String
)

data class PhoneEvaluation(
    val unitCost: Long,
    val perfScore: Int,
    val displayScore: Int,
    val cameraScore: Int,
    val featuresScore: Int,
    val packagingScore: Int,
    val overallScore: Int,
    val recommendedPrice: Long,
    val criticSummary: String
)

data class LaunchReport(
    val phone: PhoneDesign,
    val initialUnits: Long,
    val initialRevenue: Long,
    val initialProfit: Long,
    val fansGained: Long,
    val reputationDelta: Double
)

data class QuarterReport(
    val quarter: Long,
    val year: Long,
    val totalUnitsSold: Long,
    val totalRevenue: Long,
    val totalProfit: Long,
    val newTrendTitle: String
)

object GameCatalog {

    val companyLogos = listOf(
        CompanyLogoOption("NOVA", "نوفا"),
        CompanyLogoOption("PRISM", "بريزم"),
        CompanyLogoOption("ORBIT", "أوربت"),
        CompanyLogoOption("SHIELD", "درع"),
        CompanyLogoOption("APEX", "قمة"),
        CompanyLogoOption("HEX", "سداسي"),
        CompanyLogoOption("WAVE", "موجة"),
        CompanyLogoOption("FALCON", "صقر")
    )

    val brandColors = listOf(
        BrandColorOption("#0284C7", "أزرق استوديو", Color(0xFF0284C7)),
        BrandColorOption("#FF5A36", "برتقالي أركيد", Color(0xFFFF5A36)),
        BrandColorOption("#059669", "أخضر زمردي", Color(0xFF059669)),
        BrandColorOption("#D97706", "ذهبي كهرماني", Color(0xFFD97706)),
        BrandColorOption("#7C3AED", "بنفسجي تقني", Color(0xFF7C3AED)),
        BrandColorOption("#E11D48", "ياقوتي جريء", Color(0xFFE11D48))
    )

    val strategies = listOf(
        StrategyOption("FLAGSHIP", "الفئة الرائدة", "هواتف فخمة بأقوى المواصفات", 1400L),
        StrategyOption("CAMERA", "روّاد التصوير", "عدسات سينمائية ومعالجة صور فائقة", 1200L),
        StrategyOption("VALUE", "القيمة مقابل السعر", "مبيعات ضخمة بسعر منافس للجميع", 1800L),
        StrategyOption("GAMING", "أداء الألعاب", "معالجات قصوى وشاشات فائقة السرعة", 1300L)
    )

    val phoneColors = listOf(
        PhoneColorOption("OBSIDIAN", "أسود أوبسيديان", Color(0xFF1A202C), Color(0xFF0B0E14), Color(0xFF374151)),
        PhoneColorOption("TITANIUM_SILVER", "فضي تيتانيوم", Color(0xFFD1D5DB), Color(0xFF6B7280), Color(0xFFE5E7EB)),
        PhoneColorOption("CYAN_TITAN", "أزرق سماوي", Color(0xFF0EA5E9), Color(0xFF0369A1), Color(0xFF38BDF8)),
        PhoneColorOption("DESERT_GOLD", "ذهبي صحراوي", Color(0xFFE6BE8A), Color(0xFF9A6B32), Color(0xFFF3D5A5)),
        PhoneColorOption("EMERALD_PINE", "أخضر زمردي", Color(0xFF10B981), Color(0xFF065F46), Color(0xFF34D399)),
        PhoneColorOption("ROYAL_BURGUNDY", "عنابي ملكي", Color(0xFF9F1239), Color(0xFF4C0519), Color(0xFFBE123C)),
        PhoneColorOption("COSMIC_VIOLET", "بنفسجي كوني", Color(0xFF7C3AED), Color(0xFF3B0764), Color(0xFFA78BFA)),
        PhoneColorOption("PEARL_WHITE", "أبيض لؤلؤي", Color(0xFFF8FAFC), Color(0xFFCBD5E1), Color(0xFFFFFFFF))
    )

    val bodyMaterials = listOf(
        BodyMaterialOption("PLASTIC", "بولي كربونات", "خفيف واقتصادي", 14L, 4),
        BodyMaterialOption("ALUMINUM", "ألومنيوم مصقول", "متين وأنيق", 32L, 10),
        BodyMaterialOption("TITANIUM", "تيتانيوم فضائي", "فخم وخفيف جداً", 68L, 18, "TECH_TITANIUM"),
        BodyMaterialOption("CERAMIC", "سيراميك لامع", "مقاوم للخدوش بملمس فاخر", 58L, 16, "TECH_TITANIUM")
    )

    val screens = listOf(
        ScreenOption("LCD_HD", "IPS LCD HD+", "720p • ألوان قياسية", 28L, 58, Color(0xFF38BDF8)),
        ScreenOption("AMOLED_FHD", "AMOLED FHD+", "1080p • تباين عالي", 55L, 78, Color(0xFF00E5FF)),
        ScreenOption("LTPO_OLED_2K", "LTPO OLED 2K", "1440p • سطوع 2800 نت", 92L, 92, Color(0xFFA78BFA), "TECH_LTPO"),
        ScreenOption("MICRO_LED_PRO", "Micro-LED Pro", "4K HDR • دقة لا مثيل لها", 130L, 99, Color(0xFFFFB74D), "TECH_MICROLED")
    )

    val refreshRates = listOf(60L, 90L, 120L, 144L)

    val cutouts = listOf(
        CutoutOption("DROP_NOTCH", "نوتش قطرة", 4L, 2),
        CutoutOption("PUNCH_HOLE", "ثقب أمامي صغير", 10L, 8),
        CutoutOption("DYNAMIC_PILL", "جزيرة تفاعلية", 18L, 12),
        CutoutOption("FULL_EDGE", "كاميرا تحت الشاشة", 32L, 16)
    )

    val processors = listOf(
        ProcessorOption("CORELITE_G40", "CoreLite G40", "8nm • 2.2 GHz • اقتصادي", 42L, 58, false),
        ProcessorOption("VOLTSNAP_6", "VoltSnap 6 Gen", "6nm • 2.7 GHz • يدعم 5G", 78L, 74, true),
        ProcessorOption("NOVASILICON_X1", "NovaSilicon X1", "4nm • 3.1 GHz • محرك ذكاء اصطناعي", 118L, 86, true),
        ProcessorOption("TITANCORE_8", "TitanCore 8 Elite", "3nm • 3.6 GHz • أداء خارق", 165L, 95, true, "TECH_3NM"),
        ProcessorOption("QUANTUM_M9", "Quantum M9 Neural", "2nm • 4.1 GHz • قمة المعالجة", 215L, 100, true, "TECH_2NM")
    )

    val memoryOptions = listOf(
        MemoryOption(4L, 64L, "4 GB / 64 GB", 18L, 4),
        MemoryOption(8L, 128L, "8 GB / 128 GB", 34L, 10),
        MemoryOption(8L, 256L, "8 GB / 256 GB", 48L, 14),
        MemoryOption(12L, 512L, "12 GB / 512 GB", 76L, 20),
        MemoryOption(16L, 1024L, "16 GB / 1 TB", 112L, 25)
    )

    val cameras = listOf(
        CameraOption("SINGLE_13MP", "كاميرا أحادية 13MP", "عدسة أساسية • تصوير نهاري", 1, 18L, 52),
        CameraOption("DUAL_50MP", "مزدوجة 50MP + عريضة", "مستشعر ليلي + عدسة 120°", 2, 46L, 74),
        CameraOption("TRIPLE_108MP", "ثلاثية 108MP + تقريب 3x", "OIS بصري + فيديو 4K60", 3, 84L, 87),
        CameraOption("QUAD_200MP", "رباعية 200MP + بيريسكوب", "تقريب بصري 10x + مستشعر 1 إنش", 4, 132L, 97, "TECH_PERISCOPE"),
        CameraOption("CINEMA_LIDAR", "سينمائية Pro + LiDAR", "عدسات لايكا + تتبع ليزري 8K", 4, 168L, 100, "TECH_PERISCOPE")
    )

    val operatingSystems = listOf(
        OsOption(
            "OPEN_PHONE_OS", "أوبن فون OS", "خفيف ومفتوح، محبب للمطورين وتحديثات طويلة",
            0L, 10, Color(0xFF0F2942), Color(0xFF08121E)
        ),
        OsOption(
            "NOVA_UI", "نوفا UI الذكي", "واجهة سلسة بالذكاء الاصطناعي وتأثيرات بصرية",
            14L, 18, Color(0xFF005C70), Color(0xFF0B1626)
        ),
        OsOption(
            "PRIVACY_VAULT_OS", "نظام الخصوصية المشفر", "حماية بيانات قصوى يجذب قطاع الأعمال",
            18L, 15, Color(0xFF1F2937), Color(0xFF090D16)
        ),
        OsOption(
            "HYPER_GAME_OS", "هايبر جيم OS", "جدولة إطارات للألعاب وتقليل حرارة المعالج",
            20L, 17, Color(0xFF3B0764), Color(0xFF110726)
        )
    )

    val boxStyles = listOf(
        BoxStyleOption(
            "ECO", "علبة إيكو نحيفة", "ورق معاد تدويره بتكلفة منخفضة وجاذبية بيئية",
            4L, 6, 15, Color(0xFF8D7B68), Color(0xFF2EE59D)
        ),
        BoxStyleOption(
            "STANDARD", "علبة قياسية أنيقة", "تصميم صلب يحمي الهاتف مع لمسة عصرية",
            10L, 12, 5, Color(0xFF1E293B), Color(0xFF00E5FF)
        ),
        BoxStyleOption(
            "MAGNETIC_LUXURY", "علبة مغناطيسية فاخرة", "غلاف مخملي وختم ذهبي يبهر المراجعين",
            24L, 22, 0, Color(0xFF111827), Color(0xFFFFB74D), "TECH_LUXURY_BOX"
        ),
        BoxStyleOption(
            "COLLECTOR", "علبة إصدار جامع", "صندوق عرض ثنائي الطبقات مع رقم تسلسلي خاص",
            40L, 30, 0, Color(0xFF1F122B), Color(0xFFFFB74D), "TECH_LUXURY_BOX"
        )
    )

    val researchTechs = listOf(
        TechResearchItem("TECH_3NM", "معمارية معالجات 3nm", "تفتح معالج TitanCore 8 Elite عالي الأداء", 120_000L, "المعالج"),
        TechResearchItem("TECH_2NM", "معالجة كمومية 2nm", "تفتح أقوى معالج Quantum M9 Neural", 260_000L, "المعالج"),
        TechResearchItem("TECH_LTPO", "شاشات LTPO 2K", "تفتح شاشة LTPO OLED 2K ومعدل تحديث 144Hz", 95_000L, "الشاشة"),
        TechResearchItem("TECH_MICROLED", "لوحات Micro-LED Pro", "تفتح أرقى شاشة 4K ساطعة في السوق", 220_000L, "الشاشة"),
        TechResearchItem("TECH_PERISCOPE", "عدسات بيريسكوب 200MP", "تفتح الكاميرا الرباعية والسينمائية LiDAR", 140_000L, "الكاميرا"),
        TechResearchItem("TECH_TITANIUM", "هياكل تيتانيوم وسيراميك", "تفتح مواد التصنيع الفاخرة المقاومة للخدش", 85_000L, "التصميم"),
        TechResearchItem("TECH_IP68", "عزل مائي كامل IP68", "يسمح بصناعة هواتف مقاومة للغوص والماء", 70_000L, "الميزات"),
        TechResearchItem("TECH_LUXURY_BOX", "تغليف فاخر وإصدارات خاصة", "يفتح العلب المغناطيسية وعلب الجامعين", 55_000L, "التغليف")
    )

    val marketTrends = listOf(
        MarketTrendOption("DEMAND_5G", "طفرة شبكات 5G", "العملاء يفضّلون الهواتف الداعمة للجيل الخامس (+25% طلب)"),
        MarketTrendOption("DEMAND_CAMERA", "موسم صانعي المحتوى", "الكاميرات الاحترافية والتقريب البصري تحصد مبيعات مضاعفة"),
        MarketTrendOption("DEMAND_UNBOXING", "هوس تجربة فتح العلبة", "وجود شاحن سريع وملحقات داخل العلبة يرفع التقييمات بقوة"),
        MarketTrendOption("DEMAND_GAMING", "بطولة الألعاب المحمولة", "المعالجات القوية وشاشات 120Hz/144Hz هي الأكثر طلباً"),
        MarketTrendOption("DEMAND_DURABLE", "موسم المغامرات", "مقاومة الماء IP67/IP68 والبطاريات الكبيرة تهيمن على السوق")
    )

    fun colorFromHex(hex: String): Color {
        return try {
            Color(android.graphics.Color.parseColor(hex))
        } catch (_: Exception) {
            Color(0xFF0284C7)
        }
    }

    fun findPhoneColor(id: String): PhoneColorOption =
        phoneColors.firstOrNull { it.id == id } ?: phoneColors.first()

    fun findProcessor(id: String): ProcessorOption =
        processors.firstOrNull { it.id == id } ?: processors[1]

    fun findScreen(id: String): ScreenOption =
        screens.firstOrNull { it.id == id } ?: screens[1]

    fun findCamera(id: String): CameraOption =
        cameras.firstOrNull { it.id == id } ?: cameras[1]

    fun findOs(id: String): OsOption =
        operatingSystems.firstOrNull { it.id == id } ?: operatingSystems.first()

    fun findBox(id: String): BoxStyleOption =
        boxStyles.firstOrNull { it.id == id } ?: boxStyles[1]

    fun findMaterial(id: String): BodyMaterialOption =
        bodyMaterials.firstOrNull { it.id == id } ?: bodyMaterials[1]

    fun findCutout(id: String): CutoutOption =
        cutouts.firstOrNull { it.id == id } ?: cutouts[1]

    fun findTrend(id: String): MarketTrendOption =
        marketTrends.firstOrNull { it.id == id } ?: marketTrends.first()
}

object PhoneSimulationEngine {

    fun evaluate(draft: PhoneDesign): PhoneEvaluation {
        val material = GameCatalog.findMaterial(draft.bodyMaterial)
        val screen = GameCatalog.findScreen(draft.screenType)
        val cutout = GameCatalog.findCutout(draft.cutoutStyle)
        val processor = GameCatalog.findProcessor(draft.processorId)
        val memory = GameCatalog.memoryOptions.firstOrNull {
            it.ramGb == draft.ramGb && it.storageGb == draft.storageGb
        } ?: GameCatalog.memoryOptions[2]
        val camera = GameCatalog.findCamera(draft.cameraId)
        val os = GameCatalog.findOs(draft.osId)
        val box = GameCatalog.findBox(draft.boxStyle)

        val hzCost = when (draft.refreshRateHz) {
            144L -> 24L
            120L -> 15L
            90L -> 7L
            else -> 0L
        }
        val batteryCost = ((draft.batteryMah - 3500L).coerceAtLeast(0L) / 500L) * 6L +
            when {
                draft.chargingWatts >= 120L -> 22L
                draft.chargingWatts >= 67L -> 14L
                draft.chargingWatts >= 45L -> 8L
                else -> 3L
            }

        val waterCost = when (draft.waterResistance) {
            "IP68" -> 22L
            "IP67" -> 12L
            else -> 0L
        }
        val featureCost =
            (if (draft.supports5g) 18L else 0L) +
                waterCost +
                (if (draft.wirelessCharging) 16L else 0L) +
                (if (draft.underDisplayFingerprint) 9L else 0L) +
                (if (draft.stereoDolby) 8L else 0L) +
                (if (draft.headphoneJack) 3L else 0L) +
                (if (draft.nfcSupport) 4L else 0L) +
                (if (draft.vaporCooling) 14L else 0L)

        val accessoryCost =
            (if (draft.accCharger) 14L else 0L) +
                (if (draft.accBraidedCable) 5L else 0L) +
                (if (draft.accCase) 6L else 0L) +
                (if (draft.accEarbuds) 22L else 0L) +
                (if (draft.accStickers) 2L else 0L)

        val unitCost = (material.costUsd + screen.costUsd + cutout.costUsd + hzCost +
            processor.costUsd + memory.costUsd + camera.costUsd + os.costUsd +
            batteryCost + featureCost + box.costUsd + accessoryCost).coerceAtLeast(45L)

        val perfScore = ((processor.perfScore * 0.78) + memory.scoreBonus +
            (if (draft.vaporCooling) 6 else 0) + (os.uxBonus * 0.35)).roundToInt().coerceIn(30, 100)

        val hzBonus = when (draft.refreshRateHz) {
            144L -> 14
            120L -> 10
            90L -> 5
            else -> 0
        }
        val displayScore = ((screen.score * 0.78) + hzBonus + (cutout.bezelBonus * 0.75))
            .roundToInt().coerceIn(35, 100)

        val cameraScore = (camera.cameraScore + (if (draft.supports5g) 2 else 0)).coerceIn(35, 100)

        val featuresScore = (32 +
            (if (draft.supports5g) 16 else 0) +
            when (draft.waterResistance) {
                "IP68" -> 18
                "IP67" -> 11
                else -> 0
            } +
            (if (draft.wirelessCharging) 10 else 0) +
            (if (draft.underDisplayFingerprint) 8 else 0) +
            (if (draft.stereoDolby) 7 else 0) +
            (if (draft.nfcSupport) 5 else 0) +
            (if (draft.headphoneJack) 4 else 0) +
            (material.durabilityBonus / 2)).coerceIn(25, 100)

        val packagingScore = (38 + box.unboxingAppeal +
            (if (draft.accCharger) 16 else -8) +
            (if (draft.accBraidedCable) 6 else 0) +
            (if (draft.accCase) 8 else 0) +
            (if (draft.accEarbuds) 12 else 0) +
            (if (draft.accStickers) 4 else 0)).coerceIn(20, 100)

        val overallScore = ((perfScore * 0.27) + (displayScore * 0.22) + (cameraScore * 0.22) +
            (featuresScore * 0.17) + (packagingScore * 0.12)).roundToInt().coerceIn(30, 100)

        val recommendedPrice = ((unitCost * 1.48) / 5.0).roundToLong() * 5L + 49L

        val praiseNotes = mutableListOf<String>()
        if (draft.supports5g) praiseNotes += "اتصال 5G سريع"
        if (draft.waterResistance == "IP68") praiseNotes += "مقاومة غوص IP68"
        else if (draft.waterResistance == "IP67") praiseNotes += "حماية IP67 ضد الماء"
        if (draft.accCharger) praiseNotes += "وجود شاحن في العلبة أسعد الجمهور"
        if (draft.accEarbuds) praiseNotes += "هدية السماعات رفعت الحماس"
        if (!draft.accCharger) praiseNotes += "غياب الشاحن من العلبة أزعج البعض"
        if (draft.refreshRateHz >= 120L) praiseNotes += "شاشة ${draft.refreshRateHz}Hz فائقة السلاسة"
        if (cameraScore >= 88) praiseNotes += "كاميرا رائدة مذهلة"

        val criticSummary = if (praiseNotes.isEmpty()) {
            "هاتف عملي بسعر مناسب للمبتدئين."
        } else {
            praiseNotes.take(3).joinToString(" • ").take(280)
        }

        return PhoneEvaluation(
            unitCost = unitCost,
            perfScore = perfScore,
            displayScore = displayScore,
            cameraScore = cameraScore,
            featuresScore = featuresScore,
            packagingScore = packagingScore,
            overallScore = overallScore,
            recommendedPrice = recommendedPrice,
            criticSummary = criticSummary
        )
    }

    fun calculateQuarterDemand(
        phone: PhoneDesign,
        company: CompanyProfile,
        isLaunchBurst: Boolean
    ): Long {
        if (!phone.activeOnMarket && !isLaunchBurst) return 0L
        val eval = evaluate(phone)
        val priceRatio = eval.recommendedPrice.toDouble() / phone.sellingPrice.coerceAtLeast(50L).toDouble()
        val priceFactor = priceRatio.coerceIn(0.35, 1.55)

        val trendBonus = when (company.marketTrend) {
            "DEMAND_5G" -> if (phone.supports5g) 1.25 else 0.85
            "DEMAND_CAMERA" -> if (eval.cameraScore >= 82) 1.28 else 0.92
            "DEMAND_UNBOXING" -> if (phone.accCharger && (phone.accCase || phone.accEarbuds)) 1.3 else 0.88
            "DEMAND_GAMING" -> if (phone.refreshRateHz >= 120L && eval.perfScore >= 80) 1.28 else 0.9
            "DEMAND_DURABLE" -> if (phone.waterResistance != "NONE" && phone.batteryMah >= 5000L) 1.26 else 0.9
            else -> 1.0
        }

        val strategyBonus = when (company.focusStrategy) {
            "FLAGSHIP" -> if (phone.tier == "FLAGSHIP") 1.15 else 1.0
            "CAMERA" -> if (eval.cameraScore >= 80) 1.15 else 1.0
            "VALUE" -> if (phone.sellingPrice <= 499L) 1.2 else 0.95
            "GAMING" -> if (eval.perfScore >= 82) 1.15 else 1.0
            else -> 1.0
        }

        val baseAudience = (180.0 + company.fans * 0.24) * (company.reputation / 3.0)
        val qualityMultiplier = (phone.overallScore / 65.0).coerceIn(0.45, 1.75)
        val burstMultiplier = if (isLaunchBurst) 1.45 else 0.85

        return (baseAudience * qualityMultiplier * priceFactor * trendBonus * strategyBonus * burstMultiplier)
            .roundToLong()
            .coerceIn(40L, 500_000L)
    }
}
