package com.example.kotlin_practice


data class Track(
    val title: String,
    val artist: String,
    val album: String,
    val durationSec: Int
)

fun formatTime(totalSec: Int): String {
    val minutes = totalSec / 60
    val seconds = totalSec % 60
    return "$minutes:${seconds.toString().padStart(2, '0')}"
}

val tracks = listOf(
    Track("Midnight City", "M83", "Hurry Up, We're Dreaming", 243),
    Track("Intro", "The xx", "xx", 127),
    Track("Reunion", "M83", "Hurry Up, We're Dreaming", 235),
    Track("Islands", "The xx", "xx", 162)
)

fun main1() {
    section("1. List basics") { listBasics() }
    section("2. Mutable list") { mutableBasics() }
    section("3. Set and Map") { setAndMap() }
    section("4. forEach, map, filter") { forEachMapFilter() }
    section("5. Chaining") { chaining() }
    section("6. any, all, none, count, find") { questions() }
    section("7. Sorting") { sorting() }
    section("8. take, drop, distinct") { takeDrop() }
    section("9. sum, max, min") { totals() }
    section("10. groupBy") { grouping() }
}

// Prints a heading, then runs the given block (a lambda!)
fun section(title: String, body: () -> Unit) {
    println("\n=== $title ===")
    body()
}

fun listBasics() {
    val songs = listOf("Intro", "Midnight City", "Outro")
    println(songs)
    println(songs[0])
    println(songs.size)
    println(songs.first())
    println(songs.last())
    println("Outro" in songs)
}

fun mutableBasics() {
    val queue = mutableListOf("A", "B")
    queue.add("C")
    queue.remove("A")
    queue[0] = "Z"
    println(queue)   // [Z, C]
}

fun setAndMap() {
    val tags = setOf("rock", "pop", "rock")
    println(tags)    // [rock, pop]

    val durations = mapOf("Intro" to 60, "Midnight City" to 243)
    println(durations["Intro"])
    println(durations["Missing"])
    println(durations["Missing"] ?: 0)
    for ((title, sec) in durations) println("$title: $sec")
}

fun forEachMapFilter() {
    val numbers = listOf(1, 2, 3, 4)
    println(numbers.forEach { println(it) })
    numbers.forEach { println(it * 10) }
    println(numbers.map { it * 10 })
    println(numbers.filter { it % 2 == 0 })

    println(tracks.map { it.title })
    println(tracks.filter { it.artist == "M83" }.map { it.title })
}

fun chaining() {
    val result = tracks
        .filter { it.artist == "M83" }
        .map { it.title.uppercase() }
    println(result)   // [MIDNIGHT CITY, REUNION]
    println(listOf(1, 2, 3, 4).filter { it > 1 }.map { it * 2 })   // [4, 6, 8]
}

fun questions() {
    val numbers = listOf(4, 1, 3, 2)
    println(numbers.any { it > 3 })      // true
    println(numbers.all { it > 1 })      // false
    println(numbers.none { it > 10 })    // true
    println(numbers.count { it > 2 })    // 2

    println(tracks.any { it.artist == "Adele" })    // false
    println(tracks.count { it.artist == "M83" })    // 2
    println(tracks.find { it.title == "Intro" }?.artist ?: "Not found")
    println(tracks.find { it.title == "Nope" }?.artist ?: "Not found")
}

fun sorting() {
    val numbers = listOf(4, 1, 3, 2)
    println(numbers.sorted())
    println(numbers.sortedDescending())
    println(tracks.sortedBy { it.title }.map { it.title })
    println(tracks.sortedByDescending { it.durationSec }.map { it.title })
}

fun takeDrop() {
    val numbers = listOf(4, 1, 3, 2)
    println(numbers.take(2))     // Takes the first two elements [4, 1]
    println(numbers.drop(2))     // Removes/skips the first two elements and returns the rest:[3, 2]
    println(numbers.takeLast(1)) // [2]
    println(listOf(1, 1, 2, 2).distinct())   // [1, 2]
    println(tracks.sortedBy { it.durationSec }.take(2).map { it.title })
    println(tracks.map { it.artist }.distinct().size)   // 2
}

fun totals() {
    println(listOf(4, 1, 3, 2).sum())                    // 10
    val total = tracks.sumOf { it.durationSec }
    println("$total sec = ${formatTime(total)}")         // 767 sec = 12:47
    println(tracks.map { it.durationSec }.average())
    //Finds the track with the greatest duration, OrNull is used because the list could be empty. The safe-call operator
    println(tracks.maxByOrNull { it.durationSec }?.title ?: "None")
    println(tracks.minByOrNull { it.durationSec }?.title ?: "None")
}

fun grouping() {
    val grouped = listOf(1, 2, 3, 4, 5).groupBy { if (it % 2 == 0) "even" else "odd" }
    println(grouped)   // {odd=[1, 3, 5], even=[2, 4]}

    for ((artist, songs) in tracks.groupBy { it.artist }) {
        println("$artist: ${songs.map { it.title }}")
    }
    for ((album, songs) in tracks.groupBy { it.album }) {
        println("$album has ${songs.size} tracks")
    }
}




