package com.example.composeroadmap

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.composeroadmap.ui.theme.ComposeRoadmapTheme
import com.example.composeroadmap.ui.theme.Track
import com.example.composeroadmap.ui.theme.sampleTrack
import com.example.composeroadmap.ui.theme.sampleTracks
import com.example.composeroadmap.ui.theme.toTimeString


// ---------- Block 1: showing a list with forEach ----------
@Composable
fun SimpleTrackList(tracks: List<Track>, modifier: Modifier = Modifier) {
    Column(modifier) {
        tracks.forEach {
            Text("${it.title} - ${it.artist}")
        }
        Spacer(modifier.height(16.dp))

        //Show only M83 tracks (use filter before forEach).
        tracks.filter { it.artist == "M83" }.forEach {
            Text("${it.title} - ${it.artist}")
        }
        Spacer(modifier.height(16.dp))

        //Show a number before each title (1. Midnight City). Hint: forEachIndexed { index, track -> ... }.
        tracks.forEachIndexed { index, track ->
            Text("${index + 1}. ${track.title} - ${track.artist}")
        }

        Spacer(modifier.height(16.dp))
        //Under the list, add one more Text showing the total duration, using sumOf and toTimeString().
        Text("Total duration: ${tracks.sumOf { it.durationSec }.toTimeString()}")


    }
}

@Preview(showBackground = true)
@Composable
private fun SimpleTrackListPreview() {
    ComposeRoadmapTheme {
        SimpleTrackList(sampleTracks, Modifier.padding(16.dp))
    }
}


// Block 2

@Composable
fun TextFieldStep1() {
    TextField(
        value = "Hello",
        onValueChange = { }
    )
}

@Preview(showBackground = true)
@Composable
private fun TextFieldStep1Preview() {
    ComposeRoadmapTheme { TextFieldStep1() }
}

@Composable
fun TextField() {
    var text by remember { mutableStateOf("") }

    Column(Modifier.padding(16.dp)) {
        Column {
            TextField(value = text, onValueChange = { text = it }, label = { Text("Name") })
            Text("You typed: $text")
            Text("Length: ${text.length}")
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun TextFieldPreview() {
    ComposeRoadmapTheme {
        TextField()
    }
}

//Block 3: Slots : A slot is a parameter that accepts UI instead of plain data.

@Composable
fun TitledSection(
    title: String,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    Column(modifier) {
        Text(title, style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(8.dp))
        content()
    }
}

@Preview(showBackground = true)
@Composable
private fun TitledSectionPreview() {
    ComposeRoadmapTheme {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            TitledSection("Favorites") {
                Text("Midnight City")
                Text("Intro")
            }
            TitledSection("Controls") {
                Row {
                    Icon(Icons.Default.PlayArrow, contentDescription = "Play")
                    Icon(Icons.Default.SkipNext, contentDescription = "Next")
                }
            }
        }
    }
}

//Slots can be optional:
@Composable
fun SongCard(
    title: String,
    trailing: @Composable (() -> Unit)? = null
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(title, Modifier.weight(1f))
        trailing?.invoke()
    }
}

@Preview(showBackground = true)
@Composable
fun SongCardPreview() {
    Column {
        SongCard("Intro")                                   // no trailing
        SongCard("Intro") {                                 // with trailing icon
            Icon(Icons.Default.Favorite, contentDescription = "Like")
        }
    }
}


/*Block 4: Build TrackRow
┌────────────────────────────────────────┐
│ ┌──────┐  Midnight City           4:03  │
│ │  ♪   │  M83                      ♡    │
│ └──────┘                                │
└──────────────────────────────────────── ┘
 */
@Composable
fun TrackRow(
    track: Track,
    modifier: Modifier = Modifier,
    trailing: @Composable (() -> Unit)? = null
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(MaterialTheme.colorScheme.primaryContainer),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                Icons.Default.MusicNote,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onPrimaryContainer
            )
        }
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(
                track.title,
                style = MaterialTheme.typography.titleMedium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                track.artist,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                track.album, style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
        Text(
            track.durationSec.toTimeString(),
            style = MaterialTheme.typography.labelMedium
        )
        trailing?.invoke()
    }
}

