package com.example.leaveapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RequestLeaveScreen(onSubmit: () -> Unit) {
    var type by remember { mutableStateOf("연차") }
    var reason by remember { mutableStateOf("") }
    Scaffold(topBar = { TopAppBar(title = { Text("휴가 신청") }) }) { padding ->
        Column(Modifier.padding(padding).padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            OutlinedTextField("2026-08-20", {}, label = { Text("날짜") }, modifier = Modifier.fillMaxWidth())
            Text("휴가 종류")
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("연차","오전반차","오후반차").forEach { label ->
                    FilterChip(selected = type == label, onClick = { type = label }, label = { Text(label) })
                }
            }
            OutlinedTextField(reason, { reason = it }, label = { Text("사유 (선택)") }, modifier = Modifier.fillMaxWidth())
            Card { Column(Modifier.padding(16.dp)) { Text("신청 가능"); Text("잔여 연차 충분 · 동시 휴가 제한 충족") } }
            Button(onClick = onSubmit, modifier = Modifier.fillMaxWidth()) { Text("신청하기") }
        }
    }
}
