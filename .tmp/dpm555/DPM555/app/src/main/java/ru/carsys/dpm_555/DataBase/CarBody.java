package ru.carsys.dpm_555.DataBase;


import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.drawable.Drawable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import ru.carsys.dpm_555.R;

public class CarBody{
    static final String TABLE_NAME = "car_body";
    static final String ID = "id";
    static final String NAME_RES_ID = "name_res_id";
    static final String IMAGE_RES_ID = "image_res_id";
    static final String IMAGE_PRE_RES_ID = "image_pre_res_id";

    private int id;
    private int name_res_id;
    private int image_res_id;
    private int image_pre_res_id;

    public static int SUV;
    public static int Minivan;
    public static int Microvan;
    public static int Sedan;
    public static int Coupe;
    public static int Hatchback;
    public static int Liftback;
    public static int StationWagon;
    public static int Pickup_4_Doors;
    public static int Pickup_2_Doors;
    public static int Van;
    public static int Cabriolet;
    //public static int Limousine;
    //public static int Cargo;

    Context context;

    public CarBody(Context Context)
    {
        context = Context;
        id = 0;
        name_res_id = 0;
        image_res_id = 0;
        image_pre_res_id = 0;

        if(SUV == 0) {
            SUV = QueryCarBody.getId(SqlIte.dbReport, R.string.SUV);
            Minivan = QueryCarBody.getId(SqlIte.dbReport, R.string.Minivan);
            Microvan = QueryCarBody.getId(SqlIte.dbReport, R.string.Microvan);
            Sedan = QueryCarBody.getId(SqlIte.dbReport, R.string.Sedan);
            Coupe = QueryCarBody.getId(SqlIte.dbReport, R.string.Coupe);
            Hatchback = QueryCarBody.getId(SqlIte.dbReport, R.string.Hatchback);
            Liftback = QueryCarBody.getId(SqlIte.dbReport, R.string.Liftback);
            StationWagon = QueryCarBody.getId(SqlIte.dbReport, R.string.StationWagon);
            Pickup_4_Doors = QueryCarBody.getId(SqlIte.dbReport, R.string.Pickup_4_Doors);
            Pickup_2_Doors = QueryCarBody.getId(SqlIte.dbReport, R.string.Pickup_2_Doors);
            Van = QueryCarBody.getId(SqlIte.dbReport, R.string.Van);
            Cabriolet = QueryCarBody.getId(SqlIte.dbReport, R.string.Cabriolet);
            //Limousine = QueryCarBody.getId(db, R.string.Limousine);
            //Cargo = QueryCarBody.getId(db, R.string.Cargo);
        }
    }

    /**
     * Чтение из базы данных по SQL запросу.
     */
    @SuppressLint("Range")
    public List<CarBody> readItemsQuery(String Query)
    {
        @SuppressLint("Recycle") Cursor cursor = SqlIte.dbReport.rawQuery(Query, null);
        List<CarBody> ListCarBody = new ArrayList<>();
        while (cursor.moveToNext())
        {
            CarBody carBody = new CarBody(context);
            carBody.setId(cursor.getInt(cursor.getColumnIndex(ID)));
            carBody.setNameResId(cursor.getInt(cursor.getColumnIndex(NAME_RES_ID)));
            carBody.setImageResId(cursor.getInt(cursor.getColumnIndex(IMAGE_RES_ID)));
            carBody.setImagePreResId(cursor.getInt(cursor.getColumnIndex(IMAGE_PRE_RES_ID)));
            ListCarBody.add(carBody);
        }
        cursor.close();
        return ListCarBody;
    }

