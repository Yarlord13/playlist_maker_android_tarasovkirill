package com.tacomo.playlist_maker_android_tarasovkirill

import android.app.Application
import com.tacomo.playlist_maker_android_tarasovkirill.data.di.repositoryModule
import com.tacomo.playlist_maker_android_tarasovkirill.di.viewModelModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class PlaylistMakerApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@PlaylistMakerApplication)
            modules(repositoryModule, viewModelModule)
        }
    }
}
