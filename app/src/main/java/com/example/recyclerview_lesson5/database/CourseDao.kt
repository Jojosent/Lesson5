package com.example.recyclerview_lesson5.database

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.recyclerview_lesson5.models.Course

@Dao
interface CourseDao {

    @Query("SELECT * FROM courses ORDER BY id ASC")
    fun getAllCourses(): LiveData<List<Course>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(course: Course)

    @Update
    suspend fun update(course: Course)

    @Delete
    suspend fun delete(course: Course)

    @Query("DELETE FROM courses WHERE id = :courseId")
    suspend fun deleteById(courseId: Int)

    @Query("DELETE FROM courses")
    suspend fun deleteAll()
}