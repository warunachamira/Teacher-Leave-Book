package com.example.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore by preferencesDataStore(name = "teacher_profile")

data class TeacherProfile(
    val name: String = "M. S. Perera",
    val salaryNumber: String = "",
    val firstAppointmentDate: String = "",
    val subject: String = ""
)

class TeacherProfileStore(private val context: Context) {
    companion object {
        val NAME_KEY = stringPreferencesKey("name")
        val SALARY_NUMBER_KEY = stringPreferencesKey("salary_number")
        val APPOINTMENT_DATE_KEY = stringPreferencesKey("appointment_date")
        val SUBJECT_KEY = stringPreferencesKey("subject")
    }

    val profileFlow: Flow<TeacherProfile> = context.dataStore.data.map { preferences ->
        TeacherProfile(
            name = preferences[NAME_KEY] ?: "M. S. Perera",
            salaryNumber = preferences[SALARY_NUMBER_KEY] ?: "",
            firstAppointmentDate = preferences[APPOINTMENT_DATE_KEY] ?: "",
            subject = preferences[SUBJECT_KEY] ?: ""
        )
    }

    suspend fun updateProfile(profile: TeacherProfile) {
        context.dataStore.edit { preferences ->
            preferences[NAME_KEY] = profile.name
            preferences[SALARY_NUMBER_KEY] = profile.salaryNumber
            preferences[APPOINTMENT_DATE_KEY] = profile.firstAppointmentDate
            preferences[SUBJECT_KEY] = profile.subject
        }
    }
}
