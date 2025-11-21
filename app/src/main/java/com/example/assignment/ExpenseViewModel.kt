package com.example.assignment

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.launch
import java.util.*

class ExpenseViewModel(private val repository: ExpenseRepository) : ViewModel() {

    val allExpenses = repository.getAllExpenses()

    private val _selectedDate = MutableStateFlow(Date())
    val selectedDate: StateFlow<Date> = _selectedDate.asStateFlow()

    private val _isFiltering = MutableStateFlow(false)
    val isFiltering: StateFlow<Boolean> = _isFiltering.asStateFlow()

    private val _navigateToTotalSpend = MutableStateFlow<Date?>(null)
    val navigateToTotalSpend: StateFlow<Date?> = _navigateToTotalSpend.asStateFlow()

    val filteredExpenses = _selectedDate.flatMapLatest { date ->
        repository.getExpensesByDate(date)
    }

    fun setSelectedDate(date: Date) {
        _selectedDate.value = date
    }

    fun enableFiltering() {
        _isFiltering.value = true
    }

    fun disableFiltering() {
        _isFiltering.value = false
    }

    fun addExpense(name: String, amount: Double, date: Date) {
        viewModelScope.launch {
            repository.insertExpense(Expense(name = name, amount = amount, date = date))
        }
    }

    fun deleteExpense(expense: Expense) {
        viewModelScope.launch {
            repository.deleteExpense(expense)
        }
    }

    fun getTotalSpendByDate(date: Date) = repository.getTotalSpendByDate(date)

    fun navigateToTotalSpend(date: Date) {
        _navigateToTotalSpend.value = date
    }

    fun onNavigationComplete() {
        _navigateToTotalSpend.value = null
    }
}