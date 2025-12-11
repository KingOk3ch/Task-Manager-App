package com.example.taskmanagerapp.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.taskmanagerapp.R
import com.example.taskmanagerapp.Task
import com.example.taskmanagerapp.TaskDatabaseHelper

class AddTaskFragment : Fragment() {

    private lateinit var db: TaskDatabaseHelper

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_add_task, container, false)

        // init db
        db = TaskDatabaseHelper(requireContext())

        val titleInput: EditText = view.findViewById(R.id.task_title)
        val descInput: EditText = view.findViewById(R.id.task_desc)
        val saveBtn: Button = view.findViewById(R.id.btn_save)

        saveBtn.setOnClickListener {
            val title = titleInput.text.toString()
            val desc = descInput.text.toString()

            // validation
            if (title.isNotEmpty()) {
                // save to db
                db.insertTask(Task(title = title, description = desc))

                Toast.makeText(requireContext(), "Task Saved", Toast.LENGTH_SHORT).show()

                // go back to list
                parentFragmentManager.popBackStack()
            } else {
                Toast.makeText(requireContext(), "Title is required", Toast.LENGTH_SHORT).show()
            }
        }

        return view
    }
}