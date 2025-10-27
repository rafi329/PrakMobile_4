package com.rafi.prakmobile_4

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DataDiri(context: Context) : SQLiteOpenHelper(context, "data_warga.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            "CREATE TABLE warga (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "nama TEXT," +
                    "nik TEXT," +
                    "kabupaten TEXT," +
                    "kecamatan TEXT," +
                    "desa TEXT," +
                    "rt TEXT," +
                    "rw TEXT," +
                    "jk TEXT," +
                    "status TEXT)"
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS warga")
        onCreate(db)
    }

    fun insertData(
        nama: String,
        nik: String,
        kabupaten: String,
        kecamatan: String,
        desa: String,
        rt: String,
        rw: String,
        jk: String,
        status: String
    ): Boolean {
        val db = this.writableDatabase
        val cv = ContentValues()
        cv.put("nama", nama)
        cv.put("nik", nik)
        cv.put("kabupaten", kabupaten)
        cv.put("kecamatan", kecamatan)
        cv.put("desa", desa)
        cv.put("rt", rt)
        cv.put("rw", rw)
        cv.put("jk", jk)
        cv.put("status", status)
        val result = db.insert("warga", null, cv)
        db.close()
        return result != -1L
    }

    fun getAllData(): Cursor {
        val db = this.readableDatabase
        return db.rawQuery("SELECT * FROM warga", null)
    }

    fun resetData() {
        val db = this.writableDatabase
        db.execSQL("DELETE FROM warga")
        db.close()
    }
}