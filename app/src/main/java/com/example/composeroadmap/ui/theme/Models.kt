package com.example.composeroadmap.ui.theme


data class Track(
    val title: String,
    val artist: String,
    val album: String,
    val durationSec: Int
)

val sampleTrack = Track("Midnight City", "M83", "Hurry Up, We're Dreaming", 243)

val sampleTracks = listOf(
    sampleTrack,
    Track("Intro", "The xx", "xx", 127),
    Track("Reunion", "M83", "Hurry Up, We're Dreaming", 235),
    Track("Islands", "The xx", "xx", 162)
)

fun Int.toTimeString(): String {
    val minutes = this / 60
    val seconds = this % 60
    return "$minutes:${seconds.toString().padStart(2, '0')}"
}