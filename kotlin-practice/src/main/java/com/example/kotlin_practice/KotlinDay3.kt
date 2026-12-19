package com.example.kotlin_practice

//A class is a blueprint. An object is one thing built from it.
class Players {
    var volume = 50
    var title = "None"

    fun describe() {
        println("Playing $title at volume $volume")
    }
}

fun main__() {
    val p = Players()      // create an object (an "instance")
    p.describe()          // Playing None at volume 50
    p.title = "Intro"
    p.volume = 80
    p.describe()          // Playing Intro at volume 80
    val s = Song("Intro", "The xx")
    println(s.label())    // Intro - The xx
    println(s.title)      // Intro

    val a = Song1("Intro", "The xx")
    val b = Song2("Intro", "The xx")
    println(a)   // something ugly like Song1@1b6d3586
    println(b)   // Song2(title=Intro, artist=The xx)

    val a1 = Song1("Intro", "The xx")
    val a2 = Song1("Intro", "The xx")
    println(a1 == a2)   // false

    val b1 = Song2("Intro", "The xx")
    val b2 = Song2("Intro", "The xx")
    println(b1 == b2)   // true

    val original = Song2("Intro", "The xx")
    val changed = original.copy(title = "Islands")

    println(original)   // Song2(title=Intro, artist=The xx)
    println(changed)    // Song2(title=Islands, artist=The xx)

}

class Song(val title: String, val artist: String) {
    fun label() = "$title - $artist"
}


//A data class is designed primarily to hold data
class Song1(val title: String, val artist: String)
data class Song2(val title: String, val artist: String)

//An interface is a contract: a list of things a class promises it can do. It doesn't say how.

interface Playable {
    val name: String
    fun play()
}

class LocalPlayer : Playable {
    override val name = "Local"
    override fun play() = println("$name: playing from storage")
}

class StreamPlayer : Playable {
    override val name = "Stream"
    override fun play() = println("$name: streaming from internet")
}
fun startMusic(player: Playable) {
    player.play()
}


/* Practise :
Create interface Shape { fun area(): Int }.
Create Square(val side: Int) and Rect(val w: Int, val h: Int) implementing it.
Write fun printArea(shape: Shape) that prints the area.
Call it with one square and one rectangle.
 */
interface  Shape {
    fun area(): Int
}
class Square (val side: Int) : Shape {
    override fun area(): Int {
        return side * side
    }
}
class Rect( val w : Int, val h :Int) : Shape {
    override fun area(): Int {
        return w * h
    }
}

fun printArea(shape: Shape) {
    println("Area is ${shape.area()}")
}

fun main___() {
    startMusic(LocalPlayer())     // Local: playing from storage
    startMusic(StreamPlayer())    // Stream: streaming from internet
    printArea( Square(5))  // Area is 25
    printArea( Rect(5, 10)) // Area is 50
}


//An object is a class that has exactly one instance, created for you automatically.It can hold data too
object Logger {
    fun log(msg: String) = println("LOG: $msg")
}

object PlayStats {
    var totalPlays = 0
    fun record() { totalPlays++ }
}



fun main_obj() {
    Logger.log("App started")   // no Logger() needed
    Logger.log("Song played")

    PlayStats.record()
    PlayStats.record()
    println(PlayStats.totalPlays)   // 2
}

//An enum is a fixed list of choices. A value must be one of them, nothing else.`
enum class RepeatMode {
    OFF, ONE, ALL
}

fun label(mode: RepeatMode): String = when (mode) {
    RepeatMode.OFF -> "Repeat off"
    RepeatMode.ONE -> "Repeat one song"
    RepeatMode.ALL -> "Repeat all"
}

fun main_enum() {
    var mode = RepeatMode.OFF
    mode = RepeatMode.ALL
    // mode = RepeatMode.SOMETHING   // ERROR: doesn't exist
    println(mode)   // ALL

    println(label(RepeatMode.OFF))   // Repeat off
}

