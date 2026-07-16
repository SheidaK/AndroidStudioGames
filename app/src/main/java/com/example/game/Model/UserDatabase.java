package com.example.game.Model;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.SortedMap;
import java.util.TreeMap;

//reference: Android Login with SQLite Database Tutorial - Android Studio Tutorial for Beginners
// (https://www.youtube.com/watch?v=daHf7armtcE)
public class UserDatabase extends SQLiteOpenHelper {
    private SQLiteDatabase db_readonly;
    private SQLiteDatabase db_readwrite;


    public UserDatabase(Context context) {
        super(context, "Login.db", null, 1);
        db_readonly = getReadableDatabase();
        db_readwrite = getWritableDatabase();
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("Create table user (username text primary key, password text, " +
                "CurrentGame INTERGER,CurrentAppearance INTERGER,CurrentDifficulty INTERGER,CurrentLanguage text, " +
                "GuessNumberBestScore INTERGER DEFAULT 9999 NOT NULL, TilesBestScore INTEGER DEFAULT 9999 NOT NULL, MoleBestScore INTEGER DEFAULT 0 NOT NULL)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("drop table if exists user");

    }

    public void update(String userName, String columnName, String value) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(columnName, value);
        db_readwrite.update("user", contentValues, "username = '" + userName + "'", null);
    }

    public void update(String userName, String columnName, int value) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(columnName, value);
        db_readwrite.update("user", contentValues, "username = '" + userName + "'", null);
    }

    public int getDatebaseIntValue(String user, String column) {
        Cursor cursor = db_readonly.query("user", new String[]{column}, "username = ?", new String[]{user}, null, null, null);
        cursor.moveToFirst();
        int ret = cursor.getInt(cursor.getColumnIndex(column));
        cursor.close();
        return ret;
    }

    public String getDatebaseStrValue(String user, String column) {
        Cursor cursor = db_readonly.query("user", new String[]{column}, "username = ?", new String[]{user}, null, null, null);
        cursor.moveToFirst();
        String ret = cursor.getString(cursor.getColumnIndex(column));
        cursor.close();
        return ret;
    }

    public Boolean insert(String[] columns, String[] values) {
        ContentValues contentValues = new ContentValues();
        for (int i = 0; i < columns.length; i++) {
            contentValues.put(columns[i], values[i]);
        }
        long ins = db_readwrite.insert("user", null, contentValues);
        if (ins == -1) {
            return false;
        } else {
            return true;
        }
    }

    public Boolean checkExistance(String[] columns, String[] values) {
        String whereClause = String.join(" = ? AND ", columns);
        whereClause += " = ?";

        Cursor cursor = db_readonly.query("user", null, whereClause, values, null, null, null);
        Boolean ret;
        if (cursor.getCount() > 0) {
            ret = true;
        } else {
            ret = false;
        }
        cursor.close();
        return ret;

    }

    public SortedMap<String, Integer> getDatebaseIntValuesAllRows(String column) {
        SortedMap<String, Integer> ret = new TreeMap<>();
        Cursor cursor = db_readonly.query("user", new String[]{"username", column}, null, null, null, null, column + " DESC");
        if (!cursor.moveToFirst()) return null;
        do {
            ret.put(cursor.getString(cursor.getColumnIndex("username")), cursor.getInt(cursor.getColumnIndex(column)));
        } while (cursor.moveToNext());
        cursor.close();
        return ret;
    }

}



