package com.ayub.khosa.android_work_manager.data

import androidx.work.WorkInfo
import kotlinx.coroutines.flow.Flow
import java.util.UUID


interface MainRepository {

      val outputWorkInfo: Flow<WorkInfo>
      suspend fun applyBlur(inputLavel: Int)

      suspend fun cancelWork()
}