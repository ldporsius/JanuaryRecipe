package nl.codingwithlinda.januaryrecipe.core.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.FocusInteraction
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.PressInteraction
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import nl.codingwithlinda.januaryrecipe.R
import nl.codingwithlinda.januaryrecipe.design.ui.theme.JanuaryRecipeTheme
import nl.codingwithlinda.januaryrecipe.design.ui.theme.bg
import nl.codingwithlinda.januaryrecipe.design.ui.theme.outline


@Composable
fun PlaceHolder(modifier: Modifier = Modifier) {
    val placeholder = "Search for recipes"
    Row(
        modifier = Modifier.fillMaxWidth()
        ,
        horizontalArrangement = Arrangement.spacedBy(8.dp, alignment = Alignment.CenterHorizontally),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(painter = painterResource(R.drawable.search), null, modifier = Modifier.size(16.dp))
        Text(placeholder, style = MaterialTheme.typography.labelMedium)

    }
}

@Composable
fun RecipeSearchBar(
    query: (String) -> Unit,
    shouldShowPlaceHolder: Boolean = true,
    hidePlaceHolder: () -> Unit = {},
    showPlaceHolder: () -> Unit = {},
    modifier: Modifier = Modifier) {

    var searchText by rememberSaveable {  mutableStateOf("") }
    val interactionSource = remember { MutableInteractionSource() }
    val softKeyboard = LocalSoftwareKeyboardController.current

    LaunchedEffect(interactionSource) {
        interactionSource.interactions.collect {
            println("Interaction: $it")
            when(it){
                is PressInteraction.Press -> {
                    println("pressed")
                    hidePlaceHolder()
                }
                is FocusInteraction.Unfocus ->{
                    println("unfocused")
                    showPlaceHolder()
                }
            }
        }
    }

        OutlinedTextField(
            value = searchText,
            onValueChange = {
                searchText = it
                query(it)
            },
            placeholder = {
               if(shouldShowPlaceHolder){
                   PlaceHolder()
               }
            },
            interactionSource = interactionSource,
            keyboardOptions = KeyboardOptions(
                imeAction = ImeAction.Done
            ),
            keyboardActions = KeyboardActions(
                onDone = {
                    showPlaceHolder()
                    softKeyboard?.hide()
                }
            ),
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            bg,
                            outline.copy(alpha = 0.3f)
                        )
                    ),
                    shape = RoundedCornerShape(16.dp)
                )
                .onFocusChanged{
                 println("focus on searchbar: $it")
                },
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = outline,
                focusedBorderColor = outline
            ),
            shape = RoundedCornerShape(16.dp),

        )
}

@Preview
@Composable
private fun RecipeSearchBarPreview() {
    JanuaryRecipeTheme {
        RecipeSearchBar(
            query = {"potato"},
        )

    }
}