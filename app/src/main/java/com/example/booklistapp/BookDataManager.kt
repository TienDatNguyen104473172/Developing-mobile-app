package com.example.booklistapp // Tên package của bạn

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map


private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "book_list_prefs")


object BookDataManager {


    private val BOOKS_KEY = stringSetPreferencesKey("book_list")



    suspend fun saveBooks(context: Context, books: List<String>) {
        context.dataStore.edit { preferences ->

            preferences[BOOKS_KEY] = books.toSet()
        }
    }


    suspend fun deleteBook(context: Context, bookName: String) {
        context.dataStore.edit { preferences ->

            val currentBooks = (preferences[BOOKS_KEY] ?: emptySet()).toMutableSet()


            currentBooks.remove(bookName)


            preferences[BOOKS_KEY] = currentBooks
        }
    }

    fun readBooks(context: Context): Flow<List<String>> {
        return context.dataStore.data.map { preferences ->

            val bookSet = preferences[BOOKS_KEY] ?: emptySet()

            bookSet.toList()
        }
    }
}