package ru.carsys.dpm_555.DataBase;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

import ru.carsys.dpm_555.DeviceMeasure;
import ru.carsys.dpm_555.R;
import ru.carsys.dpm_555.ReportBLE;
import ru.carsys.dpm_555.Status;
import ru.carsys.dpm_555.ui.DateTime;

public class EasyMeasure {
    public static final String TABLE_NAME = "measure";

    public static final String ID = "id";
    public static final String VALUE = "value";
    public static final String FLAGS = "flags";
    public static final String UNIT = "unit";
    public static final String MODE = "mode";
    public static final String TURBO = "turbo";
    public static final String OFFSET = "offset";
    public static final String DATE_TIME = "date_time";

    private int id;
    private int value;
    private int flags;
    private int unit;
    private int mode;
    private int turbo;
    private int offset;
    private String date_time;
    private int num;

    EasyMeasureDbHelper pEasyMeasureDbHelper;
    Context context;
    SQLiteDatabase db;

    public EasyMeasure(Context context)
    {
        this.context = context;
        this.pEasyMeasureDbHelper = new EasyMeasureDbHelper(this.context);
        db = this.pEasyMeasureDbHelper.getWritableDatabase();
        db.execSQL("PRAGMA foreign_keys=ON;");

        id = 0;
        value = 0;
        flags = 0;
        unit = 0;
        mode = 0;
        turbo = 0;
        offset = 0;
        date_time = DateTime.getCurrentRawString();
        num = 0;
    }

    @SuppressLint("Range")
    public List<EasyMeasure> readItemsQuery(String Query)
    {
        @SuppressLint("Recycle") Cursor cursor = db.rawQuery(Query, null);
        List<EasyMeasure> ListEasyMeasure = new ArrayList<>();
        while (cursor.moveToNext())
        {
            EasyMeasure pEasyMeasure = new EasyMeasure(this.context);
            pEasyMeasure.setId(cursor.getInt(cursor.getColumnIndex(ID)));
            pEasyMeasure.setValue(cursor.getInt(cursor.getColumnIndex(VALUE)));
            pEasyMeasure.setFlags(cursor.getInt(cursor.getColumnIndex(FLAGS)));
            pEasyMeasure.setUnit(cursor.getInt(cursor.getColumnIndex(UNIT)));
            pEasyMeasure.setMode(cursor.getInt(cursor.getColumnIndex(MODE)));
            pEasyMeasure.setTurbo(cursor.getInt(cursor.getColumnIndex(TURBO)));
            pEasyMeasure.setOffset(cursor.getInt(cursor.getColumnIndex(OFFSET)));
            pEasyMeasure.setDateTime(cursor.getString(cursor.getColumnIndex(DATE_TIME)));
            ListEasyMeasure.add(pEasyMeasure);
        }
        return ListEasyMeasure;
    }

    @SuppressLint("Range")
    public List<EasyMeasure> readItems(String orderBy)
    {
        String[] columns = {
                ID,
                VALUE,
                FLAGS,
                UNIT,
                MODE,
                TURBO,
                OFFSET,
                DATE_TIME
        };

        @SuppressLint("Recycle") Cursor cursor = db.query(TABLE_NAME, columns,null,null,null,null,orderBy);
        List<EasyMeasure> ListEasyMeasure = new ArrayList<>();
        int Num = cursor.getCount();
        while (cursor.moveToNext())
        {
            EasyMeasure pEasyMeasure = new EasyMeasure(this.context);
            pEasyMeasure.setId(cursor.getInt(cursor.getColumnIndex(ID)));
            pEasyMeasure.setValue(cursor.getInt(cursor.getColumnIndex(VALUE)));
            pEasyMeasure.setFlags(cursor.getInt(cursor.getColumnIndex(FLAGS)));
            pEasyMeasure.setUnit(cursor.getInt(cursor.getColumnIndex(UNIT)));
            pEasyMeasure.setMode(cursor.getInt(cursor.getColumnIndex(MODE)));
            pEasyMeasure.setTurbo(cursor.getInt(cursor.getColumnIndex(TURBO)));
            pEasyMeasure.setOffset(cursor.getInt(cursor.getColumnIndex(OFFSET)));
            pEasyMeasure.setDateTime(cursor.getString(cursor.getColumnIndex(DATE_TIME)));
            pEasyMeasure.setNum(Num--);
            ListEasyMeasure.add(pEasyMeasure);
        }
        return ListEasyMeasure;
    }




