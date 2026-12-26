package com.ayub.khosa.android_work_manager.data

import android.content.Context
import androidx.lifecycle.asFlow
import androidx.work.Constraints
import androidx.work.Data
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkInfo
import androidx.work.WorkManager
import androidx.work.await
import com.ayub.khosa.android_work_manager.utils.KEY_input_data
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

    override suspend fun applyBlur(inputLavel: Int) {

        PrintLogs.printInfo("MainRepositoryImpl applyBlur  " + inputLavel)

        // Create low battery constraint
        val constraints = Constraints.Builder()
            .setRequiresBatteryNotLow(true)
//            .setRequiredNetworkType(NetworkType.CONNECTED)
            .build()
        // Add WorkRequest to blur the image
        val workRequest = OneTimeWorkRequestBuilder<MyWorker>()
        // Input the Uri for the blur operation along with the blur level
        workRequest.setInputData(createInputDataForWorkRequest(inputLavel))
        workRequest.setConstraints(constraints)
        // Start the work
        val request = workRequest
            .addTag(TAG_WORK_NAME)
            .build()
        workManager.enqueue(request).await()


    }


    suspend override fun cancelWork() {

        PrintLogs.printInfo("MainRepositoryImpl cancelWork  " )

        workManager.cancelAllWorkByTag(TAG_WORK_NAME)
    }


    private fun createInputDataForWorkRequest(blurLevel: Int): Data {
        val builder = Data.Builder()
        builder.putString( KEY_input_data," "+blurLevel)
        return builder.build()
    }
}