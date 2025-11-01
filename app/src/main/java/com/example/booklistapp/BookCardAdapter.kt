package com.example.booklistapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView


class BookCardAdapter(
    private var bookList: List<String>,
    private val onDeleteClicked: (String) -> Unit
) : RecyclerView.Adapter<BookCardAdapter.BookCardViewHolder>() {


    class BookCardViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val bookNameTextView: TextView = itemView.findViewById(R.id.card_book_name_text_view)
        val deleteIcon: ImageView = itemView.findViewById(R.id.card_delete_icon)
    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookCardViewHolder {

        val itemView = LayoutInflater.from(parent.context)
            .inflate(R.layout.book_card_item, parent, false)
        return BookCardViewHolder(itemView)
    }


    override fun onBindViewHolder(holder: BookCardViewHolder, position: Int) {

        val currentBook = bookList[position]

        holder.bookNameTextView.text = currentBook



        holder.deleteIcon.visibility = View.GONE


        holder.itemView.setOnLongClickListener {

            holder.deleteIcon.visibility = View.VISIBLE
            true
        }


        holder.itemView.setOnClickListener {

            holder.deleteIcon.visibility = View.GONE
        }


        holder.deleteIcon.setOnClickListener {

            onDeleteClicked(currentBook)

            Toast.makeText(holder.itemView.context, "Book deleted!", Toast.LENGTH_SHORT).show()
        }
    }


    override fun getItemCount() = bookList.size


    fun updateData(newBookList: List<String>) {
        bookList = newBookList
        notifyDataSetChanged()
    }
}