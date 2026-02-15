package com.example.lib

fun main(){
    // OPG 1
    val article1 = Article ("Lena Rathmore", "AI in Education")
    val article2 = Article ("Marcus Yildsen", "Green Chips")
    val article3 = Article ("Amira Holmgren", "Online Identity")
    val article4 = Article ("Tobias Kline", "Data in Motion")
    val article5 = Article ("Sofia Navarro", "Adaptive Game Worlds")
        val articles: List<Article> = listOf(article1,article2,article3,article4,article5)
            for (article in articles){
                println(article)
        }
    // OPG 2
    val post = RedditPost("Jeg kan ikke lide syntax","Kena")
        post.setScore(67)
            println("${post.getScore()} - ${post.getTitle()} by ${post.getAuthor()}")
    // OPG 3
    val homepage = RedditFrontPage()
        homepage.addPost(RedditPost("HVEM DER?","ANON"))
        homepage.deletePost(0)
        homepage.deletePost(2)
            println(homepage.size())
    // OPG 4
    val words = listOf("apple", "banana", "apple", "orange", "banana", "apple", "orange", "banana", "apple","banana", "apple", "orange", "banana","banana", "apple", "orange", "apple", "orange", "banana")
    val wordmap = mutableMapOf<String, Int>()
        for (word in words){
            wordmap[word] = wordmap.getOrDefault(word,0) + 1
        }
        for ((word,count) in wordmap){
            println("$word: $count")
        }
    // OPG 5
    val inventory = Inventory()

    // Tilføjer produkterne her.
    inventory.addProduct("Apple", 10)
    inventory.addProduct("Banana", 5)
    inventory.showInventory()

    // Fjerner et produkt
    inventory.deleteProduct("Banana")
    println("After deleting:")
    inventory.showInventory()

    // OPG 6
    open class Vehicle(
        var brand: String, // Burde tilføje protected, nu hvor det er en open class.
        var speed: Int // Burde tilføje protected, nu hvor det er en open class.
    ) {
        fun accelerate() {
            speed += 10
            println("$brand speeds up to $speed km/h")
        }

        open fun honk() {
            println("Beep!")
        }
    }

    class Car(
        brand: String,
        speed: Int,
        var fuelLevel: Int  // Burde have tilføjet private, til denne 'VAR' fordi det er en privat attribut
                                   // for dens klasse og ikke noget der kan arves videre med mindre det bruges i logik...
    ) : Vehicle(brand, speed) {

        override fun honk() {
            println("$brand goes: HONK HONK!")
        }
    }

    class Bike(
        brand: String,
        speed: Int,
        var bellSound: String // Burde have tilføjet private, til denne 'VAR' fordi det er en privat attribut
        // for dens klasse og ikke noget der kan arves videre med mindre det bruges i logik...
    ) : Vehicle(brand, speed) {
    }


// ------------ Manager ---------------

    class TrafficManager {

        val vehicles: MutableList<Vehicle> = mutableListOf()

        fun register(vehicle: Vehicle) {
            vehicles.add(vehicle)
        }

        fun updateTraffic() {
            for (v in vehicles) {
                v.accelerate()

                if (v is Car) {
                    v.fuelLevel -= 5
                    println("${v.brand} fuel left: ${v.fuelLevel}")
                }

                if (v is Bike) {
                    println("${v.brand} rings the bell: ${v.bellSound}")
                }

                if (v.speed > 120) {
                    println("${v.brand} is going too fast!")
                }
            }
        }
    }


// --------------- App -----------------

    fun main() {
        val manager = TrafficManager()
        manager.register(Car("Toyota", 50, fuelLevel = 80)) // Der noget galt her med fuelLevel
        manager.register(Bike("Giant", 20, bellSound = "Ring ring!")) // Det samme her med bellSound
        manager.register(Car("Toyota", 50, 80))
        // Fik det fikset, problemet var parameterne blev, tastet ind fremfor at blive konstrukturet? hvis man kan sige det sådan.
        manager.register(Bike("Giant", 20, "Ring ring!"))
        manager.updateTraffic()
    }
}