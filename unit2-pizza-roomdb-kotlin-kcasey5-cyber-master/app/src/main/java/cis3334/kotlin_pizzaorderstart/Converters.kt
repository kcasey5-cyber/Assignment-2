package cis3334.kotlin_pizzaorderstart

import androidx.room.TypeConverter

class Converters {

    // PizzaSize <-> String
    @TypeConverter
    fun fromPizzaSize(size: PizzaSize): String {
        return size.name
    }

    @TypeConverter
    fun toPizzaSize(value: String): PizzaSize {
        return PizzaSize.valueOf(value)
    }

    // Set<Topping> <-> String (comma-separated)
    @TypeConverter
    fun fromToppings(toppings: Set<Topping>): String {
        return toppings.joinToString(",") { it.name }
    }

    @TypeConverter
    fun toToppings(value: String): Set<Topping> {
        if (value.isBlank()) return emptySet()
        return value.split(",")
            .map { Topping.valueOf(it) }
            .toSet()
    }
}