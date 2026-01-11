package nl.codingwithlinda.januaryrecipe.core.presentation.recipe_detail

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import nl.codingwithlinda.januaryrecipe.core.domain.RecipeImage
import nl.codingwithlinda.januaryrecipe.core.domain.recipeList
import nl.codingwithlinda.januaryrecipe.design.ui.theme.JanuaryRecipeTheme

@Composable
fun RecipeDetailHorizontal(
    recipeImage: RecipeImage,
    onDone: () -> Unit,
    modifier: Modifier = Modifier) {
    Surface(
        color = MaterialTheme.colorScheme.background,
        modifier = modifier

            .clip(RoundedCornerShape(8.dp))
    ) {

        Row(
            modifier = Modifier.fillMaxSize().padding(6.dp),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Image(
                painter = painterResource(id = recipeImage.image),
                contentDescription = null,
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .fillMaxHeight()
                    .weight(1f)
                    ,
                alignment = Alignment.TopStart,
                contentScale = ContentScale.FillBounds
            )

            Column(
                modifier = modifier
                    .weight(1f)
                    .padding(start = 6.dp),
                verticalArrangement = Arrangement.Top

            ) {

                Text(
                    recipeImage.recipe.title,
                    style = MaterialTheme.typography.headlineLarge,
                    modifier = Modifier
                )

                Text(
                    recipeImage.recipe.ingredients,
                    style = MaterialTheme.typography.labelSmall,
                    fontStyle = FontStyle.Italic,
                    modifier = Modifier.padding(top = 8.dp)
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    recipeImage.recipe.description,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(top = 8.dp)
                )

                Spacer(modifier = Modifier.weight(1f))

                OutlinedButton(
                    onClick = { onDone() },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("Done", style = MaterialTheme.typography.labelLarge)
                }
            }
        }
    }
}

@Preview(device = "spec:parent=pixel_5,orientation=landscape")
@Composable
private fun RecipeDetailHorizontalPreview() {
    JanuaryRecipeTheme {
        RecipeDetailHorizontal(
            recipeImage = recipeList[0],
            onDone = {}
        )
    }
}