    /**
     * Чтение из базы данных по SQL запросу.
     */
    @SuppressLint("Range")
    public List<CarBody> getItems(String orderBy)
    {
        String[] columns = {
                ID,
                NAME_RES_ID,
                IMAGE_RES_ID,
                IMAGE_PRE_RES_ID
        };

        @SuppressLint("Recycle") Cursor cursor = SqlIte.dbReport.query(TABLE_NAME, columns,null,null,null,null,orderBy);
        List<CarBody> ListCarBody = new ArrayList<>();
        while (cursor.moveToNext())
        {
            CarBody carBody = new CarBody(context);
            carBody.setId(cursor.getInt(cursor.getColumnIndex(ID)));
            carBody.setNameResId(cursor.getInt(cursor.getColumnIndex(NAME_RES_ID)));
            carBody.setImageResId(cursor.getInt(cursor.getColumnIndex(IMAGE_RES_ID)));
            carBody.setImagePreResId(cursor.getInt(cursor.getColumnIndex(IMAGE_PRE_RES_ID)));
            ListCarBody.add(carBody);
        }
        cursor.close();
        return ListCarBody;
    }

    /**
     * Заполняет текущий экземпляр данными из базы данных по ID.
     */
    @SuppressLint("Range")
    public void readItem(int Id)
    {
        String Query = "SELECT * FROM " + TABLE_NAME + " WHERE " + ID + "=" + Id;
        @SuppressLint("Recycle") Cursor cursor = SqlIte.dbReport.rawQuery(Query, null);
        if (cursor.moveToFirst())
        {
            setId(cursor.getInt(cursor.getColumnIndex(ID)));
            setNameResId(cursor.getInt(cursor.getColumnIndex(NAME_RES_ID)));
            setImageResId(cursor.getInt(cursor.getColumnIndex(IMAGE_RES_ID)));
            setImagePreResId(cursor.getInt(cursor.getColumnIndex(IMAGE_PRE_RES_ID)));
        }
        cursor.close();
    }

    /**
     * Добовляет в базу текущий экземпляр
     * Возращает ID.
     */
    public long insert()
    {
        ContentValues contentValues = new ContentValues();
        contentValues.put(NAME_RES_ID, name_res_id);
        contentValues.put(IMAGE_RES_ID, image_res_id);
        contentValues.put(IMAGE_PRE_RES_ID, image_pre_res_id);
        id = (int) SqlIte.dbReport.insert(TABLE_NAME, null , contentValues);
        return id;
    }

    /**
     * Обновление данных в базе
     * Возращает количество затронутых строк.
     */
    private long update()
    {
        ContentValues contentValues = new ContentValues();

        contentValues.put(NAME_RES_ID, name_res_id);
        contentValues.put(IMAGE_RES_ID, image_res_id);
        contentValues.put(IMAGE_PRE_RES_ID, image_pre_res_id);

        String[] whereArgs = {String.valueOf(id)};
        return SqlIte.dbReport.update(TABLE_NAME,contentValues, ID + " = ? ", whereArgs );
    }

    /**
     * Удаляет данные.
     * Возращает количество затронутых строк.
     */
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

    /**
     * Получает ID.
     */
    public void setId(int Id)
    {
        id = Id;
    }

    /**
     * Возращает ID.
     */
    public int getId()
    {
        return id;
    }

    /**
     * Получает ID имяни в рессурсах.
     */
    public void setNameResId(int NameResId)
    {
        name_res_id = NameResId;
    }

    /**
     * Получает ID имяни в рессурсах.
     */
    public int getNameResId()
    {
        return name_res_id;
    }

    /**
     * Возращает имя из рессурсв.
     */
    public String getNameResString()
    {
        return context.getResources().getString(name_res_id);
    }

    /**
     * Получает ID картинки в рессурсах.
     */
    public void setImageResId(int ImageResId)
    {
        image_res_id = ImageResId;
    }
    /**
     * Возращает ID имяни в рессурсах.
     */
    public int getImageResId()
    {
        return image_res_id;
    }

    public void setImagePreResId(int ImagePreResId)
    {
        image_pre_res_id = ImagePreResId;
    }
    /**
     * Возращает ID имяни в рессурсах.
     */
    public int getImagePreResId()
    {
        return image_pre_res_id;
    }

    /**
     * Возращает картинку из рескрсов.
     */

    @SuppressLint("UseCompatLoadingForDrawables")
    public Drawable getImagePreResDrawable()
    {
        return context.getResources().getDrawable(image_pre_res_id);
    }
    @SuppressLint("UseCompatLoadingForDrawables")
    public Drawable getImageResDrawable()
    {
        return context.getResources().getDrawable(image_res_id);
    }
}
