package com.pdmcourse2026.basictemplate.data

import android.content.Context
import com.pdmcourse2026.basictemplate.data.api.KtorClient
import com.pdmcourse2026.basictemplate.data.database.AppDatabase
import com.pdmcourse2026.basictemplate.data.repository.MassVoteRepository
import com.pdmcourse2026.basictemplate.data.repository.MassVoteRepositoryImpl
import com.pdmcourse2026.basictemplate.data.repository.OptionRepository
import com.pdmcourse2026.basictemplate.data.repository.OptionRepositoryImpl
import com.pdmcourse2026.basictemplate.data.repository.VoteApiRepository
import com.pdmcourse2026.basictemplate.data.repository.VoteRepository
import com.pdmcourse2026.basictemplate.data.repository.VoteRepositoryImpl

class AppProvider(context: Context) {

    private val appDatabase = AppDatabase.getDatabase(context)
    private val optionDao = appDatabase.optionDao()
    private val voteDao = appDatabase.voteDao()

    private val optionRepository: OptionRepository =
        OptionRepositoryImpl(optionDao)

    private val voteRepository: VoteRepository =
        VoteRepositoryImpl(
            voteApi = VoteApiRepository(KtorClient.client),
            voteDao = voteDao
        )

    private val massVoteRepository: MassVoteRepository =
        MassVoteRepositoryImpl(
            api = VoteApiRepository(KtorClient.client),
            dao = optionDao
        )

    fun provideOptionRepository(): OptionRepository {
        return optionRepository
    }

    fun provideVoteRepository(): VoteRepository {
        return voteRepository
    }

    fun provideMassVoteRepository(): MassVoteRepository {
        return massVoteRepository
    }
}
