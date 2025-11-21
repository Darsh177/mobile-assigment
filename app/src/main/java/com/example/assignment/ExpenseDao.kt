package com.example.assignment

import androidx.room.*
import kotlinx.coroutines.flow.Flow
import java.util.Date

@Dao
interface ExpenseDao {

    @Query("SELECT * FROM expenses ORDER BY date DESC")
    fun getAllExpenses(): Flow<List<Expense>>

    @Query("SELECT * FROM expenses WHERE date = :selectedDate ORDER BY date DESC")
    fun getExpensesByDate(selectedDate: Date): Flow<List<Expense>>

    @Query("SELECT SUM(amount) FROM expenses WHERE date = :selectedDate")
    fun getTotalSpendByDate(selectedDate: Date): Flow<Double?>

    @Insert
    suspend fun insertExpense(expense: Expense)

    @Delete
    suspend fun deleteExpense(expense: Expense)
}