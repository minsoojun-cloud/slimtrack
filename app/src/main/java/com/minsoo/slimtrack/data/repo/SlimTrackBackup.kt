package com.minsoo.slimtrack.data.repo

import com.minsoo.slimtrack.data.db.AdviceEntity
import com.minsoo.slimtrack.data.db.DrinkEntity
import com.minsoo.slimtrack.data.db.ExerciseEntity
import com.minsoo.slimtrack.data.db.InBodyEntity
import com.minsoo.slimtrack.data.db.MealEntity
import com.minsoo.slimtrack.data.db.WeightLogEntity
import com.minsoo.slimtrack.data.prefs.AppSettings
import com.minsoo.slimtrack.data.prefs.Gemini3Catalog
import com.minsoo.slimtrack.data.prefs.Sex
import com.minsoo.slimtrack.data.prefs.UserProfile
import com.minsoo.slimtrack.domain.AdviceStrictness
import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

@Serializable
data class ProfileBackupDto(
    val sex: String = Sex.MALE.name,
    val heightCm: Double = 176.0,
    val birthDateIso: String = "1980-01-01",
    val activityFactor: Double = 1.2,
    val muscleBaselineKg: Double = 38.5,
    val goalStartDateIso: String = LocalDate.now().toString(),
    val startWeightKg: Double = 98.9,
    val stage1WeightMinKg: Double = 93.0,
    val stage1WeightMaxKg: Double = 94.0,
    val stage1VisceralFatMax: Int = 10,
    val stage1Months: Int = 2,
    val stage2WeightMinKg: Double = 85.0,
    val stage2WeightMaxKg: Double = 88.0,
    val stage2VisceralFatMax: Int = 9,
    val stage2Months: Int = 6,
    val stage3WeightMinKg: Double = 78.0,
    val stage3WeightMaxKg: Double = 82.0,
    val stage3VisceralFatMax: Int = 7,
    val stage3Months: Int = 12
) {
    fun toUserProfile(): UserProfile = UserProfile(
        sex = runCatching { Sex.valueOf(sex) }.getOrDefault(Sex.MALE),
        heightCm = heightCm.coerceIn(100.0, 250.0),
        birthDate = runCatching { LocalDate.parse(birthDateIso) }.getOrDefault(LocalDate.of(1980, 1, 1)),
        activityFactor = activityFactor.coerceIn(1.0, 2.5),
        muscleBaselineKg = muscleBaselineKg.coerceIn(10.0, 80.0),
        goalStartDate = runCatching { LocalDate.parse(goalStartDateIso) }.getOrDefault(LocalDate.now()),
        startWeightKg = startWeightKg.coerceIn(35.0, 250.0),
        stage1WeightMinKg = stage1WeightMinKg.coerceIn(35.0, 250.0),
        stage1WeightMaxKg = stage1WeightMaxKg.coerceIn(35.0, 250.0),
        stage1VisceralFatMax = stage1VisceralFatMax.coerceIn(1, 30),
        stage1Months = stage1Months.coerceIn(1, 36),
        stage2WeightMinKg = stage2WeightMinKg.coerceIn(35.0, 250.0),
        stage2WeightMaxKg = stage2WeightMaxKg.coerceIn(35.0, 250.0),
        stage2VisceralFatMax = stage2VisceralFatMax.coerceIn(1, 30),
        stage2Months = stage2Months.coerceIn(1, 36),
        stage3WeightMinKg = stage3WeightMinKg.coerceIn(35.0, 250.0),
        stage3WeightMaxKg = stage3WeightMaxKg.coerceIn(35.0, 250.0),
        stage3VisceralFatMax = stage3VisceralFatMax.coerceIn(1, 30),
        stage3Months = stage3Months.coerceIn(1, 48)
    )

    companion object {
        fun from(p: UserProfile): ProfileBackupDto = ProfileBackupDto(
            sex = p.sex.name,
            heightCm = p.heightCm,
            birthDateIso = p.birthDate.toString(),
            activityFactor = p.activityFactor,
            muscleBaselineKg = p.muscleBaselineKg,
            goalStartDateIso = p.goalStartDate.toString(),
            startWeightKg = p.startWeightKg,
            stage1WeightMinKg = p.stage1WeightMinKg,
            stage1WeightMaxKg = p.stage1WeightMaxKg,
            stage1VisceralFatMax = p.stage1VisceralFatMax,
            stage1Months = p.stage1Months,
            stage2WeightMinKg = p.stage2WeightMinKg,
            stage2WeightMaxKg = p.stage2WeightMaxKg,
            stage2VisceralFatMax = p.stage2VisceralFatMax,
            stage2Months = p.stage2Months,
            stage3WeightMinKg = p.stage3WeightMinKg,
            stage3WeightMaxKg = p.stage3WeightMaxKg,
            stage3VisceralFatMax = p.stage3VisceralFatMax,
            stage3Months = p.stage3Months
        )
    }
}

