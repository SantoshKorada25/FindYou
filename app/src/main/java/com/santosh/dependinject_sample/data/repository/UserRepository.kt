package com.santosh.dependinject_sample.data.repository
import com.santosh.dependinject_sample.data.local.dao.UserDao
import com.santosh.dependinject_sample.data.mappers.toEntity
import com.santosh.dependinject_sample.domain.model.User
import com.santosh.dependinject_sample.domain.repository.UserRepo
import javax.inject.Inject
import com.santosh.dependinject_sample.data.mappers.toDomain

class UserRepositoryImpl @Inject constructor(
    private val userDao: UserDao
) : UserRepo {

    override suspend fun register(user: User) {
            userDao.insertUser(user.toEntity())
        }

    override suspend fun getUserByUsername(username: String): User? {
       val userEntity = userDao.getUser(username)
        return userEntity?.toDomain()
    }
}

