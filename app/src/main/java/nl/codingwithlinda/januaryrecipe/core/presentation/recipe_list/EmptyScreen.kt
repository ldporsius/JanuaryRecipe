package nl.codingwithlinda.januaryrecipe.core.presentation.recipe_list

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign

@Composable
fun EmptyScreen(modifier: Modifier = Modifier) {
    Text("No recipes match your search",
        style = MaterialTheme.typography.headlineLarge,
        modifier = modifier,
        textAlign = TextAlign.Center
        )
}