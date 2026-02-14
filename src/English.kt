fun main() {
    println("Enter the number:")
    val number = readLine()!!.toInt()
    println(numberToWords(number))
}

fun numberToWords(number: Int): String {
    val below_20 = arrayOf(
        "", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine", "ten", "eleven", "twelve", "thirteen", "fourteen", "fifteen", "sixteen", "seventeen", "eighteen", "nineteen"
    )
    val tens = arrayOf(
        "", "", "twenty", "thirty", "forty", "fifty", "sixty", "seventy", "eighty", "ninety"
    )
    if (number == 0) {
        return "zero"
    }

    return when {
        number < 20 -> below_20[number]
        number < 100 -> tens[number / 10] + (if (number % 10 != 0) " " + below_20[number % 10] else "")
        number < 1000 -> below_20[number / 100] + " hundred" +
                (if (number % 100 != 0) " " + numberToWords(number % 100) else "")

        else -> numberToWords(number / 1000) + " thousand" +
                (if (number % 1000 != 0) " " + numberToWords(number % 1000) else "")
    }
}
