package com.ayub.khosa.android_work_manager.hero.usecase

import com.ayub.khosa.android_work_manager.hero.apirepo.HeroApiRepository
import com.ayub.khosa.android_work_manager.hero.repo.HeroRepository


class HeroUseCaseImpl(
    private val heroRepository: HeroRepository,
    private val heroApiRepository: HeroApiRepository
) : HeroUseCase {

    override fun fetchHeroes() {
        val response = heroApiRepository.getAll()
        heroRepository.insertOrUpdate(response)
    }
}