package com.toss.test.di

import com.toss.test.core.network.OkHttpClientFactory
import com.toss.test.core.network.RetrofitFactory
import com.toss.test.data.remote.FakeTossApiService
import com.toss.test.data.remote.TossApiService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {
    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient = OkHttpClientFactory.create()

    @Provides
    @Singleton
    fun provideRetrofit(
        okHttpClient: OkHttpClient,
    ): Retrofit = RetrofitFactory.create(okHttpClient)

    @Provides
    @Singleton
    fun provideTossApiService(
        fakeTossApiService: FakeTossApiService,
    ): TossApiService {
        // 현재는 임시 데이터를 사용한다. 실제 API 전환 시 retrofit.create(TossApiService::class.java)를 반환한다.
        return fakeTossApiService
    }
}
