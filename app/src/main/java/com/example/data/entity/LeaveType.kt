package com.example.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "leave_types")
data class LeaveType(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val defaultLimit: Int,
    val colorHex: String
)
