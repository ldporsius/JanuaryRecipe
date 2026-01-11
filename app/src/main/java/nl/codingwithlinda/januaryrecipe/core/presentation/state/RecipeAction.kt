package nl.codingwithlinda.januaryrecipe.core.presentation.state

import nl.codingwithlinda.januaryrecipe.core.domain.Recipe
import nl.codingwithlinda.januaryrecipe.core.domain.RecipeImage

sealed interface RecipeAction {
    data object LoadRecipes : RecipeAction
    data class ToggleFavorite(val recipe: Recipe) : RecipeAction
    data class FilterRecipes(val query: String) : RecipeAction
    data class SelectRecipe(val recipe: RecipeImage) : RecipeAction
    data object Done : RecipeAction

}