package nl.codingwithlinda.januaryrecipe.core.presentation.recipe_detail

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.platform.WindowInfo
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.window.core.layout.WindowSizeClass
import nl.codingwithlinda.januaryrecipe.core.domain.RecipeImage
import nl.codingwithlinda.januaryrecipe.core.domain.recipeList
import nl.codingwithlinda.januaryrecipe.design.ui.theme.JanuaryRecipeTheme

@Composable
fun RecipeDetailScreen(
    recipeImage: RecipeImage,
    onDone: () -> Unit = {},
    modifier: Modifier = Modifier) {


    val windowInfo = currentWindowAdaptiveInfo().windowSizeClass

    val heightLimit = windowInfo.isHeightAtLeastBreakpoint(WindowSizeClass.HEIGHT_DP_MEDIUM_LOWER_BOUND)

    if (heightLimit) {
        RecipeDetailVertical(
            recipeImage = recipeImage,
            onDone = onDone,
            modifier = Modifier.width(480.dp)
        )
    }
    else {
        RecipeDetailHorizontal(
            recipeImage = recipeImage,
            onDone = onDone,
            modifier = Modifier.fillMaxSize()
        )
    }

}

@Preview
@Composable
private fun RecipeDetailScreenPreview() {
    JanuaryRecipeTheme {
        RecipeDetailScreen(
            recipeImage = recipeList[0]
        )
    }
}

