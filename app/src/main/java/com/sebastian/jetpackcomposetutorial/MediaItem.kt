package com.sebastian.jetpackcomposetutorial

import com.sebastian.jetpackcomposetutorial.MediaItem.*

data class MediaItem (
    val id: Int,
    val title: String,
    val thumb: String,
    val type: Type
) {
  enum class Type {PHOTO, VIDEO}
}
fun getMedia() = (1..10).map{
    MediaItem(
        id = it,
        title = "Title $it",
        thumb = "https://picsum.photos/200/200",
        type = if( it % 3 == 0) Type.VIDEO else Type.PHOTO,
    )
}

