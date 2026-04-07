package ru.carsys.dpm_555.DataBase;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import java.util.Locale;

import cn.wch.ch9140lib.utils.LogUtil;
import ru.carsys.dpm_555.R;
import ru.carsys.dpm_555.ui.LogAdapter;

public class SettingDbHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "base.db";
    private static final int DATABASE_Version = 1;

    private static final String TAG = "SettingDbHelper";

    private static Context context;

    private static String CreateTable(int DbVersion)
    {
        String SETTING_INSERT = "INSERT INTO " + Setting.TABLE_NAME +
                " (" + Setting.NAME + ", " +
                Setting.DB_VERSION + ", " +
                Setting.LANGUAGE + ", " +
                Setting.THEMES_ID + ", " +
                Setting.TEMPLATE_ID + ", " +
                Setting.SCREEN_OFF + ", " +
                Setting.ANIMATION_SPEED + ", " +
                Setting.DEVICE_SETTING + ", " +
                Setting.SOUND_NOTIFICATIONS + ", " +
                Setting.UNITS_OF_MEASUREMENT_ID + ", " +
                Setting.GALVANIZATION_DETECTOR + ", " +
                Setting.MAGNETIC_PUTTY_DETECTOR + ", " +
                Setting.BLE_MAC + ") VALUES (" +
                "'Setting', " +
                DbVersion + ", '" +
                "', " +
                "1, " +
                "0, " +
                "1, " +
                "500, " +
                "0, " +
                "0, " +
                "1, " +
                "1, " +
                "1, " +
                "'');"
                ;
        return SETTING_INSERT;
    }

    private static final String SETTING_CREATE_TABLE = "CREATE TABLE " + Setting.TABLE_NAME +
            " (" + Setting.NAME + " CHAR(8) NOT NULL UNIQUE DEFAULT 'Setting', " +
            Setting.DB_VERSION + " INTEGER(11) NOT NULL DEFAULT 1, " +
            Setting.LANGUAGE + " CHAR(8) , " +
            Setting.THEMES_ID + " INTEGER(11) NOT NULL DEFAULT 0, " +
            Setting.TEMPLATE_ID + " INTEGER(11) NOT NULL DEFAULT 0, " +
            Setting.SCREEN_OFF + " BOOLEAN NOT NULL DEFAULT true, " +
            Setting.ANIMATION_SPEED + " INTEGER(11) NOT NULL DEFAULT 0, " +
            Setting.DEVICE_SETTING + " BOOLEAN NOT NULL DEFAULT false, " +
            Setting.SOUND_NOTIFICATIONS + " BOOLEAN NOT NULL DEFAULT false, " +
            Setting.UNITS_OF_MEASUREMENT_ID + " INTEGER(11) NOT NULL DEFAULT 1, " +
            Setting.GALVANIZATION_DETECTOR + " BOOLEAN NOT NULL DEFAULT true, " +
            Setting.MAGNETIC_PUTTY_DETECTOR + " BOOLEAN NOT NULL DEFAULT true, " +
            Setting.BLE_MAC + " CHAR(24));" ;


    private static final String SETTING_EXISTS_TABLE ="DROP TABLE IF EXISTS " + Setting.TABLE_NAME;


    public SettingDbHelper(Context pContext)
    {
        super(pContext, DATABASE_NAME, null, DATABASE_Version);
        context = pContext;
    }

    public static void setRangeLimitsDef(SQLiteDatabase db)
    {
        db.execSQL(QueryRangeLimits.CreateInsert(0, 69, true, "#5396FA", "", R.string.RangeLimits1));
        db.execSQL(QueryRangeLimits.CreateInsert(70, 180, true, "#08E500", "", R.string.RangeLimits2));
        db.execSQL(QueryRangeLimits.CreateInsert(181, 300, true, "#F7CE00", "", R.string.RangeLimits3));
        db.execSQL(QueryRangeLimits.CreateInsert(301, 500, true, "#FF8206", "", R.string.RangeLimits4));
        db.execSQL(QueryRangeLimits.CreateInsert(501, 2000, true, "#F00000", "", R.string.RangeLimits5));
        db.execSQL(QueryRangeLimits.CreateInsert(2001, 10000, true, "#8C00FF", "", R.string.RangeLimits6));
    }

    @Override
    public void onCreate(SQLiteDatabase db)
    {
        try
        {
            db.execSQL(SETTING_CREATE_TABLE);
            db.execSQL(CreateTable(3));
            db.execSQL(QueryRangeLimits.CREATE_TABLE);
            setRangeLimitsDef(db);
        }
        catch (Exception e)
        {
            LogAdapter.AddLine(" . DB FAILED: " + e);
            Log.d(TAG, " . onCreate(): DB FAILED: " + e);
        }
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        try
        {
            db.execSQL(SETTING_EXISTS_TABLE);
            db.execSQL(QueryRangeLimits.EXISTS_TABLE);
            onCreate(db);
        }
        catch (Exception e)
        {
            LogAdapter.AddLine("DB: " + e);
            Log.d(TAG, " . onUpgrade(): DB FAILED: " + e);
        }
    }
}
