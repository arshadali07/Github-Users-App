package com.githubusers.di

import com.githubusers.data.repository.GithubUsersRepository
import com.githubusers.domain.repository.GithubUsersRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    abstract fun bindGithubUsersRepository(
        githubUsersRepositoryImpl: GithubUsersRepositoryImpl
    ): GithubUsersRepository
}