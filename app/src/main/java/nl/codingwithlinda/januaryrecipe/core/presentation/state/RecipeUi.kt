package nl.codingwithlinda.januaryrecipe.core.presentation.state

import nl.codingwithlinda.januaryrecipe.core.domain.Recipe
import nl.codingwithlinda.januaryrecipe.core.domain.RecipeImage

data class RecipeUi(
    val recipe: RecipeImage,
    val isFavorite: Boolean
)
