package com.example.taskmanagerapp.ui

import android.app.DatePickerDialog
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.taskmanagerapp.data.Task
import com.example.taskmanagerapp.databinding.ActivityAddEditTaskBinding
import com.example.taskmanagerapp.utils.DateFormatter
import java.util.Calendar

class AddEditTaskActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddEditTaskBinding
    private val taskViewModel: TaskViewModel by viewModels()
    private var taskId: Int? = null
    private var dueDateTimestamp: Long = System.currentTimeMillis()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddEditTaskBinding.inflate(layoutInflater)
        setContentView(binding.root)

        getIntentData()
        setupDatePicker()
        setupSaveButton()
    }

    private fun getIntentData() {
        intent?.let {
            taskId = it.getIntExtra("taskId", -1).takeIf { id -> id != -1 }
            binding.etTitle.setText(it.getStringExtra("title"))
            binding.etDescription.setText(it.getStringExtra("description"))
            it.getLongExtra("dueDate", System.currentTimeMillis()).let { date ->
                dueDateTimestamp = date
                binding.tvDueDate.text = DateFormatter.formatDate(date)
            }
            binding.cbCompleted.isChecked = it.getBooleanExtra("isCompleted", false)
        }
    }

    private fun setupDatePicker() {
        binding.tvDueDate.setOnClickListener {
            val calendar = Calendar.getInstance()
            calendar.timeInMillis = dueDateTimestamp
            DatePickerDialog(
                this,
                { _, year, month, day ->
                    dueDateTimestamp = DateFormatter.parseDate(year, month, day)
                    binding.tvDueDate.text = DateFormatter.formatDate(dueDateTimestamp)
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            ).show()
        }
    }

    private fun setupSaveButton() {
        binding.btnSave.setOnClickListener {
            val title = binding.etTitle.text.toString().trim()
            val description = binding.etDescription.text.toString().trim()
            val isCompleted = binding.cbCompleted.isChecked

            if (title.isEmpty()) {
                binding.etTitle.error = "Title required"
                return@setOnClickListener
            }

            val task = Task(
                id = taskId ?: 0,
                title = title,
                description = description,
                dueDate = dueDateTimestamp,
                isCompleted = isCompleted
            )

            if (taskId == null) {
                taskViewModel.insert(task)
            } else {
                taskViewModel.update(task)
            }
            finish()
        }
    }
}