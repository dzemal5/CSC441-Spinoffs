package edu.lemoyne.moviesandtv

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import edu.lemoyne.moviesandtv.ui.theme.MoviesAndTVTheme
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MoviesAndTVTheme {

                val movieViewModel: MovieTvViewModel = viewModel()
                val selectedItem = remember {
                    mutableStateOf<MovieTvItem?>(null)
                }
                val listState = rememberLazyListState()

                LaunchedEffect(Unit) {
                    movieViewModel.refresh()
                }

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    if (selectedItem.value == null) {
                        ListScreen(
                            items = movieViewModel.items.value,
                            error = movieViewModel.error.value,
                            onRefreshMovie = movieViewModel::refresh,
                            onItemClick = { item ->
                                selectedItem.value = item
                            },
                            modifier = Modifier.padding(innerPadding),
                            listState = listState
                        )
                    } else {
                        SingleItemScreen(
                            item = selectedItem.value!!,
                            onBack = {
                                selectedItem.value = null
                            },
                            modifier = Modifier.padding(innerPadding)
                        )
                    }
                }
            }
        }
    }
}



@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MoviesAndTVTheme {
        Greeting("Android")
    }
}