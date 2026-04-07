package ru.carsys.dpm_555.DataBase;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Color;
import android.util.Log;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import cn.wch.ch9140lib.utils.LogUtil;
import ru.carsys.dpm_555.MeasuringActivity;

public class RangeLimits {

    public static final String TABLE_NAME = "RangeLimits";

    public static final String ID = "Id";
    public static final String MIN = "Min";
    public static final String MAX = "Max";
    public static final String ENABLED = "Enabled";
    public static final String COLOR = "Color";
    public static final String MESSAGE = "Message";
    public static final String MESSAGE_DEF_RES_ID = "MessageDefResId";

    private long id;
    private int min;
    private int max;
    private int enabled;
    private String color;
    private String message;
    private int message_def_res_id;

    Context context;

    public RangeLimits(Context context) {
        this.context = context;

        id = 0;
        min = 0;
        max = 0;
        enabled = 0;
        color = "#000000";
        message = "";
        message_def_res_id = 0;
    }

    public boolean isValidation() {

        if(min >= max)
        {
            return false;
        }
        String Query;
        if (id == 0) {
            Query = "SELECT * FROM " + TABLE_NAME + " WHERE (" + MAX + ">=" + min + " AND " + MIN + "<=" + max + ") AND " + ENABLED + "=1";
        } else {
            Query = "SELECT * FROM " + TABLE_NAME + " WHERE (" + MAX + ">=" + min + " AND " + MIN + "<=" + max + ") AND " + ID + "!=" + id + " AND " + ENABLED + "=1";
        }

        @SuppressLint("Recycle") Cursor cursor = SqlIte.dbSetting.rawQuery(Query, null);
        Log.d("TAG", ". Query: " + Query + ", Return: " + cursor.getCount());
        return cursor.getCount() == 0;
    }

    public long update() {
        ContentValues contentValues = new ContentValues();

        contentValues.put(MIN, min);
        contentValues.put(MAX, max);
        contentValues.put(ENABLED, enabled);
        contentValues.put(COLOR, color);
        contentValues.put(MESSAGE, message);
        contentValues.put(MESSAGE_DEF_RES_ID, message_def_res_id);

        String[] whereArgs = {String.valueOf(id)};
        return SqlIte.dbSetting.update(TABLE_NAME, contentValues, ID + " = ? ", whereArgs);
    }

    public long insert() {
        ContentValues contentValues = new ContentValues();
        contentValues.put(MIN, min);
        contentValues.put(MAX, max);
        contentValues.put(ENABLED, enabled);
        contentValues.put(COLOR, color);
        contentValues.put(MESSAGE, message);
        if(Objects.equals(message, ""))
        {
            contentValues.put(MESSAGE_DEF_RES_ID, message_def_res_id);
        }
        else
        {
            contentValues.put(MESSAGE_DEF_RES_ID, 0);
        }
        id = SqlIte.dbSetting.insert(TABLE_NAME, null, contentValues);
        return id;
    }

    @SuppressLint("Range")
    public void readItem(int Id) {
        String Query = "SELECT * FROM " + TABLE_NAME + " WHERE " + ID + "=" + Id;
        @SuppressLint("Recycle") Cursor cursor = SqlIte.dbSetting.rawQuery(Query, null);
        if (cursor.moveToFirst()) {
            setId(cursor.getInt(cursor.getColumnIndex(ID)));
            setMin(cursor.getInt(cursor.getColumnIndex(MIN)));
            setMax(cursor.getInt(cursor.getColumnIndex(MAX)));
            setEnabled(cursor.getInt(cursor.getColumnIndex(ENABLED)));
            setColor(cursor.getString(cursor.getColumnIndex(COLOR)));
            setMessage(cursor.getString(cursor.getColumnIndex(MESSAGE)));
            setMessageDefResId(cursor.getInt(cursor.getColumnIndex(MESSAGE_DEF_RES_ID)));
        }
        cursor.close();
    }

    @SuppressLint("Range")
    public List<RangeLimits> readItemsQuery(String Query) {
        @SuppressLint("Recycle") Cursor cursor = SqlIte.dbSetting.rawQuery(Query, null);
        List<RangeLimits> ListRangeLimits = new ArrayList<>();
        while (cursor.moveToNext()) {
            RangeLimits rangeLimits = new RangeLimits(context);

            rangeLimits.setId(cursor.getInt(cursor.getColumnIndex(ID)));
            rangeLimits.setMin(cursor.getInt(cursor.getColumnIndex(MIN)));
            rangeLimits.setMax(cursor.getInt(cursor.getColumnIndex(MAX)));
            rangeLimits.setEnabled(cursor.getInt(cursor.getColumnIndex(ENABLED)));
            rangeLimits.setColor(cursor.getString(cursor.getColumnIndex(COLOR)));
            rangeLimits.setMessage(cursor.getString(cursor.getColumnIndex(MESSAGE)));
            rangeLimits.setMessageDefResId(cursor.getInt(cursor.getColumnIndex(MESSAGE_DEF_RES_ID)));
            ListRangeLimits.add(rangeLimits);
        }
        cursor.close();
        return ListRangeLimits;
    }

