package ru.carsys.dpm_555.DataBase;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class Model {
    public static final String TABLE_NAME = "model";

    public static final String ID = "id";
    public static final String BRAND_ID = "brand_id";
    public static final String DEF_CAR_BODY_ID = "def_car_body_id";
    public static final String NAME = "name";

    private int id;
    private int brand_id;
    private int def_car_body_id;
    private String name;

    Context context;

    public Model(Context context)
    {
        this.context = context;

        id = 0;
        brand_id = 0;
        def_car_body_id = 0;
        name = "";
    }

    @SuppressLint("Range")
    public List<Model> readItemsQuery(String Query)
    {
        @SuppressLint("Recycle") Cursor cursor = SqlIte.dbReport.rawQuery(Query, null);
        List<Model> ListModel = new ArrayList<>();
        while (cursor.moveToNext())
        {
            Model model = new Model(context);
            model.setId(cursor.getInt(cursor.getColumnIndex(ID)));
            model.setBrandId(cursor.getInt(cursor.getColumnIndex(BRAND_ID)));
            model.setDefCarBodyId(cursor.getInt(cursor.getColumnIndex(DEF_CAR_BODY_ID)));
            model.setName(cursor.getString(cursor.getColumnIndex(NAME)));
            ListModel.add(model);
        }
        cursor.close();
        return ListModel;
    }

    @SuppressLint("Range")
    public List<Model> readItems(String orderBy)
    {
        String[] columns = {
                ID,
                BRAND_ID,
                DEF_CAR_BODY_ID,
                NAME
        };

        @SuppressLint("Recycle") Cursor cursor = SqlIte.dbReport.query(TABLE_NAME, columns,null,null,null,null, orderBy);
        List<Model> ListModel = new ArrayList<>();
        while (cursor.moveToNext())
        {
            Model model = new Model(this.context);
            model.setId(cursor.getInt(cursor.getColumnIndex(ID)));
            model.setBrandId(cursor.getInt(cursor.getColumnIndex(BRAND_ID)));
            model.setDefCarBodyId(cursor.getInt(cursor.getColumnIndex(DEF_CAR_BODY_ID)));
            model.setName(cursor.getString(cursor.getColumnIndex(NAME)));
            ListModel.add(model);
        }
        cursor.close();
        return ListModel;
    }

    @SuppressLint("Range")
    public void readItem(int Id)
    {
        String Query = "SELECT * FROM " + TABLE_NAME + " WHERE " + ID + "=" + Id;
        @SuppressLint("Recycle") Cursor cursor = SqlIte.dbReport.rawQuery(Query, null);
        if (cursor.moveToFirst())
        {
            id = cursor.getInt(cursor.getColumnIndex(ID));
            brand_id = cursor.getInt(cursor.getColumnIndex(BRAND_ID));
            def_car_body_id = cursor.getInt(cursor.getColumnIndex(DEF_CAR_BODY_ID));
            name = cursor.getString(cursor.getColumnIndex(NAME));
        }
        cursor.close();
    }

    public int insert()
    {
        ContentValues contentValues = new ContentValues();
        contentValues.put(BRAND_ID, brand_id);
        contentValues.put(DEF_CAR_BODY_ID, def_car_body_id);
        contentValues.put(NAME, name);
        id = (int)SqlIte.dbReport.insert(TABLE_NAME, null , contentValues);
        return id;
    }

    public int update()
    {
        ContentValues contentValues = new ContentValues();
        contentValues.put(BRAND_ID, brand_id);
        contentValues.put(DEF_CAR_BODY_ID, def_car_body_id);
        contentValues.put(NAME, name);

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

    public void setBrandId(int BrandId)
    {
        brand_id = BrandId;
    }

    public int getBrandId()
    {
        return brand_id;
    }

    public void setDefCarBodyId(int CarBodyId)
    {
        def_car_body_id = CarBodyId;
    }

    public int getDefCarBodyId()
    {
        return def_car_body_id;
    }

    public void setName(String Name)
    {
        name = Name;
    }

    /**
     * Возращает имя из ресурсов если в строке имяни посто.
     */
    public String getName()
    {
        return name;
    }

}
