package com.example.lib

class Inventory {
    private val products = mutableListOf<Product>()
    fun addProduct(name: String, quantity: Int){
        for (product in products){ // leder efter det eksisterende produkt.
            if (product.name == name) { // hvis det findes, tilføjes der mere af produkt.
                    product.quantity += quantity
                return
            }
        }
            products.add(Product(name,quantity)) // hvis produktet ikke findes, tilføjes det her.
    }

    fun deleteProduct(name: String){
        for (i in products.indices){ // her tælles indeks, hvis i = 0, i = 1, i = 2 osv.
            if (products[i].name == name) {
                products.removeAt(i) // her bliver produktet fjernet ved det indeks nummer det så har.
                return
            }
        }
    }

    fun showInventory(){
        for (product in products) {
            println("${product.name}: ${product.quantity}")
        }
    }
}