@Preview(showBackground = true)
@Composable
private fun TrackRowPreview() {
    ComposeRoadmapTheme {
        (TrackRow(
            sampleTrack
                .copy(title = "A very very long song title that cannot possibly fit on one line")
        ))
    }
}

@Preview(showBackground = true)
@Composable
private fun TrackRowWithButtonPreview() {
    ComposeRoadmapTheme {
        TrackRow(sampleTrack) {
            IconButton(onClick = { }) {
                Icon(Icons.Default.FavoriteBorder, contentDescription = "Like")
            }
        }
    }
}

/*Block 5: Track List Screen
┌──────────────────────────┐
│ My Tracks                │  ← top bar
├──────────────────────────┤
│ ♪  Midnight City    4:03 │
│ ♪  Intro            2:07 │
│ ♪  Reunion          3:55 │
│ ♪  Islands          2:42 │
│                          │
│ 4 songs · 12:47          │  ← summary
└──────────────────────────┘
 */

@Composable
fun TrackListContent(tracks: List<Track>, modifier: Modifier = Modifier) {
    Column(modifier.verticalScroll(rememberScrollState())) {
        tracks.sortedBy { it.title }.forEach { track ->
            TrackRow(track) {
                IconButton(onClick = { }) {
                    Icon(Icons.Default.FavoriteBorder, contentDescription = "Like")
                }
            }
        }
        HorizontalDivider(Modifier.padding(vertical = 8.dp))
        Text(
            text = "${tracks.size} songs · ${tracks.sumOf { it.durationSec }.toTimeString()}",
            style = MaterialTheme.typography.labelLarge,
            modifier = Modifier.padding(horizontal = 16.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun TrackListContentPreview() {
    ComposeRoadmapTheme { TrackListContent(sampleTracks) }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TrackListScreen(tracks: List<Track>, modifier: Modifier = Modifier) {
    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(title = { Text("My Tracks (${tracks.size})") })
        }
    ) { innerPadding ->
        TrackListContent(
            tracks = tracks,
            modifier = Modifier.padding(innerPadding)
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun TrackListScreenPreview() {
    ComposeRoadmapTheme { TrackListScreen(sampleTracks) }
}

/*Block 6: Static Login Screen
┌──────────────────────────┐
│          (♪)             │
│       Music Player       │
│    Sign in to continue   │
│                          │
│  [ Email              ]  │
│  [ Password        ●●● ] │
│                          │
│        Forgot password?  │
│  [       Sign in       ] │
└──────────────────────────┘
 */

@Composable
fun LoginScreen(modifier: Modifier = Modifier) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    /*Show "Email: $email" under the button to prove the state works.
    Make the button enabled = email.isNotEmpty() && password.isNotEmpty(). Watch it enable as you type.
    Add a leadingIcon (Icons.Default.Email, Icons.Default.Lock) to each field.
    Add a "Don't have an account? Sign up" TextButton centered below the button.
     */
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(72.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.primaryContainer),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                Icons.Default.MusicNote,
                contentDescription = null,
                modifier = Modifier.size(40.dp),
                tint = MaterialTheme.colorScheme.onPrimaryContainer
            )
        }
        Spacer(Modifier.height(16.dp))
        Text("Music Player", style = MaterialTheme.typography.headlineMedium)
        Text(
            "Sign in to continue",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(Modifier.height(32.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email,
                imeAction = ImeAction.Next
            ),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password,
                imeAction = ImeAction.Done
            ),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        TextButton(
            onClick = { },
            modifier = Modifier.align(Alignment.End)
        ) {
            Text("Forgot password?")
        }
        Spacer(Modifier.height(8.dp))
        Button(
            onClick = { },
            enabled = email.isNotEmpty() && password.isNotEmpty(),
            modifier = Modifier.fillMaxWidth()
        ) { Text("Sign in") }
        Text(
            text = "Email: $email",
            modifier = Modifier.padding(top = 8.dp)
        )

        TextButton(
            onClick = { },
            modifier = Modifier.align(Alignment.CenterHorizontally)
        ) {
            Text("Don't have an account? Sign up")
        }
    }
}


@Preview(showBackground = true)
@Composable
private fun LoginScreenPreview() {
    ComposeRoadmapTheme { LoginScreen() }
}

