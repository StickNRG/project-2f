import kotlin.collections.HashMap

fun main() {
    try {
        val words = inputWordsWithSpaces()
        val groupedWords = groupWordsByLetters(words)
        displayResult(groupedWords)
    } catch (e: Exception) {
        println("Ошибка: ${e.message}")
    }
}

fun inputWordsWithSpaces(): List<String> {
    while (true) {
        try {
            println("\nВведите слова через пробел:")
            print("> ")

            val input = readlnOrNull()?.trim() ?: ""

            if (input.isEmpty()) {
                throw IllegalArgumentException("пусто")
            }

            // Разделяем ввод по пробелам
            val words = input.split("\\s+".toRegex())
                .filter { it.isNotBlank() }
                .toList()

            if (words.isEmpty()) {
                throw IllegalArgumentException("ошибка")
            }

            // Проверяем, что все слова состоят только из букв
            words.forEach { word ->
                if (!word.matches(Regex("[a-zA-Zа-яА-Я]+"))) {
                    throw IllegalArgumentException("'$word' Используйте только буквы.")
                }
            }

            return words

        } catch (e: IllegalArgumentException) {
            println("Ошибка: ${e.message}")
        }
    }
}

fun groupWordsByLetters(words: List<String>): List<List<String>> {
    val groupsMap = HashMap<String, MutableList<String>>()

    for (word in words) {
        val normalizedWord = word.lowercase()
        val key = normalizedWord.toCharArray().sorted().joinToString("")
        groupsMap.getOrPut(key) { mutableListOf() }.add(normalizedWord)
    }

    return groupsMap.values
        .map { it.distinct() }
        .filter { it.isNotEmpty() }
        .toList()
}

fun displayResult(groups: List<List<String>>) {
    println("\nРезультат:")

    if (groups.isEmpty()) {
        println("Не удалось сгруппировать слова")
        return
    }

    groups.forEachIndexed { index, group ->
        println("${index + 1}. ${group.joinToString(", ")}")
    }
}