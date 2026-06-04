fun main() {
    // Challenge 1 - Variables
    val country = "Mexico"
    var currentCourse = "MDI2 101"
    println(country)
    println(currentCourse)

    val birthYear = 2003
    var favoriteFood = "Burguers"
    println(birthYear)
    println(favoriteFood)

    favoriteFood = "Tacos"
    println(favoriteFood)

    // Data Types
    val city: String = "Tijuana"
    val steps: Int = 3158
    val isVerified: Boolean = false
    val productPrice: Float = 19.99f
    var rating: Double = 4.8
    println(city)
    println(steps)
    println(isVerified)
    println(productPrice)
    println(rating)

    // Lists
    val colors: List<String> = listOf("Red", "Blue", "Yellow", "Green")
    println(colors)
    println(colors[2])

    // Challenge 2
    val name = "Paola"
    val cohort = "Cohort 9"
    val isStudent: Boolean = true
    val height: Double = 1.65
    val favoriteApps: List<String> = listOf("Instagram", "Spotify", "Netflix")
    println(name)
    println(cohort)
    println(isStudent)
    println(height)
    println(favoriteApps)

    // Challenge 3 - String Templates
    val myName = "Paola"
    val myAge = 22
    val myCity = "Tijuana"
    val myCourse = "MDI2 101"
    println("My name is $myName")
    println("I am $myAge years old")
    println("I live in $myCity")
    println("I am currently taking $myCourse")

    // If-Else Statement
    var myAge2 = 50
    if (myAge2 >= 21) {
        println("Adult")
    } else {
        println("Minor")
    }

    // When Statement
    val grade = "B"
    when (grade) {
        "A" -> println("Excellent")
        "B" -> println("Good")
        "C" -> println("Average")
        else -> println("Keep improving")
    }

    // For Loop
    for (i in 1..5) {
        println("Number: $i")
    }

// Challenge 4
    println("----------------------------------------------------")
    val number = -5
    if (number >= 0) {
        println("Positive")
    } else {
        println("Negative")
    }

    for (i in 1..10) {
        println(i)
    }

    val subjects = listOf("Math", "English", "Android", "Kotlin")
    for (subject in subjects) {
        println(subject)
    }

    // Challenge 5

    println("----------------------------------------------------")
    val gpa = 3.2

    if (gpa >= 2.0) {
        println("Pass")
    } else {
        println("Fail")
    }

    when {
        gpa >= 3.5 -> println("A")
        gpa >= 3.0 -> println("B")
        gpa >= 2.5 -> println("C")
        gpa >= 2.0 -> println("D")
        else -> println("F")
    }

    // Challenge 6
    println("----------------------------------------------------")

    val productPrice2 = 25
    val numberOfItems = readln().toInt()

    val totalCost = productPrice2 * numberOfItems

    if (totalCost > 100) {
        println("Discount applied!")
    } else {
        println("No discount applied")
    }

    println("Product price: $productPrice2")
    println("Quantity: $numberOfItems")
    println("Total cost: $totalCost")




}

