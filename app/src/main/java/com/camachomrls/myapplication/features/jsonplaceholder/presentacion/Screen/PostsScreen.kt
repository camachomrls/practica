package com.camachomrls.myapplication.features.jsonplaceholder.presentacion.Screen

import PostsViewModel
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun JPHScreen() {
    val viewModel : PostsViewModel = viewModel()
    val posts by viewModel.posts.collectAsStateWithLifecycle()

    LazyColumn(modifier = Modifier
        .fillMaxSize()) {
        items(posts){ it ->
            /*PostsCard(
                //id = it.id,
                //title = it.title,
                //body = it.body
            )*/
        }
    }
}

@Preview(showBackground = true)
@Composable
fun JPHScreenPreview() {
    JPHScreen()
}