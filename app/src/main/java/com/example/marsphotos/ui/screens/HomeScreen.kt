package com.example.marsphotos.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.marsphotos.R
import com.example.marsphotos.network.MarsPhoto

@Composable
fun HomeScreen(marsUiState: MarsUiState, retryAction: () -> Unit,
               modifier: Modifier = Modifier, contentPadding: PaddingValues = PaddingValues()) {
    when (marsUiState) {
        MarsUiState.Loading -> Box(modifier.fillMaxSize().padding(contentPadding), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
        MarsUiState.Error -> Column(modifier.fillMaxSize().padding(contentPadding),
            verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
            Text("Не удалось загрузить фотографии. Проверьте интернет.")
            Button(onClick = retryAction) { Text("Повторить") }
        }
        is MarsUiState.Success -> PhotosGridScreen(marsUiState.photos, modifier, contentPadding)
    }
}

@Composable
fun PhotosGridScreen(photos: List<MarsPhoto>, modifier: Modifier = Modifier,
                     contentPadding: PaddingValues = PaddingValues()) {
    if (photos.isEmpty()) {
        Box(modifier.fillMaxSize().padding(contentPadding), contentAlignment = Alignment.Center) { Text("Нет фотографий") }
    } else LazyVerticalGrid(columns = GridCells.Adaptive(150.dp), modifier = modifier,
        contentPadding = contentPadding) {
        items(photos, key = { it.id }) { photo ->
            MarsPhotoCard(photo, Modifier.padding(4.dp).fillMaxWidth().aspectRatio(1.5f))
        }
    }
}

@Composable
fun MarsPhotoCard(photo: MarsPhoto, modifier: Modifier = Modifier) {
    Card(modifier, elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)) {
        AsyncImage(model = ImageRequest.Builder(LocalContext.current).data(photo.imgSrc).crossfade(true).build(),
            contentDescription = "Фото Марса " + photo.id,
            placeholder = painterResource(R.drawable.loading_img),
            error = painterResource(R.drawable.ic_broken_image),
            contentScale = ContentScale.Crop, modifier = Modifier.fillMaxSize())
    }
}
