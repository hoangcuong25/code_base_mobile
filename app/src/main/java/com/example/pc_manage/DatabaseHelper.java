package com.example.pc_manage;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.Cursor;

import androidx.annotation.Nullable;

public class DatabaseHelper extends SQLiteOpenHelper {

    public static final String DATABASE_NAME = "computer.db";
    public static final int DATABASE_VERSION = 1;

    public static final String TABLE_COMPUTERS = "computers";

    public static final String COLUMN_ID = "id";
    public static final String COLUMN_NAME = "name";
    public static final String COLUMN_VGA = "vga";
    public static final String COLUMN_RAM = "ram";
    public static final String COLUMN_SSD = "ssd";


    private static final String CREATE_TABLE_COMPUTERS = "CREATE TABLE " + TABLE_COMPUTERS + " (" +
            COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COLUMN_NAME + " TEXT, " +
            COLUMN_VGA + " TEXT, " +
            COLUMN_RAM + " INTEGER, " +
            COLUMN_SSD + " INTEGER" +
            ")";


    public DatabaseHelper(@Nullable Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE_COMPUTERS);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_COMPUTERS);
        onCreate(db);
    }

    public boolean addComputer(Computer computer) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();

        cv.put(COLUMN_NAME, computer.getName());
        cv.put(COLUMN_VGA, computer.getVga());
        cv.put(COLUMN_RAM, computer.getRam());
        cv.put(COLUMN_SSD, computer.getSsd());

        long result = db.insert(TABLE_COMPUTERS, null, cv);
        db.close();
        return result != -1;
    }

    public Cursor getAllComputers() {
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT * FROM " + TABLE_COMPUTERS + " ORDER BY " + COLUMN_ID + " DESC";
        return db.rawQuery(query, null);
    }

    public Computer getComputerById(long id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(
                TABLE_COMPUTERS,
                null,
                COLUMN_ID + " = ?",
                new String[]{String.valueOf(id)},
                null, null, null
        );

        Computer computer = null;
        if (cursor != null && cursor.moveToFirst()) {
            int idCol = cursor.getColumnIndexOrThrow(COLUMN_ID);
            int nameCol = cursor.getColumnIndexOrThrow(COLUMN_NAME);
            int vgaCol = cursor.getColumnIndexOrThrow(COLUMN_VGA);
            int ramCol = cursor.getColumnIndexOrThrow(COLUMN_RAM);
            int ssdCol = cursor.getColumnIndexOrThrow(COLUMN_SSD);


            computer = new Computer(
                    cursor.getInt(idCol),
                    cursor.getString(nameCol),
                    cursor.getString(vgaCol),
                    cursor.getInt(ramCol),
                    cursor.getInt(ssdCol)
            );
            cursor.close();
        }

        db.close();
        return computer;
    }

    public boolean deleteComputer(long id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int result = db.delete(
                TABLE_COMPUTERS,
                COLUMN_ID + " = ?",
                new String[]{String.valueOf(id)}
        );

        db.close();
        return result > 0;
    }

    public boolean updateComputer(Computer computer) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();

        cv.put(COLUMN_NAME, computer.getName());
        cv.put(COLUMN_VGA, computer.getVga());
        cv.put(COLUMN_RAM, computer.getRam());
        cv.put(COLUMN_SSD, computer.getSsd());

        int result = db.update(
                TABLE_COMPUTERS,
                cv,
                COLUMN_ID + " = ?",
                new String[]{String.valueOf(computer.getId())}
        );

        db.close();
        return result > 0;
    }

}