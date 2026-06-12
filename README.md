# Parallelism Cooking

Cooking a big meal can take forever if you do every step one by one. This project uses Kotlin Coroutines to show how much time you can save by doing independent tasks at the same time—just like having two chefs in one kitchen.

## Why this matters

Instead of talking about "revolutionizing" the kitchen, here is the actual impact of using parallelism in this simulation:

- **Main Dish:** The meat cooks while you prep the onions and carrots. You don't just stand there waiting for the pan.
- **Potato Salad:** The potatoes boil while you chop the parsley. Two jobs done in the time it takes for the longest one.
- **Total Time:** Because the main dish and salad are prepared simultaneously, the meal is ready in about half the time it would take a single person.

## How it works

The code is built to be simple and easy to follow:

1. **Independent Tasks:** The main dish and the salad start in their own coroutines (`launch`).
2. **Sub-tasks:** Inside each recipe, we use `coroutineScope` to launch steps that can overlap.
3. **Synchronization:** We use `.join()` to make sure the meat is actually cooked before we add the vegetables back in.

## See it in action

You can run this project to see the live logs. Every step is timestamped so you can track exactly how the tasks overlap.

### Prerequisites
- JDK 17 or higher
- Android Studio or IntelliJ IDEA

### How to Run
Open the project in your IDE and run `Main.kt` inside the `desktopApp` module.

Or, use the terminal:
```bash
./gradlew :desktopApp:run
```

---
*Built with Kotlin Coroutines. Focuses on clean, readable code and real-world logic.*
