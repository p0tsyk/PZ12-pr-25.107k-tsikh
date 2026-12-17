package com.example.pz12_pr_25107k_tsikh.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.pz12_pr_25107k_tsikh.R
import com.example.pz12_pr_25107k_tsikh.data.MovieRepository

enum class SortMode {
    TITLE, YEAR, RATING
}

/**
 * Экран каталога: поиск, сортировка, список фильмов и переход в избранное.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onMovieClick: (Int) -> Unit,
    onFavoritesClick: () -> Unit
) {
    var searchText by rememberSaveable { mutableStateOf("") }
    var sortMode by rememberSaveable { mutableStateOf(SortMode.TITLE) }

    // Состояние скролла сохраняется при повороте экрана.
    val listState = rememberSaveable(saver = LazyListState.Saver) {
        LazyListState()
    }

    val displayedMovies = remember(searchText, sortMode) {
        val filtered = MovieRepository.movies.filter { movie ->
            movie.title.contains(searchText, ignoreCase = true) ||
                movie.genre.contains(searchText, ignoreCase = true)
        }
        when (sortMode) {
            SortMode.TITLE -> filtered.sortedBy { it.title }
            SortMode.YEAR -> filtered.sortedByDescending { it.year }
            SortMode.RATING -> filtered.sortedByDescending { it.rating }
        }
    }

    val sortLabels = mapOf(
        SortMode.TITLE to stringResource(R.string.sort_title),
        SortMode.YEAR to stringResource(R.string.sort_year),
        SortMode.RATING to stringResource(R.string.sort_rating)
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.catalog_title)) },
                actions = {
                    IconButton(onClick = onFavoritesClick) {
                        Icon(
                            imageVector = Icons.Filled.Favorite,
                            contentDescription = stringResource(R.string.favorites)
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = searchText,
                onValueChange = { searchText = it },
                label = { Text(stringResource(R.string.search_label)) },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Text(
                text = stringResource(R.string.sort_header),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                SortMode.entries.forEach { mode ->
                    FilterChip(
                        selected = sortMode == mode,
                        onClick = { sortMode = mode },
                        label = { Text(sortLabels.getValue(mode)) }
                    )
                }
            }

            LazyColumn(
                state = listState,
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(items = displayedMovies, key = { it.id }) { movie ->
                    MovieCard(
                        movie = movie,
                        isFavorite = MovieRepository.isFavorite(movie.id),
                        onClick = { onMovieClick(movie.id) },
                        onFavoriteClick = { MovieRepository.toggleFavorite(movie.id) }
                    )
                }
            }
        }
    }
}
