fun main() {
    println("Enter the number")
    val number = readLine()!!.toInt()
    println(numberToWords1(number))
}

fun numberToWords1(number: Int): String {

    val ones = arrayOf("", "bir", "iki", "üç", "dört", "beş", "altı", "yedi", "sekiz", "dokuz")
    val tens = arrayOf("", "on", "yirmi", "otuz", "kırk", "elli", "altmış", "yetmiş", "seksen", "doksan")

    var result = ""
    if (number == 0)
        result = "sıfır"
    else if (number < 10)
        result = ones[number]
    else if (number < 100)
        result = tens[number / 10] + " " + ones[number % 10]
    else if (number < 1000) {
        if (number / 100 < 2)
            result = " yüz " + tens[number % 100 / 10] + " " + ones[number % 10]
        else
            result = ones[number / 100] + " yüz " + tens[number % 100 / 10] + " " + ones[number % 10]
    } else if (number < 10000) {
        if (number / 1000 < 2) {
            result =
                " bin " + ones[number % 1000 / 100] + " yüz " + tens[number % 100 / 10] + " " + ones[number % 10]
        } else {
            result =
                ones[number / 1000] + " bin " + ones[number % 1000 / 100] + " yüz " + tens[number % 100 / 10] + " " + ones[number % 10]
        }
    } else
        result = "out of range"
    return "read of the number: " + result

}
