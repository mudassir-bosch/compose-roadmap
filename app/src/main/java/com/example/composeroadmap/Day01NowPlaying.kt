package com.example.composeroadmap

import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.SkipPrevious
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.composeroadmap.ui.theme.ComposeRoadmapTheme
import com.example.composeroadmap.ui.theme.Track
import com.example.composeroadmap.ui.theme.sampleTrack
import com.example.composeroadmap.ui.theme.toTimeString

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
            Text(currentSec.toTimeString(), style = MaterialTheme.typography.labelSmall)
            Text(totalSec.toTimeString(), style = MaterialTheme.typography.labelSmall)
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
    ComposeRoadmapTheme {
        NowPlayingCard(
            sampleTrack,
            Modifier.padding(16.dp)
        )
    }
}

@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun NowPlayingCardDarkPreview() {
    ComposeRoadmapTheme {
        NowPlayingCard(
            sampleTrack,
            Modifier.padding(16.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun PlayerControlsPreview() {
    ComposeRoadmapTheme { PlayerControls() }
}

@Preview(showBackground = true)
@Composable
private fun ProgressRowPreview() {
    ComposeRoadmapTheme {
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
    ComposeRoadmapTheme {
        TrackInfo(
            sampleTrack
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun AlbumArtPreview() {
    ComposeRoadmapTheme { AlbumArt() }
}

// ---- Day 1 playground ----


@Preview(showBackground = true)
@Composable
fun BoxDemo() {
    Box {
        Text("Bottom layer, big", fontSize = 32.sp)
        Text("Top layer")
    }
}

@Preview(showBackground = true)
@Composable
fun ArrangementRowDemo() {
    val box = @Composable { Box(Modifier
        .size(40.dp)
        .background(Color.Blue)) }

    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("Start (default)")
        Row(
            Modifier
                .fillMaxWidth()
                .background(Color.LightGray),
            horizontalArrangement = Arrangement.Start
        ) { box(); box(); box() }

        Text("Center")
        Row(
            Modifier
                .fillMaxWidth()
                .background(Color.LightGray),
            horizontalArrangement = Arrangement.Center
        ) { box(); box(); box() }

        Text("End")
        Row(
            Modifier
                .fillMaxWidth()
                .background(Color.LightGray),
            horizontalArrangement = Arrangement.End
        ) { box(); box(); box() }

        Text("SpaceBetween")
        Row(
            Modifier
                .fillMaxWidth()
                .background(Color.LightGray),
            horizontalArrangement = Arrangement.SpaceBetween
        ) { box(); box(); box() }

        Text("SpaceAround")
        Row(
            Modifier
                .fillMaxWidth()
                .background(Color.LightGray),
            horizontalArrangement = Arrangement.SpaceAround
        ) { box(); box(); box() }

        Text("SpaceEvenly")
        Row(
            Modifier
                .fillMaxWidth()
                .background(Color.LightGray),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) { box(); box(); box() }

        Text("spacedBy(16.dp)")
        Row(
            Modifier
                .fillMaxWidth()
                .background(Color.LightGray),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) { box(); box(); box() }
    }
}

@Preview(showBackground = true)
@Composable
fun AlignmentRowDemo() {
    @Composable
    fun Items() {
        Box(Modifier
            .size(30.dp)
            .background(Color.Red))
        Box(Modifier
            .size(60.dp)
            .background(Color.Green))
        Box(Modifier
            .size(90.dp)
            .background(Color.Blue))
    }

    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("Top (default)")
        Row(
            Modifier
                .fillMaxWidth()
                .height(120.dp)
                .background(Color.LightGray),
            verticalAlignment = Alignment.Top
        ) { Items() }

        Text("CenterVertically")
        Row(
            Modifier
                .fillMaxWidth()
                .height(120.dp)
                .background(Color.LightGray),
            verticalAlignment = Alignment.CenterVertically
        ) { Items() }

        Text("Bottom")
        Row(
            Modifier
                .fillMaxWidth()
                .height(120.dp)
                .background(Color.LightGray),
            verticalAlignment = Alignment.Bottom
        ) { Items() }
    }

}

@Preview(showBackground = true)
@Composable
fun ModifierOrderDemo() {
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("A: padding, then background",
            Modifier.padding(16.dp).background(Color.Yellow))
        Text("B: background, then padding",
            Modifier.background(Color.Yellow).padding(16.dp))
        Text("C: clickable, then padding",
            Modifier.clickable { }.padding(16.dp))
        Text("D: padding, then clickable",
            Modifier.padding(16.dp).clickable { })
    }
}

@Preview(showBackground = true)
@Composable
fun LayersDemo() {
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(24.dp)) {

        // Red line, then 16dp gap, then blue line around the text
        Text(
            "Text",
            Modifier
                .border(2.dp, Color.Red)
                .padding(16.dp)
                .border(2.dp, Color.Blue)
                .padding(16.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun TextDemo() {
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Plain text")

        Text("Big and bold", fontSize = 28.sp, fontWeight = FontWeight.Bold)

        Text("Colored", color = Color.Red)

        // Best practice: use theme styles
        Text("Headline", style = MaterialTheme.typography.headlineMedium)
        Text("Body", style = MaterialTheme.typography.bodyMedium)

        // Long text control
        Text(
            "This is a very long song title that will not fit on one line at all, do u get it",
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ButtonDemo() {
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Button(onClick = { }) { Text("Filled") }
        OutlinedButton(onClick = { }) { Text("Outlined") }
        TextButton(onClick = { }) { Text("Text only") }

        Button(onClick = { }) {
            Icon(Icons.Default.PlayArrow, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text("Play")
        }

        IconButton(onClick = { }) {
            Icon(Icons.Default.SkipNext, contentDescription = "Next")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ImageDemo() {
    Image(
        painter = painterResource(R.drawable.ic_launcher_foreground),
        contentDescription = "App icon",
        modifier = Modifier
            .size(100.dp)
            .clip(CircleShape)
            .background(Color.LightGray),
        contentScale = ContentScale.Crop
    )
}

@Preview(showBackground = true)
@Composable
fun CardDemo() {
    Card(
        modifier = Modifier.padding(16.dp).fillMaxWidth(),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text("Midnight City", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(4.dp))
            HorizontalDivider()
            Spacer(Modifier.height(4.dp))
            Text("M83", style = MaterialTheme.typography.bodyMedium)
        }
    }
}
