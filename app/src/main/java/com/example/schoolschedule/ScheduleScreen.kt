package com.example.schoolschedule

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ScheduleScreen() {
    var lessons by rememberSaveable {
        mutableStateOf(listOf("Алгебра", "История", "Информатика"))
    }
    var subject by rememberSaveable { mutableStateOf("") }

    Surface(Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier.safeDrawingPadding().imePadding()
                .verticalScroll(rememberScrollState()).padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("Расписание", style = MaterialTheme.typography.headlineLarge)
            Text("ПОНЕДЕЛЬНИК", color = MaterialTheme.colorScheme.primary,
                style = MaterialTheme.typography.labelLarge)

            lessons.forEachIndexed { index, lesson ->
                Card(Modifier.fillMaxWidth()) {
                    Row(Modifier.padding(16.dp)) {
                        Text((index + 1).toString(), color = MaterialTheme.colorScheme.primary)
                        Spacer(Modifier.width(20.dp))
                        Text(lesson)
                    }
                }
            }

            OutlinedTextField(
                value = subject,
                onValueChange = { subject = it },
                label = { Text("Название предмета") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            Button(
                onClick = {
                    lessons = lessons + subject.trim()
                    subject = ""
                },
                enabled = subject.isNotBlank(),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("ОК")
            }
        }
    }
}
