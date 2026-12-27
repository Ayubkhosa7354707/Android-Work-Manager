package com.ayub.khosa.android_work_manager.worker


import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import androidx.work.workDataOf
import com.ayub.khosa.android_work_manager.hero.usecase.HeroUseCase
import com.ayub.khosa.android_work_manager.service.CrashTrackerService
import com.ayub.khosa.android_work_manager.utils.PrintLogs
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext

@HiltWorker
class MyWorker @AssistedInject constructor(
    @Assisted appContext: Context,
    @Assisted workerParams: WorkerParameters,
    private val crashTrackerService: CrashTrackerService,
    private val heroUseCase: HeroUseCase
) : CoroutineWorker(appContext, workerParams) {
    override suspend fun doWork(): Result {
        PrintLogs.printInfo("MyWorker ")
        crashTrackerService.log(this::class.simpleName, "doWork: running my work")
        PrintLogs.printInfo("MyWorker -> doWork heroUseCase.fetchHeroes ")
        heroUseCase.fetchHeroes()
        return Result.success()
    }


}
