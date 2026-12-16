package com.example.composeroadmap

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.SkipPrevious
import androidx.compose.material3.Card
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

/*
┌──────────────────────────────────────┐
│  ┌────────┐                          │
│  │   ♪    │   Midnight City          │
│  │ (art)  │   M83                    │
│  └────────┘   Hurry Up, We're Dreaming│
│                                      │
│  ━━━━━━━●━━━━━━━━━━━━━━━━━           │
│  1:24                        4:03    │
│                                      │
│      ⏮        ⏯ (big)       ⏭        │
└──────────────────────────────────────┘
*/
class NowPlayingCard {
}

data class Track(
    val title: String,
    val artist: String,
    val album: String,
    val durationSec: Int
)

val sampleTrack = Track(
    title = "Midnight City",
    artist = "M83",
    album = "Hurry Up, We're Dreaming",
    durationSec = 243
)

fun formatTime(totalSec: Int): String {
    val minutes = totalSec / 60
    val seconds = totalSec % 60
    return "$minutes:${seconds.toString().padStart(2, '0')}"
}

@Composable
fun AlbumArt(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .size(96.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.primaryContainer),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = Icons.Default.MusicNote,
            contentDescription = null,
            modifier = Modifier.size(48.dp),
            tint = MaterialTheme.colorScheme.onPrimaryContainer
        )
    }
}

@Composable
fun TrackInfo(track: Track, modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        Text(
            text = track.title,
            style = MaterialTheme.typography.titleLarge,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Text(
            text = track.artist,
            style = MaterialTheme.typography.bodyMedium
        )
        Text(
            text = track.album,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
fun ProgressRow(
    currentSec: Int,
    totalSec: Int,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        LinearProgressIndicator(
            progress = { currentSec.toFloat() / totalSec },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(4.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(formatTime(currentSec), style = MaterialTheme.typography.labelSmall)
            Text(formatTime(totalSec), style = MaterialTheme.typography.labelSmall)
        }
    }
}

@Composable
fun PlayerControls(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = { }) {
            Icon(Icons.Default.SkipPrevious, contentDescription = "Previous")
        }
        FilledIconButton(
            onClick = { },
            modifier = Modifier.size(64.dp)
        ) {
            Icon(
                Icons.Default.PlayArrow,
                contentDescription = "Play",
                modifier = Modifier.size(36.dp)
            )
        }
        IconButton(onClick = { }) {
            Icon(Icons.Default.SkipNext, contentDescription = "Next")
        }
    }
}

@Composable
fun NowPlayingCard(track: Track, modifier: Modifier = Modifier) {
    Card(modifier = modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                AlbumArt()
                Spacer(Modifier.width(16.dp))
                TrackInfo(track, Modifier.weight(1f))
            }
            Spacer(Modifier.height(24.dp))
            ProgressRow(currentSec = 84, totalSec = track.durationSec)
            Spacer(Modifier.height(16.dp))
            PlayerControls()
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun NowPlayingCardPreview() {
    _root_ide_package_.com.example.composeroadmap.ui.theme.ComposeRoadmapTheme {
        NowPlayingCard(
            sampleTrack,
            Modifier.padding(16.dp)
        )
    }
}

@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun NowPlayingCardDarkPreview() {
    _root_ide_package_.com.example.composeroadmap.ui.theme.ComposeRoadmapTheme {
        NowPlayingCard(
            sampleTrack,
            Modifier.padding(16.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun PlayerControlsPreview() {
    _root_ide_package_.com.example.composeroadmap.ui.theme.ComposeRoadmapTheme { PlayerControls() }
}

@Preview(showBackground = true)
@Composable
private fun ProgressRowPreview() {
    _root_ide_package_.com.example.composeroadmap.ui.theme.ComposeRoadmapTheme {
        ProgressRow(
            currentSec = 84,
            totalSec = 243,
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun TrackInfoPreview() {
    _root_ide_package_.com.example.composeroadmap.ui.theme.ComposeRoadmapTheme {
        TrackInfo(
            sampleTrack
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun AlbumArtPreview() {
    _root_ide_package_.com.example.composeroadmap.ui.theme.ComposeRoadmapTheme { AlbumArt() }
}

