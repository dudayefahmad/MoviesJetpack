package com.ahmaddudayef.moviesmade.setting

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ahmaddudayef.moviesmade.core.domain.usecase.SettingUseCase
import kotlinx.coroutines.launch

class SettingViewModel(private val settingUseCase: SettingUseCase) : ViewModel() {

    suspend fun getThemeSettings(): LiveData<Boolean> {
        return settingUseCase.getThemeSettings()
    }

    fun saveThemeSetting(isDarkModeActive: Boolean) {
        viewModelScope.launch {
            settingUseCase.saveThemeSetting(isDarkModeActive)
        }
    }
}
