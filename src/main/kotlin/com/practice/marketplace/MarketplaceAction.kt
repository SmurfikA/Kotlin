package com.practice.marketplace
abstract class MarketplaceAction {
    abstract fun execute(cart: Cart, product: Product? = null)
}

class AddProductAction : MarketplaceAction() {
    override fun execute(cart: Cart, product: Product?) {
        if (product != null) {
            cart.addProduct(product)
            println("Added to cart: ${product.name} ($${product.price})")
        } else {
            println("Cannot add null product to cart.")
        }
    }
}

class RemoveProductAction : MarketplaceAction() {
    override fun execute(cart: Cart, product: Product?) {
        if (product != null) {
            val removed = cart.removeProduct(product)
            if (removed) {
                println("Removed from cart: ${product.name}")
            } else {
                println("Product not found in cart: ${product.name}")
            }
        } else {
            println("Cannot remove null product to cart.")
        }
    }
}
class ViewCartAction : MarketplaceAction() {
    override fun execute(cart: Cart, product: Product?) {
        println("\n---Your Shopping Cart ---")
        if (cart.products.isEmpty()) {
            println("Your cart is empty.")
        } else {
            cart.products.forEach {
                println("- ${it.name.padEnd(20)} $${it.price}")
            }
            println("-----------------------------")
            println("Total:${"".padEnd(19)} $${cart.totalPrice()}")
        }
        println("-----------------------------\n")
    }
}