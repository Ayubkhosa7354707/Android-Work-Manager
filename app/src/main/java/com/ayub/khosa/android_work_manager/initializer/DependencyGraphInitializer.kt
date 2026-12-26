package com.ayub.khosa.android_work_manager.initializer
import android.content.Context
import androidx.startup.Initializer
import com.ayub.khosa.android_work_manager.di.InitializerEntryPoint

class DependencyGraphInitializer : Initializer<Unit> {

    override fun create(context: Context) {
        InitializerEntryPoint.resolve(context)
    }

    override fun dependencies(): List<Class<out Initializer<*>>> {
        return emptyList()
    }
}