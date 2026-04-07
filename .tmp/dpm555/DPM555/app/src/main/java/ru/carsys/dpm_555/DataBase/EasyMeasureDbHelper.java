package ru.carsys.dpm_555.DataBase;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import cn.wch.ch9140lib.utils.LogUtil;
import ru.carsys.dpm_555.ui.LogAdapter;

public class EasyMeasureDbHelper extends SQLiteOpenHelper {

    private String TAG = "EasyMeasureDbHelper";
    private static final String DATABASE_NAME = "easy_measure.db";
    private static final int DATABASE_Version = 1;

    private void Log(String str)
    {
        LogAdapter.AddLine(TAG + ":");
        LogAdapter.AddLine(str);
        Log.d(TAG, " . " + str);
    }

    public EasyMeasureDbHelper(Context context)
    {
        super(context, DATABASE_NAME, null, DATABASE_Version);
    }
    @Override
    public void onCreate(SQLiteDatabase db)
    {
        try {
            db.execSQL(QueryEasyMeasure.CREATE_TABLE);
        }
        catch (Exception e)
        {
            Log(e.getMessage());
        }
    }
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        try
        {
            db.execSQL(QueryEasyMeasure.EXISTS_TABLE);
            onCreate(db);
        }
        catch (Exception e)
        {
            Log(e.getMessage());
        }
    }
}
