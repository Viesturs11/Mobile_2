package com.example.test1

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private val members = arrayOf("Viesturs Karlivans", "Andris Edgars Artejevs", "Ligija Liva Vitolina", "Alberts Plucis")
    private val checkedMembers = BooleanArray(members.size)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnGoSecond = findViewById<Button>(R.id.btnGoSecond)
        val btnDialog = findViewById<Button>(R.id.btnDialog)

        // Poga uz 2. aktivitāti
        btnGoSecond.setOnClickListener {
            val intent = Intent(this, SecondActivity::class.java)
            startActivity(intent)
        }

        // Dialog poga
        btnDialog.setOnClickListener {
            showDialog()
        }
    }

    private fun showDialog() {
        val builder = AlertDialog.Builder(this)
        builder.setTitle("123 Group's Dialog") // Nomaini 123 uz savu grupas nr

        builder.setMultiChoiceItems(members, checkedMembers) { _, which, isChecked ->
            if (isChecked) {
                Toast.makeText(this, "${members[which]} checked", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "${members[which]} unchecked", Toast.LENGTH_SHORT).show()
            }
        }

        builder.setPositiveButton("OK") { _, _ ->
            Toast.makeText(this, "You clicked OK", Toast.LENGTH_SHORT).show()
        }

        builder.setNegativeButton("Close") { dialog, _ ->
            Toast.makeText(this, "You closed dialog", Toast.LENGTH_SHORT).show()
            dialog.dismiss()
        }

        builder.create().show()
    }
}
