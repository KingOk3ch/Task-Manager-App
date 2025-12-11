package com.example.taskmanagerapp.ui

import android.app.AlertDialog
import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageButton
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.taskmanagerapp.R
import com.example.taskmanagerapp.Task
import com.example.taskmanagerapp.TaskDatabaseHelper
import com.google.android.material.floatingactionbutton.FloatingActionButton

class TaskListFragment : Fragment() {

    private lateinit var db: TaskDatabaseHelper
    private lateinit var listView: ListView
    private lateinit var adapter: ArrayAdapter<String>

    // hold tasks in memory to get IDs and descriptions later
    private var allTasks: List<Task> = ArrayList()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_task_list, container, false)

        db = TaskDatabaseHelper(requireContext())
        listView = view.findViewById(R.id.task_list)
        val fab: FloatingActionButton = view.findViewById(R.id.fab_add)
        val btnSettings: ImageButton = view.findViewById(R.id.btn_settings)

        loadTasks()

        fab.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, AddTaskFragment())
                .addToBackStack(null)
                .commit()
        }

        btnSettings.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, SettingsFragment())
                .addToBackStack(null)
                .commit()
        }

        // Feature: View Details (Normal Click)
        listView.setOnItemClickListener { _, _, position, _ ->
            val clickedTask = allTasks[position]

            // pack data to send to detail screen
            val fragment = TaskDetailFragment()
            val bundle = Bundle().apply {
                putString("ARG_TITLE", clickedTask.title)
                putString("ARG_DESC", clickedTask.description)
            }
            fragment.arguments = bundle

            // navigate
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .addToBackStack(null)
                .commit()
        }

        // Feature: Delete Task (Long Click)
        listView.setOnItemLongClickListener { _, _, position, _ ->
            val taskToDelete = allTasks[position]
            showDeleteConfirmation(taskToDelete)
            true
        }

        return view
    }

    private fun loadTasks() {
        allTasks = db.getAllTasks()
        val taskTitles = allTasks.map { it.title }

        adapter = ArrayAdapter(requireContext(), android.R.layout.simple_list_item_1, taskTitles)
        listView.adapter = adapter

        // Feature: User Name (Personalization)
        // Checks if a name is saved in settings and updates the top bar
        updateTitleWithUserName()
    }

    private fun updateTitleWithUserName() {
        val prefs = requireActivity().getSharedPreferences("AppSettings", Context.MODE_PRIVATE)
        val userName = prefs.getString("USER_NAME", null)

        val actionBar = (requireActivity() as AppCompatActivity).supportActionBar
        if (userName != null) {
            actionBar?.title = "$userName's Tasks"
        } else {
            actionBar?.title = "Task Manager"
        }
    }

    private fun showDeleteConfirmation(task: Task) {
        AlertDialog.Builder(requireContext())
            .setTitle("Delete Task?")
            .setMessage("Delete '${task.title}'?")
            .setPositiveButton("Yes") { _, _ ->
                db.deleteTask(task.id)
                loadTasks()
                Toast.makeText(requireContext(), "Deleted", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("No", null)
            .show()
    }

    override fun onResume() {
        super.onResume()
        loadTasks()
    }
}