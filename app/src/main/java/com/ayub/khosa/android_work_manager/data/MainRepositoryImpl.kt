package com.ayub.khosa.android_work_manager.data


import android.content.Context
import androidx.lifecycle.asFlow
import androidx.work.Constraints
import androidx.work.ExistingWorkPolicy
import androidx.work.NetworkType
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkInfo
import androidx.work.WorkManager
import androidx.work.await
import com.ayub.khosa.android_work_manager.utils.PrintLogs
import com.ayub.khosa.android_work_manager.utils.TAG_WORK_NAME
import com.ayub.khosa.android_work_manager.worker.MyWorker
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.mapNotNull
import javax.inject.Inject

class MainRepositoryImpl @Inject constructor(
    context: Context
) : MainRepository {


    val workManager = WorkManager.getInstance(context)


    override val outputWorkInfo: Flow<WorkInfo> =
        workManager.getWorkInfosByTagLiveData(TAG_WORK_NAME).asFlow().mapNotNull {
            if (it.isNotEmpty()) it.first() else null
        }

    override suspend fun initWorkManager() {
        workManager.cancelAllWorkByTag(TAG_WORK_NAME)

        PrintLogs.printInfo("MainRepositoryImpl initWorkManager  ")

//        // Create low battery constraint
//        val constraints = Constraints.Builder()
//            .setRequiresBatteryNotLow(true)
//            .setRequiredNetworkType(NetworkType.CONNECTED)
//            .build()
//        // Add WorkRequest to blur the image
//        val workRequest = OneTimeWorkRequestBuilder<MyWorker>()
//        // Input the Uri for the blur operation along with the blur level
//        workRequest.setConstraints(constraints)
//        // Start the work
//        val request = workRequest
//            .addTag(TAG_WORK_NAME)
//            .build()
//        workManager.enqueue(request).await()

        // Must be connected to the internet
        val workerConstraints = Constraints.Builder()
            .setRequiredNetworkType(NetworkType.CONNECTED)
            .build()
        val workerRequest = OneTimeWorkRequestBuilder<MyWorker>()
        workerRequest.setConstraints(workerConstraints)

        val workRequest = workerRequest
            .addTag(TAG_WORK_NAME)
            .build()

        val workRequestId = workRequest.id
        workManager.enqueueUniqueWork(
            TAG_WORK_NAME,
            ExistingWorkPolicy.REPLACE,
            workRequest
        ).await()
    }


}