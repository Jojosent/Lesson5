package com.example.recyclerview_lesson5.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.recyclerview_lesson5.models.Course

class CourseViewModel : ViewModel() {

    private val _courses = MutableLiveData<List<Course>>()
    val courses: LiveData<List<Course>> get() = _courses

    private var nextId = 11

    init {
        loadCourses()
    }

    private fun loadCourses() {
        _courses.value = listOf(
            Course(1, "Основы программирования", "Изучение Python"),
            Course(2, "Android разработка", "Создание приложений на Kotlin"),
            Course(3, "Веб-дизайн", "HTML, CSS, веб-дизайн")
        )
    }

    fun addCourse(title: String, description: String) {
        val newCourse = Course(nextId++, title, description)
        _courses.value = _courses.value.orEmpty() + newCourse
    }

    fun deleteCourseById(id: Int): Boolean {
        val currentList = _courses.value.orEmpty()
        val courseToRemove = currentList.find { it.id == id }
        return if (courseToRemove != null) {
            _courses.value = currentList - courseToRemove
            true
        } else {
            false
        }
    }
}
