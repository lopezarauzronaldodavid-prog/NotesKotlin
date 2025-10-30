package com.example.notesapp

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.notesapp.adapter.NotesAdapter
import com.example.notesapp.data.DBHelper
import com.example.notesapp.databinding.ActivityMainBinding
import com.example.notesapp.model.Note

class MainActivity : AppCompatActivity(), NotesAdapter.OnItemClickListener {

    private lateinit var binding: ActivityMainBinding
    private lateinit var db: DBHelper
    private lateinit var adapter: NotesAdapter
    private var notesList = mutableListOf<Note>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        db = DBHelper(this)

        adapter = NotesAdapter(notesList, this)
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter

        binding.fabAdd.setOnClickListener {
            startActivity(Intent(this, AddEditNoteActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        loadNotes()
    }

    private fun loadNotes() {
        val notes = db.getAllNotes()
        notesList.clear()
        notesList.addAll(notes)
        adapter.setData(notesList)
        binding.tvEmpty.visibility = if (notesList.isEmpty()) android.view.View.VISIBLE else android.view.View.GONE
    }

    override fun onEdit(note: Note) {
        val intent = Intent(this, AddEditNoteActivity::class.java)
        intent.putExtra("note_id", note.id)
        startActivity(intent)
    }

    override fun onDelete(note: Note) {
        AlertDialog.Builder(this)
            .setTitle("Eliminar")
            .setMessage("¿Eliminar la nota \"${note.title}\"?")
            .setPositiveButton("Sí") { _, _ ->
                db.deleteNote(note.id)
                loadNotes()
            }
            .setNegativeButton("No", null)
            .show()
    }

    override fun onOpen(note: Note) {
        // Abrir detalle o editar (aquí edita)
        onEdit(note)
    }
}