package com.ayub.khosa.android_work_manager.di



import android.content.Context
import androidx.work.WorkManager
import com.ayub.khosa.android_work_manager.data.MainRepository
import com.ayub.khosa.android_work_manager.data.MainRepositoryImpl
import com.ayub.khosa.android_work_manager.service.CrashTrackerService
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class AppModule {

    @Provides
    @Singleton
    fun provideContext(@ApplicationContext appContext: Context): Context {
        return appContext
    }



//    @Provides
//    @Singleton
//    fun provideworkManager(@ApplicationContext appContext: Context): WorkManager {
//        val workManager = WorkManager.getInstance(appContext)
//        return workManager
//    }




    @Provides
    @Singleton
    fun provideCrashTracker() = CrashTrackerService()


    @Provides
    @Singleton
    fun provideUserRepository( context: Context): MainRepository = MainRepositoryImpl(context)


}