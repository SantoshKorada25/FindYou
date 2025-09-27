package com.santosh.dependinject_sample.data.remote.api
import retrofit2.http.GET
import retrofit2.http.Query
data class RandomUserResponse(
    val results : List<UserResult>
)
data class UserResult (
    val name:Name,
    val picture : Picture
)
data class Name(
    val first: String,
    val last: String,
    val title:String
)

data class Picture(
    val large: String
)


interface RandomUserApi {
    @GET("api/")
    suspend fun getUsers(
        @Query("results") results:Int = 10,
        @Query("gender") gender: String?=null,
        @Query("nat") nat :String ? = null
    ) : RandomUserResponse

}