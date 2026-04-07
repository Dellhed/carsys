package ru.carsys.dpm_555.DataBase;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import cn.wch.ch9140lib.utils.LogUtil;

public class Brand {
    public static final String TABLE_NAME = "brand";
    public static final String ID = "id";
    public static final String NAME = "name";

    private int id;
    private String name;

    Context context;

    public Brand(Context context)
    {
        this.context = context;
        id = 0;
        name = "";
    }
    /**
    * Чтение из базы данных по SQL запросу.
     */
    @SuppressLint("Range")
    public List<Brand> readItemsQuery(String Query)
    {
        Cursor cursor = SqlIte.dbReport.rawQuery(Query, null);
        List<Brand> ListBrand = new ArrayList<>();
        while (cursor.moveToNext())
        {
            Brand brand = new Brand(context);
            brand.setId(cursor.getInt(cursor.getColumnIndex(ID)));
            brand.setName(cursor.getString(cursor.getColumnIndex(NAME)));
            ListBrand.add(brand);
        }
        cursor.close();
        return ListBrand;
    }

    /**
     * Чтение из базы данных по SQL запросу.
     */
    @SuppressLint("Range")
    public List<Brand> readItems(String orderBy)
    {
        String[] columns = {
                ID,
                NAME
        };

        Cursor cursor = SqlIte.dbReport.query(TABLE_NAME, columns,null,null,null,null,orderBy);

        List<Brand> ListBrand = new ArrayList<>();
        while (cursor.moveToNext())
        {
            Brand brand = new Brand(context);
            brand.setId(cursor.getInt(cursor.getColumnIndex(ID)));
            brand.setName(cursor.getString(cursor.getColumnIndex(NAME)));
            ListBrand.add(brand);
        }
        cursor.close();
        return ListBrand;
    }

    @SuppressLint("Range")
    public void readItem(int Id)
    {
        String Query = "SELECT * FROM " + TABLE_NAME + " WHERE " + ID + "=" + Id;
        Cursor cursor = SqlIte.dbReport.rawQuery(Query, null);

        if (cursor.moveToFirst())
        {
            setId(cursor.getInt(cursor.getColumnIndex(ID)));
            setName(cursor.getString(cursor.getColumnIndex(NAME)));
        }
        cursor.close();
    }

    public long insert()
    {
        ContentValues contentValues = new ContentValues();
        contentValues.put(NAME, name);
        id = (int)SqlIte.dbReport.insert(TABLE_NAME, null , contentValues);
        return  id;
    }

    public long update()
    {
        ContentValues contentValues = new ContentValues();
        contentValues.put(NAME, name);

        String[] whereArgs = {String.valueOf(id)};
        return SqlIte.dbReport.update(TABLE_NAME, contentValues, ID + "=?", whereArgs );
    }

    public boolean delItem()
    {
        try {
            return SqlIte.dbReport.delete(TABLE_NAME, ID + "=" + id, null) > 0;

        } catch (Exception ex)
        {
            return false;
        }
    }

    /**
     * Удаление таблицы.
     */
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

    public void setName(String Name)
    {
        name = Name;
    }


    public String getName()
    {
        return name;
    }
}
