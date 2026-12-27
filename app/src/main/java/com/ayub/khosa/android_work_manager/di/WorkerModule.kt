package com.ayub.khosa.android_work_manager.di




import androidx.work.ListenableWorker
import androidx.work.WorkerFactory
import com.ayub.khosa.android_work_manager.worker.MyWorker
import com.ayub.khosa.android_work_manager.worker.factory.ChildWorkerFactory
import com.ayub.khosa.android_work_manager.worker.factory.CustomWorkerFactory
import com.ayub.khosa.android_work_manager.worker.factory.WrapperWorkerFactory
import dagger.Binds
import dagger.MapKey
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dagger.multibindings.IntoMap
import kotlin.reflect.KClass

@MapKey
@Target(AnnotationTarget.FUNCTION)
@Retention(AnnotationRetention.RUNTIME)
annotation class WorkerKey(val value: KClass<out ListenableWorker>)


@Module
@InstallIn(SingletonComponent::class)
abstract class WorkerModule {

    @Binds
    abstract fun bindWorkerFactoryModule(workerFactory: WrapperWorkerFactory): WorkerFactory

    @Binds
    @IntoMap
    @WorkerKey(MyWorker::class)
    abstract fun bindFetchWorker(factory: CustomWorkerFactory): ChildWorkerFactory
}