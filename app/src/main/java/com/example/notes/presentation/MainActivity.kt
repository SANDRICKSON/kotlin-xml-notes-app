package com.example.notes.presentation

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.notes.data.Note
import com.example.notes.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private val notes = mutableListOf<Note>()
    private lateinit var adapter: NoteAdapter

    private val binding by lazy {
        ActivityMainBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        setContentView(binding.root)

        initRecyclerView()
        setListeners()
    }

    private fun initRecyclerView() {
        adapter = NoteAdapter(notes)
        binding.notesRecyclerView.layoutManager =
            LinearLayoutManager(this)
        binding.notesRecyclerView.adapter = adapter
    }

    private fun setListeners() = with(binding) {
        createButton.setOnClickListener {
            val title = titleEditText.text.toString()
            val description = descriptionEditText.text.toString()

            notes.add(Note(title, description))
            adapter.notifyItemInserted(notes.size - 1)

            titleEditText.text.clear()
            descriptionEditText.text.clear()
        }
    }
}
