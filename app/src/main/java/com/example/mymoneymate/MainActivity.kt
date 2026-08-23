package com.example.mymoneymate

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import com.example.mymoneymate.ui.addexpense.AddExpenseScreen
import com.example.mymoneymate.ui.theme.MyMoneyMateTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyMoneyMateTheme {
                AddExpenseScreen(
                    onClose = { finish() },
                    onSave = { state ->
                        Toast.makeText(
                            this,
                            "${state.transactionType.label} saved: $${state.amount.displayValue()}",
                            Toast.LENGTH_SHORT
                        ).show()
                    },
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }
}
