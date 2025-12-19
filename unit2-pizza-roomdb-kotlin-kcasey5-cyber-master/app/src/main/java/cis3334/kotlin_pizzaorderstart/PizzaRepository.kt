package cis3334.kotlin_pizzaorderstart

import android.content.Context

class PizzaRepository(context: Context) {

    private val pizzaDao: PizzaDao

    // start with an empty list (matches your instructions)
    private var pizzas: List<Pizza> = emptyList()

    init {
        val db = PizzaDatabase.getDatabase(context)
        pizzaDao = db.pizzaDao()
    }

    fun insert(pizza: Pizza) {
        PizzaDatabase.databaseWriteExecutor.execute {
            pizzaDao.insert(pizza)
        }
    }

    // Must call DAO getAll() on database thread
    fun getAll(onResult: (List<Pizza>) -> Unit) {
        PizzaDatabase.databaseWriteExecutor.execute {
            pizzas = pizzaDao.getAll()
            onResult(pizzas)
        }
    }
}