package com.example.studentmanager

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.studentmanager.databinding.ItemStudentBinding

class StudentAdapter(
    private val students: List<Student>,
    private val onItemClick: (Student, Int) -> Unit,
    private val onDeleteClick: (Int) -> Unit
) : RecyclerView.Adapter<StudentAdapter.StudentViewHolder>() {

    inner class StudentViewHolder(val binding: ItemStudentBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StudentViewHolder {
        val binding = ItemStudentBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return StudentViewHolder(binding)
    }

    override fun onBindViewHolder(holder: StudentViewHolder, position: Int) {
        val student = students[position]

        holder.binding.apply {
            tvStudentName.text = student.name
            tvStudentId.text = student.id

            root.setOnClickListener {
                onItemClick(student, position)
            }

            btnDelete.setOnClickListener {
                onDeleteClick(position)
            }
        }
    }

    override fun getItemCount() = students.size
}