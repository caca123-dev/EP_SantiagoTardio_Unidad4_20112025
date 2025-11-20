package models;

import android.database.sqlite.SQLiteDatabase;

public interface DBHelpers {
    void onCreate(SQLiteDatabase db);

    void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion);
}
