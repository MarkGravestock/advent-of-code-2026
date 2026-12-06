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
            test("it find the best next instruction to maximize the distance to the next waypoint") {
                forAll(
                    row("rybryb", 'r', 'r'),
                    row("ybryb", 'r', 'r'),
                    row("ybyb", 'r', 'b'),
                    row("yyb", 'b', 'b'),
                    row("yy", 'b', 'y'),
                    row("y", 'y', 'y'),
                ) { testProgram, currentWaypoint, expectedBestInstruction ->
                    val bestInstruction = findBestInstruction(testProgram, currentWaypoint)

                    bestInstruction shouldBe expectedBestInstruction
                }
            }

            test("it calculates the total distance for the program") {
                forAll(
                    row("rybryb", 32),
                    row("vrvbvg", 33),
                    row("groovyyoyo", 55),
                    row("roygbvroygbvroygbv", 103),
                ) { testProgram, expectedDistance ->
                    val totalDistance = calculateFurthestDistanceForProgram(testProgram)

                    totalDistance shouldBe expectedDistance
                }
            }

            test("it calculates the furthest distance for Day 2 input")
            {
                val testInput = readInputForDay(2)

                val totalDistance = calculateFurthestDistanceForProgram(testInput.first())

                totalDistance shouldBe 6433
            }
        },
    )

private fun calculateFurthestDistanceForProgram(testProgram: String): Int {
    var remainingProgram = testProgram
    var currentWaypoint = 'r'
    var totalDistance = 0

    while (remainingProgram.isNotEmpty()) {
        val bestInstruction = findBestInstruction(remainingProgram, currentWaypoint)
        totalDistance += calculateDistanceToNextWaypoint(currentWaypoint, bestInstruction)
        currentWaypoint = bestInstruction
        remainingProgram = remainingProgram.replaceFirst(bestInstruction.toString(), "")
    }
    return totalDistance
}

private fun findBestInstruction(
    testProgram: String,
    currentWaypoint: Char,
): Char {
    var bestInstruction: Char? = null

    var bestDistance = 0
    for (instruction in testProgram) {
        val distance = calculateDistanceToNextWaypoint(currentWaypoint, instruction)
        if (distance > bestDistance) {
            bestDistance = distance
            bestInstruction = instruction
        }
    }
    return bestInstruction!!
}