@Serializable
data class SettingsBackupDto(
    val geminiModel: String = Gemini3Catalog.DEFAULT_MODEL_ID,
    val toleranceKcal: Int = 150,
    val strictness: String = AdviceStrictness.STRICT.name,
    val sundayMorningAlarmEnabled: Boolean = true,
    val missingMeal21AlarmEnabled: Boolean = true,
    val fontScalePercent: Int = 125,
    val customTargetProteinGrams: Int = 0
) {
    fun toAppSettings(): AppSettings = AppSettings(
        geminiModel = Gemini3Catalog.ensureGemini3Model(geminiModel),
        toleranceKcal = toleranceKcal.coerceIn(0, 1000),
        strictness = runCatching { AdviceStrictness.valueOf(strictness) }.getOrDefault(AdviceStrictness.STRICT),
        sundayMorningAlarmEnabled = sundayMorningAlarmEnabled,
        missingMeal21AlarmEnabled = missingMeal21AlarmEnabled,
        fontScalePercent = fontScalePercent.coerceIn(90, 160),
        customTargetProteinGrams = customTargetProteinGrams.coerceIn(0, 300)
    )

    companion object {
        fun from(s: AppSettings): SettingsBackupDto = SettingsBackupDto(
            geminiModel = s.geminiModel,
            toleranceKcal = s.toleranceKcal,
            strictness = s.strictness.name,
            sundayMorningAlarmEnabled = s.sundayMorningAlarmEnabled,
            missingMeal21AlarmEnabled = s.missingMeal21AlarmEnabled,
            fontScalePercent = s.fontScalePercent,
            customTargetProteinGrams = s.customTargetProteinGrams
        )
    }
}

@Serializable
data class SlimTrackBackupPayload(
    val schemaVersion: Int = 1,
    val appId: String = "com.minsoo.slimtrack",
    val exportedAtIso: String = LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME),
    val profile: ProfileBackupDto? = null,
    val settings: SettingsBackupDto? = null,
    val meals: List<MealEntity> = emptyList(),
    val drinks: List<DrinkEntity> = emptyList(),
    val exercises: List<ExerciseEntity> = emptyList(),
    val weightLogs: List<WeightLogEntity> = emptyList(),
    val inBodyRecords: List<InBodyEntity> = emptyList(),
    val adviceLogs: List<AdviceEntity> = emptyList()
)

data class BackupImportSummary(
    val mealsCount: Int,
    val drinksCount: Int,
    val exercisesCount: Int,
    val weightLogsCount: Int,
    val inBodyCount: Int,
    val adviceCount: Int,
    val profileRestored: Boolean,
    val settingsRestored: Boolean
)

object SlimTrackBackupCodec {
    private val json = Json {
        prettyPrint = true
        ignoreUnknownKeys = true
        encodeDefaults = true
    }

    fun encode(payload: SlimTrackBackupPayload): String = json.encodeToString(payload)

    fun decode(jsonText: String): SlimTrackBackupPayload = json.decodeFromString(jsonText)
}
