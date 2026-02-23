package com.example.recyclerview_lesson5.fragments

import android.app.AlertDialog
import android.os.Bundle
import android.text.InputType
import android.view.*
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.recyclerview_lesson5.R
import com.example.recyclerview_lesson5.adapters.CourseAdapter
import com.example.recyclerview_lesson5.dialogs.ItemDetailDialog
import com.example.recyclerview_lesson5.models.Course
import com.example.recyclerview_lesson5.viewmodel.CourseViewModel
import com.google.android.material.floatingactionbutton.FloatingActionButton

class CoursesFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: CourseAdapter
    private val courseViewModel: CourseViewModel by viewModels {
        ViewModelProvider.AndroidViewModelFactory.getInstance(requireActivity().application)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_courses, container, false)
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        recyclerView = view.findViewById(R.id.recyclerView)
        setupRecyclerView()

        // FAB Добавить
        view.findViewById<FloatingActionButton>(R.id.fabAddCourse).setOnClickListener {
            showAddDialog()
        }

        // FAB Удалить
        view.findViewById<FloatingActionButton>(R.id.fabDeleteCourse).setOnClickListener {
            showDeleteDialog()
        }

        courseViewModel.courses.observe(viewLifecycleOwner) { courses ->
            adapter.submitList(courses)
        }
    }

    private fun setupRecyclerView() {
        adapter = CourseAdapter { course ->
            Toast.makeText(requireContext(), "Курс: ${course.title}", Toast.LENGTH_SHORT).show()
        }
        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
    }

    private fun showAddDialog() {
        val builder = AlertDialog.Builder(requireContext())
        builder.setTitle("Добавить курс")

        val view = layoutInflater.inflate(R.layout.dialog_add_course, null)
        val etTitle = view.findViewById<EditText>(R.id.etTitle)
        val etDescription = view.findViewById<EditText>(R.id.etDescription)

        builder.setView(view)
        builder.setPositiveButton("Добавить") { _, _ ->
            val title = etTitle.text.toString()
            val desc = etDescription.text.toString()
            if (title.isNotEmpty() && desc.isNotEmpty()) {
                courseViewModel.addCourse(title, desc)
            } else {
                Toast.makeText(requireContext(), "Заполните все поля", Toast.LENGTH_SHORT).show()
            }
        }
        builder.setNegativeButton("Отмена", null)
        builder.show()
    }

    private fun showDeleteDialog() {
        val builder = AlertDialog.Builder(requireContext())
        builder.setTitle("Удалить курс")

        val input = EditText(requireContext())
        input.inputType = InputType.TYPE_CLASS_NUMBER
        input.hint = "Введите ID курса"
        builder.setView(input)

        builder.setPositiveButton("Удалить") { _, _ ->
            val idText = input.text.toString()
            val id = idText.toIntOrNull()
            if (id != null) {
                courseViewModel.deleteCourseById(id)
                Toast.makeText(requireContext(), "Курс удален", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(requireContext(), "Неверный ID", Toast.LENGTH_SHORT).show()
            }
        }
        builder.setNegativeButton("Отмена", null)
        builder.show()
    }
}
