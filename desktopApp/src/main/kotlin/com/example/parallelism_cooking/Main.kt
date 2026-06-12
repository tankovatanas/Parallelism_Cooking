package com.example.parallelism_cooking

import kotlinx.coroutines.*
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.util.Locale
import kotlin.time.Duration.Companion.milliseconds

fun main() = runBlocking {
    val startTime = System.currentTimeMillis()
    val formatter = DateTimeFormatter.ofPattern("HH:mm:ss")

    println("Cooking started at ${LocalTime.now().format(formatter)}")

    val mainDishTask = launch { prepareMainDish() }
    val potatoSaladTask = launch { preparePotatoSalad() }

    mainDishTask.join()
    potatoSaladTask.join()

    val totalTime = (System.currentTimeMillis() - startTime) / 1000.0
    println("\nThe meal is fully ready!")
    println("Total time: ${String.format(Locale.US, "%.2f", totalTime)} seconds. Using parallelism saved us a lot of simulated time.")
}

suspend fun prepareMainDish() = coroutineScope {
    println("[Chef 1] Starting the main dish...")

    performStep(1, "Wash and cut meat into cubes", 1500L)
    performStep(2, "Pour oil into the pan", 300L)
    performStep(3, "Heat the pan", 800L)

    val meatCooking = launch {
        performStep(4, "Stir and cook meat until golden", 2500L)
    }
    val vegPrep = launch {
        performStep(7, "Wash and peel onions and carrots", 1200L)
    }

    meatCooking.join()
    vegPrep.join()

    performStep(5, "Take meat out and set aside", 400L)
    performStep(6, "Add more oil", 200L)
    performStep(8, "Cook onions until semi-transparent", 1500L)
    performStep(9, "Add carrots and cook together", 1000L)
    performStep(10, "Return meat to the pan", 300L)
    performStep(11, "Add tomato paste", 400L)
    performStep(12, "Add stock", 500L)
    performStep(13, "Season with salt and black pepper", 200L)
    performStep(14, "Bring to a boil", 1000L)
    performStep(15, "Let it simmer", 3000L)

    println("[Chef 1] Main dish is finished.")
}

suspend fun preparePotatoSalad() = coroutineScope {
    println("[Chef 2] Starting the potato salad...")

    performStep(16, "Peel the potatoes", 1200L)

    val potatoesBoiling = launch {
        performStep(17, "Boil the potatoes", 2500L)
    }

    val greensPrep = launch {
        performStep(19, "Peel and prep the onion", 600L)
        performStep(20, "Wash the parsley", 600L)
        performStep(21, "Chop the onion and parsley", 800L)
    }

    potatoesBoiling.join()
    performStep(18, "Cut the boiled potatoes", 1000L)

    greensPrep.join()

    performStep(22, "Mix everything together", 500L)
    performStep(23, "Season with salt, oil, and vinegar", 400L)

    println("[Chef 2] Potato salad is ready.")
}

suspend fun performStep(number: Int, description: String, duration: Long) {
    val timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss.SSS")
    println("[${LocalTime.now().format(timeFormatter)}] STEP $number: $description...")
    delay(duration.milliseconds)
    println("[${LocalTime.now().format(timeFormatter)}] STEP $number finished.")
}
