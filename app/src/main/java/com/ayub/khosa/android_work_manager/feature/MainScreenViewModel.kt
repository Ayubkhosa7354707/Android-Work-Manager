package com.ayub.khosa.android_work_manager.feature

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.work.WorkInfo
import com.ayub.khosa.android_work_manager.MainApplication
import com.ayub.khosa.android_work_manager.data.MainRepository
import com.ayub.khosa.android_work_manager.utils.KEY_output_data
import com.ayub.khosa.android_work_manager.utils.PrintLogs
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class MainScreenViewModel @Inject constructor(
    private val mainRepository: MainRepository
) : ViewModel() {


    val blurUiState: StateFlow<BlurUiState> = mainRepository.outputWorkInfo
        .map { info ->
             val outputImageUri = info?.outputData?.getString(KEY_output_data)
            when {
                info?.state?.isFinished == true && !outputImageUri.isNullOrEmpty() -> {
                    BlurUiState.Complete(outputUri = outputImageUri)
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

    init {
        PrintLogs.printInfo(" MainScreenViewModel init ")
    }


    fun applyBlur(inputLavel: Int) = viewModelScope.launch(Dispatchers.IO) {


        mainRepository.applyBlur(inputLavel)


    }


    fun cancelWork() = viewModelScope.launch(Dispatchers.IO) {


        mainRepository.cancelWork()


    }



//    /**
//     * Factory for [BlurViewModel] that takes [BluromaticRepository] as a dependency
//     */
//    companion object {
//        val Factory: ViewModelProvider.Factory = viewModelFactory {
//            initializer {
//                val bluromaticRepository =
//                    (this[APPLICATION_KEY] as MainApplication).container.bluromaticRepository
//                MainScreenViewModel(
//                    bluromaticRepository = bluromaticRepository
//                )
//            }
//        }
//    }

}

sealed interface BlurUiState {
    object Default : BlurUiState
    object Loading : BlurUiState
    data class Complete(val outputUri: String) : BlurUiState
}