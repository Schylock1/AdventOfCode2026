import java.util.Scanner

fun main() {
    val sc = Scanner(System.`in`)
    val input = mutableListOf<List<Char>>()
    var line = sc.nextLine()
    while (line.isNotEmpty()) {
        input.add(line.toList())
        line = sc.nextLine()
    }
    var counter = 0

    input.forEach { line ->
        val alreadyThere = mutableSetOf<Char>()
        val numberOfDisChars = line.count { c -> c != '?' && alreadyThere.add(c) }
        if (numberOfDisChars <= 1) counter++
        else {
            counter += countCost(line)
        }
    }
    println(counter)
}

fun countCost(line: List<Char>): Int {
    for (k in 2..line.size) {
        val compareTo = CharArray(k) { '?' }
        var fits = true
        for (i in line.indices) {
            if (line[i] == '?') continue
            if (compareTo[i % k] == '?') compareTo[i % k] = line[i]
            else if (compareTo[i % k] != line[i]) {
                fits = false
                break
            }
        }
        if (fits) return k
    }
    return line.size
}