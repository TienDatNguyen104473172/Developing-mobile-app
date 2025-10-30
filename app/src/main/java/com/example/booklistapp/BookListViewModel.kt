package com.example.booklistapp // Tên package của bạn

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch


class BookListViewModel(application: Application) : AndroidViewModel(application) {


    private val context = getApplication<Application>().applicationContext


    val allBooks: LiveData<List<String>> = BookDataManager.readBooks(context).asLiveData()


    fun addBook(bookName: String) {

        viewModelScope.launch {


            val currentBooksFlow = BookDataManager.readBooks(context)
            val currentBooks = currentBooksFlow.first().toMutableList()


            currentBooks.add(bookName)


            BookDataManager.saveBooks(context, currentBooks)
        }
    }

    fun deleteBook(bookName: String) {

        viewModelScope.launch {

            BookDataManager.deleteBook(context, bookName)
        }
    }
}