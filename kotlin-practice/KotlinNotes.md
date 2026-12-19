# Kotlin Practice Notes

A revision guide for the concepts demonstrated in `KotlinDay1.kt` and `KotlinDay2.kt`.

## 1. Variables: `val` and `var`

### `val`

`val` declares a read-only reference. It must be assigned once and cannot be reassigned.

```kotlin
val name = "Asha"
// name = "Ravi"  // Error
```

Prefer `val` when the variable does not need to change. It makes code safer and easier to understand.

### `var`

`var` declares a mutable variable. Its value can be changed after declaration.

```kotlin
var age = 25
age = 26
```

`val` does not always make an object immutable. For example, a `val` mutable list cannot be replaced, but its contents can change:

```kotlin
val numbers = mutableListOf(1, 2)
numbers.add(3)       // Allowed
// numbers = ...     // Not allowed
```

## 2. Kotlin data types

```kotlin
val price: Double = 19.99
val count: Int = 10
val active: Boolean = true
val letter: Char = 'A'
val big: Long = 10_000_000_000L
val message: String = "Hello"
```

Kotlin usually infers the type from the value:

```kotlin
val count = 10       // Int inferred
val message = "Hi"  // String inferred
```

Use single quotes for a `Char` and double quotes for a `String`.

Underscores make large numbers easier to read:

```kotlin
val distance = 10_000_000L
```

## 3. Strings and string templates

Insert a variable into a string with `$`:

```kotlin
val name = "Asha"
println("Hello, $name")
```

Use `${...}` for an expression:

```kotlin
val age = 25
println("Next year: ${age + 1}")
```

Triple quotes create a multiline string:

```kotlin
val text = """
    Line 1
    Line 2
""".trimIndent()
```

`trimIndent()` removes the common indentation from the multiline text.

Useful string functions in the examples:

```kotlin
"hello".uppercase()        // HELLO
"hello".length              // 5
"7".padStart(2, '0')        // 07
"John Doe".split(" ")      // [John, Doe]
```

## 4. Nullable values

A normal Kotlin `String` cannot contain `null`:

```kotlin
val name: String = "Kotlin"
```

Add `?` when a value is allowed to be null:

```kotlin
val name: String? = null
```

### Safe-call operator: `?.`

```kotlin
val length = name?.length
```

If `name` is not null, Kotlin gets its length. If it is null, the whole expression returns null instead of throwing an exception.

### Elvis operator: `?:`

```kotlin
val displayName = name ?: "Guest"
```

This means: use `name` when it is not null; otherwise use `"Guest"`.

The code below has the same purpose as an `if/else`:

```kotlin
println(email?.uppercase() ?: "No email")
```

### Safe call with `let`

```kotlin
email?.let {
    println("Sending mail to $it")
}
```

The block runs only when `email` is not null. Inside the block, `it` is the non-null value.

### Nullable extension function

```kotlin
fun String?.orGuest() = this ?: "Guest"
```

The function is declared on `String?`, so it can be called even when the value is null.

## 5. Functions

A normal function declares parameters and a return type:

```kotlin
fun add(a: Int, b: Int): Int {
    return a + b
}
```

Execution:

1. Receive `a` and `b`.
2. Add them.
3. Return the result to the caller.

```kotlin
println(add(5, 10))  // 15
```

### Expression-body functions

When a function has one expression, the shorter form can be used:

```kotlin
fun sub(a: Int, b: Int) = a - b
fun isEven(n: Int) = n % 2 == 0
```

The return type is inferred from the expression, although it can be written explicitly:

```kotlin
fun isEven(n: Int): Boolean = n % 2 == 0
```

### Default arguments

```kotlin
fun greet(
    name: String,
    greeting: String = "Hello",
    excited: Boolean = false
): String {
    val end = if (excited) "!" else "."
    return "$greeting, $name$end"
}
```

A default value is used when the caller does not provide that argument:

```kotlin
greet("Asha")                         // Hello, Asha.
greet("Asha", excited = true)         // Hello, Asha!
```

