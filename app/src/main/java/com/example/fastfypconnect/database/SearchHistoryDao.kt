package com.example.fastfypconnect.database

import android.content.ContentValues
import android.content.Context
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

// F2: CRUD for search_history table (linked to favourites via foreign key)
class SearchHistoryDao(context: Context) {

    private val dbHelper = DatabaseHelper(context)

    // Insert a search query into history
    fun insertSearch(query: String, favId: Int? = null) {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put(DatabaseHelper.COL_HIST_QUERY,     query)
            put(DatabaseHelper.COL_HIST_TIMESTAMP, getCurrentTimestamp())
            if (favId != null) put(DatabaseHelper.COL_HIST_FAV_ID, favId)
            else putNull(DatabaseHelper.COL_HIST_FAV_ID)
        }
        db.insert(DatabaseHelper.TABLE_SEARCH_HISTORY, null, values)
        db.close()
    }

    // Get last 10 searches
    fun getRecentSearches(): List<String> {
        val list   = mutableListOf<String>()
        val db     = dbHelper.readableDatabase
        val cursor = db.rawQuery(
            "SELECT ${DatabaseHelper.COL_HIST_QUERY} FROM ${DatabaseHelper.TABLE_SEARCH_HISTORY} ORDER BY ${DatabaseHelper.COL_HIST_TIMESTAMP} DESC LIMIT 10",
            null
        )
        if (cursor.moveToFirst()) {
            do { list.add(cursor.getString(0)) } while (cursor.moveToNext())
        }
        cursor.close()
        db.close()
        return list
    }

    // Clear all search history
    fun clearHistory() {
        val db = dbHelper.writableDatabase
        db.delete(DatabaseHelper.TABLE_SEARCH_HISTORY, null, null)
        db.close()
    }

    private fun getCurrentTimestamp(): String =
        SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault()).format(Date())
}