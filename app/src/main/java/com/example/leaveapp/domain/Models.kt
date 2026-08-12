package com.example.leaveapp.domain

enum class UserRole { EMPLOYEE, ADMIN }
enum class LeaveStatus { PENDING, APPROVED, REJECTED }
enum class LeaveType { ANNUAL, AM_HALF, PM_HALF }

data class LeavePolicy(
    val annualLeaveDays: Int = 15,
    val allowHalfDay: Boolean = true,
    val allowCarryOver: Boolean = false,
    val advanceNoticeEnabled: Boolean = true,
    val advanceNoticeDays: Int = 1,
    val allowSameDayRequest: Boolean = false,
    val maxSameTeamLeaveEnabled: Boolean = true,
    val maxSameTeamLeave: Int = 2,
    val maxConsecutiveDaysEnabled: Boolean = true,
    val maxConsecutiveDays: Int = 5,
    val requireReason: Boolean = false,
    val requireApproval: Boolean = true,
    val approverName: String = "김대표"
)

data class LeaveRequest(
    val id: Long,
    val employeeName: String,
    val dateText: String,
    val type: LeaveType,
    val days: Double,
    val status: LeaveStatus,
    val reason: String = ""
)
