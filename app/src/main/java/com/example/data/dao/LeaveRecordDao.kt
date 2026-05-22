package com.example.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.data.entity.LeaveRecord
import kotlinx.coroutines.flow.Flow

// A helper data class to represent leave record with its type name and color
data class LeaveRecordWithType(
    val id: Int,
    val typeId: Int,
    val typeName: String,
    val colorHex: String,
    val startDate: Long,
    val endDate: Long,
    val days: Float,
    val reason: String,
    val status: String
)

@Dao
interface LeaveRecordDao {
    @Query("""
        SELECT r.id, r.typeId, t.name as typeName, t.colorHex, r.startDate, r.endDate, r.days, r.reason, r.status
        FROM leave_records r 
        INNER JOIN leave_types t ON r.typeId = t.id 
        ORDER BY r.startDate DESC
    """)
    fun getAllLeaveRecords(): Flow<List<LeaveRecordWithType>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLeaveRecord(record: LeaveRecord)

    @Update
    suspend fun updateLeaveRecord(record: LeaveRecord)

    @Query("DELETE FROM leave_records WHERE id = :id")
    suspend fun deleteLeaveRecordById(id: Int)
    
    @Query("SELECT SUM(days) FROM leave_records WHERE typeId = :typeId AND startDate >= :yearStart AND startDate <= :yearEnd")
    fun getUsedDaysForType(typeId: Int, yearStart: Long, yearEnd: Long): Flow<Float?>
}
