import java.util.Scanner

fun main() {
    val sc = Scanner(System.`in`)
    val orders = sc.nextLine()
        .replace("[", "")
        .replace("]", "")
        .split(" ")

    val possibleNumbers = mutableSetOf(0)
    val queue = ArrayDeque<Int>()
    queue.add(0)

    while (queue.isNotEmpty()) {
        val current = queue.removeFirst()
        for (order in orders) {
            val next = doOrder(current, order) //From Day 05.1
            if (next > 9999) continue
            if (possibleNumbers.add(next)) queue.add(next)
        }
    }
    println(possibleNumbers.sum())
}