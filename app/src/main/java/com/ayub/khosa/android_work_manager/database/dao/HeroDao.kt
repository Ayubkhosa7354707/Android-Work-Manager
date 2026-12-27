package com.ayub.khosa.android_work_manager.database.dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Upsert
import com.ayub.khosa.android_work_manager.database.entity.HeroEntity

@Dao
interface HeroDao {
    @Query("SELECT * FROM superhero")
    fun getHeroes(): List<HeroEntity>

//    @Insert(onConflict = OnConflictStrategy.REPLACE)
//    fun insertHeroes(data: List<HeroEntity>)


    @Upsert
     fun upsertHeroes(data: List<HeroEntity>)
}