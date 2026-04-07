package ru.carsys.dpm_555.DataBase;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;

public class SqlIte {
    public static final int DBVersion = 1;
    public static final String DBName = "report.db";

    public static SQLiteDatabase dbReport;
    public static SQLiteDatabase dbSetting;
    public static ReportDbHelper reportDbHelper;
    public static SettingDbHelper settingDbHelper;


    public static void ReportInit(Context context)
    {
        reportDbHelper = new ReportDbHelper(context);
        dbReport = reportDbHelper.getWritableDatabase();
        dbReport.execSQL("PRAGMA foreign_keys=ON;");
        dbReport.execSQL("PRAGMA case_sensitive_like=OFF;");
    }

    public static void SettingInit(Context context)
    {
        settingDbHelper = new SettingDbHelper(context);
        dbSetting = settingDbHelper.getWritableDatabase();
        dbSetting.execSQL("PRAGMA foreign_keys=ON;");
    }
}
