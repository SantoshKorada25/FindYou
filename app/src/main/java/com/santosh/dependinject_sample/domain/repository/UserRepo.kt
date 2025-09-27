package com.santosh.dependinject_sample.domain.repository

import com.santosh.dependinject_sample.domain.model.User

interface UserRepo {
    suspend fun register(user: User)
    suspend fun getUserByUsername(username:String) : User?
}