package com.example.data.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import androidx.room.Index

@Entity(
    tableName = "leave_records",
    foreignKeys = [
        ForeignKey(
            entity = LeaveType::class,
            parentColumns = ["id"],
            childColumns = ["typeId"],
            onDelete = ForeignKey.RESTRICT
        )
    ],
    indices = [Index(value = ["typeId"])]
)
data class LeaveRecord(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val typeId: Int,
    val startDate: Long,
    val endDate: Long,
    val days: Float,
    val reason: String = "",
    val status: String = "Taken", // "Planned", "Taken"
    val timestamp: Long = System.currentTimeMillis()
)
