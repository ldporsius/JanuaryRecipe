package nl.codingwithlinda.januaryrecipe

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import nl.codingwithlinda.januaryrecipe.core.data.RecipeController
import nl.codingwithlinda.januaryrecipe.core.presentation.RecipeRoot
import nl.codingwithlinda.januaryrecipe.design.ui.theme.JanuaryRecipeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            val snackbarHostState = remember { SnackbarHostState() }

            val scope = rememberCoroutineScope()
            LaunchedEffect(Unit) {
                RecipeController.addedFavorite.receiveAsFlow().collect {
                   scope.launch {
                       snackbarHostState.currentSnackbarData?.dismiss()
                       it?.also {
                           snackbarHostState.showSnackbar(
                               message = "$it added to favorites",
                               duration = SnackbarDuration.Short
                           )
                       }
                   }
                }
            }
            JanuaryRecipeTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    snackbarHost = {
                        SnackbarHost(
                            hostState =snackbarHostState,
                        )
                    }
                ) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {
                        RecipeRoot()
                    }
                }
            }
        }
    }
}


