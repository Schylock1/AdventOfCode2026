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

    input.forEachIndexed { x1, line ->
        line.forEachIndexed { y1, c ->
            if (c == '#'){
                for (x2 in x1+1..<input[0].size){
                    for (y2 in y1..<input.size){
                        if (input[x2][y2] == '#'){
                            if ((x2-(y2-y1) in 0..<input[0].size) && (y2+(x2-x1) in 0..<input.size) && input[x2-(y2-y1)][y2+(x2-x1)] == '#')
                                if ((x1-(y2-y1) in 0..<input[0].size) && (y1+(x2-x1) in 0..<input.size) && input[x1-(y2-y1)][y1+(x2-x1)] == '#')
                                    counter++
                        }
                    }
                }
            }
        }
    }
    println(counter)
}