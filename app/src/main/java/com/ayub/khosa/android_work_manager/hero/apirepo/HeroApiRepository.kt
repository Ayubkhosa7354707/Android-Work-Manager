package com.ayub.khosa.android_work_manager.hero.apirepo

import com.ayub.khosa.android_work_manager.network.response.HeroResponse

interface HeroApiRepository {

    fun getAll(): List<HeroResponse>
}