    @SuppressLint("Range")
    public void readItem(int Id)
    {
        String Query = "SELECT * FROM " + TABLE_NAME + " WHERE " + ID + "=" + Id;
        @SuppressLint("Recycle") Cursor cursor = db.rawQuery(Query, null);
        if (cursor.moveToFirst())
        {
            id = cursor.getInt(cursor.getColumnIndex(ID));
            value = cursor.getInt(cursor.getColumnIndex(VALUE));
            flags = cursor.getInt(cursor.getColumnIndex(FLAGS));
            unit = cursor.getInt(cursor.getColumnIndex(UNIT));
            mode = cursor.getInt(cursor.getColumnIndex(MODE));
            turbo =  cursor.getInt(cursor.getColumnIndex(TURBO));
            offset = cursor.getInt(cursor.getColumnIndex(OFFSET));
            date_time = cursor.getString(cursor.getColumnIndex(DATE_TIME));
        }
    }

    public long insert()
    {
        ContentValues contentValues = new ContentValues();
        contentValues.put(VALUE, value);
        contentValues.put(FLAGS, flags);
        contentValues.put(UNIT, unit);
        contentValues.put(MODE, mode);
        contentValues.put(TURBO, turbo);
        contentValues.put(OFFSET, offset);
        contentValues.put(DATE_TIME, date_time);

        id = (int)db.insert(TABLE_NAME, null , contentValues);
        return  id;
    }

    public long update()
    {
        ContentValues contentValues = new ContentValues();

        contentValues.put(VALUE, value);
        contentValues.put(FLAGS, flags);
        contentValues.put(UNIT, unit);
        contentValues.put(MODE, mode);
        contentValues.put(TURBO, turbo);
        contentValues.put(OFFSET, offset);
        contentValues.put(DATE_TIME, date_time);

        String[] whereArgs = {String.valueOf(id)};
        return db.update(TABLE_NAME,contentValues, ID + " = ? ", whereArgs );
    }

    public boolean delItem()
    {
        try {
            return db.delete(TABLE_NAME, ID + "=" + this.id, null) > 0;
        } catch (Exception ex)
        {
            return false;
        }
    }

    public boolean delTable()
    {
        try {
            db.execSQL("DELETE FROM " + TABLE_NAME);
            db.execSQL("DELETE FROM SQLITE_SEQUENCE WHERE NAME = '" + TABLE_NAME + "'");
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

    public void setValue(int Value)
    {
        value = Value;
    }

    public int getValue()
    {
        return value;
    }

    public int getMimValue()
    {
        String Query = "SELECT * FROM " + TABLE_NAME + " ORDER BY value ASC";
        List<EasyMeasure> ListEasyMeasure = readItemsQuery(Query);
        return ListEasyMeasure.get(0).getValue();
    }
    public int getMaxValue()
    {
        String Query = "SELECT * FROM " + TABLE_NAME + " ORDER BY value DESC";
        List<EasyMeasure> ListEasyMeasure = readItemsQuery(Query);
        return ListEasyMeasure.get(0).getValue();
    }

    public int getMediumValue()
    {
        List<EasyMeasure> ListEasyMeasure = readItems(null);
        int Medium = 0;
        for(EasyMeasure Item : ListEasyMeasure)
        {
            Medium += Item.getValue();
        }
        return Medium / ListEasyMeasure.size();
    }

    public void setFlags(int Flags)
    {
        flags = Flags;
    }

    public int getFlags()
    {
        return flags;
    }

    private boolean getFlag(int Flag)
    {
        return ((flags & Flag) == Flag);
    }

    public String getBaseMaterial()
    {
        if(getFlag(DeviceMeasure.FLAG_AM_FE) )
        {
            return this.context.getString(R.string.MetalTypeFE);
        }
        else if(getFlag(DeviceMeasure.FLAG_FQ_NFE))
        {
            return this.context.getString(R.string.MetalTypeNFE);
        }
        return "";
    }
    public String getExtMaterial()
    {
        if(getFlag(DeviceMeasure.FLAG_PUTTY) )
        {
            return this.context.getString(R.string.MetalTypePUTTY);
        }
        else if(getFlag(DeviceMeasure.FLAG_ZN))
        {
            return this.context.getString(R.string.MetalTypeZN);
        }
        return "";
    }

    public void setUnit(int Unit)
    {
        unit = Unit;
    }

    public int getUnit()
    {
        return unit;
    }
    public String getUnitString()
    {
        if(unit == Status.FLAG_UNIT_MM)
        {
            return this.context.getString(R.string.UnitMM);
        }
        return this.context.getString(R.string.UnitMKM);
    }

    public void setMode(int Mode) {
        mode = Mode;
    }

    public int getMode()
    {
        return mode;
    }

    public void setTurbo(int Turbo) {
        turbo = Turbo;
    }

    public int getTurbo()
    {
        return turbo;
    }

    public void setOffset(int Offset) {
        offset = Offset;
    }

    public int getOffset()
    {
        return offset;
    }

    public void setDateTime(String DataTime)
    {
        date_time = DataTime;
    }

    public String getDateTime()
    {
        return date_time;
    }

    public void setNum(int Num)
    {
        num = Num;
    }

    public int getNum()
    {
        return num;
    }
}
