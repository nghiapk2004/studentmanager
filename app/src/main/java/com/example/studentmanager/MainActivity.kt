package com.example.studentmanager

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.studentmanager.databinding.ActivityMainBinding

data class Student(
    val id: String,
    var name: String
)

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: StudentAdapter
    private val studentList = mutableListOf<Student>()
    private var selectedPosition: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupButtons()
        loadSampleData()
    }

    private fun setupRecyclerView() {
        adapter = StudentAdapter(
            studentList,
            onItemClick = { student, position ->
                selectedPosition = position
                binding.etStudentId.setText(student.id)
                binding.etStudentName.setText(student.name)
            },
            onDeleteClick = { position ->
                studentList.removeAt(position)
                adapter.notifyItemRemoved(position)
                clearInputs()
            }
        )

        binding.rvStudents.layoutManager = LinearLayoutManager(this)
        binding.rvStudents.adapter = adapter
    }

    private fun setupButtons() {
        binding.btnAdd.setOnClickListener {
            val id = binding.etStudentId.text.toString().trim()
            val name = binding.etStudentName.text.toString().trim()

            if (id.isEmpty() || name.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val student = Student(id, name)
            studentList.add(student)
            adapter.notifyItemInserted(studentList.size - 1)
            clearInputs()
            Toast.makeText(this, "Đã thêm sinh viên", Toast.LENGTH_SHORT).show()
        }

        binding.btnUpdate.setOnClickListener {
            if (selectedPosition == -1) {
                Toast.makeText(this, "Vui lòng chọn sinh viên cần cập nhật", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val name = binding.etStudentName.text.toString().trim()
            if (name.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập họ tên", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            studentList[selectedPosition].name = name
            adapter.notifyItemChanged(selectedPosition)
            clearInputs()
            Toast.makeText(this, "Đã cập nhật sinh viên", Toast.LENGTH_SHORT).show()
        }
    }

    private fun clearInputs() {
        binding.etStudentId.text.clear()
        binding.etStudentName.text.clear()
        selectedPosition = -1
    }

    private fun loadSampleData() {
        studentList.addAll(listOf(
            Student("20200001", "Nguyễn Văn A"),
            Student("20200002", "Trần Thị B"),
            Student("20200003", "Lê Văn C"),
            Student("20200004", "Phạm Thị D"),
            Student("20200005", "Hoàng Văn E"),
            Student("20200006", "Vũ Thị F"),
            Student("20200007", "Đặng Văn G"),
            Student("20200008", "Bùi Thị H")
        ))
        adapter.notifyDataSetChanged()
    }
}