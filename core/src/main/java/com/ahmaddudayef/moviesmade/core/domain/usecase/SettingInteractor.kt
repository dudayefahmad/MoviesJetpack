package com.ahmaddudayef.moviesmade.core.domain.usecase

import androidx.lifecycle.LiveData
import com.ahmaddudayef.moviesmade.core.data.source.SettingDataSource

class SettingInteractor(private val settingDataSource: SettingDataSource) : SettingUseCase {
    override suspend fun getThemeSettings(): LiveData<Boolean> = settingDataSource.getThemeSettings()

    override suspend fun saveThemeSetting(isDarkModeActive: Boolean) =
        settingDataSource.saveThemeSetting(isDarkModeActive)
}
