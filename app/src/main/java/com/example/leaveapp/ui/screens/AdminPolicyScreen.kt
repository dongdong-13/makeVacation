package com.example.leaveapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.leaveapp.domain.LeavePolicy

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminPolicyScreen(initial: LeavePolicy = LeavePolicy(), onSave: (LeavePolicy) -> Unit = {}) {
    var policy by remember { mutableStateOf(initial) }
    Scaffold(topBar = { TopAppBar(title = { Text("휴가 정책 설정") }) }) { padding ->
        Column(Modifier.padding(padding).padding(16.dp).verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("필요한 항목만 사용하고 숫자와 승인자를 설정하세요.")
            PolicyCard("기본 연차 설정") {
                NumberRow("연간 기본 연차", policy.annualLeaveDays) { policy = policy.copy(annualLeaveDays = it) }
                ToggleRow("반차 사용", policy.allowHalfDay) { policy = policy.copy(allowHalfDay = it) }
                ToggleRow("연차 이월", policy.allowCarryOver) { policy = policy.copy(allowCarryOver = it) }
            }
            PolicyCard("휴가 신청 규칙") {
                ToggleRow("사전 신청 제한", policy.advanceNoticeEnabled) { policy = policy.copy(advanceNoticeEnabled = it) }
                if (policy.advanceNoticeEnabled) NumberRow("최소 신청일", policy.advanceNoticeDays) { policy = policy.copy(advanceNoticeDays = it) }
                ToggleRow("당일 신청 허용", policy.allowSameDayRequest) { policy = policy.copy(allowSameDayRequest = it) }
                ToggleRow("동시 휴가 인원 제한", policy.maxSameTeamLeaveEnabled) { policy = policy.copy(maxSameTeamLeaveEnabled = it) }
                if (policy.maxSameTeamLeaveEnabled) NumberRow("같은 팀 최대 인원", policy.maxSameTeamLeave) { policy = policy.copy(maxSameTeamLeave = it) }
                ToggleRow("연속 휴가 제한", policy.maxConsecutiveDaysEnabled) { policy = policy.copy(maxConsecutiveDaysEnabled = it) }
                if (policy.maxConsecutiveDaysEnabled) NumberRow("최대 연속 일수", policy.maxConsecutiveDays) { policy = policy.copy(maxConsecutiveDays = it) }
                ToggleRow("휴가 사유 필수", policy.requireReason) { policy = policy.copy(requireReason = it) }
            }
            PolicyCard("승인 규칙") {
                ToggleRow("승인 필요", policy.requireApproval) { policy = policy.copy(requireApproval = it) }
                OutlinedTextField(policy.approverName, { policy = policy.copy(approverName = it) }, label = { Text("기본 승인자") }, modifier = Modifier.fillMaxWidth())
            }
            Button(onClick = { onSave(policy) }, modifier = Modifier.fillMaxWidth()) { Text("정책 저장하기") }
            Spacer(Modifier.height(24.dp))
        }
    }
}

@Composable private fun PolicyCard(title: String, content: @Composable ColumnScope.() -> Unit) {
    Card { Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) { Text(title, style = MaterialTheme.typography.titleMedium); content() } }
}

@Composable private fun ToggleRow(label: String, checked: Boolean, onChecked: (Boolean) -> Unit) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) { Text(label); Switch(checked, onChecked) }
}

@Composable private fun NumberRow(label: String, value: Int, onChange: (Int) -> Unit) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label)
        Row { OutlinedButton(onClick = { if (value > 0) onChange(value - 1) }) { Text("-") }; Text("  $value  ", modifier = Modifier.padding(top = 12.dp)); OutlinedButton(onClick = { onChange(value + 1) }) { Text("+") } }
    }
}
