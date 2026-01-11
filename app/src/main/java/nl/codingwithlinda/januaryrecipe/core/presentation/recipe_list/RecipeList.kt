package nl.codingwithlinda.januaryrecipe.core.presentation.recipe_list

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import nl.codingwithlinda.januaryrecipe.core.presentation.components.RecipeCard
import nl.codingwithlinda.januaryrecipe.core.presentation.state.RecipeAction
import nl.codingwithlinda.januaryrecipe.core.presentation.state.RecipeUi

@Composable
fun RecipeList(
    recipes: List<RecipeUi>,
    isFiltered: Boolean,
    action: (RecipeAction) -> Unit,
    modifier: Modifier = Modifier) {

    LazyVerticalGrid(
        columns = GridCells.Adaptive(minSize = 300.dp),
        horizontalArrangement = Arrangement.spacedBy(24.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp),
        contentPadding = PaddingValues(vertical = 16.dp),
        modifier = modifier
    ){

        if (recipes.isEmpty() && isFiltered) {
            item {
                EmptyScreen(
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
        items(recipes){rui->
            RecipeCard(
                recipeUi = rui,
                action = {
                    action(it)
                },
                modifier = Modifier
            )

        }
    }
}