    @SuppressLint("Range")
    public List<RangeLimits> readItems(String orderBy) {
        String[] columns = {
                ID,
                MIN,
                MAX,
                ENABLED,
                COLOR,
                MESSAGE,
                MESSAGE_DEF_RES_ID
        };

        @SuppressLint("Recycle") Cursor cursor = SqlIte.dbSetting.query(TABLE_NAME, columns, null, null, null, null, orderBy);
        List<RangeLimits> ListRangeLimits = new ArrayList<>();
        while (cursor.moveToNext()) {
            RangeLimits rangeLimits = new RangeLimits(context);

            rangeLimits.setId(cursor.getInt(cursor.getColumnIndex(ID)));
            rangeLimits.setMin(cursor.getInt(cursor.getColumnIndex(MIN)));
            rangeLimits.setMax(cursor.getInt(cursor.getColumnIndex(MAX)));
            rangeLimits.setEnabled(cursor.getInt(cursor.getColumnIndex(ENABLED)));
            rangeLimits.setColor(cursor.getString(cursor.getColumnIndex(COLOR)));
            rangeLimits.setMessage(cursor.getString(cursor.getColumnIndex(MESSAGE)));
            rangeLimits.setMessageDefResId(cursor.getInt(cursor.getColumnIndex(MESSAGE_DEF_RES_ID)));
            ListRangeLimits.add(rangeLimits);
        }
        cursor.close();
        return ListRangeLimits;
    }

    public boolean delItem() {
        try {
            return SqlIte.dbSetting.delete(TABLE_NAME, ID + "=" + id, null) > 0;
        } catch (Exception ex)
        {
            return false;
        }
    }

    public boolean delTable()
    {
        try {
            SqlIte.dbSetting.execSQL("DELETE FROM " + TABLE_NAME);
            SqlIte.dbSetting.execSQL("DELETE FROM SQLITE_SEQUENCE WHERE NAME = '" + TABLE_NAME + "'");
            return true;
        }catch (Exception ex)
        {
            return false;
        }
    }

    public RangeLimits getRang(int value)
    {
        RangeLimits rangeLimits = new RangeLimits(context);
        String Query = "SELECT * FROM " + RangeLimits.TABLE_NAME + " WHERE " + RangeLimits.ENABLED + "=1";

        List<RangeLimits> ListRangeLimits = rangeLimits.readItemsQuery(Query);
        //Log.d("getRang"," . size: " + ListRangeLimits.size());
        for(RangeLimits RangeLimitsItem: ListRangeLimits)
        {
            if(RangeLimitsItem.getMax() >= value && RangeLimitsItem.getMin() <= value)
            {
                //Log.d("getRang"," . value: " + RangeLimitsItem.getColor());
                return RangeLimitsItem;
            }
        }
        return null;
    }

    public void setId(long Id)
    {
        id = Id;
    }

    public long getId()
    {
        return id;
    }

    public void setMin(int Min)
    {
        min = Min;
    }

    public int getMin()
    {
        return min;
    }

    public void setMax(int Max)
    {
        max = Max;
    }

    public int getMax()
    {
        return max;
    }

    public void setEnabled(int Enabled)
    {
        enabled = Enabled;
    }

    public int getEnabled()
    {
        return enabled;
    }

    public void setColor(String Color)
    {
        color = Color;
    }

    public String getColor()
    {
        return color;
    }

    public void setMessage(String Message)
    {
        message = Message;
    }

    public String getMessage()
    {
        return message;
    }

    public void setMessageDefResId(int MessageDefResId)
    {
        message_def_res_id = MessageDefResId;
    }

    public int getMessageDefResId()
    {
        return message_def_res_id;
    }

    public String getComment()
    {
        if(message_def_res_id > 0)
        {
            return context.getString(message_def_res_id);
        }
        return message;
    }

    public int getColorInt(int Value)
    {
        RangeLimits rangeLimits = new RangeLimits(context);
        List<RangeLimits> ListRangeLimits = rangeLimits.readItems(null);
        for(RangeLimits RangeLimitsItem: ListRangeLimits)
        {
            if(RangeLimitsItem.getMax() >= Value && RangeLimitsItem.getMin() <= Value)
            {
                return Color.parseColor(RangeLimitsItem.getColor());
            }
        }
        return Color.WHITE;
    }
    public String getColorString(int Value)
    {
        RangeLimits rangeLimits = new RangeLimits(context);
        List<RangeLimits> ListRangeLimits = rangeLimits.readItems(null);
        for(RangeLimits RangeLimitsItem: ListRangeLimits)
        {
            if(RangeLimitsItem.getMax() >= Value && RangeLimitsItem.getMin() <= Value)
            {
                return RangeLimitsItem.getColor();
            }
        }
        return "#FFFFFF";
    }
}
