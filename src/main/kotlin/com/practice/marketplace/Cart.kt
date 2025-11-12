package com.practice.marketplace

class Cart {

    private val _products: MutableList<Product> = mutableListOf()

    val products: List<Product> get() = _products

    fun addProduct(product: Product) {
        _products.add(product)
    }

    fun removeProduct(product: Product): Boolean {
        return _products.remove(product)
    }

    fun totalPrice(): Double {
        return _products.sumOf { it.price }
    }

    operator fun plus(product: Product): Cart {
        addProduct(product)
        return this
    }

    operator fun minus(product: Product): Cart {
        removeProduct(product)
        return this
    }

    fun printCart() {
        if (_products.isEmpty()) {
            println("Cart is empty.")
            return
        }

        println("+----+-----------+--------+")
        println("| ID | Product   | Price  |")
        println("+----+-----------+--------+")
        for (p in _products) {
            println("| %-2d | %-9s | $%-5.2f |".format(p.id, p.name, p.price))
        }
        println("+----+-----------+--------+")
        println("Total: $${"%.2f".format(totalPrice())}")
    }
}