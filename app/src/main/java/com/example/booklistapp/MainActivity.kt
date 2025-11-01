package com.example.booklistapp // Tên package của bạn

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {


    private val bookViewModel: BookListViewModel by viewModels()


    private lateinit var bookCardAdapter: BookCardAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        val addBookFab: FloatingActionButton = findViewById(R.id.add_book_fab)
        addBookFab.setOnClickListener {
            val intent = Intent(this, AddBookActivity::class.java)
            startActivity(intent)
        }




        val bookRecyclerView: RecyclerView = findViewById(R.id.all_books_recyclerview) // <-- Đã đổi ID



        bookCardAdapter = BookCardAdapter(emptyList()) { bookNameToDelete ->

            bookViewModel.deleteBook(bookNameToDelete)
        }


        bookRecyclerView.adapter = bookCardAdapter


        bookRecyclerView.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)


        bookViewModel.allBooks.observe(this) { books ->



            bookCardAdapter.updateData(books)
        }
    }
}