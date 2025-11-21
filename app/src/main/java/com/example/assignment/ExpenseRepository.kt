package com.example.assignment

import kotlinx.coroutines.flow.Flow
import java.util.Date

class ExpenseRepository(private val expenseDao: ExpenseDao) {

    fun getAllExpenses(): Flow<List<Expense>> = expenseDao.getAllExpenses()

    fun getExpensesByDate(selectedDate: Date): Flow<List<Expense>> =
        expenseDao.getExpensesByDate(selectedDate)

    fun getTotalSpendByDate(selectedDate: Date): Flow<Double?> =
        expenseDao.getTotalSpendByDate(selectedDate)

    suspend fun insertExpense(expense: Expense) {
        expenseDao.insertExpense(expense)
    }

    suspend fun deleteExpense(expense: Expense) {
        expenseDao.deleteExpense(expense)
    }
}