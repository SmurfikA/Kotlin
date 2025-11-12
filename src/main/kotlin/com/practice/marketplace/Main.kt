package com.practice.marketplace

fun main() {
    val products = listOf(
        Product(1, "Laptop", 1200.50),
        Product(2, "Mouse", 25.99),
        Product(3, "Keyboard", 75.00),
        Product(4, "Monitor", 299.99)
    )

    val cart = Cart()
    val addAction = AddProductAction()
    val removeAction = RemoveProductAction()
    val viewAction = ViewCartAction()

    while (true) {
        println("\n=== Marketplace ===")
        println("+----+-----------+--------+")
        println("| ID | Product   | Price  |")
        println("+----+-----------+--------+")
        for (p in products) {
            println("| %-2d | %-9s | $%-5.2f |".format(p.id, p.name, p.price))
        }
        println("+----+-----------+--------+")
        println("Choose action: add <id>, remove <id>, view, exit")

        val input = readLine()?.trim() ?: continue
        if (input == "exit") break

        when {
            input.startsWith("add") -> {
                val id = input.split(" ").getOrNull(1)?.toIntOrNull()
                val product = products.find { it.id == id }
                addAction.execute(cart, product)
            }

            input.startsWith("remove") -> {
                val id = input.split(" ").getOrNull(1)?.toIntOrNull()
                val product = products.find { it.id == id }
                removeAction.execute(cart, product)
            }

            input == "view" -> {
                viewAction.execute(cart)
            }
            else -> println("Invalid command.")
        }
    }
}
