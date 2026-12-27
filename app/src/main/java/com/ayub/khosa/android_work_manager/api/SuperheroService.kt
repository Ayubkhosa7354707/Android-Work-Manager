package com.ayub.khosa.android_work_manager.api


import com.ayub.khosa.android_work_manager.network.response.HeroResponse
import retrofit2.Call
import retrofit2.http.GET

interface SuperheroService {
    @GET("all.json")
    fun getAll(): Call<List<HeroResponse>>
}