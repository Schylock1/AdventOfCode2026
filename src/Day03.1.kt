import java.util.Scanner

fun main() {
    val sc = Scanner(System.`in`)
    val input = mutableListOf<List<Char>>()
    var line = sc.nextLine()
    while (line.isNotEmpty()) {
        input.add(line.toList())
        line = sc.nextLine()
    }
    println(countSquares(input))
}

fun countSquares(input: List<List<Char>>): Int {
    val visited = mutableSetOf<List<Int>>()
    return countSquares(input, 0, input.size-1, 0, input[0].size-1, visited)
}

fun countSquares(input: List<List<Char>>, x1: Int, x2: Int, y1: Int, y2: Int, visited: MutableSet<List<Int>>): Int {
    if (x1 == x2 || y1 == y2) return 0
    if (!visited.add(listOf(x1, x2, y1, y2))) return 0

    var result = 0
    if (input[x1][y1] == '#' && input[x2][y1] == '#' && input[x1][y2] == '#' && input[x2][y2] == '#') result++
    return (result +
            countSquares(input, x1+1, x2, y1+1, y2, visited) +
            countSquares(input, x1+1, x2, y1, y2-1, visited) +
            countSquares(input, x1, x2-1, y1+1, y2, visited) +
            countSquares(input, x1, x2-1, y1, y2-1, visited))
}
