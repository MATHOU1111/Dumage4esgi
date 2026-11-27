package fr.esgi.campus

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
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

data class Event(
    val title: String,
    val category: String,
    val location: String? = null,
    val description: String = "",
    val seatsAvailable: Int = 0
)

val sampleEvents: List<Event> = listOf(
    Event(
        title = "Conférence Kotlin",
        category = "TECH",
        location = "Salle 204",
        description = "Un tour d'horizon des nouveautés du langage Kotlin et de l'écosystème Compose.",
        seatsAvailable = 12
    ),
    Event(
        title = "Concert de Jazz",
        category = "Musique",
        location = "Amphithéâtre A",
        description = "Une soirée jazz avec le groupe étudiant du campus.",
        seatsAvailable = 1
    ),
    Event(
        title = "Tournoi de basket inter-promos",
        category = "Sport",
        location = null,
        description = "Les équipes de chaque promo s'affrontent pour la coupe du campus.",
        seatsAvailable = 0
    ),
    Event(
        title = "Atelier CV et LinkedIn",
        category = "Carrière",
        location = "Salle 101",
        description = "Un atelier pratique pour préparer sa recherche de stage ou d'alternance.",
        seatsAvailable = 25
    ),
    Event(
        title = "Exposition des projets de fin d'année",
        category = "Exposition",
        location = "Hall principal",
        description = "Venez découvrir les projets réalisés par les étudiants durant l'année.",
        seatsAvailable = 50
    )
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Dumage4esgiTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Greeting(name = "Android")
                        Text(
                            text = stringResource(R.string.event_of_the_day),
                            fontWeight = FontWeight.Bold
                        )
                        EventCard(
                            event = sampleEvents.first(),
                            onClick = {},
                            modifier = Modifier.fillMaxWidth()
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
    onClick: () -> Unit,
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
            TextButton(
                onClick = onClick,
                modifier = Modifier.align(Alignment.End)
            ) {
                Text(stringResource(R.string.action_view) + " →")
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
                location = "Salle 204"
            ),
            onClick = {}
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
                location = null
            ),
            onClick = {}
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
                    event.seatsAvailable,
                    event.seatsAvailable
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

