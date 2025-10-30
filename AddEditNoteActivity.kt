package com.example.notesapp

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.notesapp.data.DBHelper
import com.example.notesapp.databinding.ActivityAddEditNoteBinding
import com.example.notesapp.model.Note

class AddEditNoteActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddEditNoteBinding
    private lateinit var db: DBHelper
    private var noteId: Int = 0
    private var editing: Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddEditNoteBinding.inflate(layoutInflater)
        setContentView(binding.root)

        db = DBHelper(this)

        noteId = intent.getIntExtra("note_id", 0)
        editing = noteId != 0

        if (editing) {
            val note = db.getNote(noteId)
            note?.let {
                binding.etTitle.setText(it.title)
                binding.etContent.setText(it.content)
                binding.btnSave.text = "Actualizar"
            }
        } else {
            binding.btnSave.text = "Guardar"
        }

        binding.btnSave.setOnClickListener {
            val title = binding.etTitle.text.toString().trim()
            val content = binding.etContent.text.toString().trim()

            if (title.isEmpty()) {
                binding.etTitle.error = "Título requerido"
                return@setOnClickListener
            }

            if (editing) {
                val note = Note(id = noteId, title = title, content = content)
                val updated = db.updateNote(note)
                if (updated > 0) {
                    Toast.makeText(this, "Nota actualizada", Toast.LENGTH_SHORT).show()
                    finish()
                } else {
                    Toast.makeText(this, "Error al actualizar", Toast.LENGTH_SHORT).show()
                }
            } else {
                val note = Note(title = title, content = content)
                val id = db.insertNote(note)
                if (id > -1) {
                    Toast.makeText(this, "Nota guardada", Toast.LENGTH_SHORT).show()
                    finish()
                } else {
                    Toast.makeText(this, "Error al guardar", Toast.LENGTH_SHORT).show()
                }
            }
        }

        binding.btnCancel.setOnClickListener { finish() }
    }
}