package com.ayub.khosa.android_work_manager.data

import androidx.work.WorkInfo
import com.google.common.util.concurrent.ListenableFuture
import kotlinx.coroutines.flow.Flow


interface MainRepository {

    val outputWorkInfo: Flow<WorkInfo>
    suspend fun initWorkManager()




}