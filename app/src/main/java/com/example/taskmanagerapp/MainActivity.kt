package com.example.taskmanagerapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.taskmanagerapp.ui.TaskListFragment

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // load the list fragment if this is the first run
        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, TaskListFragment())
                .commit()
        }
    }
}