### Named arguments

Named arguments make calls clearer and allow arguments to be supplied by name:

```kotlin
greet(greeting = "Hi", name = "Ravi")
```

### Nullable parameters and fallback values

```kotlin
fun greet(name: String): String {
    return "Hello, ${name ?: "Guest"}"
}
```

When `name` is null, `Guest` is used.

## 6. Conditions: `if` and `when`

`if` can be used as a statement or as an expression:

```kotlin
val result = if (score >= 50) "Pass" else "Fail"
```

### `when` with a value

```kotlin
val name = when (day) {
    1 -> "Mon"
    2 -> "Tue"
    3 -> "Wed"
    in 4..5 -> "Thu/Fri"
    else -> "Weekend"
}
```

Kotlin checks branches from top to bottom and uses the first matching branch. `else` handles all remaining cases.

### `when` with conditions

```kotlin
val grade = when {
    score >= 90 -> "A"
    score >= 75 -> "B"
    else -> "C"
}
```

The first true condition wins, so more specific or higher-priority checks should come first.

### Type checking and smart casts

```kotlin
fun describe(obj: Any): String = when (obj) {
    is Int -> "Int: $obj"
    is String -> "String of length ${obj.length}"
    else -> "Unknown"
}
```

After `is String`, Kotlin automatically treats `obj` as a `String` inside that branch. This is called a smart cast.

## 7. Ranges and loops

```kotlin
for (i in 1..30) {
    println(i)
}
```

`1..30` includes both 1 and 30.

```kotlin
for (i in from downTo 1) {
    println(i)
}
```

`downTo` creates a descending range.

Example FizzBuzz:

```kotlin
when {
    i % 15 == 0 -> "FizzBuzz"
    i % 3 == 0 -> "Fizz"
    i % 5 == 0 -> "Buzz"
    else -> i
}
```

The combined condition must be checked before the individual conditions. Otherwise a number divisible by both 3 and 5 would match `Fizz` first.

## 8. Data classes

```kotlin
data class Track(
    val title: String,
    val artist: String,
    val album: String,
    val durationSec: Int
)
```

A `data class` is intended to hold data. Kotlin automatically provides useful functions such as `toString()`, `equals()`, `hashCode()`, and `copy()`.

Creating an object:

```kotlin
Track("Intro", "The xx", "xx", 127)
```

Because its properties are `val`, the track properties cannot be reassigned after creation.

## 9. Collections

### Read-only list

```kotlin
val songs = listOf("Intro", "Midnight City", "Outro")
```

Useful operations:

```kotlin
songs[0]       // item at index 0
songs.size     // number of items
songs.first()  // first item
songs.last()   // last item
"Outro" in songs
```

Indexes start at zero.

### Mutable list

```kotlin
val queue = mutableListOf("A", "B")
queue.add("C")
queue.remove("A")
queue[0] = "Z"
```

Result:

```text
[Z, C]
```

Use a mutable list only when the collection itself needs to change.

### Set

```kotlin
val tags = setOf("rock", "pop", "rock")
```

A set stores unique values, so the duplicate `rock` is removed:

```text
[rock, pop]
```

### Map

A map stores key-value pairs:

```kotlin
val durations = mapOf(
    "Intro" to 60,
    "Midnight City" to 243
)
```

Read a value using its key:

```kotlin
durations["Intro"]    // 60
durations["Missing"]  // null
```

Use `?:` for a fallback:

```kotlin
durations["Missing"] ?: 0
```

Iterate through entries with destructuring:

```kotlin
for ((title, seconds) in durations) {
    println("$title: $seconds")
}
```

## 10. Lambdas

A lambda is a small anonymous function:

```kotlin
val square = { n: Int -> n * n }
println(square(5))  // 25
```

A lambda can be stored in a variable with a function type:

```kotlin
val multiply: (Int, Int) -> Int = { a, b -> a * b }
```

The type means:

