package com.example.composeuitask.factory

import com.example.composeuitask.model.CategoryItemModel

fun tabRowList(): List<String> {
    return listOf("Categories", "Merchants", "Transactions")
}

fun dataList(): List<CategoryItemModel> {
    return listOf(
        CategoryItemModel("Travel", " 60%", " 10,000.75", "1 Transaction"),
        CategoryItemModel("Entertainment", " 50%", " 2000.60", "15 Transaction"),
        CategoryItemModel("Other", " 40%", " 2000.60", "15 Transaction"),
        CategoryItemModel("Healthcare", " 30%", " 2000", "1 Transaction"),
        CategoryItemModel("Food & Beverage", " 20%", " 1,500.50", "10 Transaction"),
        CategoryItemModel("Travel", " 60%", " 10,000.75", "1 Transaction"),
        CategoryItemModel("Entertainment", " 50%", " 2000.60", "15 Transaction"),
        CategoryItemModel("Other", " 40%", " 2000.60", "15 Transaction"),
        CategoryItemModel("Healthcare", " 30%", " 2000", "1 Transaction"),
        CategoryItemModel("Food & Beverage", " 20%", " 1,500.50", "10 Transaction"),
        CategoryItemModel("Travel", " 60%", " 10,000.75", "1 Transaction"),
        CategoryItemModel("Entertainment", " 50%", " 2000.60", "15 Transaction"),
        CategoryItemModel("Other", " 40%", " 2000.60", "15 Transaction"),
        CategoryItemModel("Healthcare", " 30%", " 2000", "1 Transaction"),
        CategoryItemModel("Food & Beverage", " 20%", " 1,500.50", "10 Transaction"),
    )
}