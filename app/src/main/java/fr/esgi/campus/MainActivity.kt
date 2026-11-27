package fr.esgi.campus

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewFontScale
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import androidx.compose.ui.unit.dp
import fr.esgi.campus.ui.theme.Dumage4esgiTheme

private const val TAG = "CampusEvents"

data class Event(
    val title: String,
    val category: String,
    val location: String? = null,
    val description: String = "",
    val capacity: Int = 0
)

val sampleEvents: List<Event> = listOf(
    Event(
        title = "Conférence Kotlin",
        category = "TECH",
        location = "Salle 204",
        description = "Un tour d'horizon des nouveautés du langage Kotlin et de l'écosystème Compose.",
        capacity = 12
    ),
    Event(
        title = "Concert de Jazz",
        category = "Musique",
        location = null,
        description = "Une soirée jazz avec le groupe étudiant du campus.",
        capacity = 1
    ),
    Event(
        title = "Tournoi de basket inter-promos",
        category = "Sport",
        location = "Terrain couvert",
        description = "Les équipes de chaque promo s'affrontent pour la coupe du campus.",
        capacity = 0
    ),
    Event(
        title = "Atelier CV et LinkedIn",
        category = "Carrière",
        location = "Salle 101",
        description = "Un atelier pratique pour préparer sa recherche de stage ou d'alternance.",
        capacity = 25
    ),
    Event(
        title = "Exposition des projets de fin d'année",
        category = "Exposition",
        location = "Hall principal",
        description = "Venez découvrir les projets réalisés par les étudiants durant l'année.",
        capacity = 50
    )
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Dumage4esgiTheme {
                EventListScreen(events = sampleEvents)
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = stringResource(R.string.hello_greeting, name),
        modifier = modifier
    )
}


@Composable
fun EventHeader(
    title: String = "Titre par defaut",
    category: String = "pipicacaboudin",
    location: String = "Lieu a definir"
) {
    Column {
        Text(text = title)
        Text(text = category)
        Text(text = location)
    }
}
@Preview(showBackground = true)
@Composable
fun EventHeaderPreview() {
    EventHeader(
        title = "Concert de Jazz",
        category = "Musique"
    )
}

@Composable
fun EventCard(
    event: Event,
    isFavorite: Boolean,
    onClick: () -> Unit,
    onBook: () -> Unit,
    onFavoriteClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onClick,
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = event.title,
                    modifier = Modifier.weight(1f),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(text = event.category)
            }
            Text(text = event.location ?: stringResource(R.string.location_unknown))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = onBook,
                    enabled = event.capacity > 0
                ) {
                    Text(stringResource(R.string.action_book))
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    TextButton(onClick = onFavoriteClick) {
                        Text(
                            if (isFavorite) {
                                stringResource(R.string.favorite_on)
                            } else {
                                stringResource(R.string.favorite_off)
                            }
                        )
                    }
                    TextButton(onClick = onClick) {
                        Text(stringResource(R.string.action_view) + " →")
                    }
                }
            }
        }
    }
}

@PreviewLightDark
@PreviewFontScale
@PreviewScreenSizes
@Composable
fun EventCardLongTitlePreview() {
    Dumage4esgiTheme {
        EventCard(
            event = Event(
                title = "Conférence internationale sur les nouvelles technologies de l'intelligence artificielle appliquée à la recherche",
                category = "TECH",
                location = "Salle 204",
                capacity = 5
            ),
            isFavorite = false,
            onClick = {},
            onBook = {},
            onFavoriteClick = {}
        )
    }
}

@PreviewLightDark
@PreviewFontScale
@PreviewScreenSizes
@Composable
fun EventCardNoLocationPreview() {
    Dumage4esgiTheme {
        EventCard(
            event = Event(
                title = "Conférence Kotlin",
                category = "TECH",
                location = null,
                capacity = 5
            ),
            isFavorite = true,
            onClick = {},
            onBook = {},
            onFavoriteClick = {}
        )
    }
}

@PreviewLightDark
@PreviewFontScale
@PreviewScreenSizes
@Composable
fun EventCardFullPreview() {
    Dumage4esgiTheme {
        EventCard(
            event = Event(
                title = "Tournoi de basket inter-promos",
                category = "Sport",
                location = "Terrain couvert",
                capacity = 0
            ),
            isFavorite = false,
            onClick = {},
            onBook = {},
            onFavoriteClick = {}
        )
    }
}

