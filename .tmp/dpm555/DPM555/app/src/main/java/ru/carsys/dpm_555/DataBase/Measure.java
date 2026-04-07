package ru.carsys.dpm_555.DataBase;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

import ru.carsys.dpm_555.ui.DateTime;

public class Measure {
    public static final String TABLE_NAME = "measure";

    public static final String ID = "id";
    public static final String REPORT_ID = "report_id";
    public static final String CAR_POINT_ID = "car_point_id";
    public static final String VALUE = "value";
    public static final String FLAGS = "flags";
    public static final String COLOR = "color";
    public static final String NOTE = "note";
    public static final String DATE = "date";
    public static final String TIME = "time";

    private int id;
    private int report_id;
    private int car_point_id;
    private int value;
    private int flags;
    private String color;
    private String note;
    private String date;
    private String time;
    private int point_num;

    Context context;

    public Measure(Context context)
    {
        this.context = context;

        this.id = 0;
        this.report_id = 0;
        this.car_point_id = 0;
        this.value = 0;
        this.flags = 0;
        this.color = "#FFFFFF";
        this.note = "";
        this.date = DateTime.getCurrentData();
        this.time = DateTime.getCurrentTime();
    }

    @SuppressLint("Range")
    public void readItemQuery(String Query)
    {
        @SuppressLint("Recycle") Cursor cursor = SqlIte.dbReport.rawQuery(Query, null);
        if (cursor.moveToFirst())
        {
            id = cursor.getInt(cursor.getColumnIndex(ID));
            report_id = cursor.getInt(cursor.getColumnIndex(REPORT_ID));
            car_point_id = cursor.getInt(cursor.getColumnIndex(CAR_POINT_ID));
            value = cursor.getInt(cursor.getColumnIndex(VALUE));
            flags = cursor.getInt(cursor.getColumnIndex(FLAGS));
            color = cursor.getString(cursor.getColumnIndex(COLOR));
            note = cursor.getString(cursor.getColumnIndex(NOTE));
            date = cursor.getString(cursor.getColumnIndex(DATE));
            time = cursor.getString(cursor.getColumnIndex(TIME));
        }
        cursor.close();
    }


    @SuppressLint("Range")
    public List<Measure> readItemsQuery(String Query)
    {
        @SuppressLint("Recycle") Cursor cursor = SqlIte.dbReport.rawQuery(Query, null);
        List<Measure> ListMeasure = new ArrayList<>();
        while (cursor.moveToNext())
        {
            Measure measure = new Measure(context);
            measure.setId(cursor.getInt(cursor.getColumnIndex(ID)));
            measure.setReportId(cursor.getInt(cursor.getColumnIndex(REPORT_ID)));
            measure.setCarPointId(cursor.getInt(cursor.getColumnIndex(CAR_POINT_ID)));
            measure.setValue(cursor.getInt(cursor.getColumnIndex(VALUE)));
            measure.setFlags(cursor.getInt(cursor.getColumnIndex(FLAGS)));
            measure.setColor(cursor.getString(cursor.getColumnIndex(COLOR)));
            measure.setNote(cursor.getString(cursor.getColumnIndex(NOTE)));
            measure.setDate(cursor.getString(cursor.getColumnIndex(DATE)));
            measure.setTime(cursor.getString(cursor.getColumnIndex(TIME)));

            ListMeasure.add(measure);
        }
        cursor.close();
        return ListMeasure;
    }

    @SuppressLint("Range")
    public List<Measure> readItems(String orderBy)
    {
        String[] columns = {
                ID,
                REPORT_ID,
                CAR_POINT_ID,
                VALUE,
                FLAGS,
                COLOR,
                NOTE,
                DATE,
                TIME
        };

        @SuppressLint("Recycle") Cursor cursor = SqlIte.dbReport.query(TABLE_NAME, columns,null,null,null,null,orderBy);
        List<Measure> ListMeasure = new ArrayList<>();
        while (cursor.moveToNext())
        {
            Measure measure = new Measure(context);
            measure.setId(cursor.getInt(cursor.getColumnIndex(ID)));
            measure.setReportId(cursor.getInt(cursor.getColumnIndex(REPORT_ID)));
            measure.setCarPointId(cursor.getInt(cursor.getColumnIndex(CAR_POINT_ID)));
            measure.setValue(cursor.getInt(cursor.getColumnIndex(VALUE)));
            measure.setFlags(cursor.getInt(cursor.getColumnIndex(FLAGS)));
            measure.setColor(cursor.getString(cursor.getColumnIndex(COLOR)));
            measure.setNote(cursor.getString(cursor.getColumnIndex(NOTE)));
            measure.setDate(cursor.getString(cursor.getColumnIndex(DATE)));
            measure.setTime(cursor.getString(cursor.getColumnIndex(TIME)));

            ListMeasure.add(measure);
        }
        cursor.close();
        return ListMeasure;
    }