```text
(Int, Int) -> Int
input Int, input Int, returns Int
```

When there is one parameter, Kotlin provides the implicit name `it`:

```kotlin
val isLong: (String) -> Boolean = { it.length > 5 }
```

A lambda is not executed when it is created. It runs when it is called:

```kotlin
val sayHi = { println("Hi!") }
sayHi()
```

## 11. Higher-order functions

A higher-order function receives a function as a parameter or returns a function.

```kotlin
fun microwave(food: () -> Unit) {
    println("Door closed, heating starts")
    food()
    println("Beep! Done")
}
```

Calling it with a trailing lambda:

```kotlin
microwave { println("Pizza inside") }
```

The lambda is passed as `food`, and `food()` executes it.

A function receiving an integer and an action:

```kotlin
fun forEachNumber(upTo: Int, action: (Int) -> Unit) {
    for (i in 1..upTo) action(i)
}

forEachNumber(3) { println("Number $it") }
```

The values 1, 2, and 3 are passed into the lambda one at a time.

## 12. Rebuilding `filter` and `map`

Custom filter:

```kotlin
fun myFilter(
    list: List<Int>,
    rule: (Int) -> Boolean
): List<Int> {
    val result = mutableListOf<Int>()
    for (item in list) {
        if (rule(item)) result.add(item)
    }
    return result
}
```

The rule returns `true` for values to keep:

```kotlin
myFilter(listOf(1, 2, 3, 4)) { it % 2 == 0 }
// [2, 4]
```

Custom map:

```kotlin
fun myMap(
    list: List<Int>,
    change: (Int) -> Int
): List<Int> {
    val result = mutableListOf<Int>()
    for (item in list) {
        result.add(change(item))
    }
    return result
}
```

`map` transforms every item:

```kotlin
myMap(listOf(1, 2, 3)) { it * 10 }
// [10, 20, 30]
```

## 13. Common collection operations

### `forEach`

Runs an action for every item and returns `Unit`:

```kotlin
numbers.forEach { println(it * 10) }
```

Use it for side effects such as printing.

### `map`

Transforms every item and returns a new list with the same number of items:

```kotlin
numbers.map { it * 10 }
// [10, 20, 30, 40]
```

With tracks:

```kotlin
tracks.map { it.title }
```

This changes `List<Track>` into `List<String>`.

### `filter`

Keeps only items for which the condition is true:

```kotlin
numbers.filter { it % 2 == 0 }
// [2, 4]
```

### Chaining

Operations execute from left to right:

```kotlin
tracks
    .filter { it.artist == "M83" }
    .map { it.title.uppercase() }
```

Steps:

1. Keep tracks by M83.
2. Extract their titles and uppercase them.

Result:

```text
[MIDNIGHT CITY, REUNION]
```

## 14. Checking and finding values

```kotlin
numbers.any { it > 3 }     // true if at least one matches
numbers.all { it > 1 }     // true only if every item matches
numbers.none { it > 10 }   // true if no item matches
numbers.count { it > 2 }   // number of matching items
```

`find` returns the first matching item, or null if none is found:

```kotlin
tracks.find { it.title == "Intro" }?.artist ?: "Not found"
```

The safe call handles the possibility that `find` returns null.

## 15. Sorting, taking, and dropping

```kotlin
numbers.sorted()             // ascending
numbers.sortedDescending()   // descending
```

Sort objects using a property:

```kotlin
tracks.sortedBy { it.title }
tracks.sortedByDescending { it.durationSec }
```

These operations return new lists and do not change the original read-only list.

```kotlin
numbers.take(2)       // first two items
numbers.drop(2)       // skip first two items
numbers.takeLast(1)   // last item
```

`take` and `drop` use the current order; they do not sort automatically.

Remove duplicates:

```kotlin
listOf(1, 1, 2, 2).distinct()
// [1, 2]
```

A chain can combine these operations:

```kotlin
tracks
    .sortedBy { it.durationSec }
    .take(2)
    .map { it.title }
```

