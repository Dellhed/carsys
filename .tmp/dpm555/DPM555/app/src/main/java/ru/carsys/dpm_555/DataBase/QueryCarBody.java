package ru.carsys.dpm_555.DataBase;

import android.annotation.SuppressLint;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import ru.carsys.dpm_555.R;

public class QueryCarBody {
    public static final String EXISTS_TABLE ="DROP TABLE IF EXISTS [main].[" + CarBody.TABLE_NAME + "];";
    /**
     * Table creation query string "car_body"
     **/
    public static final String CREATE_TABLE = "CREATE TABLE [main].[" + CarBody.TABLE_NAME + "] (" +
            "[" + CarBody.ID + "] INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE, " +
            "[" + CarBody.NAME_RES_ID + "] INTEGER(11), " +
            "[" + CarBody.IMAGE_RES_ID + "] INTEGER(11), " +
            "[" + CarBody.IMAGE_PRE_RES_ID + "] INTEGER(11));";


    public static String CreateInsert(int NameResId, int ImageResId, int ImagePreResId)
    {
        return "INSERT INTO " + CarBody.TABLE_NAME +
                " (" + CarBody.NAME_RES_ID + ", " + CarBody.IMAGE_RES_ID + ", " + CarBody.IMAGE_PRE_RES_ID + ") VALUES (" + NameResId + ", " + ImageResId + ", " + ImagePreResId + ");";
    }

    @SuppressLint("Range")
    public static int getId(SQLiteDatabase db, int ResId)
    {
        String Query = "SELECT * FROM " + CarBody.TABLE_NAME + " WHERE " + CarBody.NAME_RES_ID + "=" + ResId;
        //Log.i(TAG, " . Query: \"" + Query + "\"");
        Cursor cursor = db.rawQuery(Query, null);
        if (cursor.moveToFirst())
        {
            return cursor.getInt(cursor.getColumnIndex(CarBody.ID));
        }

        return -1;
    }
}
