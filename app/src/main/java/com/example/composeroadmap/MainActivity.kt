package com.example.composeroadmap

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.composeroadmap.ui.theme.ComposeRoadmapTheme
import com.example.composeroadmap.ui.theme.sampleTrack
import com.example.composeroadmap.ui.theme.sampleTracks

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeRoadmapTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(modifier = Modifier.padding(20.dp)) {
                        NowPlayingCard(
                            track = sampleTrack,
                            modifier = Modifier.padding(innerPadding).padding(16.dp)
                        )


                        Spacer(modifier = Modifier.height(20.dp))
                        LoginScreen()
                        TextField()
                        Spacer(modifier = Modifier.height(20.dp))
                        TrackListScreen(sampleTracks.filter { it.durationSec > 150 })
                        Spacer(modifier = Modifier.height(20.dp))
                        LoginScreen()
                    }

                }
            }
        }
    }
}



