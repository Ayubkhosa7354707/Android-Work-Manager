package com.ayub.khosa.android_work_manager.worker

import android.content.Context
import androidx.work.ListenableWorker
import androidx.work.WorkerFactory
import androidx.work.WorkerParameters
import com.ayub.khosa.android_work_manager.data.MainRepository
import com.ayub.khosa.android_work_manager.service.CrashTrackerService
import javax.inject.Inject


class CustomWorkerFactory @Inject constructor(
    private val crashTrackerService: CrashTrackerService,
) : WorkerFactory() {

    override fun createWorker(
        appContext: Context,
        workerClassName: String,
        workerParameters: WorkerParameters
    ): ListenableWorker? {
        return when (workerClassName) {
            MyWorker::class.java.name -> {
                MyWorker(appContext, workerParameters, crashTrackerService)
            }
            // Add other custom workers here
            else -> null // Returning null falls back to default reflection-based instantiation
        }
    }
}
