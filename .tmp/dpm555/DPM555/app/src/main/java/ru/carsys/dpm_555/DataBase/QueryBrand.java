package ru.carsys.dpm_555.DataBase;

import android.annotation.SuppressLint;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import ru.carsys.dpm_555.R;

public class QueryBrand {
    public static final String EXISTS_TABLE ="DROP TABLE IF EXISTS [main].[" + Brand.TABLE_NAME + "];";
    /**
     * Table creation query string "brand"
     **/
    public static final String CREATE_TABLE = "CREATE TABLE [main].[" + Brand.TABLE_NAME + "] (" +
            "[" + Brand.ID + "] INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE, " +
            "[" + Brand.NAME + "] CHAR(20) COLLATE NOCASE);";

    public static String CreateInsert(String Name)
    {
        return  "INSERT INTO " + Brand.TABLE_NAME +
                " (" +
                Brand.NAME +
                ") VALUES ('" +
                Name +
                "');"
                ;
    }

    @SuppressLint("Range")
    public static int getId(SQLiteDatabase db, String Name)
    {
        String Query = "SELECT * FROM " + Brand.TABLE_NAME + " WHERE " + Brand.NAME + "='" + Name + "'";
        //Log.i(TAG, " . Query: \"" + Query + "\"");
        Cursor cursor = db.rawQuery(Query, null);
        if (cursor.moveToFirst())
        {
            return cursor.getInt(cursor.getColumnIndex(Brand.ID));
        }

        return -1;
    }
}
