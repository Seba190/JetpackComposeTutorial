package com.sebastian.jetpackcomposetutorial.ui.screens.main

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayCircleOutline
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CardElevation
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import coil.annotation.ExperimentalCoilApi
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.sebastian.jetpackcomposetutorial.R
import com.sebastian.jetpackcomposetutorial.model.MediaItem
import com.sebastian.jetpackcomposetutorial.model.getMedia

//@Preview
@Composable
fun MediaList(modifier: Modifier, navController: NavHostController){
    LazyVerticalGrid(
        contentPadding = PaddingValues(dimensionResource(R.dimen.padding_xsmall)),
        // columns = GridCells.Fixed(2)
        columns = GridCells.Adaptive(dimensionResource(R.dimen.cell_min_wedith)),
        modifier = modifier
        //verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        items(getMedia()){ item ->
            MediaListItem(item,navController, Modifier.padding(dimensionResource(R.dimen.padding_xsmall)))
        }
    }
}
//@Preview(showBackground = true)
@Composable
fun MediaListItem(item: MediaItem, navController: NavHostController, modifier: Modifier) {
    Card(
        modifier = modifier.clickable { navController.navigate("detail/${item.id}") },
        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp,
            pressedElevation = 8.dp,
            focusedElevation = 8.dp,
            hoveredElevation = 6.dp,
            disabledElevation = 0.dp
        ),
        border = BorderStroke(1.dp, Color.LightGray),
        colors = CardDefaults.cardColors(
            containerColor = Color.Blue,           // Color de fondo
            contentColor = Color.White             // Color del contenido (texto, etc.)
        )


    )
    /*Column(
        modifier = modifier.clickable { navController.navigate("detail/${item.id}") }
    )*/ {
        Box(
            modifier = Modifier
                .height(dimensionResource(R.dimen.cell_thumb_height))
                .fillMaxWidth(),
            contentAlignment = Alignment.Center

        ){
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(item.thumb)
                    .crossfade(2000)
                    /* .transformations(
                         CircleCropTransformation(),
                         RoundedCornersTransformation(10f)
                     )*/
                    // .transformations(CircleCropTransformation())
                    .build(),
                // model = "https://picsum.photos/300/300", // URL de ejemplo
                contentDescription = "Imagen aleatoria",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
            /*Icon(
                painter = painterResource(id = R.drawable.ic_launcher_foreground),
                    contentDescription = null
            )*/
            if(item.type == MediaItem.Type.VIDEO){
                Icon(imageVector = Icons.Default.PlayCircleOutline,
                    contentDescription = null,
                    modifier = Modifier.size(dimensionResource(R.dimen.cell_play_icon_size)),
                    tint = Color.White
                )}
            //Image(painter = rememberAsyncImagePainter(model ="https://upload.wikimedia.org/wikipedia/commons/thumb/d/dd/Full_Moon_Luc_Viatour.jpg/330px-Full_Moon_Luc_Viatour.jpg" ),
            //   contentDescription = "Descripción de la imagen")
            /* AsyncImage(
                 model = "https://upload.wikimedia.org/wikipedia/commons/thumb/d/dd/Full_Moon_Luc_Viatour.jpg/330px-Full_Moon_Luc_Viatour.jpg",
                 contentDescription = "Persona desde Unsplash",
                 modifier = Modifier
                     .size(200.dp)
                     .clip(RoundedCornerShape(8.dp)),
                 contentScale = ContentScale.Crop
             )*/



        }
        Box(contentAlignment = Alignment.Center,
            modifier = Modifier.fillMaxWidth()
                .background(MaterialTheme.colorScheme.secondary)
                .padding(dimensionResource(R.dimen.padding_medium))){ Text(text = item.title, style = MaterialTheme.typography.bodySmall)

        }
    }
}

/*@Preview
@Composable
@ExperimentalFoundationApi
@ExperimentalCoilApi
fun MediaListPreview(){
    MediaList(
        modifier = Modifier.fillMaxSize(),
    )
}*/