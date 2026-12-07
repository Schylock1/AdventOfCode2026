import java.util.Scanner

fun main() {
    val sc = Scanner(System.`in`)
    val orders = sc.nextLine()
        .replace("[", "")
        .replace("]", "")
        .split(" ")

    val possibleNumbers = mutableSetOf(0)
    for (orderA in orders) {
        possibleNumbers.add(doOrder(0, orderA))
        for (orderB in orders) {
            possibleNumbers.add(doOrder(doOrder(0, orderA), orderB))
            for (orderC in orders) {
                possibleNumbers.add(doOrder(doOrder(doOrder(0, orderA), orderB), orderC))
            }
        }
    }
    println(possibleNumbers.sum())
}


fun doOrder(input: Int, order: String): Int {
    when {
        order.length == 1 -> {
            if (input == 0) return order.toInt()
            else return "$input$order".toInt()
        }
        order.first() == '*' -> return input*order[1].digitToInt()
        order.first() == '/' -> return input/order[1].digitToInt()
        order[1] == '-' -> {
            return input.toString().replace("${order.first()}", "${order.last()}").toInt()
        }
        order.first() == 'o' -> return input.toString(8).toInt()
        order.first() == 'b' -> {
            if (input.toString().length == 1) return 0
            else return input.toString().dropLast(1).toInt()
        }
    }
    throw IllegalArgumentException("Illegal order")
}