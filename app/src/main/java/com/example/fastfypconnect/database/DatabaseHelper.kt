package com.example.fastfypconnect.database

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

// F2: SQLiteOpenHelper with 2 tables and a Foreign Key relationship
class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        const val DATABASE_NAME    = "fyp_connect.db"
        const val DATABASE_VERSION = 1

        // Table 1: favourites
        const val TABLE_FAVOURITES      = "favourites"
        const val COL_FAV_ID            = "fav_id"        // PRIMARY KEY AUTOINCREMENT
        const val COL_FAV_IDEA_ID       = "idea_id"
        const val COL_FAV_TITLE         = "title"
        const val COL_FAV_DOMAIN        = "domain"
        const val COL_FAV_SUPERVISOR    = "supervisor"
        const val COL_FAV_SLOTS         = "slots"
        const val COL_FAV_STATUS        = "status"
        const val COL_FAV_SAVED_AT      = "saved_at"

        // Table 2: search_history
        // FOREIGN KEY: search_history.fav_id → favourites.fav_id
        const val TABLE_SEARCH_HISTORY  = "search_history"
        const val COL_HIST_ID           = "hist_id"       // PRIMARY KEY AUTOINCREMENT
        const val COL_HIST_QUERY        = "search_query"
        const val COL_HIST_TIMESTAMP    = "searched_at"
        const val COL_HIST_FAV_ID       = "fav_id"        // FOREIGN KEY
    }

    // F2: Create both tables with primary keys and foreign key
    override fun onCreate(db: SQLiteDatabase) {
        // Table 1 — favourites
        val createFavourites = """
            CREATE TABLE $TABLE_FAVOURITES (
                $COL_FAV_ID         INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_FAV_IDEA_ID    INTEGER NOT NULL,
                $COL_FAV_TITLE      TEXT    NOT NULL,
                $COL_FAV_DOMAIN     TEXT    NOT NULL,
                $COL_FAV_SUPERVISOR TEXT    NOT NULL,
                $COL_FAV_SLOTS      TEXT    NOT NULL,
                $COL_FAV_STATUS     TEXT    NOT NULL,
                $COL_FAV_SAVED_AT   TEXT    NOT NULL
            )
        """.trimIndent()

        // Table 2 — search_history with FOREIGN KEY to favourites
        val createSearchHistory = """
            CREATE TABLE $TABLE_SEARCH_HISTORY (
                $COL_HIST_ID        INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_HIST_QUERY     TEXT    NOT NULL,
                $COL_HIST_TIMESTAMP TEXT    NOT NULL,
                $COL_HIST_FAV_ID    INTEGER,
                FOREIGN KEY ($COL_HIST_FAV_ID)
                    REFERENCES $TABLE_FAVOURITES($COL_FAV_ID)
                    ON DELETE SET NULL
            )
        """.trimIndent()

        db.execSQL(createFavourites)
        db.execSQL(createSearchHistory)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_SEARCH_HISTORY")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_FAVOURITES")
        onCreate(db)
    }

    // Enable foreign key support on every connection
    override fun onOpen(db: SQLiteDatabase) {
        super.onOpen(db)
        if (!db.isReadOnly) {
            db.execSQL("PRAGMA foreign_keys = ON")
        }
    }
}