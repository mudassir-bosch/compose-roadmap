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
