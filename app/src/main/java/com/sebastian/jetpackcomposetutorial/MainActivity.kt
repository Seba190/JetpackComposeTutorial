package com.sebastian.jetpackcomposetutorial

import ads_mobile_sdk.h4
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.PlayCircleOutline
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.compose.AsyncImagePainter
import coil.compose.rememberAsyncImagePainter
import coil.request.ImageRequest
import coil.transform.CircleCropTransformation
import coil.transform.RoundedCornersTransformation
import coil.transform.Transformation
import com.google.android.libraries.ads.mobile.sdk.common.Image
import com.sebastian.jetpackcomposetutorial.ui.theme.JetpackComposeTutorialTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JetpackComposeTutorialTheme {
               // Scaffold(modifier = Modifier.fillMaxSize()) {
                    /*Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )*/
                // ButtonText()
                    MediaItem()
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

@Preview(showBackground = true)
@Composable
fun MediaItem() {
    Column {
        Box(
            modifier = Modifier
                .height(200.dp)
                .fillMaxWidth(),
            contentAlignment = Alignment.Center

        ){
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data("https://picsum.photos/200/200")
                    .crossfade(true)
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
            Icon(imageVector = Icons.Default.PlayCircleOutline,
                 contentDescription = null,
                modifier = Modifier.size(92.dp),
                tint = Color.White
            )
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
            .padding(16.dp)){ Text(text = "Title 1", style = MaterialTheme.typography.bodySmall)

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

