package com.tacomo.playlist_maker_android_tarasovkirill.di

import com.tacomo.playlist_maker_android_tarasovkirill.ui.search.SearchViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val viewModelModule = module {
    viewModel { SearchViewModel(tracksRepository = get()) }
}
