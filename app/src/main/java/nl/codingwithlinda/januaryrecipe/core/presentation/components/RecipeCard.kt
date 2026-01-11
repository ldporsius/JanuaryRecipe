package nl.codingwithlinda.januaryrecipe.core.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import nl.codingwithlinda.januaryrecipe.core.domain.recipeList
import nl.codingwithlinda.januaryrecipe.core.presentation.state.RecipeAction
import nl.codingwithlinda.januaryrecipe.core.presentation.state.RecipeUi
import nl.codingwithlinda.januaryrecipe.design.ui.theme.JanuaryRecipeTheme
import nl.codingwithlinda.januaryrecipe.design.ui.theme.text_primary

@Composable
fun RecipeCard(
    recipeUi: RecipeUi,
    action: (RecipeAction) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .width(340.dp)
            .clickable {
                action(RecipeAction.SelectRecipe(recipeUi.recipe))
            }

    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1.75f)
                .clip(
                    shape = RoundedCornerShape(16.dp)
                ),
            contentAlignment = Alignment.TopEnd
        ) {
            Image(
                painter = painterResource(id = recipeUi.recipe.image),
                contentDescription = null,
                contentScale = ContentScale.FillBounds,
//                modifier = Modifier.clickable{
//                    action(RecipeAction.SelectRecipe(recipeUi.recipe.recipe))
//                } Note: at this level it seems to interfere with the click on the favorite icon
            )

            Box(
                modifier = Modifier
                    .padding(16.dp)
            ) {
                FavoriteIcon(
                    isFavorite = recipeUi.isFavorite,
                    modifier = Modifier
                        .padding(16.dp)
                        .clickable(
                            onClick = {
                                action(RecipeAction.ToggleFavorite(recipeUi.recipe.recipe))
                            }
                        )
                )
            }
        }
        Text(recipeUi.recipe.recipe.title,
            color = text_primary,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 8.dp)
        )
    }
}

@Preview
@Composable
private fun RecipeCardPreview() {
    JanuaryRecipeTheme {
        RecipeCard(
            recipeUi = RecipeUi(recipeList[0], true),
            action = {}
        )



    }
}