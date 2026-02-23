package com.example.recyclerview_lesson5.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.recyclerview_lesson5.models.Course
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(entities = [Course::class], version = 1, exportSchema = false)
abstract class CourseDatabase : RoomDatabase() {

    abstract fun courseDao(): CourseDao

    companion object {
        @Volatile
        private var INSTANCE: CourseDatabase? = null

        fun getDatabase(context: Context, scope: CoroutineScope): CourseDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    CourseDatabase::class.java,
                    "course_database"
                )
                    .addCallback(CourseDatabaseCallback(scope))
                    .build()
                INSTANCE = instance
                instance
            }
        }

        private class CourseDatabaseCallback(
            private val scope: CoroutineScope
        ) : RoomDatabase.Callback() {

            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                INSTANCE?.let { database ->
                    scope.launch(Dispatchers.IO) {
                        populateDatabase(database.courseDao())
                    }
                }
            }
        }

        suspend fun populateDatabase(courseDao: CourseDao) {
            // Add initial data
            courseDao.insert(Course(0, "Основы программирования", "Изучение Python"))
            courseDao.insert(Course(0, "Android разработка", "Создание приложений на Kotlin"))
            courseDao.insert(Course(0, "Веб-дизайн", "HTML, CSS, веб-дизайн"))
        }
    }
}