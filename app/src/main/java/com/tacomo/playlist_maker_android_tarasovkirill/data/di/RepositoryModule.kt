package com.tacomo.playlist_maker_android_tarasovkirill.data.di

import com.tacomo.playlist_maker_android_tarasovkirill.data.network.NetworkClient
import com.tacomo.playlist_maker_android_tarasovkirill.data.network.RetrofitNetworkClient
import com.tacomo.playlist_maker_android_tarasovkirill.data.network.Storage
import com.tacomo.playlist_maker_android_tarasovkirill.data.repository.TracksRepositoryImpl
import com.tacomo.playlist_maker_android_tarasovkirill.domain.api.TracksRepository
import org.koin.dsl.module

val repositoryModule = module {
    single { Storage() }
    factory<NetworkClient> { RetrofitNetworkClient(storage = get()) }
    factory<TracksRepository> { TracksRepositoryImpl(networkClient = get()) }
}
