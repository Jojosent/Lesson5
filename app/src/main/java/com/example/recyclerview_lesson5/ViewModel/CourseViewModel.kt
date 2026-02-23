package com.example.recyclerview_lesson5.viewmodel

import android.app.Application
import androidx.lifecycle.*
import com.example.recyclerview_lesson5.models.Course
import com.example.recyclerview_lesson5.repository.CourseRepository
import kotlinx.coroutines.launch

class CourseViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: CourseRepository
    val courses: LiveData<List<Course>>

    init {
        val dao = AppDatabase.getDatabase(application).courseDao()
        repository = CourseRepository(dao)
        courses = repository.allCourses
    }

    fun addCourse(title: String, description: String) {
        val newCourse = Course(title = title, description = description)
        viewModelScope.launch {
            repository.insert(newCourse)
        }
    }

    fun deleteCourseById(id: Int) {
        viewModelScope.launch {
            repository.deleteById(id)
        }
    }
}