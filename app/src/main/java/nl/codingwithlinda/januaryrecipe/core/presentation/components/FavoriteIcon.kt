package nl.codingwithlinda.januaryrecipe.core.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import nl.codingwithlinda.januaryrecipe.R

@Composable
fun FavoriteIcon(
    isFavorite: Boolean = false,
    modifier: Modifier = Modifier) {

    val icon = if (isFavorite) {
        Icon(painter = painterResource(R.drawable.heart_rounded_filled), null, tint = Color.White)
    } else {
        Icon(painter = painterResource(R.drawable.heart_rounded), null, tint = Color.White)
    }

    Box(
        modifier = modifier
            .clip(CircleShape)
            .background(
            Color.Black
        )
    ) {
       icon
    }
}