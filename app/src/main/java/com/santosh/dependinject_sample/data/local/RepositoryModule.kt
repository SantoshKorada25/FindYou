package com.santosh.dependinject_sample.data.local

import com.santosh.dependinject_sample.data.repository.RandomUserRepositoryImpl
import com.santosh.dependinject_sample.data.repository.UserRepositoryImpl
import com.santosh.dependinject_sample.domain.repository.RandomUserRepository
import com.santosh.dependinject_sample.domain.repository.UserRepo
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    abstract fun bindUserRepo(
        impl: UserRepositoryImpl
    ): UserRepo

    @Binds
    abstract fun bindRandomUserRepo(
        impl: RandomUserRepositoryImpl
    ): RandomUserRepository
}