@Composable
fun EventDetailScreen(
    event: Event,
    onBook: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Image(
            painter = painterResource(R.drawable.event_banner),
            contentDescription = stringResource(R.string.event_banner_description),
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp),
            contentScale = ContentScale.Crop
        )
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = event.title,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            Text(text = event.location ?: stringResource(R.string.location_unknown))
            Text(
                text = pluralStringResource(
                    R.plurals.seats_available,
                    event.capacity,
                    event.capacity
                )
            )
            Text(text = event.description)
            Button(
                onClick = onBook,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(stringResource(R.string.action_book))
            }
        }
    }
}

@PreviewLightDark
@PreviewFontScale
@PreviewScreenSizes
@Composable
fun EventDetailScreenPreview() {
    Dumage4esgiTheme {
        EventDetailScreen(
            event = sampleEvents.first(),
            onBook = {}
        )
    }
}

@PreviewLightDark
@PreviewFontScale
@PreviewScreenSizes
@Composable
fun EventDetailScreenNoSeatsPreview() {
    Dumage4esgiTheme {
        EventDetailScreen(
            event = sampleEvents[2],
            onBook = {}
        )
    }
}

@Composable
fun SearchField(
    state: MutableState<String>,
    modifier: Modifier = Modifier
) {
    TextField(
        value = state.value,
        onValueChange = { state.value = it },
        modifier = modifier,
        singleLine = true,
        label = { Text(stringResource(R.string.search_label)) },
        trailingIcon = {
            if (state.value.isNotEmpty()) {
                TextButton(onClick = { state.value = "" }) {
                    Text(stringResource(R.string.search_clear))
                }
            }
        }
    )
}

@Composable
fun CategoryRow(
    categories: List<String>,
    selected: String?,
    onCategorySelect: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(categories) { category ->
            FilterChip(
                selected = category == selected,
                onClick = { onCategorySelect(category) },
                label = { Text(category) }
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EventListScreen(
    events: List<Event>,
    modifier: Modifier = Modifier
) {
    val searchQuery = rememberSaveable { mutableStateOf("") }
    var selectedCategory by rememberSaveable { mutableStateOf<String?>(null) }
    var favoriteTitles by rememberSaveable { mutableStateOf(setOf<String>()) }

    val categories = remember(events) { events.map { it.category }.distinct() }
    val filteredEvents = events.filter { event ->
        (selectedCategory == null || event.category == selectedCategory) &&
            event.title.contains(searchQuery.value, ignoreCase = true)
    }

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(title = { Text(stringResource(R.string.app_name_campus)) })
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
        ) {
            SearchField(
                state = searchQuery,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp)
            )
            Text(
                text = pluralStringResource(
                    R.plurals.search_results,
                    filteredEvents.size,
                    filteredEvents.size
                ),
                style = MaterialTheme.typography.bodySmall
            )
            CategoryRow(
                categories = categories,
                selected = selectedCategory,
                onCategorySelect = { category ->
                    selectedCategory = if (selectedCategory == category) null else category
                },
                modifier = Modifier.padding(vertical = 8.dp)
            )
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(vertical = 16.dp)
            ) {
                item {
                    Text(
                        text = stringResource(R.string.favorites_count, favoriteTitles.size),
                        fontWeight = FontWeight.Bold
                    )
                }
                items(filteredEvents, key = { it.title }) { event ->
                    EventCard(
                        event = event,
                        isFavorite = event.title in favoriteTitles,
                        onClick = { Log.d(TAG, "Carte cliquée : ${event.title}") },
                        onBook = { Log.d(TAG, "Réservation demandée : ${event.title}") },
                        onFavoriteClick = {
                            favoriteTitles = if (event.title in favoriteTitles) {
                                favoriteTitles - event.title
                            } else {
                                favoriteTitles + event.title
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    }
}

@PreviewLightDark
@Composable
fun EventListScreenPreview() {
    Dumage4esgiTheme {
        EventListScreen(events = sampleEvents)
    }
}

