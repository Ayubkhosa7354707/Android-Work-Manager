package com.ayub.khosa.android_work_manager.worker.factory

import android.content.Context
import androidx.work.ListenableWorker
import androidx.work.WorkerParameters
import com.ayub.khosa.android_work_manager.hero.usecase.HeroUseCase
import com.ayub.khosa.android_work_manager.service.CrashTrackerService
import com.ayub.khosa.android_work_manager.worker.MyWorker
import javax.inject.Inject


class CustomWorkerFactory @Inject constructor(
    private val crashTrackerService: CrashTrackerService,
    private val  heroUseCase: HeroUseCase
) : ChildWorkerFactory {



    override fun create(
        appContext: Context,
        params: WorkerParameters
    ): ListenableWorker {

        return MyWorker(
            appContext,
            params,
            crashTrackerService,
            heroUseCase = heroUseCase
        )
    }
}
