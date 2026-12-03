//Swift Presents

//The Letter Gamble (Swift Edition)
//Digital slot machine


import Foundation

let letters = ["A", "B", "C", "D", "E"]

func spinRow() -> [String] {
    return [
        letters.randomElement()!,
        letters.randomElement()!,
        letters.randomElement()!
    ]
}

func printRow(_ row: [String]) {
    print("---------")
    print(row.joined(separator: " | "))
    print("---------")
}

func getPayout(row: [String], bet: Int) -> Int {
    if row[0] == row[1] && row[1] == row[2] {
        switch row[0] {
        case "A":
            return bet * 3
        case "B":
            return bet * 4
        case "C":
            return bet * 5
        case "D":
            return bet * 10
        case "E":
            return bet * 20
        default:
            break
        }
    }
    return 0
}

func main() {
    var balance = 100

    print("-The Letter Gamble-")
    print("-------------------")
    print("Letters: A B C D E ")
    print("-------------------")

    while balance > 0 {
        print("Current Balance: $\(balance)")
        print("Place your bets here: ", terminator: "")

        guard let rawInput = readLine() else {
            break
        }

        let betText = rawInput.trimmingCharacters(in: .whitespacesAndNewlines)

        if betText.isEmpty || !betText.allSatisfy({ $0.isASCII && $0.isNumber }) {
            print("wrong bet dude, i said the VALID bet")
            continue
        }

        guard let bet = Int(betText) else {
            print("wrong bet dude, i said the VALID bet")
            continue
        }

        if bet > balance {
            print("Insufficient Funds")
            continue
        }

        if bet <= 0 {
            print("bet must be GREATER than 0")
            continue
        }

        balance -= bet

        let row = spinRow()
        print("Spinning...\n")
        printRow(row)

        let payout = getPayout(row: row, bet: bet)

        if payout > 0 {
            print("You won $\(payout), so GG moment")
        } else {
            print("Sorry, you've lost this round")
        }

        balance += payout

        if balance <= 0 {
            break
        }

        print("Do you want to spin again? (Y/N): ", terminator: "")
        guard let againRaw = readLine() else {
            break
        }

        let playAgain = againRaw.trimmingCharacters(in: .whitespacesAndNewlines).uppercased()
        let playAgainChar = playAgain.first

        if playAgainChar != "N" {
            continue
        }

        if playAgainChar != "Y" {
            break
        }
    }

    print("Game's over, Your final balance is $\(balance) and try it again")
}

main()



//NOTE - please do not mess or clean this code up because if you do that, this will not work