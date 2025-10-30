package com.example.booklistapp // Tên package của bạn

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels // <-- Cần import cái này
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private val bookViewModel: BookListViewModel by viewModels()


    private lateinit var bookAdapter: BookAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        val addBookFab: FloatingActionButton = findViewById(R.id.add_book_fab)
        addBookFab.setOnClickListener {
            val intent = Intent(this, AddBookActivity::class.java)
            startActivity(intent)
        }




        val bookRecyclerView: RecyclerView = findViewById(R.id.book_list_recycler_view)


        bookAdapter = BookAdapter(emptyList(), bookViewModel)


        bookRecyclerView.adapter = bookAdapter


        bookRecyclerView.layoutManager = LinearLayoutManager(this)




        bookViewModel.allBooks.observe(this) { books ->


            bookAdapter.updateData(books)
        }
    }
}