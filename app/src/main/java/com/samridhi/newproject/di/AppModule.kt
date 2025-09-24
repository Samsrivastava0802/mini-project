package com.samridhi.newproject.di

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import androidx.room.Room
import com.samridhi.newproject.data.dao.NoteDao
import com.samridhi.newproject.data.dao.UserDao
import com.samridhi.newproject.data.database.AppDatabase
import com.samridhi.newproject.data.repositories.UserLocalRepositories
import com.samridhi.newproject.data.repositories.UserRepositories
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    fun provideDatabase(@ApplicationContext applicationContext: Context): AppDatabase =
        Room.databaseBuilder(applicationContext, AppDatabase::class.java, "app_database").build()

    @Provides
    fun provideUserDao(appDatabase: AppDatabase) = appDatabase.userDao()

    @Provides
    fun providesNoteDao(appDatabase: AppDatabase) = appDatabase.noteDao()

    @Provides
    @Singleton
    fun provideDataStore(@ApplicationContext context: Context): DataStore<Preferences> {
        return PreferenceDataStoreFactory.create(
            produceFile = { context.filesDir.resolve("user_prefs.preferences_pb") }
        )
    }

    @Singleton
    @Provides
    fun provideUserRepository(
        dataStore: DataStore<Preferences>
    ) = UserLocalRepositories(dataStore)

}