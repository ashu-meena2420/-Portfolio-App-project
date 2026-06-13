package com.example.ashuportfolio.data

import com.google.gson.annotations.SerializedName
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path

data class GithubRepo(
    val id: Long,
    val name: String,
    val description: String?,
    val language: String?,
    @SerializedName("stargazers_count") val stars: Int,
    @SerializedName("html_url") val htmlUrl: String
)

interface GithubApiService {
    @GET("users/{user}/repos?sort=updated&per_page=10")
    suspend fun getRepositories(@Path("user") user: String): List<GithubRepo>
}

object RetrofitClient {
    private const val BASE_URL = "https://api.github.com/"

    val instance: GithubApiService by lazy {
        val retrofit = Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        retrofit.create(GithubApiService::class.java)
    }
}