//A sealed class is like an enum, but each choice can carry its own different data.
/**
 * sealed interface	a group name for a fixed set of kinds
 * each class inside	one kind, carrying its own information
 * when (state) { is X -> ... }	do something depending on the kind
 */

sealed interface LoadState

class Loading : LoadState
class Success(val songs: List<String>) : LoadState
class Error(val message: String) : LoadState

fun describe(state: LoadState): String {
    return when (state) {
        is Loading -> "Loading..."
        is Success -> "Got ${state.songs.size} songs"
        is Error -> "Failed: ${state.message}"
    }
}

fun main_sealed() {
    println(describe(Loading()))
    println(describe(Success(listOf("Intro", "Outro"))))
    println(describe(Error("No internet")))
}

// generic is a placeholder for a type, so one piece of code can work with many types.
class Box<T>(val item: T)

fun <T> firstOrDefault(list: List<T>, default: T): T {
    return if (list.isEmpty()) default else list[0]
}



fun main_generics() {
    val a = Box(5)               // Box<Int>
    val b = Box("Intro")         // Box<String>
    println(a.item + 1)          // 6
    println(b.item.uppercase())  // INTRO

    println(firstOrDefault(listOf(1, 2), 0))        // 1
    println(firstOrDefault(emptyList<String>(), "none"))  // none
}

// ---------- Practice: Classes ----------
class PracticePlayer {
    var volume = 50
    var title = "None"

    fun describe() {
        println("Playing $title at volume $volume")
    }
}

class PracticeSong(
    val title: String,
    var playCount: Int = 0
)

// ---------- Practice: Data class ----------
data class PracticePoint(
    val x: Int,
    val y: Int
)

// ---------- Practice: Interface ----------
interface PracticeShape {
    fun area(): Int
}

class PracticeSquare(
    private val side: Int
) : PracticeShape {
    override fun area(): Int = side * side
}

class PracticeRect(
    private val width: Int,
    private val height: Int
) : PracticeShape {
    override fun area(): Int = width * height
}

fun printPracticeArea(shape: PracticeShape) {
    println("Area is ${shape.area()}")
}

// ---------- Practice: object ----------
object PracticeAppInfo {
    const val name = "Music Player"

    fun version(): String = "1.0"
}

// ---------- Practice: Enum ----------
enum class PracticeRepeatMode {
    OFF, ONE, ALL
}

fun PracticeRepeatMode.next(): PracticeRepeatMode {
    val modes = PracticeRepeatMode.entries
    return modes[(ordinal + 1) % modes.size]
}

// ---------- Practice: Sealed class ----------
sealed interface PracticeLoadState

class PracticeLoading : PracticeLoadState

class PracticeSuccess(
    val songs: List<String>
) : PracticeLoadState

class PracticeError(
    val message: String
) : PracticeLoadState

fun describePracticeState(state: PracticeLoadState): String {
    return when (state) {
        is PracticeLoading -> "Loading..."
        is PracticeSuccess -> "Got ${state.songs.size} songs"
        is PracticeError -> "Failed: ${state.message}"
    }
}

// ---------- Practice: Generics ----------
class PracticeBox<T>(
    val item: T
)

fun main() {
    val player = PracticePlayer()
    player.title = "Intro"
    player.volume = 80
    player.describe()

    val song = PracticeSong("Intro")
    song.playCount++
    println("Play count: ${song.playCount}")

    val point = PracticePoint(1, 2)
    println(point)
    println(point.copy(x = 10))

    printPracticeArea(PracticeSquare(5))
    printPracticeArea(PracticeRect(5, 10))

    println("${PracticeAppInfo.name} v${PracticeAppInfo.version()}")

    val mode = PracticeRepeatMode.ALL
    println(mode.next())

    println(describePracticeState(PracticeLoading()))
    println(
        describePracticeState(
            PracticeSuccess(listOf("Intro", "Outro"))
        )
    )
    println(describePracticeState(PracticeError("No internet")))

    println(PracticeBox(5).item + 1)
    println(PracticeBox("Intro").item.uppercase())
}