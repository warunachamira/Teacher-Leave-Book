package com.example

import android.app.Application
import com.example.data.AppDatabase
import com.example.data.LeaveRepository

class LeaveApplication : Application() {
    val database by lazy { AppDatabase.getDatabase(this) }
    val repository by lazy { LeaveRepository(database.leaveTypeDao(), database.leaveRecordDao()) }
    val profileStore by lazy { com.example.data.TeacherProfileStore(this) }
}
