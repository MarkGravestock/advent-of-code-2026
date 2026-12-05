import io.kotest.core.spec.style.FunSpec
import io.kotest.data.forAll
import io.kotest.data.row
import io.kotest.matchers.shouldBe

class Day02Part1Test :
    FunSpec(
        {
            test("it calculates the distance to the next colour in the program") {
                forAll(
                    row('o', 'r', 1),
                    row('b', 'o', 3),
                    row('b', 'b', 6),
                    row('v', 'b', 1),
                    row('b', 'v', 5),
                ) { programInput, currentWaypoint, expectedDistance ->
                    val distance = calculateDistanceToNextWaypoint(currentWaypoint, programInput)

                    distance shouldBe expectedDistance
                }
            }

            test("it calculates the total distance for the program") {
                forAll(
                    row("obbvb", 16),
                    row("roygbv", 11),
                    row("vbgyor", 30),
                    row("vvvvvv", 35),
                ) { testProgram, expectedDistance ->
                    val totalDistance = runProgramToCalculateDistance(testProgram)

                    totalDistance shouldBe expectedDistance
                }
            }

            test("it calculates the total distance for Day 2 input")
            {
                val testInput = readInputForDay(2)

                val totalDistance = runProgramToCalculateDistance(testInput.first())

                totalDistance shouldBe 3930
            }
        },
    )

private fun runProgramToCalculateDistance(testProgram: String): Int {
    val start = 'r'
    var currentWaypoint = start
    var totalDistance = 0

    for (instruction in testProgram) {
        totalDistance += calculateDistanceToNextWaypoint(currentWaypoint, instruction)
        currentWaypoint = instruction
    }
    return totalDistance
}

private fun calculateDistanceToNextWaypoint(
    currentWaypoint: Char,
    programInput: Char,
): Int {
    val waypoints = "roygbv"

    val currentPosition = waypoints.indexOf(currentWaypoint)

    val nextPosition = waypoints.indexOf(programInput)

    val distance =
        if (nextPosition > currentPosition) {
            nextPosition - currentPosition
        } else {
            waypoints.length - currentPosition + nextPosition
        }
    return distance
}

class Day02Part2Test :
    FunSpec(
        {
            test("it calculates the product of the least common IDs in the test data") {
                val testInput = readTestInputForDay(1)

                val total = calculateProductOfLeastCommonIds(testInput)

                total shouldBe 193050
            }

            test("it calculates the product of the least common IDs in the real data") {
                val testInput = readInputForDay(1)

                val total = calculateProductOfLeastCommonIds(testInput)

                total shouldBe 27766011
            }
        },
    )
