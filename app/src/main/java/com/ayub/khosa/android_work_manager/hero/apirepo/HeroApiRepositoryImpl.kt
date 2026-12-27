
package com.ayub.khosa.android_work_manager.hero.apirepo

import com.ayub.khosa.android_work_manager.api.ServiceBuilder
import com.ayub.khosa.android_work_manager.network.response.HeroResponse
import com.ayub.khosa.android_work_manager.utils.PrintLogs

class HeroApiRepositoryImpl(
    private val serviceBuilder: ServiceBuilder
) : HeroApiRepository {

    override fun getAll(): List<HeroResponse> {
        val response = serviceBuilder.superheroService
            .getAll()
            .execute()

        PrintLogs.printInfo("HeroApiRepositoryImpl getAll response"+response.body().toString())

        return response.body() ?: listOf()
    }
}