package com.example.leaveapp.data

import com.example.leaveapp.domain.*

interface LeaveRepository {
    fun getPolicy(): LeavePolicy
    fun savePolicy(policy: LeavePolicy)
    fun getRequests(): List<LeaveRequest>
    fun createRequest(request: LeaveRequest)
    fun updateStatus(id: Long, status: LeaveStatus)
}

class InMemoryLeaveRepository : LeaveRepository {
    private var policy = LeavePolicy()
    private val requests = mutableListOf(
        LeaveRequest(1, "김민수", "2026-08-20", LeaveType.ANNUAL, 1.0, LeaveStatus.PENDING, "개인 일정"),
        LeaveRequest(2, "이지영", "2026-08-22", LeaveType.AM_HALF, 0.5, LeaveStatus.APPROVED)
    )

    override fun getPolicy() = policy
    override fun savePolicy(policy: LeavePolicy) { this.policy = policy }
    override fun getRequests() = requests.toList()
    override fun createRequest(request: LeaveRequest) { requests += request }
    override fun updateStatus(id: Long, status: LeaveStatus) {
        val idx = requests.indexOfFirst { it.id == id }
        if (idx >= 0) requests[idx] = requests[idx].copy(status = status)
    }
}
