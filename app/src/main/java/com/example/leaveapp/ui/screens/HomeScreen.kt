package com.example.leaveapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(onRequestLeave: () -> Unit, onAdmin: () -> Unit) {
    Scaffold(topBar = { TopAppBar(title = { Text("휴가관리") }) }) { padding ->
        Column(Modifier.padding(padding).padding(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Text("안녕하세요, 김민수님", style = MaterialTheme.typography.headlineSmall)
            Card { Column(Modifier.padding(20.dp)) { Text("남은 연차"); Text("7.5일", style = MaterialTheme.typography.displaySmall) } }
            Card { Column(Modifier.padding(20.dp)) { Text("이번 주 팀 휴가"); Text("수 · 이지영 연차\n금 · 박철수 오후반차") } }
            Button(onClick = onRequestLeave, modifier = Modifier.fillMaxWidth()) { Text("휴가 신청하기") }
            OutlinedButton(onClick = onAdmin, modifier = Modifier.fillMaxWidth()) { Text("관리자 화면 보기") }
        }
    }
}
