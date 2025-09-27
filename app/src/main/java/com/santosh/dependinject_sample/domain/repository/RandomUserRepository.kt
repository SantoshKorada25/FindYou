package com.santosh.dependinject_sample.domain.repository

import com.santosh.dependinject_sample.domain.model.RandomUser

interface RandomUserRepository {
    suspend fun getRandomUsers(
        gender:String?=null ,nationality:String ? = null ,results:Int = 10
    ) : List<RandomUser>
}