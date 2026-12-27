package com.ayub.khosa.android_work_manager.di


import android.content.Context
import androidx.work.WorkerFactory
import com.ayub.khosa.android_work_manager.api.ServiceBuilder
import com.ayub.khosa.android_work_manager.data.MainRepository
import com.ayub.khosa.android_work_manager.data.MainRepositoryImpl
import com.ayub.khosa.android_work_manager.database.AppDatabase
import com.ayub.khosa.android_work_manager.database.dao.HeroDao
import com.ayub.khosa.android_work_manager.hero.apirepo.HeroApiRepository
import com.ayub.khosa.android_work_manager.hero.apirepo.HeroApiRepositoryImpl
import com.ayub.khosa.android_work_manager.hero.repo.HeroRepository
import com.ayub.khosa.android_work_manager.hero.repo.HeroRepositoryImpl
import com.ayub.khosa.android_work_manager.hero.usecase.HeroUseCase
import com.ayub.khosa.android_work_manager.hero.usecase.HeroUseCaseImpl
import com.ayub.khosa.android_work_manager.service.CrashTrackerService
import com.ayub.khosa.android_work_manager.worker.MyWorker
import com.ayub.khosa.android_work_manager.worker.factory.ChildWorkerFactory
import com.ayub.khosa.android_work_manager.worker.factory.CustomWorkerFactory
import com.ayub.khosa.android_work_manager.worker.factory.WrapperWorkerFactory
import dagger.Binds
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dagger.multibindings.IntoMap
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class AppModule {

    @Provides
    @Singleton
    fun provideContext(@ApplicationContext appContext: Context): Context {
        return appContext
    }


    @Provides
    @Singleton
    fun provideCrashTracker() = CrashTrackerService()



    @Singleton
    @Provides
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return AppDatabase.getInstance(context)
    }



    @Provides
    fun provideHeroDao(db: AppDatabase): HeroDao = db.getHeroDao()

    @Provides
    @Singleton
    fun provideHeroRepository(heroDao: HeroDao): HeroRepository = HeroRepositoryImpl(heroDao)

    @Provides
    fun provideServiceBuilder() = ServiceBuilder()

    @Provides
    @Singleton
    fun provideHeroApiRepository(serviceBuilder: ServiceBuilder): HeroApiRepository =
        HeroApiRepositoryImpl(serviceBuilder)


    @Provides
    @Singleton
    fun provideheroUseCase(
        heroRepository: HeroRepository,
        heroApiRepository: HeroApiRepository
    ): HeroUseCase = HeroUseCaseImpl(heroRepository, heroApiRepository)


    @Provides
    @Singleton
    fun provideCustomWorkerFactory(
        crashTrackerService: CrashTrackerService,
        heroUseCase: HeroUseCase
    ): CustomWorkerFactory {
        return CustomWorkerFactory(
            crashTrackerService,
            heroUseCase = heroUseCase
        )
    }

    @Provides
    @Singleton
    fun provideUserRepository( context: Context): MainRepository = MainRepositoryImpl(context)


}