fun main() {
    fun part1(input: List<String>): Int = input.size

    fun part2(input: List<String>): Int = input.size

    // Test if implementation meets criteria from the description, like:
    check(part1(listOf("test_input")) == 1)

    // Or read a large test input from the `src/Day01_test.txt` file:
    val testInput = readInput("Day01_test")
    check(part1(testInput) == 1)

    // Read the input from the `src/Day01.txt` file.
    val input = readInput("Day01")
    part1(input).println()
    part2(input).println()
}

fun calculateProductOfMostCommonIds(testInput: List<String>): Long {
    val ids = testInput.map { it.toInt() }

    val countsOfIds = ids.groupingBy { it }.eachCount()

    val idsSortedByCount = countsOfIds.entries.sortedByDescending { it.value }.associate { it.toPair() }
    val topThree = idsSortedByCount.toList().take(3)

    val top3ids = topThree.map { it.first.toLong() }
    val total = top3ids.fold(1L) { acc, n -> acc * n }
    return total
}

fun calculateProductOfLeastCommonIds(testInput: List<String>): Long {
    val ids = testInput.map { it.toInt() }

    val countsOfIds = ids.groupingBy { it }.eachCount()

    val idsSortedByCount = countsOfIds.entries.sortedBy { it.value }.associate { it.toPair() }
    val topThree = idsSortedByCount.toList().take(3)

    val top3ids = topThree.map { it.first.toLong() }
    val total = top3ids.fold(1L) { acc, n -> acc * n }
    return total
}
