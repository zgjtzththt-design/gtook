package com.example.data.repository

import com.example.data.local.GameDao
import com.example.data.model.CompanyProfile
import com.example.data.model.GameCatalog
import com.example.data.model.LaunchReport
import com.example.data.model.PhoneDesign
import com.example.data.model.PhoneSimulationEngine
import com.example.data.model.QuarterReport
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import java.util.UUID
import kotlin.math.roundToLong

class GameRepository(
    private val dao: GameDao
) {
    fun observeCompany(): Flow<CompanyProfile?> = dao.observeCompany()

    fun observePhones(): Flow<List<PhoneDesign>> = dao.observePhones()

    suspend fun createCompany(
        name: String,
        logoId: String,
        brandColorHex: String,
        focusStrategy: String
    ): Result<Unit> {
        val trimmed = name.trim()
        return try {
            require(trimmed.length in 2..40) { "اسم الشركة يجب أن يكون بين 2 و 40 حرفاً" }
            val strategy = GameCatalog.strategies.firstOrNull { it.id == focusStrategy }
                ?: GameCatalog.strategies.first()

            val profile = CompanyProfile(
                id = "main",
                name = trimmed,
                logoId = logoId,
                brandColorHex = brandColorHex,
                focusStrategy = strategy.id,
                cash = 250_000L,
                totalRevenue = 0L,
                totalProfit = 0L,
                fans = strategy.startingFans,
                reputation = 3.2,
                quarter = 1L,
                year = 1L,
                unlockedTechs = listOf("BASE_CHIPS", "BASE_CAM"),
                marketTrend = GameCatalog.marketTrends.first().id
            )
            dao.upsertCompany(profile)
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun updateCompanyBrand(
        company: CompanyProfile,
        name: String,
        logoId: String,
        brandColorHex: String,
        focusStrategy: String
    ): Result<Unit> {
        val trimmed = name.trim()
        return try {
            require(trimmed.length in 2..40) { "اسم الشركة يجب أن يكون بين 2 و 40 حرفاً" }
            dao.upsertCompany(
                company.copy(
                    name = trimmed,
                    logoId = logoId,
                    brandColorHex = brandColorHex,
                    focusStrategy = focusStrategy
                )
            )
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun unlockTech(company: CompanyProfile, techId: String, costUsd: Long): Result<Unit> {
        return try {
            require(company.cash >= costUsd) { "الرصيد غير كافٍ لتطوير هذه التقنية" }
            require(!company.unlockedTechs.contains(techId)) { "التقنية مطوّرة بالفعل" }
            val updatedTechs = (company.unlockedTechs + techId).take(30)
            dao.upsertCompany(
                company.copy(
                    cash = (company.cash - costUsd).coerceAtLeast(0L),
                    totalProfit = company.totalProfit - costUsd,
                    unlockedTechs = updatedTechs
                )
            )
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun launchPhone(company: CompanyProfile, draft: PhoneDesign): Result<LaunchReport> {
        val trimmedName = draft.name.trim()
        return try {
            require(trimmedName.length in 2..50) { "اسم الهاتف يجب أن يكون بين 2 و 50 حرفاً" }
            val eval = PhoneSimulationEngine.evaluate(draft)
            val units = PhoneSimulationEngine.calculateQuarterDemand(
                draft.copy(overallScore = eval.overallScore.toLong(), unitCost = eval.unitCost),
                company,
                isLaunchBurst = true
            )
            val revenue = units * draft.sellingPrice
            val profitPerUnit = draft.sellingPrice - eval.unitCost
            val launchMarketingCost = 18_000L
            val netProfit = (units * profitPerUnit) - launchMarketingCost

            val fansGained = ((eval.overallScore - 45).coerceAtLeast(10) * (units / 18.0))
                .roundToLong().coerceIn(80L, 45_000L)
            val repDelta = ((eval.overallScore - 65) / 140.0).coerceIn(-0.25, 0.45)
            val newRep = (company.reputation + repDelta).coerceIn(1.0, 5.0)

            val currentGlobalQuarter = ((company.year - 1L) * 4L) + company.quarter
            val finalPhone = draft.copy(
                id = UUID.randomUUID().toString(),
                companyId = company.id,
                name = trimmedName,
                unitCost = eval.unitCost,
                overallScore = eval.overallScore.toLong(),
                criticSummary = eval.criticSummary,
                unitsSold = units,
                revenue = revenue,
                netProfit = netProfit,
                activeOnMarket = true,
                launchedQuarter = currentGlobalQuarter,
                createdAtMillis = System.currentTimeMillis()
            )

            val updatedCompany = company.copy(
                cash = (company.cash + netProfit).coerceAtLeast(0L),
                totalRevenue = company.totalRevenue + revenue,
                totalProfit = company.totalProfit + netProfit,
                fans = company.fans + fansGained,
                reputation = newRep
            )

            dao.launchPhoneAndUpdateCompany(finalPhone, updatedCompany)

            Result.success(
                LaunchReport(
                    phone = finalPhone,
                    initialUnits = units,
                    initialRevenue = revenue,
                    initialProfit = netProfit,
                    fansGained = fansGained,
                    reputationDelta = repDelta
                )
            )
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun simulateMarketQuarter(
        company: CompanyProfile,
        phones: List<PhoneDesign>
    ): Result<QuarterReport> {
        return try {
            val activePhones = phones.filter { it.activeOnMarket }
            var qUnits = 0L
            var qRevenue = 0L
            var qProfit = 0L

            val updatedPhones = activePhones.map { phone ->
                val sold = PhoneSimulationEngine.calculateQuarterDemand(phone, company, isLaunchBurst = false)
                val rev = sold * phone.sellingPrice
                val prof = sold * (phone.sellingPrice - phone.unitCost)
                qUnits += sold
                qRevenue += rev
                qProfit += prof
                phone.copy(
                    unitsSold = phone.unitsSold + sold,
                    revenue = phone.revenue + rev,
                    netProfit = phone.netProfit + prof
                )
            }

            val nextQ = if (company.quarter >= 4L) 1L else company.quarter + 1L
            val nextY = if (company.quarter >= 4L) company.year + 1L else company.year
            val trendIndex = ((nextY * 4 + nextQ).toInt()) % GameCatalog.marketTrends.size
            val nextTrend = GameCatalog.marketTrends[trendIndex]
            val newFans = (qUnits / 28L).coerceAtLeast(15L)

            val updatedCompany = company.copy(
                cash = (company.cash + qProfit).coerceAtLeast(0L),
                totalRevenue = company.totalRevenue + qRevenue,
                totalProfit = company.totalProfit + qProfit,
                fans = company.fans + newFans,
                quarter = nextQ,
                year = nextY,
                marketTrend = nextTrend.id
            )

            dao.applyQuarterSimulation(updatedCompany, updatedPhones)

            Result.success(
                QuarterReport(
                    quarter = nextQ,
                    year = nextY,
                    totalUnitsSold = qUnits,
                    totalRevenue = qRevenue,
                    totalProfit = qProfit,
                    newTrendTitle = nextTrend.titleAr
                )
            )
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun togglePhoneMarketStatus(phone: PhoneDesign): Result<Unit> {
        return try {
            dao.updatePhone(phone.copy(activeOnMarket = !phone.activeOnMarket))
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun resetCompanyProgress(): Result<Unit> {
        return try {
            dao.resetAll()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
