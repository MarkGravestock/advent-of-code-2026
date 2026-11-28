import java.math.BigInteger
import java.security.MessageDigest
import kotlin.io.path.Path
import kotlin.io.path.readLines

fun dayFilePart(day: Int) = "Day${day.toString().padStart(2, '0')}"

fun readInputForDay(day: Int) = readInput(dayFilePart(day))

fun readTestInputForDay(day: Int) = readInput("${dayFilePart(day)}_test")

fun readTestInputForDay(
    day: Int,
    number: Int,
) = readInput("${dayFilePart(day)}_test$number")

fun readInput(name: String) = Path("src/main/resources/$name.txt").readLines()

/**
 * Converts string to md5 hash.
 */
private const val HEX_RADIX = 16
private const val MD5_HEX_LENGTH = 32

fun String.md5() =
    BigInteger(1, MessageDigest.getInstance("MD5").digest(toByteArray()))
        .toString(HEX_RADIX)
        .padStart(MD5_HEX_LENGTH, '0')

/**
 * The cleaner shorthand for printing output.
 */
fun Any?.println() = println(this)
