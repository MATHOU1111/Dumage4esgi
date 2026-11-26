package fr.esgi.campus

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import fr.esgi.campus.ui.theme.Dumage4esgiTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Dumage4esgiTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(name = "Android")
                    EventHeader("Evenement!", "Musique")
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

