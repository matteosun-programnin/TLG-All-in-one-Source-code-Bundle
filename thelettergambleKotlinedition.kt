//Kotlin Presents

//The Letter Gamble (Kotlin Edition)
//Digital slot machine


import kotlin.random.Random

val LETTERS = listOf("A", "B", "C", "D", "E")

fun spinRow(): List<String> {
    return List(3) { LETTERS[Random.nextInt(LETTERS.size)] }
}

fun printRow(row: List<String>) {
    println("---------")
    println(row.joinToString(" | "))
    println("---------")
}

fun getPayout(row: List<String>, bet: Int): Int {
    if (row[0] == row[1] && row[1] == row[2]) {
        return when (row[0]) {
            "A" -> bet * 3
            "B" -> bet * 4
            "C" -> bet * 5
            "D" -> bet * 10
            "E" -> bet * 20
            else -> 0
        }
    }
    return 0
}

fun main() {
    var balance = 100

    println("-The Letter Gamble-")
    println("-------------------")
    println("Letters: A B C D E ")
    println("-------------------")

    while (balance > 0) {
        println("Current Balance: $$balance")
        print("Place your bets here: ")

        val rawInput = readlnOrNull() ?: break
        val betText = rawInput.trim()

        if (betText.isEmpty() || !betText.all { it in '0'..'9' }) {
            println("wrong bet dude, i said the VALID bet")
            continue
        }

        val bet = betText.toIntOrNull()
        if (bet == null) {
            println("wrong bet dude, i said the VALID bet")
            continue
        }

        if (bet > balance) {
            println("Insufficient Funds")
            continue
        }

        if (bet <= 0) {
            println("bet must be GREATER than 0")
            continue
        }

        balance -= bet

        val row = spinRow()
        println("Spinning...\n")
        printRow(row)

        val payout = getPayout(row, bet)

        if (payout > 0) {
            println("You won $$payout, so GG moment")
        } else {
            println("Sorry, you've lost this round")
        }

        balance += payout

        if (balance <= 0) {
            break
        }

        print("Do you want to spin again? (Y/N): ")
        val againRaw = readlnOrNull() ?: break
        val playAgain = againRaw.trim().uppercase().firstOrNull()

        if (playAgain != 'N') {
            continue
        }

        if (playAgain != 'Y') {
            break
        }
    }

    println("Game's over, Your final balance is $$balance and try it again")
}


//NOTE - please do not mess or clean this code up because if you do that, this will not work