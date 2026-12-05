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

private const val IDS_TO_MULTIPLY = 3

fun calculateProductOfMostCommonIds(input: List<String>): Long =
    productOfIdsRankedBy(
        input,
        compareByDescending {
            it.value
        },
    )

fun calculateProductOfLeastCommonIds(input: List<String>): Long = productOfIdsRankedBy(input, compareBy { it.value })

private fun productOfIdsRankedBy(
    input: List<String>,
    order: Comparator<Map.Entry<Int, Int>>,
): Long =
    input
        .map { it.toInt() }
        .groupingBy { it }
        .eachCount()
        .entries
        .sortedWith(order)
        .take(IDS_TO_MULTIPLY)
        .fold(1L) { product, (id, _) -> product * id }
