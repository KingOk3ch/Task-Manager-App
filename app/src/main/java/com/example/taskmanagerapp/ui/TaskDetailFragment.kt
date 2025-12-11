package com.example.taskmanagerapp.ui

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.taskmanagerapp.R

class TaskDetailFragment : Fragment(R.layout.fragment_task_detail) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val titleView: TextView = view.findViewById(R.id.detail_title)
        val descView: TextView = view.findViewById(R.id.detail_desc)

        // Get the data passed from the list
        arguments?.let {
            titleView.text = it.getString("ARG_TITLE")
            descView.text = it.getString("ARG_DESC")
        }
    }
}