package com.ahmaddudayef.moviesmade.core.domain.usecase

import androidx.lifecycle.LiveData

interface SettingUseCase {
    suspend fun getThemeSettings(): LiveData<Boolean>
    suspend fun saveThemeSetting(isDarkModeActive: Boolean)
}
