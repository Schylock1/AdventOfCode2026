import java.util.Scanner

fun main() {
    val sc = Scanner(System.`in`)
    var seed = sc.nextLine().drop(6)
    val pStart = sc.nextLine().drop(16).toInt()
    val pLength = sc.nextLine().drop(17).toInt()

    var iterations = 0
    while (seed.length < pStart+pLength) {
        iterations++
        seed += seed.substring(iterations-1, 2*iterations-1).reversed()
    }
    println(seed.subSequence(pStart-1, pStart+pLength-1))
}