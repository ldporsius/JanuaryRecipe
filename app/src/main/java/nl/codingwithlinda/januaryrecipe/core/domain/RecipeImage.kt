package nl.codingwithlinda.januaryrecipe.core.domain

import nl.codingwithlinda.januaryrecipe.R

val recipeImageMap = mapOf<Recipe, Int>(
    Recipe.APPLE_CINNAMON_BREW to R.drawable.apple_cinnamon_brew,
    Recipe.BAKED_APPLE_CRISP to R.drawable.baked_apple_crisp,
    Recipe.CINNAMON_SWIRL_ROLLS to R.drawable.cinnamon_swirl_rolls,
    Recipe.CREAMY_MUSHROOM_SOUP to R.drawable.creamy_mushroom_soup,
    Recipe.GINGER_HONEY_TEA to R.drawable.ginger_honey_tea,
    Recipe.HOT_SPICED_COCOA to R.drawable.hot_spiced_cocoa,
    Recipe.POTATO_LEEK_COMFORT_SOUP to R.drawable.potato_leek_comfort_soup,
    Recipe.SPICED_LENTIL_SOUP to R.drawable.spiced_lentil_soup,
    Recipe.WARM_BANANA_OAT_MUFFINS to R.drawable.warm_banana_oat_muffins,
    Recipe.WINTER_VEGETABLE_STEW to R.drawable.winter_vegetable_soup,
)
val recipeList = listOf<RecipeImage>(
    RecipeImage(Recipe.APPLE_CINNAMON_BREW, R.drawable.apple_cinnamon_brew),
    RecipeImage(Recipe.BAKED_APPLE_CRISP, R.drawable.baked_apple_crisp),
    RecipeImage(Recipe.CINNAMON_SWIRL_ROLLS, R.drawable.cinnamon_swirl_rolls),
    RecipeImage(Recipe.CREAMY_MUSHROOM_SOUP, R.drawable.creamy_mushroom_soup),
    RecipeImage(Recipe.GINGER_HONEY_TEA, R.drawable.ginger_honey_tea),
    RecipeImage(Recipe.HOT_SPICED_COCOA, R.drawable.hot_spiced_cocoa),
    RecipeImage(Recipe.POTATO_LEEK_COMFORT_SOUP, R.drawable.potato_leek_comfort_soup),
    RecipeImage(Recipe.SPICED_LENTIL_SOUP, R.drawable.spiced_lentil_soup),
    RecipeImage(Recipe.WARM_BANANA_OAT_MUFFINS, R.drawable.warm_banana_oat_muffins),
    RecipeImage(Recipe.WINTER_VEGETABLE_STEW, R.drawable.winter_vegetable_soup),
)
data class RecipeImage(
    val recipe: Recipe,
    val image: Int
)