This sorts by shortest duration, takes the two shortest tracks, and extracts their titles.

## 16. Totals and extremes

```kotlin
listOf(4, 1, 3, 2).sum()  // 10
```

Sum a property from objects:

```kotlin
val total = tracks.sumOf { it.durationSec }
```

For the sample tracks:

```text
243 + 127 + 235 + 162 = 767 seconds
```

Average values:

```kotlin
tracks.map { it.durationSec }.average()
// 191.75
```

Find the object with the largest or smallest selected value:

```kotlin
tracks.maxByOrNull { it.durationSec }?.title ?: "None"
tracks.minByOrNull { it.durationSec }?.title ?: "None"
```

`OrNull` is used because an empty list has no maximum or minimum. `?.` safely accesses the title, and `?: "None"` supplies a fallback.

## 17. `groupBy`

`groupBy` creates a map where:

```text
key -> list of items in that group
```

Example:

```kotlin
val grouped = listOf(1, 2, 3, 4, 5)
    .groupBy { if (it % 2 == 0) "even" else "odd" }
```

Result:

```text
odd  -> [1, 3, 5]
even -> [2, 4]
```

Group tracks by artist:

```kotlin
for ((artist, songs) in tracks.groupBy { it.artist }) {
    println("$artist: ${songs.map { it.title }}")
}
```

Here, `artist` is the map key and `songs` is the list of tracks for that artist.

The syntax:

```kotlin
for ((key, value) in map)
```

is destructuring syntax. It is equivalent to reading `entry.key` and `entry.value`.

Group by album and count tracks:

```kotlin
for ((album, songs) in tracks.groupBy { it.album }) {
    println("$album has ${songs.size} tracks")
}
```

## 18. Extension functions

An extension function adds callable behavior to an existing type without editing that type:

```kotlin
fun String.shout() = uppercase() + "!"

println("hello".shout())  // HELLO!
```

Inside an extension function, `this` refers to the receiver object:

```kotlin
fun Int.isEven() = this % 2 == 0
```

Nullable receiver extension:

```kotlin
fun String?.orGuest() = this ?: "Guest"
```

It can be called on a nullable string:

```kotlin
val name: String? = null
println(name.orGuest())  // Guest
```

Extensions on custom classes and collections:

```kotlin
fun Track.label() = "$title - $artist"
fun Track.isLong() = durationSec > 200
fun List<Track>.titles() = map { it.title }
fun List<Track>.totalDuration() = sumOf { it.durationSec }
```

These make repeated operations easier to read:

```kotlin
tracks.filter { it.isLong() }.titles()
tracks.totalDuration().toTimeString()
```

## 19. `apply`

`apply` is used to configure an object. Inside the block, `this` refers to the object, and `apply` returns that same object.

```kotlin
val player = Player().apply {
    volume = 50
    title = "Intro"
    isPlaying = true
}
```

This is equivalent to:

```kotlin
val player = Player()
player.volume = 50
player.title = "Intro"
player.isPlaying = true
```

The advantage is that object creation and setup are grouped together. `apply` returns the configured `Player`, so it can be assigned to `player`.

It also works with a mutable list:

```kotlin
val queue = mutableListOf<String>().apply {
    add("Intro")
    add("Outro")
}
```

## 20. `let`

`let` runs a block using `it` as the receiver value and returns the result of the block.

It is especially useful with nullable values:

```kotlin
email?.let {
    println("Sending to $it")
}
```

If `email` is null, the block is skipped.

`let` can transform a value:

```kotlin
val result = 5.let { it + 1 }
// result is 6
```

Important behavior:

- `let` uses `it` by default.
- It returns the lambda result.
- `value?.let { ... }` runs only when the value is not null.

## 21. `also`

`also` runs an extra action and returns the original value. It uses `it` by default.

It is useful for logging or debugging a chain:

```kotlin
val result = listOf(3, 1, 2)
    .sorted()
    .also { println("After sorting: $it") }
    .map { it * 10 }
```

