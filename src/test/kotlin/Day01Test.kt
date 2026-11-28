import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.shouldNotBe

class Day01Part1Test :
    FunSpec(
        {
            test("it reads the input") {
                val testInput = readTestInputForDay(1)

                testInput shouldNotBe null
            }
        },
    )

class Day01Part2Test :
    FunSpec(
        {
            test("it calculates the first similarity") {
                val testInput = readTestInputForDay(1)

                testInput shouldNotBe null
            }
        },
    )
