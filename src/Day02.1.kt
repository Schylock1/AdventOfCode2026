import java.util.Scanner

fun main() {
    val sc = Scanner(System.`in`)
    val program = sc.nextLine().toMutableList()
    val colors = arrayOf('r', 'o', 'y', 'g', 'b', 'v')
    var pointer = 0
    var pointerChanges = 0
    while (program.isNotEmpty()) {
        val instruction = program.removeFirst()
        pointer = (pointer + 1) % 6
        pointerChanges++
        while (colors[pointer] != instruction) {
            pointer = (pointer + 1) % 6
            pointerChanges++
        }
    }
    println(pointerChanges)
}
