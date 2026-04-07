package ru.carsys.dpm_555.DataBase;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.drawable.Drawable;

import java.util.ArrayList;
import java.util.List;

import cn.wch.ch9140lib.utils.LogUtil;

public class Company {
    public static final String TABLE_NAME = "company";
    public static final String ID = "id";
    public static final String NAME = "name";
    public static final String LOGO_URL = "logo_url";
    public static final String DESCRIPTION = "description";
    public static final String DEF = "def";

    private int id;
    private String name;
    private String logo_url;
    private String description;
    private boolean def;

    Context context;

    public Company(Context context)
    {
        this.context = context;

        id = 0;
        name = "";
        logo_url = "";
        description = "";
        def = false;
    }



    @SuppressLint("Range")
    public List<Company> readItemsQuery(String Query)
    {

        @SuppressLint("Recycle") Cursor cursor = SqlIte.dbReport.rawQuery(Query, null);
        List<Company> ListCompany = new ArrayList<>();
        while (cursor.moveToNext())
        {
            Company company = new Company(this.context);
            company.setId(cursor.getInt(cursor.getColumnIndex(ID)));
            company.setName(cursor.getString(cursor.getColumnIndex(NAME)));
            company.setLogoUrl(cursor.getString(cursor.getColumnIndex(LOGO_URL)));
            company.setDescription(cursor.getString(cursor.getColumnIndex(DESCRIPTION)));
            company.setDef(cursor.getInt(cursor.getColumnIndex(DEF)) == 1);
            ListCompany.add(company);
        }
        cursor.close();
        return ListCompany;
    }

    @SuppressLint("Range")
    public void readItem(int Id)
    {
        String Query = "SELECT * FROM " + TABLE_NAME + " WHERE " + ID + "=" + Id;
        @SuppressLint("Recycle") Cursor cursor = SqlIte.dbReport.rawQuery(Query, null);
        if (cursor.moveToFirst())
        {
            setId(cursor.getInt(cursor.getColumnIndex(ID)));
            setName(cursor.getString(cursor.getColumnIndex(NAME)));
            setLogoUrl(cursor.getString(cursor.getColumnIndex(LOGO_URL)));
            setDescription(cursor.getString(cursor.getColumnIndex(DESCRIPTION)));
            setDef(cursor.getInt(cursor.getColumnIndex(DEF)) == 1);
        }
        cursor.close();
    }

    @SuppressLint("Range")
    public void readDef()
    {
        String Query = "SELECT * FROM " + TABLE_NAME + " WHERE " + DEF + "=" + true;
        @SuppressLint("Recycle") Cursor cursor = SqlIte.dbReport.rawQuery(Query, null);
        if (cursor.moveToFirst())
        {
            setId(cursor.getInt(cursor.getColumnIndex(ID)));
            setName(cursor.getString(cursor.getColumnIndex(NAME)));
            setLogoUrl(cursor.getString(cursor.getColumnIndex(LOGO_URL)));
            setDescription(cursor.getString(cursor.getColumnIndex(DESCRIPTION)));
            setDef(cursor.getInt(cursor.getColumnIndex(DEF)) == 1);
        }
        cursor.close();
    }

    @SuppressLint("Range")
    public List<Company> readItems(String orderBy)
    {
        String[] columns = {
                ID,
                NAME,
                LOGO_URL,
                DESCRIPTION,
                DEF
        };

        @SuppressLint("Recycle") Cursor cursor = SqlIte.dbReport.query(TABLE_NAME, columns,null,null,null,null,orderBy);
        List<Company> ListCompany = new ArrayList<>();
        while (cursor.moveToNext())
        {
            Company company = new Company(this.context);
            company.setId(cursor.getInt(cursor.getColumnIndex(ID)));
            company.setName(cursor.getString(cursor.getColumnIndex(NAME)));
            company.setLogoUrl(cursor.getString(cursor.getColumnIndex(LOGO_URL)));
            company.setDescription(cursor.getString(cursor.getColumnIndex(DESCRIPTION)));
            company.setDef(cursor.getInt(cursor.getColumnIndex(DEF)) == 1);
            ListCompany.add(company);
        }
        cursor.close();
        return ListCompany;
    }

    public int insert()
    {
        ContentValues contentValues = new ContentValues();

        contentValues.put(NAME, name);
        contentValues.put(LOGO_URL, logo_url);
        contentValues.put(DESCRIPTION, description);
        contentValues.put(DEF, def);
        id = (int)SqlIte.dbReport.insert(TABLE_NAME, null , contentValues);
        return id;
    }

    public void setAllFalse()
    {
        ContentValues contentValues = new ContentValues();
        contentValues.put(DEF, 0);

        String[] whereArgs = {String.valueOf(1)};
        SqlIte.dbReport.update(TABLE_NAME, contentValues, DEF + " = ? ", whereArgs );
    }

    public long update()
    {
        ContentValues contentValues = new ContentValues();

        contentValues.put(NAME, name);
        contentValues.put(LOGO_URL, logo_url);
        contentValues.put(DESCRIPTION, description);
        contentValues.put(DEF, def);

        String[] whereArgs = {String.valueOf(id)};
        return SqlIte.dbReport.update(TABLE_NAME,contentValues, ID + " = ? ", whereArgs );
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

    public boolean DelTable()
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

    public int getId()
    {
        return id;
    }

    public void setId(int Id)
    {
        id = Id;
    }

    public String getName()
    {
        return name;
    }

    public void setName(String Name)
    {
        name = Name;
    }

    public String getLogoUrl()
    {
        return logo_url;
    }

    public void setLogoUrl(String LogoUrl)
    {
        logo_url = LogoUrl;
    }

    public String getDescription()
    {
        return description;
    }

    public void setDescription(String Description)
    {
        description = Description;
    }

    public void setDef(boolean Def)
    {
        def = Def;
    }
    public boolean getDef()
    {
        return def;
    }


}
