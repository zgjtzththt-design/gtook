package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.UUID

@Entity(tableName = "companies")
data class CompanyProfile(
    @PrimaryKey val id: String = "main",
    val name: String = "",
    val logoId: String = "NOVA",
    val brandColorHex: String = "#0284C7",
    val focusStrategy: String = "FLAGSHIP",
    val cash: Long = 250_000L,
    val totalRevenue: Long = 0L,
    val totalProfit: Long = 0L,
    val fans: Long = 1_000L,
    val reputation: Double = 3.2,
    val quarter: Long = 1L,
    val year: Long = 1L,
    val unlockedTechs: List<String> = listOf("BASE_CHIPS", "BASE_CAM"),
    val marketTrend: String = "DEMAND_5G",
    val createdAtMillis: Long = System.currentTimeMillis()
)

@Entity(tableName = "phones")
data class PhoneDesign(
    @PrimaryKey val id: String = UUID.randomUUID().toString(),
    val companyId: String = "main",
    val name: String = "",
    val tier: String = "MIDRANGE",
    val bodyMaterial: String = "ALUMINUM",
    val colorId: String = "CYAN_TITAN",
    val screenType: String = "AMOLED_FHD",
    val refreshRateHz: Long = 120L,
    val cutoutStyle: String = "PUNCH_HOLE",
    val processorId: String = "VOLTSNAP_6",
    val ramGb: Long = 8L,
    val storageGb: Long = 256L,
    val cameraId: String = "DUAL_50MP",
    val osId: String = "OPEN_PHONE_OS",
    val batteryMah: Long = 5000L,
    val chargingWatts: Long = 45L,
    val supports5g: Boolean = true,
    val waterResistance: String = "IP67",
    val wirelessCharging: Boolean = false,
    val underDisplayFingerprint: Boolean = true,
    val stereoDolby: Boolean = true,
    val headphoneJack: Boolean = false,
    val nfcSupport: Boolean = true,
    val vaporCooling: Boolean = false,
    val boxStyle: String = "STANDARD",
    val accCharger: Boolean = true,
    val accBraidedCable: Boolean = true,
    val accCase: Boolean = true,
    val accEarbuds: Boolean = false,
    val accStickers: Boolean = true,
    val unitCost: Long = 280L,
    val sellingPrice: Long = 549L,
    val overallScore: Long = 80L,
    val criticSummary: String = "",
    val unitsSold: Long = 0L,
    val revenue: Long = 0L,
    val netProfit: Long = 0L,
    val activeOnMarket: Boolean = true,
    val launchedQuarter: Long = 1L,
    val createdAtMillis: Long = System.currentTimeMillis()
)
