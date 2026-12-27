package com.ayub.khosa.android_work_manager.hero.mapper

import com.ayub.khosa.android_work_manager.database.entity.HeroEntity
import com.ayub.khosa.android_work_manager.network.response.HeroResponse

class HeroMapper {

    fun convertToHeroEntity(heroesResponse: List<HeroResponse>): List<HeroEntity> {
        return heroesResponse.map {
            HeroEntity(it.id, it.name, it.slug)
        }
    }
}