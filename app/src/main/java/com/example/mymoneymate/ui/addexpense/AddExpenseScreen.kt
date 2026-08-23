package com.example.mymoneymate.ui.addexpense

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Backspace
import androidx.compose.material.icons.outlined.CalendarToday
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mymoneymate.R
import com.example.mymoneymate.ui.addexpense.model.AddExpenseUiState
import com.example.mymoneymate.ui.addexpense.model.Category
import com.example.mymoneymate.ui.addexpense.model.TransactionType
import com.example.mymoneymate.ui.addexpense.model.defaultCategories
import com.example.mymoneymate.ui.theme.BodyText
import com.example.mymoneymate.ui.theme.BorderGray
import com.example.mymoneymate.ui.theme.CardWhite
import com.example.mymoneymate.ui.theme.ForestGreen
import com.example.mymoneymate.ui.theme.KeypadText
import com.example.mymoneymate.ui.theme.LabelGray
import com.example.mymoneymate.ui.theme.MyMoneyMateTheme
import com.example.mymoneymate.ui.theme.PlaceholderGray
import com.example.mymoneymate.ui.theme.SaveButtonGreen
import com.example.mymoneymate.ui.theme.ScreenBackground
import com.example.mymoneymate.ui.theme.SelectedBorder
import com.example.mymoneymate.ui.theme.SubtleGray
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun AddExpenseScreen(
    onClose: () -> Unit,
    onSave: (AddExpenseUiState) -> Unit,
    modifier: Modifier = Modifier
) {
    val categories = remember { defaultCategories() }
    var state by remember {
        mutableStateOf(
            AddExpenseUiState(
                dateLabel = formatTodayLabel()
            )
        )
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(ScreenBackground)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .clip(RoundedCornerShape(28.dp))
                .background(CardWhite)
                .padding(horizontal = 16.dp, vertical = 12.dp)
                .verticalScroll(rememberScrollState())
        ) {
            HeaderRow(onClose = onClose)

            Spacer(modifier = Modifier.height(8.dp))

            AmountDisplay(amount = state.amount.displayValue())

            Spacer(modifier = Modifier.height(12.dp))

            NoteField(
                value = state.note,
                onValueChange = { state = state.copy(note = it) }
            )

            Spacer(modifier = Modifier.height(14.dp))

            DateAndTypeRow(
                dateLabel = state.dateLabel,
                selectedType = state.transactionType,
                onTypeSelected = { state = state.copy(transactionType = it) }
            )

            Spacer(modifier = Modifier.height(18.dp))

            Text(
                text = stringResource(R.string.category),
                color = LabelGray,
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                letterSpacing = 0.8.sp
            )

            Spacer(modifier = Modifier.height(10.dp))

            CategoryGrid(
                categories = categories,
                selectedId = state.selectedCategoryId,
                onSelect = { state = state.copy(selectedCategoryId = it) }
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        NumberKeypad(
            onDigit = { digit ->
                state = state.copy(amount = state.amount.appendDigit(digit))
            },
            onBackspace = {
                state = state.copy(amount = state.amount.backspace())
            },
            onSave = { onSave(state) }
        )
    }
}

@Composable
private fun HeaderRow(onClose: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(48.dp),
        contentAlignment = Alignment.Center
    ) {
        IconButton(
            onClick = onClose,
            modifier = Modifier.align(Alignment.CenterStart)
        ) {
            Icon(
                imageVector = Icons.Outlined.Close,
                contentDescription = stringResource(R.string.close),
                tint = BodyText
            )
        }
        Text(
            text = stringResource(R.string.add_expense_title),
            color = ForestGreen,
            fontSize = 22.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
private fun AmountDisplay(amount: String) {
    Text(
        text = buildAnnotatedString {
            withStyle(
                SpanStyle(
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = ForestGreen
                )
            ) {
                append("$ ")
            }
            withStyle(
                SpanStyle(
                    fontSize = 44.sp,
                    fontWeight = FontWeight.Bold,
                    color = ForestGreen
                )
            ) {
                append(amount)
            }
        },
        modifier = Modifier.fillMaxWidth(),
        textAlign = TextAlign.Center
    )
}

@Composable
private fun NoteField(
    value: String,
    onValueChange: (String) -> Unit
) {
    val shape = RoundedCornerShape(12.dp)
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(48.dp)
            .clip(shape)
            .border(1.dp, BorderGray, shape)
            .padding(horizontal = 14.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        if (value.isEmpty()) {
            Text(
                text = stringResource(R.string.hint_note),
                color = PlaceholderGray,
                fontSize = 15.sp
            )
        }
        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            singleLine = true,
            textStyle = TextStyle(
                color = BodyText,
                fontSize = 15.sp
            ),
            cursorBrush = SolidColor(ForestGreen),
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
private fun DateAndTypeRow(
    dateLabel: String,
    selectedType: TransactionType,
    onTypeSelected: (TransactionType) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            modifier = Modifier
                .weight(1.1f)
                .height(42.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(SubtleGray)
                .padding(horizontal = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Outlined.CalendarToday,
                contentDescription = stringResource(R.string.content_desc_calendar),
                tint = ForestGreen,
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = dateLabel,
                color = BodyText,
                fontSize = 13.sp,
                maxLines = 1
            )
        }

        Row(
            modifier = Modifier
                .weight(1f)
                .height(42.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(SubtleGray)
                .padding(3.dp)
        ) {
            TransactionType.entries.forEach { type ->
                val selected = type == selectedType
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxSize()
                        .clip(RoundedCornerShape(10.dp))
                        .then(
                            if (selected) {
                                Modifier
                                    .background(CardWhite)
                                    .border(1.dp, BorderGray, RoundedCornerShape(10.dp))
                            } else {
                                Modifier
                            }
                        )
                        .clickable { onTypeSelected(type) },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = type.label,
                        color = BodyText,
                        fontSize = 13.sp,
                        fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal
                    )
                }
            }
        }
    }
}

@Composable
private fun CategoryGrid(
    categories: List<Category>,
    selectedId: String,
    onSelect: (String) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        categories.chunked(4).forEach { rowItems ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                rowItems.forEach { category ->
                    CategoryCell(
                        category = category,
                        selected = category.id == selectedId,
                        onClick = { onSelect(category.id) },
                        modifier = Modifier.weight(1f)
                    )
                }
                repeat(4 - rowItems.size) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
private fun CategoryCell(
    category: Category,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(14.dp)
    Column(
        modifier = modifier
            .aspectRatio(1f)
            .clip(shape)
            .border(
                width = if (selected) 1.5.dp else 1.dp,
                color = if (selected) SelectedBorder else BorderGray,
                shape = shape
            )
            .clickable(onClick = onClick)
            .padding(6.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = category.icon,
            contentDescription = category.name,
            tint = BodyText,
            modifier = Modifier.size(26.dp)
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = category.name,
            color = BodyText,
            fontSize = 11.sp,
            textAlign = TextAlign.Center,
            maxLines = 1
        )
    }
}

@Composable
private fun NumberKeypad(
    onDigit: (Int) -> Unit,
    onBackspace: () -> Unit,
    onSave: () -> Unit
) {
    val rows = listOf(
        listOf("1", "2", "3"),
        listOf("4", "5", "6"),
        listOf("7", "8", "9"),
        listOf(".", "0", "⌫")
    )

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        rows.forEach { row ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                row.forEach { key ->
                    KeypadKey(
                        label = key,
                        modifier = Modifier.weight(1f),
                        onClick = {
                            when (key) {
                                "⌫" -> onBackspace()
                                "." -> Unit
                                else -> onDigit(key.toInt())
                            }
                        }
                    )
                }
            }
        }

        Button(
            onClick = onSave,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
                .padding(top = 4.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = SaveButtonGreen,
                contentColor = CardWhite
            ),
            contentPadding = PaddingValues(0.dp)
        ) {
            Text(
                text = stringResource(R.string.save),
                fontSize = 17.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
private fun KeypadKey(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .height(48.dp)
            .clip(RoundedCornerShape(10.dp))
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        if (label == "⌫") {
            Icon(
                imageVector = Icons.Outlined.Backspace,
                contentDescription = stringResource(R.string.content_desc_backspace),
                tint = KeypadText,
                modifier = Modifier.size(22.dp)
            )
        } else {
            Text(
                text = label,
                color = KeypadText,
                fontSize = 22.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

private fun formatTodayLabel(): String {
    val formatter = SimpleDateFormat("'Today,' h:mm a", Locale.US)
    return formatter.format(Date())
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun AddExpenseScreenPreview() {
    MyMoneyMateTheme {
        AddExpenseScreen(
            onClose = {},
            onSave = {},
            modifier = Modifier.fillMaxSize()
        )
    }
}
