import java.util.Scanner

fun main() {
    val sc = Scanner(System.`in`)
    var acc: Long = 2026
    var line = sc.nextLine()
    while (line.isNotEmpty()) {
        acc = accumulate(acc, line)
        line = sc.nextLine()
    }
    println(acc)
}

fun accumulate(acc: Long, instruction: String): Long {
    val instruction = instruction.drop(6).split(" ")
    val size = instruction.size
    if (instruction.contains("if")){
        if (instruction[size-2].equals("<")){
            if (acc >= instruction[size-1].toLong()) return acc
        } else if (instruction[size-2].equals(">")){
            if (acc <= instruction[size-1].toLong()) return acc
        } else throw IllegalArgumentException()
    }
    if (instruction.first().equals("acc")) return acc + instruction[2].toLong()
    else return instruction[0].toLong() - acc
}