// ---------- Run everything ----------
fun main() {
    section("12. Lambda stored in a variable") { lambdaBasics() }
    section("13. Function that receives code") { receivesCode() }
    section("14. Function hands a value to your code") { handsValue() }
    section("15. Rebuilding filter and map") { rebuild() }
    section("16. Extension functions") { extensions() }
    section("17. Extensions on your own classes") { ownClassExtensions() }
    section("18. apply") { applyDemo() }
    section("19. let") { letDemo() }
    section("20. also") { alsoDemo() }
}

// ---------- 12. Lambda stored in a variable ----------
fun lambdaBasics() {
    val sayHi = { println("Hi!") }
    println("Created, nothing printed yet")
    sayHi()
    sayHi()

    val square: (Int) -> Int = { it * it }
    println(square(5))   // 25
}

// ---------- 13. Function that receives code ----------
fun microwave(food: () -> Unit) {
    println("Door closed, heating starts")
    food()
    println("Beep! Done")
}

fun threeTimes(action: () -> Unit) {
    action()
    action()
    action()
}

fun receivesCode() {
    microwave { println("Pizza inside") }
    microwave { println("Soup inside") }
    threeTimes { println("La") }
}

// ---------- 14. Function hands a value to your code ----------
fun forEachNumber(upTo: Int, action: (Int) -> Unit) {
    for (i in 1..upTo) action(i)
}

fun countdown(from: Int, action: (Int) -> Unit) {
    for (i in from downTo 1) action(i)
}

fun handsValue() {
    forEachNumber(3) { println("Number $it") }
    countdown(3) { println("T-minus $it") }
}

// ---------- 15. Rebuilding filter and map ----------
fun myFilter(list: List<Int>, rule: (Int) -> Boolean): List<Int> {
    val result = mutableListOf<Int>()
    for (item in list) {
        if (rule(item)) result.add(item)
    }
    return result
}

fun myMap(list: List<Int>, change: (Int) -> Int): List<Int> {
    val result = mutableListOf<Int>()
    for (item in list) {
        result.add(change(item))
    }
    return result
}

fun rebuild() {
    println(myFilter(listOf(1, 2, 3, 4)) { it % 2 == 0 })   // [2, 4]
    println(myMap(listOf(1, 2, 3)) { it * 10 })             // [10, 20, 30]
}

// ---------- 16. Extension functions ----------
fun String.shout() = uppercase() + "!"

fun Int.toTimeString(): String {
    val minutes = this / 60
    val seconds = this % 60
    return "$minutes:${seconds.toString().padStart(2, '0')}"
}

fun Int.isEven() = this % 2 == 0

fun String.initials() = split(" ").map { it.first() }.joinToString("")

fun String?.orGuest() = this ?: "Guest"

fun extensions() {
    println("hello".shout())            // HELLO!
    println(84.toTimeString())          // 1:24
    println(243.toTimeString())         // 4:03
    println(4.isEven())                 // true
    println(7.isEven())                 // false
    println("John Doe".initials())      // JD
    val name: String? = null
    println(name.orGuest())             // Guest
}

// ---------- 17. Extensions on your own classes ----------
fun Track.label() = "$title - $artist"
fun Track.isLong() = durationSec > 200
fun List<Track>.titles() = map { it.title }
fun List<Track>.totalDuration() = sumOf { it.durationSec }

fun ownClassExtensions() {
    println(tracks[0].label())                              // Midnight City - M83
    println(tracks.filter { it.isLong() }.titles())         // [Midnight City, Reunion]
    println(tracks.totalDuration().toTimeString())          // 12:47
}

// ---------- 18. apply ----------
class Player {
    var volume = 0
    var title = ""
    var isPlaying = false
}

fun applyDemo() {
    val player = Player().apply {
        volume = 50
        title = "Intro"
        isPlaying = true
    }
    println("${player.title} at volume ${player.volume}, playing=${player.isPlaying}")

    val queue = mutableListOf<String>().apply {
        add("Intro")
        add("Outro")
    }
    println(queue)   // [Intro, Outro]
}

// ---------- 19. let ----------
fun letDemo() {
    val email: String? = "asha@mail.com"
    email?.let { println("Sending to $it") }

    val city: String? = null
    city?.let { println("City is $it") }    // prints nothing
    println("After null let")

    tracks.find { it.title == "Intro" }?.let { println(it.durationSec.toTimeString()) }

    println(5.let { it + 1 })   // 6
}

// ---------- 20. also ----------
fun alsoDemo() {
    val result = listOf(3, 1, 2)
        .sorted()
        .also { println("After sorting: $it") }
        .map { it * 10 }
    println(result)   // [10, 20, 30]

    tracks.filter { it.artist == "M83" }
        .also { println("after filter: ${it.size} tracks") }
        .map { it.title }
        .also { println(it) }

    println(5.also { println("peeking at $it") })   // prints peeking, then 5
}