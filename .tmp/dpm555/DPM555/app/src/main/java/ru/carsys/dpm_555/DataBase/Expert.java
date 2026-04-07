package ru.carsys.dpm_555.DataBase;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class Expert {
    public static final String TABLE_NAME = "expert";
    public static final String ID = "id";
    public static final String NAME = "name";
    public static final String POSITION = "position";
    public static final String AVATAR_URL = "avatar_url";
    public static final String DEF = "def";

    private int id;
    private String name;
    private String position;
    private String avatar_url;
    private boolean def;

    Context context;

    public Expert(Context context)
    {
        this.context = context;

        id = 0;
        name = "";
        position = "";
        avatar_url = "";
        def = false;
    }

    @SuppressLint("Range")
    public List<Expert> readItemsQuery(String Query)
    {
        @SuppressLint("Recycle") Cursor cursor = SqlIte.dbReport.rawQuery(Query, null);
        List<Expert> ListExpert = new ArrayList<>();
        while (cursor.moveToNext())
        {
            Expert expert = new Expert(context);
            expert.setId(cursor.getInt(cursor.getColumnIndex(ID)));
            expert.setName(cursor.getString(cursor.getColumnIndex(NAME)));
            expert.setPosition(cursor.getString(cursor.getColumnIndex(POSITION)));
            expert.setAvatarUrl(cursor.getString(cursor.getColumnIndex(AVATAR_URL)));
            expert.setDef(cursor.getInt(cursor.getColumnIndex(DEF)) == 1);
            ListExpert.add(expert);
        }
        cursor.close();
        return ListExpert;
    }

    @SuppressLint("Range")
    public List<Expert> readItems(String orderBy)
    {
        String[] columns = {
                ID,
                NAME,
                POSITION,
                AVATAR_URL,
                DEF
        };

        @SuppressLint("Recycle") Cursor cursor = SqlIte.dbReport.query(TABLE_NAME, columns,null,null,null,null,orderBy);
        List<Expert> ListExpert = new ArrayList<>();
        while (cursor.moveToNext())
        {
            Expert expert = new Expert(this.context);
            expert.setId(cursor.getInt(cursor.getColumnIndex(ID)));
            expert.setName(cursor.getString(cursor.getColumnIndex(NAME)));
            expert.setPosition(cursor.getString(cursor.getColumnIndex(POSITION)));
            expert.setAvatarUrl(cursor.getString(cursor.getColumnIndex(AVATAR_URL)));
            expert.setDef(cursor.getInt(cursor.getColumnIndex(DEF)) == 1);
            ListExpert.add(expert);
        }
        cursor.close();
        return ListExpert;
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
            setPosition(cursor.getString(cursor.getColumnIndex(POSITION)));
            setAvatarUrl(cursor.getString(cursor.getColumnIndex(AVATAR_URL)));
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
            setPosition(cursor.getString(cursor.getColumnIndex(POSITION)));
            setAvatarUrl(cursor.getString(cursor.getColumnIndex(AVATAR_URL)));
            setDef(cursor.getInt(cursor.getColumnIndex(DEF)) == 1);
        }
        cursor.close();
    }

    public int insert()
    {
        ContentValues contentValues = new ContentValues();

        contentValues.put(NAME, name);
        contentValues.put(POSITION, position);
        contentValues.put(AVATAR_URL, avatar_url);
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
        contentValues.put(POSITION, position);
        contentValues.put(AVATAR_URL, avatar_url);
        contentValues.put(DEF, def);

        String[] whereArgs = {String.valueOf(id)};
        return SqlIte.dbReport.update(TABLE_NAME, contentValues, ID + " = ? ", whereArgs );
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

    public void setPosition(String Position)
    {
        position = Position;
    }

    public String getPosition()
    {
        return position;
    }

    public void setAvatarUrl(String AvatarUrl)
    {
        avatar_url = AvatarUrl;
    }

    public String getAvatarUrl()
    {
        return avatar_url;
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