    @SuppressLint("Range")
    public void readItem(int Id)
    {

        String Query = "SELECT * FROM " + TABLE_NAME + " WHERE " + ID + "=" + Id;
        @SuppressLint("Recycle") Cursor cursor = SqlIte.dbReport.rawQuery(Query, null);
        if (cursor.moveToFirst())
        {
            this.id = cursor.getInt(cursor.getColumnIndex(ID));
            this.report_id = cursor.getInt(cursor.getColumnIndex(REPORT_ID));
            this.car_point_id = cursor.getInt(cursor.getColumnIndex(CAR_POINT_ID));
            this.value = cursor.getInt(cursor.getColumnIndex(VALUE));
            this.flags = cursor.getInt(cursor.getColumnIndex(FLAGS));
            this.color = cursor.getString(cursor.getColumnIndex(COLOR));
            this.note = cursor.getString(cursor.getColumnIndex(NOTE));
            this.date = cursor.getString(cursor.getColumnIndex(DATE));
            this.time = cursor.getString(cursor.getColumnIndex(TIME));
        }
        cursor.close();
    }

    public long insert()
    {
        ContentValues contentValues = new ContentValues();

        contentValues.put(REPORT_ID, this.report_id);
        contentValues.put(CAR_POINT_ID, this.car_point_id);
        contentValues.put(VALUE, this.value);
        contentValues.put(FLAGS, this.flags);
        contentValues.put(COLOR, this.color);
        contentValues.put(NOTE, this.note);
        contentValues.put(DATE, this.date);
        contentValues.put(TIME, this.time);

        this.id = (int)SqlIte.dbReport.insert(TABLE_NAME, null , contentValues);
        return  this.id;
    }

    public long update()
    {
        ContentValues contentValues = new ContentValues();

        contentValues.put(REPORT_ID, this.report_id);
        contentValues.put(CAR_POINT_ID, this.car_point_id);
        contentValues.put(VALUE, this.value);
        contentValues.put(FLAGS, this.flags);
        contentValues.put(COLOR, this.color);
        contentValues.put(NOTE, this.note);
        contentValues.put(DATE, this.date);
        contentValues.put(TIME, this.time);

        String[] whereArgs = {String.valueOf(this.id)};
        return SqlIte.dbReport.update(TABLE_NAME,contentValues, ID + " = ? ", whereArgs );
    }

    public boolean delItem()
    {
        try {
            return SqlIte.dbReport.delete(TABLE_NAME, ID + "=" + this.id, null) > 0;
        } catch (Exception ex)
        {
            return false;
        }
    }

    public boolean delTable()
    {
        try {
            SqlIte.dbReport.execSQL("DELETE FROM " + TABLE_NAME);
            SqlIte.dbReport.execSQL("DELETE FROM SQLITE_SEQUENCE WHERE NAME = '" + TABLE_NAME + "'");
            return true;
        }catch (Exception ex)
        {
            return false;
        }
    }

    public void setId(int Id)
    {
        id = Id;
    }

    public int getId()
    {
        return id;
    }

    public void setReportId(int ReportId)
    {
        report_id = ReportId;
    }

    public int getReportId()
    {
        return report_id;
    }

    public void setCarPointId(int CarPointId)
    {
        car_point_id = CarPointId;
    }

    public int getCarPointId()
    {
        return car_point_id;
    }

    public void setValue(int Value)
    {
        value = Value;
    }

    public int getValue()
    {
        return value;
    }

    public void setFlags(int Flags)
    {
        flags = Flags;
    }

    public int getFlags()
    {
        return flags;
    }

    public void setColor(String Color)
    {
        color = Color;
    }

    public String getColor()
    {
        return color;
    }

    public void setNote(String Note)
    {
        note = Note;
    }

    public String getNote()
    {
        return note;
    }

    public void setDate(String Date)
    {
        date = Date;
    }

    public void setCurrentDate()
    {
        date = DateTime.getCurrentData();
    }

    public String getDate()
    {
        return date;
    }

    public void setTime(String Time)
    {
        time = Time;
    }

    public void setCurrentTime()
    {
        time = DateTime.getCurrentTime();
    }

    public String getTime()
    {
        return time;
    }

    public void setPointNum(int PointNum)
    {
        point_num = PointNum;
    }

    public int getPointNum()
    {
        return point_num;
    }
}
