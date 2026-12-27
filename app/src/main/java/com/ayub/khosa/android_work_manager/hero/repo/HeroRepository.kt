package com.ayub.khosa.android_work_manager.hero.repo
import androidx.lifecycle.LiveData
import com.ayub.khosa.android_work_manager.database.entity.HeroEntity
import com.ayub.khosa.android_work_manager.network.response.HeroResponse

interface HeroRepository {

    fun getHeroes() :List<HeroEntity>
    fun insertOrUpdate(data: List<HeroResponse>)
}