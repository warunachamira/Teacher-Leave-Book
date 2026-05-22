package com.example.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.data.entity.LeaveType
import kotlinx.coroutines.flow.Flow

@Dao
interface LeaveTypeDao {
    @Query("SELECT * FROM leave_types ORDER BY name ASC")
    fun getAllLeaveTypes(): Flow<List<LeaveType>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLeaveType(leaveType: LeaveType)

    @Update
    suspend fun updateLeaveType(leaveType: LeaveType)

    @Query("DELETE FROM leave_types WHERE id = :id")
    suspend fun deleteLeaveTypeById(id: Int)

    @Query("SELECT COUNT(*) FROM leave_types")
    suspend fun getCount(): Int
}
