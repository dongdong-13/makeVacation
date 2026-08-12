package com.example.leaveapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.leaveapp.domain.LeaveStatus

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminApprovalScreen(onPolicy: () -> Unit) {
    var status by remember { mutableStateOf(LeaveStatus.PENDING) }
    Scaffold(topBar = { TopAppBar(title = { Text("승인 대기") }) }) { padding ->
        Column(Modifier.padding(padding).padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            OutlinedButton(onClick = onPolicy, modifier = Modifier.fillMaxWidth()) { Text("휴가 정책 설정") }
            Card { Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text("김민수 · 연차", style = MaterialTheme.typography.titleMedium)
                Text("2026-08-20 · 1일")
                Text("개인 일정")
                Text("상태: ${status.name}")
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(onClick = { status = LeaveStatus.REJECTED }) { Text("반려") }
                    Button(onClick = { status = LeaveStatus.APPROVED }) { Text("승인") }
                }
            } }
        }
    }
}
