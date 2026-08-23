package com.example.mymoneymate.ui.addexpense.model

data class AddExpenseUiState(
    val amount: AmountInput = AmountInput(),
    val note: String = "",
    val transactionType: TransactionType = TransactionType.Expense,
    val selectedCategoryId: String = "food",
    val dateLabel: String = ""
)
