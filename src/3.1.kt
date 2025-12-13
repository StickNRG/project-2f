import java.util.*
import kotlin.system.exitProcess

fun main() {
    try {
        val rows = readPositiveInt("Vvedite kol-vo strok: ")
        val cols = readPositiveInt("Vvedite kol-vo slobtsov: ")

        val array = Array(rows) { IntArray(cols) }
        println("\nVvedite $rows strok po $cols 3-ehznachnyh: ")

        for (i in 0 until rows) {
            for (j in 0 until cols) {
                array[i][j] = readThreeDigitNumber("element [$i][$j]: ")
            }
        }

        println("\nVvedyonniy massiv: ")
        printArray(array)

        val uniqueDigits = countUniqueDigits(array)

        println("\nV massive ispolzovano $uniqueDigits razlichnyh tsifr")

    } catch (e: Exception) {
        println("error: ${e.message}")
        exitProcess(1)
    }
}

fun readPositiveInt(prompt: String): Int {
    while (true) {
        try {
            print(prompt)
            val input = readln().trim()
            val value = input.toInt()

            if (value <= 0) {
                println("error - chislo menshe 0 ")
                continue
            }

            return value
        } catch (e: NumberFormatException) {
            println("error - ne tseloe chislo" )
        }
    }
}

fun readThreeDigitNumber(prompt: String): Int {
    while (true) {
        try {
            print(prompt)
            val input = readln().trim()
            val value = input.toInt()

            if (value < 100 || value > 999) {
                println("error - ne 3-ehznachnoe chislo")
                continue
            }

            return value
        } catch (e: NumberFormatException) {
            println("error - ne tseloe chislo")
        }
    }
}

fun printArray(array: Array<IntArray>) {
    for (row in array) {
        for (element in row) {
            print("$element\t")
        }
        println()
    }
}

fun countUniqueDigits(array: Array<IntArray>): Int {
    val uniqueDigits = mutableSetOf<Char>()

    for (row in array) {
        for (number in row) {
            number.toString().forEach { digit ->
                uniqueDigits.add(digit)
            }
        }
    }

    return uniqueDigits.size
}