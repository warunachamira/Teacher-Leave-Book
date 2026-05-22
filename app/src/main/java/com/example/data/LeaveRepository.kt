package com.example.data

import com.example.data.dao.LeaveRecordDao
import com.example.data.dao.LeaveTypeDao
import com.example.data.entity.LeaveRecord
import com.example.data.entity.LeaveType
import kotlinx.coroutines.flow.Flow
import java.util.Calendar

class LeaveRepository(
    private val leaveTypeDao: LeaveTypeDao,
    private val leaveRecordDao: LeaveRecordDao
) {
    val allLeaveTypes: Flow<List<LeaveType>> = leaveTypeDao.getAllLeaveTypes()
    val allLeaveRecords = leaveRecordDao.getAllLeaveRecords()

    suspend fun insertLeaveType(leaveType: LeaveType) = leaveTypeDao.insertLeaveType(leaveType)
    suspend fun updateLeaveType(leaveType: LeaveType) = leaveTypeDao.updateLeaveType(leaveType)
    suspend fun deleteLeaveType(id: Int) = leaveTypeDao.deleteLeaveTypeById(id)
    suspend fun getLeaveTypeCount(): Int = leaveTypeDao.getCount()

    suspend fun initializeDefaultLeaveTypes() {
        if (leaveTypeDao.getCount() == 0) {
            val defaults = listOf(
                LeaveType(name = "Casual Leave", defaultLimit = 21, colorHex = "#0D9488"),
                LeaveType(name = "Sick Leave", defaultLimit = 21, colorHex = "#E11D48"),
                LeaveType(name = "Vacation Leave", defaultLimit = 40, colorHex = "#2196F3"),
                LeaveType(name = "Maternity Leave", defaultLimit = 84, colorHex = "#E91E63"),
                LeaveType(name = "Duty Leave", defaultLimit = 0, colorHex = "#FF9800"),
                LeaveType(name = "Half-Day Leave", defaultLimit = 0, colorHex = "#9C27B0"),
                LeaveType(name = "No-Pay Leave", defaultLimit = 0, colorHex = "#607D8B"),
                LeaveType(name = "Special Leave", defaultLimit = 0, colorHex = "#00BCD4")
            )
            defaults.forEach { leaveTypeDao.insertLeaveType(it) }
        }
    }

    suspend fun insertLeaveRecord(record: LeaveRecord) = leaveRecordDao.insertLeaveRecord(record)
    suspend fun updateLeaveRecord(record: LeaveRecord) = leaveRecordDao.updateLeaveRecord(record)
    suspend fun deleteLeaveRecord(id: Int) = leaveRecordDao.deleteLeaveRecordById(id)

    fun getUsedLeavesForCurrentYear(typeId: Int): Flow<Float?> {
        val calendar = Calendar.getInstance()
        val year = calendar.get(Calendar.YEAR)
        calendar.set(year, Calendar.JANUARY, 1, 0, 0, 0)
        val start = calendar.timeInMillis
        calendar.set(year, Calendar.DECEMBER, 31, 23, 59, 59)
        val end = calendar.timeInMillis
        
        return leaveRecordDao.getUsedDaysForType(typeId, start, end)
    }
}
