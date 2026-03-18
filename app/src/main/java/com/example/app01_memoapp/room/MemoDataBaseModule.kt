package com.example.app01_memoapp.room

import android.app.Application
import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object MemoDataBaseModule {

    @Provides
    @Singleton
    fun provideMemoDataBase(@ApplicationContext context: Context): MemoDataBase{
        val instance = Room.databaseBuilder(
            context.applicationContext,
            MemoDataBase::class.java,
            "memo_database"
        ).build()
        return instance
    }

    @Provides
    @Singleton
    fun provideMemoDAO(memoDataBase: MemoDataBase): MemoDAO{
        return memoDataBase.memoDAO()
    }
}