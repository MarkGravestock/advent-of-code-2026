import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.collections.shouldContainAllInAnyOrder
import io.kotest.matchers.collections.shouldHaveSize
import io.kotest.matchers.shouldBe

class Day01Part1Test :
    FunSpec(
        {
            test("it calculates the product of the most common IDs in the test data") {
                val testInput = readTestInputForDay(1)

                val ids = testInput.map { it.toInt() }
                ids shouldHaveSize 21

                val countsOfIds = ids.groupingBy { it }.eachCount()
                countsOfIds[76] shouldBe 4

                val idsSortedByCount = countsOfIds.entries.sortedByDescending { it.value }.associate { it.toPair() }
                val topThree = idsSortedByCount.toList().take(3)

                topThree shouldHaveSize 3
                topThree shouldContainAllInAnyOrder
                    mapOf(
                        76 to 4,
                        57 to 6,
                        43 to 5,
                    ).toList()

                val top3ids = topThree.map { it.first.toLong() }
                val total = top3ids.fold(1L) { acc, n -> acc * n }

                total shouldBe 186276
            }

            test("it calculates the product of the most common IDs in the real data") {
                val testInput = readInputForDay(1)

                val ids = testInput.map { it.toInt() }

                val countsOfIds = ids.groupingBy { it }.eachCount()

                val idsSortedByCount = countsOfIds.entries.sortedByDescending { it.value }.associate { it.toPair() }
                val topThree = idsSortedByCount.toList().take(3)

                val top3ids = topThree.map { it.first.toLong() }
                val total = top3ids.fold(1L) { acc, n -> acc * n }

                total shouldBe 294403265
            }
        },
    )

class Day01Part2Test :
    FunSpec(
        {
            test("it calculates the product of the least common IDs in the test data") {
                val testInput = readTestInputForDay(1)

                val ids = testInput.map { it.toInt() }

                val countsOfIds = ids.groupingBy { it }.eachCount()

                val idsSortedByCount = countsOfIds.entries.sortedBy { it.value }.associate { it.toPair() }
                val topThree = idsSortedByCount.toList().take(3)

                val top3ids = topThree.map { it.first.toLong() }
                val total = top3ids.fold(1L) { acc, n -> acc * n }

                total shouldBe 193050
            }

            test("it calculates the product of the least common IDs in the real data") {
                val testInput = readInputForDay(1)

                val ids = testInput.map { it.toInt() }

                val countsOfIds = ids.groupingBy { it }.eachCount()

                val idsSortedByCount = countsOfIds.entries.sortedBy { it.value }.associate { it.toPair() }
                val topThree = idsSortedByCount.toList().take(3)

                val top3ids = topThree.map { it.first.toLong() }
                val total = top3ids.fold(1L) { acc, n -> acc * n }

                total shouldBe 27766011
            }
        },
    )
