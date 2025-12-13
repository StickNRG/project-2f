import kotlin.math.absoluteValue

fun main() {
    try {
        val alphabet = "АБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЬЫЪЭЮЯ"

        val charToNumber = mapOf(
            'А' to 21, 'Б' to 13, 'В' to 4, 'Г' to 20, 'Д' to 22,
            'Е' to 1, 'Ё' to 25, 'Ж' to 12, 'З' to 24, 'И' to 14,
            'Й' to 2, 'К' to 28, 'Л' to 9, 'М' to 23, 'Н' to 3,
            'О' to 29, 'П' to 6, 'Р' to 16, 'С' to 15, 'Т' to 11,
            'У' to 26, 'Ф' to 5, 'Х' to 30, 'Ц' to 27, 'Ч' to 8,
            'Ш' to 18, 'Щ' to 10, 'Ь' to 33, 'Ы' to 31, 'Ъ' to 32,
            'Э' to 19, 'Ю' to 7, 'Я' to 17
        )

        val numberToChar = charToNumber.entries.associate { (key, value) -> value to key }

        val allNumbers = (1..33).toSet()
        val presentNumbers = charToNumber.values.toSet()
        if (allNumbers != presentNumbers) {
            throw IllegalArgumentException("Должны быть все номера")
        }

        println("Введите ключевое слово:")
        val keyword = readlnOrNull()?.trim()?.uppercase()
        if (keyword.isNullOrEmpty()) {
            throw IllegalArgumentException("тут пусто")
        }
        if (!keyword.all { it in alphabet }) {
            throw IllegalArgumentException("только русские буквы")
        }

        println("Введите сообщение для шифрования:")
        val message = readlnOrNull()?.trim()?.uppercase()
        if (message.isNullOrEmpty()) {
            throw IllegalArgumentException("пусто тут")
        }
        if (!message.all { it in alphabet }) {
            throw IllegalArgumentException("только русские буквы")
        }

        val encryptedMessage = encryptMessage(message, keyword, charToNumber, numberToChar, alphabet)

        println("\nРезультаты:")
        println("Исходное сообщение: $message")
        println("Ключевое слово: $keyword")
        println("Зашифрованное сообщение: $encryptedMessage")

    } catch (e: Exception) {
        println("Ошибка: ${e.message}")
    }
}

fun encryptMessage(
    message: String,
    keyword: String,
    charToNumber: Map<Char, Int>,
    numberToChar: Map<Int, Char>,
    alphabet: String
): String {
    val result = StringBuilder()

    for (i in message.indices) {
        val messageChar = message[i]
        val keywordChar = keyword[i % keyword.length]

        val messageNumber = charToNumber[messageChar] ?: throw IllegalArgumentException(
            "Символ '$messageChar' не найден в таблице"
        )

        val keyNumber = charToNumber[keywordChar] ?: throw IllegalArgumentException(
            "Символ ключа '$keywordChar' не найден в таблице"
        )

        val newNumber = ((messageNumber - 1 + keyNumber) % 33) + 1

        val encryptedChar = numberToChar[newNumber] ?: throw IllegalArgumentException(
            "Номер $newNumber не найден в таблице"
        )

        result.append(encryptedChar)
    }

    return result.toString()
}