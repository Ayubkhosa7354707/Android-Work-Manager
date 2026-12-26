package com.ayub.khosa.android_work_manager.worker



import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.Constraints
import androidx.work.CoroutineWorker
import androidx.work.NetworkType
import androidx.work.OneTimeWorkRequest
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.PeriodicWorkRequest
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkerParameters
import androidx.work.workDataOf
import com.ayub.khosa.android_work_manager.service.CrashTrackerService
import com.ayub.khosa.android_work_manager.utils.KEY_input_data
import com.ayub.khosa.android_work_manager.utils.KEY_output_data
import com.ayub.khosa.android_work_manager.utils.PrintLogs
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import java.util.concurrent.TimeUnit

@HiltWorker
class MyWorker @AssistedInject constructor(
    @Assisted appContext: Context,
    @Assisted workerParams: WorkerParameters,
    private val crashTrackerService: CrashTrackerService,
) : CoroutineWorker(appContext, workerParams) {
    override suspend fun doWork(): Result {
        PrintLogs.printInfo(" MyWorker ")
        crashTrackerService.log(this::class.simpleName, "doWork: running my work")
        delay(2_000L)

        val blurLevel = inputData.getInt(KEY_input_data, 1)
        PrintLogs.printInfo(" MyWorker -> doWork "+blurLevel)
        return withContext(Dispatchers.IO) {
            return@withContext try {
                PrintLogs.printInfo(" MyWorker -> doWork Result.success ")
                val outputData = workDataOf(KEY_output_data to " blurLevel "+blurLevel)
                delay(1000)
                Result.success(outputData)
            } catch (e: Exception) {
                PrintLogs.printE(" MyWorker -> Exception  "+e.message)
                val outputData = workDataOf(KEY_output_data to " Exception  "+e.message)
                Result.failure(outputData)
            }
        }
    }



}
