package com.santosh.dependinject_sample.data.mappers
import com.santosh.dependinject_sample.data.local.dto.UserEntity
import com.santosh.dependinject_sample.data.remote.api.UserResult
import com.santosh.dependinject_sample.domain.model.RandomUser
import com.santosh.dependinject_sample.domain.model.User  as DomainUser

fun DomainUser.toEntity(): UserEntity = UserEntity(
    name = this.username,
    email = this.email,
    password = this.password
)


fun UserEntity.toDomain(): DomainUser = DomainUser(
    username = this.name,
    email = this.email,
    password = this.password
)

fun UserResult.toDomain() : RandomUser{
    return RandomUser(
        title = this.name.title,
        firstName = this.name.first,
        secondName = this.name.last,
        picUrl = picture.large
    )
}
