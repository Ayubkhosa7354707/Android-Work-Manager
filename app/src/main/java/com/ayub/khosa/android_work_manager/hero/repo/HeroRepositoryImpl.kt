package com.ayub.khosa.android_work_manager.hero.repo
import androidx.lifecycle.LiveData
import com.ayub.khosa.android_work_manager.database.dao.HeroDao
import com.ayub.khosa.android_work_manager.database.entity.HeroEntity
import com.ayub.khosa.android_work_manager.hero.mapper.HeroMapper
import com.ayub.khosa.android_work_manager.network.response.HeroResponse
import com.ayub.khosa.android_work_manager.utils.PrintLogs

class HeroRepositoryImpl(private val heroDao: HeroDao) : HeroRepository {

    private val heroMapper by lazy {
        HeroMapper()
    }

    override fun getHeroes(): List<HeroEntity> {
        PrintLogs.printInfo("HeroRepositoryImpl getHeroes data size"+heroDao.getHeroes().size)
        return heroDao.getHeroes()
    }

    override  fun insertOrUpdate(data: List<HeroResponse>) {
        PrintLogs.printInfo("HeroRepositoryImpl insertOrUpdate data "+data.size)
        if (data.isNotEmpty()) {
            val hero = heroMapper.convertToHeroEntity(data)
            PrintLogs.printInfo("HeroRepositoryImpl insertOrUpdate hero "+hero.size)
            heroDao.upsertHeroes(hero)
        }
    }
}