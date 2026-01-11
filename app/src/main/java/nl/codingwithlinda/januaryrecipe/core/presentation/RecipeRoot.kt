package nl.codingwithlinda.januaryrecipe.core.presentation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import nl.codingwithlinda.januaryrecipe.core.presentation.components.RecipeSearchBar
import nl.codingwithlinda.januaryrecipe.core.presentation.recipe_detail.RecipeDetailScreen
import nl.codingwithlinda.januaryrecipe.core.presentation.recipe_list.RecipeList
import nl.codingwithlinda.januaryrecipe.core.presentation.recipe_list.RecipeListViewmodel
import nl.codingwithlinda.januaryrecipe.core.presentation.state.RecipeAction
import nl.codingwithlinda.januaryrecipe.design.ui.theme.outline
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.window.DialogProperties

@Composable
fun RecipeRoot() {

    val recipeListViewmodel = viewModel<RecipeListViewmodel>()

    var shouldShowPlaceHolder by remember { mutableStateOf(true)  }



        Column(
            modifier = Modifier.fillMaxSize()
                .padding(16.dp)
        ) {
            Text(
                text = "January Recipe",
                style = MaterialTheme.typography.headlineLarge,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            RecipeSearchBar(
                query = {
                    shouldShowPlaceHolder = false
                    recipeListViewmodel.handleAction(RecipeAction.FilterRecipes(it))
                },
                hidePlaceHolder = {
                    shouldShowPlaceHolder = false
                },
                showPlaceHolder = {
                    shouldShowPlaceHolder = true
                },
                shouldShowPlaceHolder = shouldShowPlaceHolder,
                modifier = Modifier.fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .padding(16.dp)
                    .border(
                        width = 1.dp,
                        color = outline,
                        shape = RoundedCornerShape(16.dp)
                    )
                    .padding(16.dp)
                    .onFocusChanged {
                        if (it.isFocused.not()) {
                            shouldShowPlaceHolder = true
                        }
                    }
                    .focusable()
            )
            PullToRefreshBox(
                isRefreshing = recipeListViewmodel.isRefreshing.collectAsStateWithLifecycle().value,
                onRefresh = {
                    shouldShowPlaceHolder = true
                    recipeListViewmodel.handleAction(RecipeAction.LoadRecipes)
                },
                modifier = Modifier.fillMaxSize(),
            ) {
            RecipeList(
                recipes = recipeListViewmodel.randomOrderRecipes.collectAsStateWithLifecycle().value,
                isFiltered = recipeListViewmodel.isFiltered.collectAsStateWithLifecycle().value,
                action = recipeListViewmodel::handleAction,
                modifier = Modifier.fillMaxSize()

            )
        }
    }

    val isSelected = recipeListViewmodel.selectedRecipe.collectAsStateWithLifecycle().value
    AnimatedVisibility(
        visible = isSelected != null,
        modifier = Modifier.fillMaxSize()
    ) {
        if (isSelected == null) return@AnimatedVisibility
        Dialog(
            onDismissRequest = {
                recipeListViewmodel.handleAction(RecipeAction.Done)
            },
            properties = DialogProperties(
                usePlatformDefaultWidth = false
            ),
        ) {
            RecipeDetailScreen(
                recipeImage = isSelected,
                onDone = {
                    recipeListViewmodel.handleAction(RecipeAction.Done)
                },
                modifier = Modifier
            )
        }
    }
}