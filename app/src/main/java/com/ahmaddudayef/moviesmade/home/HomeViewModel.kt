package com.ahmaddudayef.moviesmade.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.ahmaddudayef.moviesmade.core.domain.usecase.SettingUseCase

class HomeViewModel(private val settingUseCase: SettingUseCase) : ViewModel() {
    suspend fun getThemeSettings(): LiveData<Boolean> {
        return settingUseCase.getThemeSettings()
    }
}
