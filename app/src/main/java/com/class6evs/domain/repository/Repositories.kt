package com.class6evs.domain.repository

import com.class6evs.domain.model.Achievement
import com.class6evs.domain.model.ChallengeRecord
import com.class6evs.domain.model.ChallengeType
import com.class6evs.domain.model.Class6EVSGame
import com.class6evs.domain.model.Class6EVSLevel
import com.class6evs.domain.model.Difficulty
import com.class6evs.domain.model.EconomyState
import com.class6evs.domain.model.PuzzleProfile
import com.class6evs.domain.model.UserStats
import kotlinx.coroutines.flow.Flow

interface GameRepository {
    suspend fun createNewGame(difficulty: Difficulty, levelNumber: Int): Class6EVSGame
    suspend fun createGameFromSeed(seed: Long, levelNumber: Int, difficulty: Difficulty): Class6EVSGame
    suspend fun createTutorialGame(tutorialIndex: Int): Class6EVSGame?
    suspend fun createEndlessGame(wave: Int): Class6EVSGame
    suspend fun saveGame(game: Class6EVSGame): Long
    suspend fun getGame(gameId: Long): Class6EVSGame?
    suspend fun getInProgressGame(): Class6EVSGame?
    fun observeInProgressGame(): Flow<Class6EVSGame?>
    suspend fun completeGame(game: Class6EVSGame): Class6EVSGame
    suspend fun abandonGame(gameId: Long)
    suspend fun getLevel(seed: Long, levelNumber: Int, difficulty: Difficulty): Class6EVSLevel
}

interface ChallengeRepository {
    suspend fun getChallenge(type: ChallengeType, key: String): ChallengeRecord?
    suspend fun createChallenge(type: ChallengeType, key: String, difficulty: Difficulty): ChallengeRecord
    suspend fun resolveActiveChallenge(type: ChallengeType): ChallengeRecord
    fun observeActiveChallenge(type: ChallengeType): Flow<ChallengeRecord?>
    suspend fun completeChallenge(record: ChallengeRecord, timeSeconds: Long, moves: Int): ChallengeRecord
    fun observeChallengeHistory(type: ChallengeType): Flow<List<ChallengeRecord>>
    suspend fun getCurrentStreak(type: ChallengeType): Int
    suspend fun getChallengeGame(record: ChallengeRecord): Class6EVSGame
}

interface ProgressionRepository {
    fun observeStats(): Flow<UserStats>
    suspend fun getStats(): UserStats
    suspend fun updateStatsAfterGame(game: Class6EVSGame)
    suspend fun grantChallengeRewards(rewardCoins: Int, rewardXp: Int)
    fun observePuzzleProfile(): Flow<PuzzleProfile>
    suspend fun getPuzzleProfile(): PuzzleProfile
    fun observeAchievements(): Flow<List<Achievement>>
    suspend fun checkAndUnlockAchievements(
        game: Class6EVSGame,
        sameDevicePlayed: Boolean = false
    ): List<Achievement>
    fun observeEconomy(): Flow<EconomyState>
    suspend fun getEconomy(): EconomyState
    suspend fun spendCoins(amount: Int): Boolean
    suspend fun earnCoins(amount: Int)
    suspend fun unlockTheme(themeId: String): Boolean
}

interface PreferencesRepository {
    fun getUserPreferences(): Flow<com.class6evs.domain.model.UserPreferences>
    suspend fun updatePreferences(transform: (com.class6evs.domain.model.UserPreferences) -> com.class6evs.domain.model.UserPreferences)
    suspend fun getCampaignLevel(difficulty: Difficulty): Int
    suspend fun advanceCampaignLevel(difficulty: Difficulty): Int
}
