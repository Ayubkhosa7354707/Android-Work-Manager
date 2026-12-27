package com.ayub.khosa.android_work_manager.feature

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.work.WorkInfo
import com.ayub.khosa.android_work_manager.data.MainRepository
import com.ayub.khosa.android_work_manager.database.entity.HeroEntity
import com.ayub.khosa.android_work_manager.hero.repo.HeroRepository
import com.ayub.khosa.android_work_manager.utils.PrintLogs
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class MainScreenViewModel @Inject constructor(
    private val heroRepository: HeroRepository, private val mainRepository: MainRepository
) : ViewModel() {


    private val _uiState = MutableStateFlow(SettingUiState())
    val uiState: StateFlow<SettingUiState> = _uiState.asStateFlow()


    init {
        PrintLogs.printInfo(" MainScreenViewModel init ")
        initWorkManager()

    }


    val blurUiState: StateFlow<BlurUiState> = mainRepository.outputWorkInfo.map { info ->
        when {
            info?.state?.isFinished == true -> {

                PrintLogs.printInfo(" MainScreenViewModel  isFinished  outputImageUri .. ")
                BlurUiState.Complete(outputUri = true)
            }

            info?.state == WorkInfo.State.CANCELLED -> {
                BlurUiState.Default
            }

            else -> BlurUiState.Loading
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = BlurUiState.Default
    )


    private fun initWorkManager() = viewModelScope.launch(Dispatchers.IO) {
        mainRepository.initWorkManager()
    }


    fun getHeroesfromdb() = viewModelScope.launch(Dispatchers.IO) {
        _uiState.update { it.copy(dbuserslist = heroRepository.getHeroes()) }
    }


}


sealed interface BlurUiState {
    object Default : BlurUiState
    object Loading : BlurUiState
    data class Complete(val outputUri: Boolean) : BlurUiState
}


data class SettingUiState(

    val dbuserslist: List<HeroEntity> = emptyList(),
)