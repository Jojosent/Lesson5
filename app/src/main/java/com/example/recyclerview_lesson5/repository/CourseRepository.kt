package com.example.recyclerview_lesson5.repository

import androidx.lifecycle.LiveData
import com.example.recyclerview_lesson5.data.CourseDao
import com.example.recyclerview_lesson5.models.Course

class CourseRepository(private val courseDao: CourseDao) {

    val allCourses: LiveData<List<Course>> = courseDao.getAllCourses()

    suspend fun insert(course: Course) {
        courseDao.insert(course)
    }

    suspend fun deleteById(id: Int) {
        courseDao.deleteById(id)
    }
}