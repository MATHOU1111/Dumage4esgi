package fr.esgi.campus

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.dp
import fr.esgi.campus.ui.theme.Dumage4esgiTheme

data class Event(
    val title: String,
    val category: String,
    val location: String? = null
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
                            text = "Évènement à la une",
                            fontWeight = FontWeight.Bold
                        )
                        EventCard(
                            event = Event(
                                title = "Conférence Kotlin",
                                category = "TECH",
                                location = "Salle 204"
                            ),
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
        text = "Hello $name!",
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
            Text(text = event.location ?: "Lieu à confirmer")
            TextButton(
                onClick = onClick,
                modifier = Modifier.align(Alignment.End)
            ) {
                Text("Voir →")
            }
        }
    }
}

@Preview(showBackground = true)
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

@Preview(showBackground = true)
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