The first `also` prints `[1, 2, 3]`, then passes that same list to `map`.

Another example:

```kotlin
tracks
    .filter { it.artist == "M83" }
    .also { println("after filter: ${it.size} tracks") }
    .map { it.title }
```

`also` does not transform the value. It only observes it or performs a side effect, then returns it unchanged.

### Scope function comparison

| Function | Inside block | Returns | Common use |
|---|---|---|---|
| `let` | `it` | Lambda result | Transform value, nullable handling |
| `also` | `it` | Original object | Logging, debugging, extra action |
| `apply` | `this` | Original object | Configure an object |

## 22. Formatting time

The project contains two similar time-formatting functions:

```kotlin
fun formatTime(totalSec: Int): String {
    val minutes = totalSec / 60
    val seconds = totalSec % 60
    return "$minutes:${seconds.toString().padStart(2, '0')}"
}
```

And an extension version:

```kotlin
fun Int.toTimeString(): String {
    val minutes = this / 60
    val seconds = this % 60
    return "$minutes:${seconds.toString().padStart(2, '0')}"
}
```

For `243` seconds:

```text
243 / 60 = 4 minutes
243 % 60 = 3 seconds
```

`padStart(2, '0')` changes `3` to `03`, producing:

```text
4:03
```

The extension version can be called directly on an integer:

```kotlin
243.toTimeString()
```

## 23. A useful way to read a collection chain

Always read a chain from top to bottom and track the type and value after each operation:

```kotlin
tracks
    .filter { it.artist == "M83" }
    .sortedByDescending { it.durationSec }
    .take(1)
    .map { it.title }
```

Step by step:

1. `tracks`: `List<Track>`
2. `filter`: keep only M83 tracks
3. `sortedByDescending`: longest first
4. `take(1)`: keep one track
5. `map`: convert the track into its title

Result:

```text
[Midnight City]
```

The most important questions while reading a chain are:

1. What is the current value?
2. What is the current type?
3. Does this operation filter, transform, sort, group, calculate, or perform a side effect?
4. What value is passed to the next operation?

## 24. Classes and objects

A class is a blueprint. It describes what an object has (properties) and what it can do (functions).

```kotlin
class Players {
    var volume = 50
    var title = "None"

    fun describe() {
        println("Playing $title at volume $volume")
    }
}
```

Create an object, also called an instance, by calling the class:

```kotlin
val player = Players()
player.describe()

player.title = "Intro"
player.volume = 80
player.describe()
```

Execution:

1. `Players()` creates a new `Players` object.
2. Its properties start with their initial values: `volume` is 50 and `title` is `"None"`.
3. `describe()` reads the current properties and prints them.
4. Assignments change the mutable `var` properties.
5. Calling `describe()` again prints the updated values.

Output:

```text
Playing None at volume 50
Playing Intro at volume 80
```

Each call to `Players()` creates a separate object with its own property values.

## 25. Primary constructors and properties

Properties can be declared directly in a class constructor:

```kotlin
class Song(val title: String, val artist: String) {
    fun label() = "$title - $artist"
}
```

This creates a `Song` with two read-only properties:

```kotlin
val song = Song("Intro", "The xx")
println(song.title)
println(song.label())
```

The constructor parameters become properties because they have `val` or `var`:

```kotlin
class PracticeSong(
    val title: String,
    var playCount: Int = 0
)
```

`title` cannot be reassigned, but `playCount` can:

```kotlin
val song = PracticeSong("Intro")
song.playCount++
```

The default value means `PracticeSong("Intro")` automatically starts with a play count of zero.

## 26. Regular class versus data class

These two classes contain similar data:

```kotlin
class Song1(val title: String, val artist: String)
data class Song2(val title: String, val artist: String)
```

A regular class does not automatically create a useful text representation or value-based equality. Printing it may produce something like:

```text
Song1@1b6d3586
```

Two regular objects with the same property values are still different object instances:

