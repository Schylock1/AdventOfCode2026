import java.util.Scanner

fun main() {
    val sc = Scanner(System.`in`)
    val input = mutableListOf<Char>()
    var line = sc.nextLine()
    while (line.isNotEmpty()) {
        line.toList().forEach { input.add(it) }
        line = sc.nextLine()
    }
    println(countCost(input)) //Function from Day04.1
}