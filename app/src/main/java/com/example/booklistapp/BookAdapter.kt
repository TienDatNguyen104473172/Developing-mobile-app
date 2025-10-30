package com.example.booklistapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView


class BookAdapter(
    private var bookList: List<String>,
    private val viewModel: BookListViewModel
) : RecyclerView.Adapter<BookAdapter.BookViewHolder>() {


    class BookViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val bookNameTextView: TextView = itemView.findViewById(R.id.book_name_text_view)
        val deleteIcon: android.widget.ImageView = itemView.findViewById(R.id.delete_icon)
    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookViewHolder {

        val itemView = LayoutInflater.from(parent.context)
            .inflate(R.layout.book_list_item, parent, false)
        return BookViewHolder(itemView)
    }


    override fun onBindViewHolder(holder: BookViewHolder, position: Int) {

        val currentBook = bookList[position]

        holder.bookNameTextView.text = currentBook

        holder.deleteIcon.setOnClickListener {

            viewModel.deleteBook(currentBook)
            android.widget.Toast.makeText(holder.itemView.context, "Book deleted!", android.widget.Toast.LENGTH_SHORT).show()
        }
    }


    override fun getItemCount() = bookList.size


    fun updateData(newBookList: List<String>) {
        bookList = newBookList
        notifyDataSetChanged()
    }
}