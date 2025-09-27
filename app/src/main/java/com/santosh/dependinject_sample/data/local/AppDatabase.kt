package com.santosh.dependinject_sample.data.local
import androidx.room.Database
import androidx.room.RoomDatabase
import com.santosh.dependinject_sample.data.local.dao.UserDao
import com.santosh.dependinject_sample.data.local.dto.UserEntity


@Database(entities = [UserEntity::class], version = 1 , exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao() : UserDao
}