```kotlin
val a1 = Song1("Intro", "The xx")
val a2 = Song1("Intro", "The xx")
println(a1 == a2)  // false
```

A `data class` is designed to hold data. Kotlin generates useful `toString()`, `equals()`, `hashCode()`, and `copy()` functions:

```kotlin
val b1 = Song2("Intro", "The xx")
val b2 = Song2("Intro", "The xx")
println(b1)        // Song2(title=Intro, artist=The xx)
println(b1 == b2)  // true
```

Data-class equality compares the property values instead of only comparing object identity.

### `copy()` on a data class

```kotlin
val original = Song2("Intro", "The xx")
val changed = original.copy(title = "Islands")
```

`copy()` creates a new object while keeping the original unchanged:

```text
original -> Song2(title=Intro, artist=The xx)
changed  -> Song2(title=Islands, artist=The xx)
```

Use a data class when the main purpose of the type is to represent data.

## 27. Interfaces

An interface is a contract. It declares what implementing classes must provide, but it does not require every class to implement the behavior in the same way.

```kotlin
interface Playable {
    val name: String
    fun play()
}
```

A class implements an interface with `:` and must use `override`:

```kotlin
class LocalPlayer : Playable {
    override val name = "Local"
    override fun play() = println("$name: playing from storage")
}
```

Another class can implement the same contract differently:

```kotlin
class StreamPlayer : Playable {
    override val name = "Stream"
    override fun play() = println("$name: streaming from internet")
}
```

Because both classes are `Playable`, one function can accept either one:

```kotlin
fun startMusic(player: Playable) {
    player.play()
}

startMusic(LocalPlayer())
startMusic(StreamPlayer())
```

The function depends on the interface, not on a specific implementation. The correct overridden `play()` function is chosen at runtime. This allows different implementations to be used through the same type.

### Interface example with shapes

```kotlin
interface Shape {
    fun area(): Int
}

class Square(private val side: Int) : Shape {
    override fun area() = side * side
}

class Rect(private val width: Int, private val height: Int) : Shape {
    override fun area() = width * height
}
```

Both shapes satisfy the `Shape` contract, so this function can accept either:

```kotlin
fun printArea(shape: Shape) {
    println("Area is ${shape.area()}")
}
```

`private` means the property can be used inside its class but cannot be accessed directly from outside:

```kotlin
printArea(Square(5))  // Area is 25
printArea(Rect(5, 10)) // Area is 50
```

## 28. Singleton objects

An `object` declaration creates exactly one instance automatically:

```kotlin
object Logger {
    fun log(message: String) = println("LOG: $message")
}
```

There is no need to write `Logger()`:

```kotlin
Logger.log("App started")
```

Every caller uses the same `Logger` object. This is useful for shared functionality or shared application state:

```kotlin
object PlayStats {
    var totalPlays = 0

    fun record() {
        totalPlays++
    }
}

PlayStats.record()
PlayStats.record()
println(PlayStats.totalPlays)  // 2
```

`object` is different from a normal class:

- A class can create many instances.
- An object declaration has one instance.
- A normal class is created with `ClassName()`.
- An object is accessed directly with `ObjectName`.

## 29. Constants with `const val`

The practice example contains:

```kotlin
object PracticeAppInfo {
    const val name = "Music Player"

    fun version(): String = "1.0"
}
```

`const val` is a compile-time constant. It must be a top-level property or a property inside an `object`/`companion object`, and its value must be known at compile time.

Use it for fixed values such as names, keys, or configuration constants:

```kotlin
println(PracticeAppInfo.name)
```

`const val` is not used for values calculated at runtime, such as the result of a function.

## 30. Enums

An enum is a fixed set of named choices:

```kotlin
enum class RepeatMode {
    OFF, ONE, ALL
}
```

The variable can contain only one of the declared values:

```kotlin
var mode = RepeatMode.OFF
mode = RepeatMode.ALL
```

This would be invalid because the value was not declared:

```kotlin
// mode = RepeatMode.SOMETHING
```

Enums work well with `when`:

