package nl.codingwithlinda.januaryrecipe.core.presentation.recipe_list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import nl.codingwithlinda.januaryrecipe.core.data.RecipeController
import nl.codingwithlinda.januaryrecipe.core.domain.RecipeImage
import nl.codingwithlinda.januaryrecipe.core.domain.recipeList
import nl.codingwithlinda.januaryrecipe.core.presentation.state.RecipeAction
import nl.codingwithlinda.januaryrecipe.core.presentation.state.RecipeUi

class RecipeListViewmodel: ViewModel() {

    private val filtered = MutableStateFlow("")
    val isFiltered = filtered.map {
        it.isNotBlank()
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)

    val isRefreshing = MutableStateFlow(false)

    private val allRecipes = MutableStateFlow(recipeList)

    val randomOrderRecipes = combine(allRecipes, RecipeController.favoritesFlow) { recipes, favorites ->
        recipes.map {recipe ->
            RecipeUi(recipe, recipe.recipe in favorites)
        }
    }.combine(filtered) { recipes, filter ->
        recipes.filter {
            it.recipe.recipe.title.contains(filter, ignoreCase = true)
        }.sortedByDescending {
            it.isFavorite
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val selectedRecipe = MutableStateFlow<RecipeImage?>(null)


    fun handleAction(action: RecipeAction) {
        when (action) {
            RecipeAction.LoadRecipes -> {
                viewModelScope.launch {
                    isRefreshing.update { true }
                    //fake delay
                    delay(2000)

                    isRefreshing.update { false }
                    allRecipes.update {
                        it.shuffled()
                    }
                }
            }
            is RecipeAction.ToggleFavorite -> {
                RecipeController.toggleFavorite(action.recipe)
            }

            is RecipeAction.FilterRecipes -> {
                    filtered.update {
                        action.query
                    }
            }

            is RecipeAction.SelectRecipe -> {
                selectedRecipe.update {
                    action.recipe
                }
            }
            RecipeAction.Done -> {
                selectedRecipe.update {
                    null
                }
            }
        }
    }
}