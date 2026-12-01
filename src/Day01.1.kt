import java.util.Scanner

fun main() {
    val sc = Scanner(System.`in`)
    val ids = mutableMapOf<Int, Int>()
    var line = sc.nextLine()
    while(line.isNotEmpty()) {
        val id = line.toString().toInt()
        ids[id] = (ids[id] ?: 0) + 1
        line = sc.nextLine()
    }
    val sorted = ids.entries.sortedByDescending { it.value }
    println(sorted[0].key*sorted[1].key*sorted[2].key)
}