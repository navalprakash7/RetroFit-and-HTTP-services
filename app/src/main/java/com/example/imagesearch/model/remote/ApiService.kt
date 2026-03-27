package com.example.imagesearch.model.remote

import com.example.imagesearch.model.dtos.Comment
import com.example.imagesearch.model.dtos.PosResponseItem
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

// Interface that defines API endpoints
interface ApiService {

    // Fetch all posts
    @GET("posts")
    suspend fun get(): List<PosResponseItem>

    // Create a new post
    @POST("posts")
    suspend fun post(@Body post: PosResponseItem): PosResponseItem

    // Replace the whole post
    @PUT("posts/{id}")
    suspend fun put(@Body post: PosResponseItem, @Path("id") id: Int): PosResponseItem

    // Update specific fields of a post
    @PATCH("posts/{id}")
    suspend fun patch(@Body post: Map<String, String>, @Path("id") id: Int): PosResponseItem

    // Delete post
    @DELETE("posts/{id}")
    suspend fun delete(@Path("id") id: Int): Response<Void>

    //A Query parameter is used to filter or request specific data from the server.
    @GET("comments")
    suspend fun getComments(@Query("postId") id:Int): List<Comment>
}