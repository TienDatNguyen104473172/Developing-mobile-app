package com.example.booklistapp

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity


class AddBookActivity : AppCompatActivity() {

    private val bookViewModel: BookListViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        setContentView(R.layout.activity_add_book)

        val bookNameEditText: android.widget.EditText = findViewById(R.id.add_book_edit_text)


        val saveButton: android.widget.Button = findViewById(R.id.save_book_button)



        saveButton.setOnClickListener {

            val bookName = bookNameEditText.text.toString()


            if (bookName.isNotEmpty()) {


                bookViewModel.addBook(bookName)



                bookViewModel.addBook(bookName)
                // a toast message
                android.widget.Toast.makeText(this, "Book saved!", android.widget.Toast.LENGTH_SHORT).show()
                finish()
            } else {
                bookNameEditText.error = "Please enter a book name"
            }
        }

    }
}