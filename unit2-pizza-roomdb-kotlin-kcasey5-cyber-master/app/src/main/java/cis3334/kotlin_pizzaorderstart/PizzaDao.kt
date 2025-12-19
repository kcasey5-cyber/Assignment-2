package cis3334.kotlin_pizzaorderstart

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query

@Dao
interface PizzaDao {

    @Insert
    fun insert(pizza: Pizza)

    @Delete
    fun delete(pizza: Pizza)

    @Query("SELECT * FROM Pizza")
    fun getAll(): List<Pizza>
}