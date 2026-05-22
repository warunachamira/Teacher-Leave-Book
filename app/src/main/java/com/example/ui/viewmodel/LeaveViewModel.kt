package com.example.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.LeaveRepository
import com.example.data.dao.LeaveRecordWithType
import com.example.data.entity.LeaveRecord
import com.example.data.entity.LeaveType
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.Calendar

class LeaveViewModel(
    private val repository: LeaveRepository,
    private val profileStore: com.example.data.TeacherProfileStore
) : ViewModel() {

    val allLeaveTypes: StateFlow<List<LeaveType>> = repository.allLeaveTypes
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allLeaveRecords: StateFlow<List<LeaveRecordWithType>> = repository.allLeaveRecords
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val teacherProfile: StateFlow<com.example.data.TeacherProfile> = profileStore.profileFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), com.example.data.TeacherProfile())

    init {
        viewModelScope.launch {
            repository.initializeDefaultLeaveTypes()
        }
    }

    fun updateProfile(profile: com.example.data.TeacherProfile) {
        viewModelScope.launch {
            profileStore.updateProfile(profile)
        }
    }

    fun addLeaveRecord(record: LeaveRecord) {
        viewModelScope.launch {
            repository.insertLeaveRecord(record)
        }
    }

    fun deleteLeaveRecord(id: Int) {
        viewModelScope.launch {
            repository.deleteLeaveRecord(id)
        }
    }

    fun addLeaveType(leaveType: LeaveType) {
        viewModelScope.launch {
            repository.insertLeaveType(leaveType)
        }
    }
}

class LeaveViewModelFactory(
    private val repository: LeaveRepository,
    private val profileStore: com.example.data.TeacherProfileStore
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(LeaveViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return LeaveViewModel(repository, profileStore) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
