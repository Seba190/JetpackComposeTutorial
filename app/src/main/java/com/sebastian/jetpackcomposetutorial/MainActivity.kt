package com.sebastian.jetpackcomposetutorial

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.PlayCircleOutline
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.sebastian.jetpackcomposetutorial.ui.theme.JetpackComposeTutorialTheme

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JetpackComposeTutorialTheme {
               Scaffold(
                   topBar = {
                       TopAppBar(title = {
                           Text(stringResource(R.string.app_name))
                       },
                           navigationIcon = {
                               IconButton(onClick = {}) {
                                   Icon(imageVector = Icons.Default.Menu,
                                   contentDescription = null)
                               }
                           },
                           actions = {
                               IconButton(onClick = {}) {
                                   Icon(
                                       imageVector = Icons.Default.Search,
                                       contentDescription = null
                                   )
                               }
                               IconButton(onClick = {}) {
                                   Icon(
                                       imageVector = Icons.Default.Share,
                                       contentDescription = null
                                   )
                               }
                           })
                   }
               )
                {
                   MediaList(modifier = Modifier.padding(it))
               }
               // Scaffold(modifier = Modifier.fillMaxSize()) {
                    /*Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )*/
                // ButtonText()
                    //MediaListItem()
                   // MediaList()
               // var (value, onValueChange) = rememberSaveable{ mutableStateOf("")} //guarda al girar la pantalla
               // StateExample(value, onValueChange)
               // }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

/*@Preview(
    showBackground = true,
    name = "Saludo a Sebastián",
    widthDp = 400,
    heightDp = 200
)
@Composable
fun GreetingPreview() {
    JetpackComposeTutorialTheme {
        Box(
            modifier = Modifier.fillMaxSize().background(Color.Green),
            contentAlignment = Alignment.Center
        ){
            Greeting("Android")
            Greeting("Sebastián", modifier = Modifier.align(Alignment.BottomEnd))
        }
    }
}*/

/*@Preview(
    showBackground = true,
    name = "Saludo a Sebastián",
    widthDp = 400,
    heightDp = 200
)
@Composable
fun GreetingPreview() {
    JetpackComposeTutorialTheme {
       Column(
           modifier = Modifier.fillMaxSize(),
           verticalArrangement = Arrangement.SpaceAround,
           horizontalAlignment = Alignment.CenterHorizontally
       ) { Greeting("Android", modifier = Modifier.background(Color.Blue))
            Greeting("Sebastián", modifier = Modifier.background(Color.Gray))
           Greeting("Sebastián", modifier = Modifier.background(Color.Cyan))
           }
    }
}*/

/*@Preview(
    showBackground = true,
    name = "Saludo a Sebastián",
    widthDp = 400,
    heightDp = 200
)
@Composable
fun GreetingPreview() {
    JetpackComposeTutorialTheme {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) { Greeting("Android", modifier = Modifier
            .background(Color.Blue)
            .weight(1f))
            Greeting("Sebastián", modifier = Modifier
                .background(Color.Gray)
                .weight(2f))
            Greeting("Sebastián", modifier = Modifier
                .weight(3f)
                .background(Color.Cyan))
        }
    }
}*/

/*@Preview(
    showBackground = true,
    name = "Saludo a Sebastián",
    widthDp = 400,
    heightDp = 200
)
@Composable
fun GreetingPreview() {
    JetpackComposeTutorialTheme {
        Row(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) { Greeting("Android", modifier = Modifier
            .background(Color.Blue)
            .weight(1f))
            Greeting("Sebastián", modifier = Modifier
                .background(Color.Gray)
                .weight(2f))
            Greeting("Sebastián", modifier = Modifier
                .weight(3f)
                .background(Color.Cyan))
        }
    }
}*/

/*@Preview
@Composable
fun MediaList(){
    LazyColumn(
        contentPadding = PaddingValues(8.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        items(getMedia()){ item ->
            MediaListItem(item)
        }
    }
}*/
/*@Preview(showBackground = true, widthDp = 400, heightDp = 400)
@Composable
fun StateExample(){
  var text = remember{ mutableStateOf("")}
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(64.dp),
        verticalArrangement = Arrangement.Center
    ) {
        TextField(value = text.value, onValueChange = {text.value = it},
            modifier = Modifier.fillMaxWidth())
        Text(text = text.value,
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.Yellow)
                .padding(8.dp))
        Button(onClick = { text.value = "" },
            modifier = Modifier.fillMaxWidth(),
            enabled = text.value.isNotEmpty()) {
            Text(text = "Clear")
        }
    }
}*/
//@Preview(showBackground = true, widthDp = 400, heightDp = 400)
@Composable
fun StateExample(value: String, onValueChange: (String) -> Unit){
   // var text by remember{ mutableStateOf("")} no guarda al girar la pantalla
    //var text by rememberSaveable{ mutableStateOf("")} //guarda al girar la pantalla
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(64.dp),
        verticalArrangement = Arrangement.Center
    ) {
        TextField(value = value, onValueChange = {onValueChange(it)},
            modifier = Modifier.fillMaxWidth())
        Text(text = value,
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.Yellow)
                .padding(8.dp))
        Button(onClick = { onValueChange("") },
            modifier = Modifier.fillMaxWidth(),
            enabled = value.isNotEmpty()) {
            Text(text = "Clear")
        }
    }
}

//@Preview
@Composable
fun MediaList(modifier: Modifier){
    LazyVerticalGrid(
        contentPadding = PaddingValues(2.dp),
       // columns = GridCells.Fixed(2)
        columns = GridCells.Adaptive(150.dp),
        modifier = modifier
        //verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        items(getMedia()){ item ->
            MediaListItem(item, Modifier.padding(2.dp))
        }
    }
}
//@Preview(showBackground = true)
@Composable
fun MediaListItem(item: MediaItem, modifier: Modifier) {
    Column(
        modifier = modifier
    ) {
        Box(
            modifier = Modifier
                .height(200.dp)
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
                modifier = Modifier.size(92.dp),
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
            .padding(16.dp)){ Text(text = item.title, style = MaterialTheme.typography.bodySmall)

        }
    }
}

/*@Preview( showBackground = true, widthDp = 200, heightDp = 100)
@Composable
fun ButtonText(){
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ){
        Text("Hello World!", modifier = Modifier
            .background(Color.Cyan)
            .border(2.dp, Color.Blue)
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .background(Color.LightGray)
            .border(2.dp, Color.Red)
            .padding(8.dp)
            )
    }
}*/

//@Preview( showBackground = true, widthDp = 400, heightDp = 200)
@Composable
fun ButtonText() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(text = stringResource(id = R.string.lorem),
            color = Color.Red,
            fontSize = 25.sp,
            fontStyle = FontStyle.Italic,
            fontWeight = FontWeight.ExtraBold,
            fontFamily = FontFamily.Cursive,
            letterSpacing = 5.sp,
            textDecoration = TextDecoration.LineThrough,
            textAlign = TextAlign.Justify,
            lineHeight = 2.em,
        maxLines = 3,
            softWrap = false,
            overflow = TextOverflow.Ellipsis,
            /*onTextLayout =*/
            style = MaterialTheme.typography.labelMedium.copy(
                shadow = Shadow(
                    offset = Offset(10f,10f),
                    blurRadius = 10f,
                    color = Color.Black.copy(alpha = 0.5f)
                )
            ))
    }
}

