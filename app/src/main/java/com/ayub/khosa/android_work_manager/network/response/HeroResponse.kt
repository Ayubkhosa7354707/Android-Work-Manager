package com.ayub.khosa.android_work_manager.network.response

import com.google.gson.annotations.SerializedName

data class HeroResponse(
    @SerializedName("id")
    val id: Long,

    @SerializedName("name")
    val name: String,

    @SerializedName("slug")
    val slug: String
)