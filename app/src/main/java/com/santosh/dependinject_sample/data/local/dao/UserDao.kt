package com.santosh.dependinject_sample.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.santosh.dependinject_sample.data.local.dto.UserEntity

@Dao
interface UserDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(userEntity: UserEntity)

    @Query("select * from users where name= :username Limit 1")
    suspend fun getUser(username:String) : UserEntity ?
}