```kotlin
fun label(mode: RepeatMode): String = when (mode) {
    RepeatMode.OFF -> "Repeat off"
    RepeatMode.ONE -> "Repeat one song"
    RepeatMode.ALL -> "Repeat all songs"
}
```

Because all enum values are listed, Kotlin can check that the `when` handles every case.

### `entries` and `ordinal`

The practice extension moves to the next enum value:

```kotlin
fun PracticeRepeatMode.next(): PracticeRepeatMode {
    val modes = PracticeRepeatMode.entries
    return modes[(ordinal + 1) % modes.size]
}
```

- `entries` contains all enum values in declaration order: `[OFF, ONE, ALL]`.
- `ordinal` is the current value's zero-based position.
- `% modes.size` wraps the result back to the beginning.

For `ALL`, the ordinal is 2:

```text
(2 + 1) % 3 = 0
```

So the next value after `ALL` is `OFF`.

## 31. Sealed interfaces and sealed classes

A sealed type represents a fixed set of possible kinds. It is useful when a value can have different states and each state may carry different data.

```kotlin
sealed interface LoadState

class Loading : LoadState
class Success(val songs: List<String>) : LoadState
class Error(val message: String) : LoadState
```

The possible states are:

- `Loading`, with no extra data.
- `Success`, carrying a list of songs.
- `Error`, carrying an error message.

Handle the states with type checks:

```kotlin
fun describe(state: LoadState): String {
    return when (state) {
        is Loading -> "Loading..."
        is Success -> "Got ${state.songs.size} songs"
        is Error -> "Failed: ${state.message}"
    }
}
```

`is` checks which implementation the object has. After `is Success`, Kotlin smart-casts `state` to `Success`, so `state.songs` is available.

Unlike a simple enum, sealed subclasses can carry different data. Unlike an open interface, the set of known cases is restricted, allowing Kotlin to verify an exhaustive `when`.

Example results:

```kotlin
describe(Loading())                         // Loading...
describe(Success(listOf("Intro", "Outro"))) // Got 2 songs
describe(Error("No internet"))              // Failed: No internet
```

## 32. Generics

A generic type uses a type parameter as a placeholder. The same class or function can then work with different types while preserving type safety.

```kotlin
class Box<T>(val item: T)
```

`T` is replaced by the actual type when an object is created:

```kotlin
val numberBox = Box(5)       // Box<Int>
val textBox = Box("Intro")   // Box<String>
```

Kotlin knows the type of each item:

```kotlin
println(numberBox.item + 1)       // 6
println(textBox.item.uppercase())  // INTRO
```

A generic function can work with lists of any type:

```kotlin
fun <T> firstOrDefault(list: List<T>, default: T): T {
    return if (list.isEmpty()) default else list[0]
}
```

The `<T>` before the function name declares the type parameter. The same `T` is used for the list elements, the default value, and the return value, so all three have a compatible type:

```kotlin
firstOrDefault(listOf(1, 2), 0)             // 1
firstOrDefault(emptyList<String>(), "none") // none
```

Generics prevent unsafe mixing of unrelated types while avoiding duplicate implementations for `Int`, `String`, and other types.

## 33. Day 3 design summary

The concepts in `KotlinDay3.kt` solve different design problems:

| Concept | Main purpose |
|---|---|
| Class | Create objects with properties and behavior |
| Data class | Represent data with value-based equality and `copy()` |
| Interface | Define a contract with multiple implementations |
| `object` | Create one shared singleton instance |
| `enum class` | Represent a small fixed list of choices |
| Sealed type | Represent a fixed set of states with different data |
| Generic `<T>` | Reuse code safely with many types |

When reading object-oriented Kotlin, ask:

1. What data does this type hold?
2. What behavior does this type provide?
3. Is this a normal class, a data class, or a singleton object?
4. Does it implement a contract through an interface?
5. Is the set of possible values best represented by an enum or a sealed type?
6. Can a generic type make this code reusable without losing type safety?
