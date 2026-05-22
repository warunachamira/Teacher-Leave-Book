package com.example.ui.screens

import android.app.DatePickerDialog
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.entity.LeaveRecord
import com.example.ui.viewmodel.LeaveViewModel
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddLeaveScreen(
    viewModel: LeaveViewModel,
    onNavigateBack: () -> Unit
) {
    val types by viewModel.allLeaveTypes.collectAsStateWithLifecycle()
    
    var selectedTypeId by remember { mutableStateOf(0) }
    var expanded by remember { mutableStateOf(false) }
    var reason by remember { mutableStateOf("") }
    
    val calendar = Calendar.getInstance()
    var startDate by remember { mutableStateOf(calendar.timeInMillis) }
    var endDate by remember { mutableStateOf(calendar.timeInMillis) }
    var days by remember { mutableStateOf("1.0") }
    
    val context = LocalContext.current
    val dateFormatter = SimpleDateFormat("MMM dd, yyyy", Locale.US)

    val startDatePickerDialog = DatePickerDialog(
        context,
        { _, year, month, dayOfMonth ->
            val c = Calendar.getInstance()
            c.set(year, month, dayOfMonth)
            startDate = c.timeInMillis
        },
        calendar.get(Calendar.YEAR),
        calendar.get(Calendar.MONTH),
        calendar.get(Calendar.DAY_OF_MONTH)
    )

    val endDatePickerDialog = DatePickerDialog(
        context,
        { _, year, month, dayOfMonth ->
            val c = Calendar.getInstance()
            c.set(year, month, dayOfMonth)
            endDate = c.timeInMillis
        },
        calendar.get(Calendar.YEAR),
        calendar.get(Calendar.MONTH),
        calendar.get(Calendar.DAY_OF_MONTH)
    )

    LaunchedEffect(types) {
        if (types.isNotEmpty() && selectedTypeId == 0) {
            selectedTypeId = types[0].id
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Add Leave Record") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded }
            ) {
                OutlinedTextField(
                    readOnly = true,
                    value = types.find { it.id == selectedTypeId }?.name ?: "",
                    onValueChange = { },
                    label = { Text("Leave Type") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                    colors = ExposedDropdownMenuDefaults.outlinedTextFieldColors(),
                    modifier = Modifier.menuAnchor().fillMaxWidth().testTag("leave_type_dropdown")
                )
                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    types.forEach { type ->
                        DropdownMenuItem(
                            text = { Text(type.name) },
                            onClick = {
                                selectedTypeId = type.id
                                expanded = false
                            }
                        )
                    }
                }
            }

            OutlinedTextField(
                value = dateFormatter.format(Date(startDate)),
                onValueChange = {},
                readOnly = true,
                label = { Text("Start Date") },
                trailingIcon = {
                    IconButton(onClick = { startDatePickerDialog.show() }) {
                        Icon(Icons.Filled.DateRange, contentDescription = "Select Start Date")
                    }
                },
                modifier = Modifier.fillMaxWidth().clickable { startDatePickerDialog.show() }
            )

            OutlinedTextField(
                value = dateFormatter.format(Date(endDate)),
                onValueChange = {},
                readOnly = true,
                label = { Text("End Date") },
                trailingIcon = {
                    IconButton(onClick = { endDatePickerDialog.show() }) {
                        Icon(Icons.Filled.DateRange, contentDescription = "Select End Date")
                    }
                },
                modifier = Modifier.fillMaxWidth().clickable { endDatePickerDialog.show() }
            )

            OutlinedTextField(
                value = days,
                onValueChange = { days = it },
                label = { Text("Number of Days") },
                modifier = Modifier.fillMaxWidth().testTag("days_input")
            )

            OutlinedTextField(
                value = reason,
                onValueChange = { reason = it },
                label = { Text("Reason (Optional)") },
                modifier = Modifier.fillMaxWidth().height(100.dp).testTag("reason_input"),
                maxLines = 3
            )

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = {
                    val daysFloat = days.toFloatOrNull() ?: 0f
                    if (selectedTypeId != 0 && daysFloat > 0) {
                        viewModel.addLeaveRecord(
                            LeaveRecord(
                                typeId = selectedTypeId,
                                startDate = startDate,
                                endDate = endDate,
                                days = daysFloat,
                                reason = reason
                            )
                        )
                        onNavigateBack()
                    }
                },
                modifier = Modifier.fillMaxWidth().height(56.dp).testTag("save_button"),
                shape = MaterialTheme.shapes.medium
            ) {
                Text("Save Leave Record")
            }
        }
    }
}
