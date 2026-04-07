package ru.carsys.dpm_555.DataBase;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;

import ru.carsys.dpm_555.R;

public class QueryRangeLimits {
    public static final String EXISTS_TABLE ="DROP TABLE IF EXISTS [main].[" + RangeLimits.TABLE_NAME + "];";

    /**
     * Table creation query string "report"
     **/
    public static final String CREATE_TABLE = "CREATE TABLE [main].[" + RangeLimits.TABLE_NAME + "] (" +
            RangeLimits.ID + " INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
            RangeLimits.MIN + " INTEGER(11) NOT NULL DEFAULT 0, " +
            RangeLimits.MAX + " INTEGER(11) NOT NULL DEFAULT 0, " +
            RangeLimits.ENABLED + " BOOLEAN NOT NULL DEFAULT true, " +
            RangeLimits.COLOR + " CHAR(8) NOT NULL DEFAULT '#000000', " +
            RangeLimits.MESSAGE + " CHAR(30), " +
            RangeLimits.MESSAGE_DEF_RES_ID + " INTEGER(11) NOT NULL DEFAULT 0" +
            ");" ;

    public static String CreateInsert(int Min, int Max, boolean Enabled, String Color, String Massage, int MessageDefResId)
    {
        return "INSERT INTO " + RangeLimits.TABLE_NAME + " ("  +
                RangeLimits.MIN + ", " +
                RangeLimits.MAX + ", " +
                RangeLimits.ENABLED + ", " +
                RangeLimits.COLOR + ", " +
                RangeLimits.MESSAGE + ", " +
                RangeLimits.MESSAGE_DEF_RES_ID +
                ") VALUES (" +
                Min + ", " +
                Max + ", " +
                Enabled + ", '" +
                Color + "', '" +
                Massage + "', " +
                MessageDefResId + ");";
    }
}
