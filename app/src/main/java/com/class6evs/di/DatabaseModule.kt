package com.class6evs.di

import android.content.Context
import androidx.room.Room
import com.class6evs.data.local.database.Class6EVSDatabase
import com.class6evs.data.local.database.dao.AchievementDao
import com.class6evs.data.local.database.dao.ChallengeDao
import com.class6evs.data.local.database.dao.EconomyDao
import com.class6evs.data.local.database.dao.GameDao
import com.class6evs.data.local.database.dao.ProfileDao
import com.class6evs.data.local.database.dao.StatsDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): Class6EVSDatabase =
        Room.databaseBuilder(context, Class6EVSDatabase::class.java, "class6evs.db")
            .fallbackToDestructiveMigration()
            .build()

    @Provides fun provideGameDao(db: Class6EVSDatabase): GameDao = db.gameDao()
    @Provides fun provideStatsDao(db: Class6EVSDatabase): StatsDao = db.statsDao()
    @Provides fun provideAchievementDao(db: Class6EVSDatabase): AchievementDao = db.achievementDao()
    @Provides fun provideChallengeDao(db: Class6EVSDatabase): ChallengeDao = db.challengeDao()
    @Provides fun provideEconomyDao(db: Class6EVSDatabase): EconomyDao = db.economyDao()
    @Provides fun provideProfileDao(db: Class6EVSDatabase): ProfileDao = db.profileDao()
}
