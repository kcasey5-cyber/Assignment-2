package cis3334.kotlin_pizzaorderstart

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel

class MainViewModel(app: Application) : AndroidViewModel(app) {

    // Repository + list of pizzas
    private val repo = PizzaRepository(app.applicationContext)
    private var pizzas: List<Pizza> = emptyList()

    // Current selections
    var size by mutableStateOf(PizzaSize.MEDIUM)
        private set

    var chicken by mutableStateOf(false)
        private set
    var pepperoni by mutableStateOf(false)
        private set
    var greenPeppers by mutableStateOf(false)
        private set

    // What UI displays
    var orderText by mutableStateOf("")
        private set

    fun setSizeIndex(index: Int) {
        size = when (index.coerceIn(0, 3)) {
            0 -> PizzaSize.SMALL
            1 -> PizzaSize.MEDIUM
            2 -> PizzaSize.LARGE
            else -> PizzaSize.XLARGE
        }
    }

    fun toggleChicken() { chicken = !chicken }
    fun togglePepperoni() { pepperoni = !pepperoni }
    fun toggleGreenPeppers() { greenPeppers = !greenPeppers }

    // Insert button action
    fun insertPizza() {
        val tops = buildSet {
            if (chicken) add(Topping.CHICKEN)
            if (pepperoni) add(Topping.PEPPERONI)
            if (greenPeppers) add(Topping.GREEN_PEPPERS)
        }

        val pizza = Pizza(size = size, toppings = tops)
        repo.insert(pizza)

        // refresh display from DB
        refreshFromDb()

        // clear toppings for next pizza
        chicken = false
        pepperoni = false
        greenPeppers = false
    }

    // Get all pizzas (from DB thread) and update text
    fun refreshFromDb() {
        repo.getAll { list ->
            pizzas = list
            orderText = getPizzaAsString()
        }
    }

    fun getPizzaAsString(): String {
        if (pizzas.isEmpty()) return ""
        return pizzas.joinToString("\n") { it.description() }
    }
}