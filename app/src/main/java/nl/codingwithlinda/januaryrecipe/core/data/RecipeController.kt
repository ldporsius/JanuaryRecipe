package nl.codingwithlinda.januaryrecipe.core.data

import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import nl.codingwithlinda.januaryrecipe.core.domain.Recipe
import nl.codingwithlinda.januaryrecipe.core.domain.recipeList

object RecipeController {

   private val favorites = MutableStateFlow<List<Recipe>>(emptyList())
    val favoritesFlow = favorites.asStateFlow()

    val addedFavorite = Channel<String?>()

    fun toggleFavorite(recipe: Recipe) {
        val currentFavorites = favorites.value.toMutableList()

        if (currentFavorites.contains(recipe)) {
            currentFavorites.remove(recipe)
            //side effect to trigger snackbar
            addedFavorite.trySend(null)
        } else {
            currentFavorites.add(recipe)
            //side effect to trigger snackbar
            addedFavorite.trySend(recipe.title)
        }

        favorites.update {
            currentFavorites.toList()
        }
    }

}