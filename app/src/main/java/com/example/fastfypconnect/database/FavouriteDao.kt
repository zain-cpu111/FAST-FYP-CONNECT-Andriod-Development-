package com.example.fastfypconnect.database

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import com.example.fastfypconnect.models.FavouriteIdea
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

// F3: Full CRUD operations for favourites table
// F5: SQL search and sort queries using LIKE and ORDER BY
class FavouriteDao(context: Context) {

    private val dbHelper = DatabaseHelper(context)

    // ── F3: CREATE ─────────────────────────────────────────────────────────
    fun insertFavourite(idea: FavouriteIdea): Long {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put(DatabaseHelper.COL_FAV_IDEA_ID,    idea.ideaId)
            put(DatabaseHelper.COL_FAV_TITLE,      idea.title)
            put(DatabaseHelper.COL_FAV_DOMAIN,     idea.domain)
            put(DatabaseHelper.COL_FAV_SUPERVISOR, idea.supervisor)
            put(DatabaseHelper.COL_FAV_SLOTS,      idea.slots)
            put(DatabaseHelper.COL_FAV_STATUS,     idea.status)
            put(DatabaseHelper.COL_FAV_SAVED_AT,   getCurrentTimestamp())
        }
        val rowId = db.insert(DatabaseHelper.TABLE_FAVOURITES, null, values)
        db.close()
        return rowId
    }

    // ── F3: READ ALL ───────────────────────────────────────────────────────
    fun getAllFavourites(): List<FavouriteIdea> {
        val list = mutableListOf<FavouriteIdea>()
        val db   = dbHelper.readableDatabase
        val cursor: Cursor = db.rawQuery(
            "SELECT * FROM ${DatabaseHelper.TABLE_FAVOURITES} ORDER BY ${DatabaseHelper.COL_FAV_SAVED_AT} DESC",
            null
        )
        if (cursor.moveToFirst()) {
            do { list.add(cursorToFavourite(cursor)) } while (cursor.moveToNext())
        }
        cursor.close()
        db.close()
        return list
    }

    // ── F3: READ ONE ───────────────────────────────────────────────────────
    fun getFavouriteById(favId: Int): FavouriteIdea? {
        val db = dbHelper.readableDatabase
        val cursor = db.rawQuery(
            "SELECT * FROM ${DatabaseHelper.TABLE_FAVOURITES} WHERE ${DatabaseHelper.COL_FAV_ID} = ?",
            arrayOf(favId.toString())
        )
        val item = if (cursor.moveToFirst()) cursorToFavourite(cursor) else null
        cursor.close()
        db.close()
        return item
    }

    // ── F3: UPDATE ─────────────────────────────────────────────────────────
    fun updateFavourite(idea: FavouriteIdea): Int {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put(DatabaseHelper.COL_FAV_TITLE,      idea.title)
            put(DatabaseHelper.COL_FAV_DOMAIN,     idea.domain)
            put(DatabaseHelper.COL_FAV_SUPERVISOR, idea.supervisor)
            put(DatabaseHelper.COL_FAV_SLOTS,      idea.slots)
            put(DatabaseHelper.COL_FAV_STATUS,     idea.status)
        }
        val rows = db.update(
            DatabaseHelper.TABLE_FAVOURITES,
            values,
            "${DatabaseHelper.COL_FAV_ID} = ?",
            arrayOf(idea.favId.toString())
        )
        db.close()
        return rows
    }

    // ── F3: DELETE ─────────────────────────────────────────────────────────
    fun deleteFavourite(favId: Int): Int {
        val db   = dbHelper.writableDatabase
        val rows = db.delete(
            DatabaseHelper.TABLE_FAVOURITES,
            "${DatabaseHelper.COL_FAV_ID} = ?",
            arrayOf(favId.toString())
        )
        db.close()
        return rows
    }

    // Check if an idea is already saved
    fun isFavourite(ideaId: Int): Boolean {
        val db     = dbHelper.readableDatabase
        val cursor = db.rawQuery(
            "SELECT ${DatabaseHelper.COL_FAV_ID} FROM ${DatabaseHelper.TABLE_FAVOURITES} WHERE ${DatabaseHelper.COL_FAV_IDEA_ID} = ?",
            arrayOf(ideaId.toString())
        )
        val exists = cursor.count > 0
        cursor.close()
        db.close()
        return exists
    }

    // Get favId by ideaId (for deletion from Ideas list)
    fun getFavIdByIdeaId(ideaId: Int): Int {
        val db     = dbHelper.readableDatabase
        val cursor = db.rawQuery(
            "SELECT ${DatabaseHelper.COL_FAV_ID} FROM ${DatabaseHelper.TABLE_FAVOURITES} WHERE ${DatabaseHelper.COL_FAV_IDEA_ID} = ?",
            arrayOf(ideaId.toString())
        )
        val id = if (cursor.moveToFirst()) cursor.getInt(0) else -1
        cursor.close()
        db.close()
        return id
    }

    // ── F5: SEARCH using SQL LIKE ──────────────────────────────────────────
    fun searchFavourites(query: String): List<FavouriteIdea> {
        val list   = mutableListOf<FavouriteIdea>()
        val db     = dbHelper.readableDatabase
        val cursor = db.rawQuery(
            """SELECT * FROM ${DatabaseHelper.TABLE_FAVOURITES}
               WHERE ${DatabaseHelper.COL_FAV_TITLE}      LIKE ?
               OR    ${DatabaseHelper.COL_FAV_DOMAIN}     LIKE ?
               OR    ${DatabaseHelper.COL_FAV_SUPERVISOR} LIKE ?
               ORDER BY ${DatabaseHelper.COL_FAV_SAVED_AT} DESC""",
            arrayOf("%$query%", "%$query%", "%$query%")
        )
        if (cursor.moveToFirst()) {
            do { list.add(cursorToFavourite(cursor)) } while (cursor.moveToNext())
        }
        cursor.close()
        db.close()
        return list
    }

    // ── F5: SORT using SQL ORDER BY ────────────────────────────────────────
    fun getFavouritesSortedByDomain(): List<FavouriteIdea> {
        val list   = mutableListOf<FavouriteIdea>()
        val db     = dbHelper.readableDatabase
        val cursor = db.rawQuery(
            "SELECT * FROM ${DatabaseHelper.TABLE_FAVOURITES} ORDER BY ${DatabaseHelper.COL_FAV_DOMAIN} ASC",
            null
        )
        if (cursor.moveToFirst()) {
            do { list.add(cursorToFavourite(cursor)) } while (cursor.moveToNext())
        }
        cursor.close()
        db.close()
        return list
    }

    // ── Helper: map Cursor row → FavouriteIdea ─────────────────────────────
    private fun cursorToFavourite(cursor: Cursor) = FavouriteIdea(
        favId      = cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_FAV_ID)),
        ideaId     = cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_FAV_IDEA_ID)),
        title      = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_FAV_TITLE)),
        domain     = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_FAV_DOMAIN)),
        supervisor = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_FAV_SUPERVISOR)),
        slots      = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_FAV_SLOTS)),
        status     = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_FAV_STATUS)),
        savedAt    = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_FAV_SAVED_AT))
    )

    private fun getCurrentTimestamp(): String =
        SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault()).format(Date())
}