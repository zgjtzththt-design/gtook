package com.example.data.local

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.Transaction
import androidx.room.TypeConverter
import androidx.room.TypeConverters
import androidx.room.Update
import com.example.data.model.CompanyProfile
import com.example.data.model.PhoneDesign
import kotlinx.coroutines.flow.Flow

class StringListConverter {
    @TypeConverter
    fun fromList(list: List<String>): String = list.joinToString("|")

    @TypeConverter
    fun toList(data: String): List<String> =
        if (data.isBlank()) emptyList() else data.split("|").filter { it.isNotBlank() }
}

@Dao
interface GameDao {
    @Query("SELECT * FROM companies WHERE id = 'main' LIMIT 1")
    fun observeCompany(): Flow<CompanyProfile?>

    @Query("SELECT * FROM phones ORDER BY launchedQuarter DESC, createdAtMillis DESC")
    fun observePhones(): Flow<List<PhoneDesign>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertCompany(company: CompanyProfile)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPhone(phone: PhoneDesign)

    @Update
    suspend fun updatePhone(phone: PhoneDesign)

    @Update
    suspend fun updatePhones(phones: List<PhoneDesign>)

    @Transaction
    suspend fun launchPhoneAndUpdateCompany(phone: PhoneDesign, company: CompanyProfile) {
        insertPhone(phone)
        upsertCompany(company)
    }

    @Transaction
    suspend fun applyQuarterSimulation(company: CompanyProfile, updatedPhones: List<PhoneDesign>) {
        if (updatedPhones.isNotEmpty()) {
            updatePhones(updatedPhones)
        }
        upsertCompany(company)
    }

    @Query("DELETE FROM phones")
    suspend fun deleteAllPhones()

    @Query("DELETE FROM companies")
    suspend fun deleteAllCompanies()

    @Transaction
    suspend fun resetAll() {
        deleteAllPhones()
        deleteAllCompanies()
    }
}

@Database(
    entities = [CompanyProfile::class, PhoneDesign::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(StringListConverter::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun gameDao(): GameDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "phone_forge_db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
