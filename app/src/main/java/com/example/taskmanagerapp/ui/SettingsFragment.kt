package com.example.taskmanagerapp.ui

import android.content.Context
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatDelegate
import androidx.fragment.app.Fragment
import com.example.taskmanagerapp.R
import com.google.android.material.switchmaterial.SwitchMaterial

class SettingsFragment : Fragment(R.layout.fragment_settings) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val switchDarkMode: SwitchMaterial = view.findViewById(R.id.switch_dark_mode)
        val nameInput: EditText = view.findViewById(R.id.input_name)
        val btnSave: Button = view.findViewById(R.id.btn_save_name)

        val sharedPrefs = requireActivity().getSharedPreferences("AppSettings", Context.MODE_PRIVATE)

        // --- 1. Load Saved Data ---

        // Load Dark Mode State
        val isDarkMode = sharedPrefs.getBoolean("DARK_MODE", false)
        switchDarkMode.isChecked = isDarkMode

        // Load Saved Name
        val savedName = sharedPrefs.getString("USER_NAME", "")
        nameInput.setText(savedName)

        // --- 2. Save Name Button ---
        btnSave.setOnClickListener {
            val name = nameInput.text.toString()
            sharedPrefs.edit().putString("USER_NAME", name).apply()
            Toast.makeText(requireContext(), "Name Saved!", Toast.LENGTH_SHORT).show()
        }

        // --- 3. Dark Mode Toggle ---
        switchDarkMode.setOnCheckedChangeListener { _, isChecked ->
            sharedPrefs.edit().putBoolean("DARK_MODE", isChecked).apply()

            if (isChecked) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
            }
        }
    }
}