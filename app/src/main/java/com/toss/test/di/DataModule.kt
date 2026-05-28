package com.toss.test.di

import com.toss.test.data.remote.FakeTossRemoteDataSource
import com.toss.test.data.remote.TossRemoteDataSource
import com.toss.test.data.repository.AccountRepositoryImpl
import com.toss.test.domain.repository.AccountRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class DataModule {
    @Binds
    @Singleton
    abstract fun bindTossRemoteDataSource(
        fakeTossRemoteDataSource: FakeTossRemoteDataSource,
    ): TossRemoteDataSource

    @Binds
    @Singleton
    abstract fun bindAccountRepository(
        accountRepositoryImpl: AccountRepositoryImpl,
    ): AccountRepository
}
