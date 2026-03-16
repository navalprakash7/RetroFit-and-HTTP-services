package com.example.imagesearch.view

import android.content.ContentValues.TAG
import android.util.Log
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.imagesearch.model.PosResponseItem
import com.example.imagesearch.network.ApiService
import com.example.imagesearch.network.RetrofitInstance
import retrofit2.http.QueryMap


private val apiService: ApiService by lazy {
    RetrofitInstance.getApiServices()
}

@Composable
fun MainScreen() {
    var posts by remember { mutableStateOf<List<PosResponseItem>>(emptyList()) }

    LazyColumn(
        modifier = Modifier.Companion
            .fillMaxSize()
            .padding(10.dp)
    ) {
        items(posts) { post ->

            Card(
                modifier = Modifier.Companion.padding(8.dp)
            ) {
                Text(
                    text = post.userId.toString(),
                    modifier = Modifier.Companion.padding(16.dp)
                )
                Text(text = post.title, modifier = Modifier.Companion.padding(16.dp))
                Text(text = post.body, modifier = Modifier.Companion.padding(16.dp))
            }

        }

    }

    //Api services
    LaunchedEffect(Unit) {
        //For fetching posts
        posts = apiService.get()

        //for uploading new post and return it in logs
        val response = apiService.post(
            PosResponseItem(
                body = "body of post service",
                title = "Retrofit post",
                id = 1,
                userId = 1
            )
        )
        Log.d("POST TAG", "onCreate $response")

        //for updating entire posts and return it in logs
        val response2 = apiService.put(
            PosResponseItem(
                body = "body of put service",
                title = "Retrofit put",
                id = 1,
                userId = 1
            ),1
        )
        Log.d("PUT TAG", "onCreate $response2")

        //for updating specific posts elements and return it in logs
        val response3 = apiService.patch(mapOf("body" to "This is new body"),1)
        Log.d("PATCH TAG", "onCreate $response3")

        //for deleting posts and return it in logs, if log show 200 code then it successfully deleted the data
        val response4 = apiService.delete(1)
        Log.d("DEL TAG", "onCreate ${response4.code()}")

        //For fetching specific posts
        val response5 = apiService.getComments(1)
        Log.d("COMMENTS TAG", "onCreate $response5")

        // If you have multiple queries (parameters) and want to fetch multiple filtered data, then you can use @QueryMap with a Map.

    }
}
