package ru.carsys.dpm_555.DataBase;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class CarPart {

    public static final String TABLE_NAME = "car_part";
    public static final String ID = "id";
    public static final String CAR_BODY_ID = "car_body_id";
    public static final String NAME_RES_ID = "name_res_id";
    public static final String PART_NAME = "part_name";
    public static final String PART_HIDE_NAME = "part_hide_name";
    public static final String X = "x";
    public static final String Y = "y";
    public static final String Z = "z";
    public static final String ANGLE = "ANGLE";
    public static final String IS_PART = "is_part";
    public static final String CAR_SIDE = "car_side";



    public static final int SIDE_UPPER = 0x10;
    public static final int SIDE_LEFT = 0x20;
    public static final int SIDE_RIGHT = 0x40;


    private int id;
    private int car_body_id;
    private int name_res_id;
    private String part_name;
    private String part_hide_name;
    private float x;
    private float y;
    private float z;
    private float angle;
    private boolean is_part;
    private int car_side;

    Context context;

    public CarPart(Context context)
    {
        this.context = context;

        id = 0;
        car_body_id = 0;
        name_res_id = 0;
        part_name = "";
        part_hide_name = "";
        x = 0;
        y = 0;
        angle = 0;
        is_part = false;
        car_side = 0;
    }

    /**
     * Чтение из базы данных по SQL запросу.
     */
    @SuppressLint("Range")
    public List<CarPart> readItemsQuery(String Query)
    {

        @SuppressLint("Recycle") Cursor cursor = SqlIte.dbReport.rawQuery(Query, null);
        List<CarPart> ListCarPart = new ArrayList<>();
        while (cursor.moveToNext())
        {
            CarPart carPart = new CarPart(this.context);
            carPart.setId(cursor.getInt(cursor.getColumnIndex(ID)));
            carPart.setCarBodyId(cursor.getInt(cursor.getColumnIndex(CAR_BODY_ID)));
            carPart.setResNameId(cursor.getInt(cursor.getColumnIndex(NAME_RES_ID)));
            carPart.setPartName(cursor.getString(cursor.getColumnIndex(PART_NAME)));
            carPart.setPartHideName(cursor.getString(cursor.getColumnIndex(PART_HIDE_NAME)));
            carPart.setX(cursor.getFloat(cursor.getColumnIndex(X)));
            carPart.setY(cursor.getFloat(cursor.getColumnIndex(Y)));
            carPart.setZ(cursor.getFloat(cursor.getColumnIndex(Z)));
            carPart.setAngle(cursor.getFloat(cursor.getColumnIndex(ANGLE)));
            carPart.setIsPart(cursor.getInt(cursor.getColumnIndex(IS_PART)) != 0);
            carPart.setCarSide(cursor.getInt(cursor.getColumnIndex(CAR_SIDE)));

            ListCarPart.add(carPart);
        }
        cursor.close();
        return ListCarPart;
    }

    /**
     * Чтение из базы данных по SQL запросу.
     */
    @SuppressLint("Range")
    public List<CarPart> readItems(String orderBy)
    {
        String[] columns = {
                ID,
                CAR_BODY_ID,
                NAME_RES_ID,
                PART_NAME,
                PART_HIDE_NAME,
                X,
                Y,
                Z,
                ANGLE,
                IS_PART,
                CAR_SIDE
        };

        @SuppressLint("Recycle") Cursor cursor = SqlIte.dbReport.query(TABLE_NAME, columns,null,null,null,null,orderBy);
        List<CarPart> ListCarPart = new ArrayList<>();
        while (cursor.moveToNext())
        {
            CarPart carPart = new CarPart(this.context);
            carPart.setId(cursor.getInt(cursor.getColumnIndex(ID)));
            carPart.setCarBodyId(cursor.getInt(cursor.getColumnIndex(CAR_BODY_ID)));
            carPart.setResNameId(cursor.getInt(cursor.getColumnIndex(NAME_RES_ID)));
            carPart.setPartName(cursor.getString(cursor.getColumnIndex(PART_NAME)));
            carPart.setPartHideName(cursor.getString(cursor.getColumnIndex(PART_HIDE_NAME)));
            carPart.setX(cursor.getFloat(cursor.getColumnIndex(X)));
            carPart.setY(cursor.getFloat(cursor.getColumnIndex(Y)));
            carPart.setZ(cursor.getFloat(cursor.getColumnIndex(Z)));
            carPart.setAngle(cursor.getFloat(cursor.getColumnIndex(ANGLE)));
            carPart.setIsPart(cursor.getInt(cursor.getColumnIndex(IS_PART)) != 0);
            carPart.setCarSide(cursor.getInt(cursor.getColumnIndex(CAR_SIDE)));

            ListCarPart.add(carPart);
        }
        cursor.close();
        return ListCarPart;
    }

    /**
     * Заполняет текущий экземпляр данными из базы данных по ID.
     */
    @SuppressLint("Range")
    public void readItem(int id)
    {
        String Query = "SELECT * FROM " + TABLE_NAME + " WHERE " + ID + "=" + id;
        @SuppressLint("Recycle") Cursor cursor = SqlIte.dbReport.rawQuery(Query, null);
        if (cursor.moveToFirst())
        {
            setId(cursor.getInt(cursor.getColumnIndex(ID)));
            setCarBodyId(cursor.getInt(cursor.getColumnIndex(CAR_BODY_ID)));
            setResNameId(cursor.getInt(cursor.getColumnIndex(NAME_RES_ID)));
            setPartName(cursor.getString(cursor.getColumnIndex(PART_NAME)));
            setPartHideName(cursor.getString(cursor.getColumnIndex(PART_HIDE_NAME)));
            setX(cursor.getFloat(cursor.getColumnIndex(X)));
            setY(cursor.getFloat(cursor.getColumnIndex(Y)));
            setZ(cursor.getFloat(cursor.getColumnIndex(Z)));
            setAngle(cursor.getFloat(cursor.getColumnIndex(ANGLE)));
            setIsPart(cursor.getInt(cursor.getColumnIndex(IS_PART)) != 0);
            setCarSide(cursor.getInt(cursor.getColumnIndex(CAR_SIDE)));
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

        contentValues.put(CAR_BODY_ID, car_body_id);
        contentValues.put(NAME_RES_ID, name_res_id);
        contentValues.put(PART_NAME, part_name);
        contentValues.put(PART_HIDE_NAME, part_hide_name);
        contentValues.put(X, x);
        contentValues.put(Y, y);
        contentValues.put(Z, z);
        contentValues.put(ANGLE, angle);
        contentValues.put(IS_PART, is_part);
        contentValues.put(CAR_SIDE, car_side);

        return  SqlIte.dbReport.insert(TABLE_NAME, null , contentValues);
    }

    /**
     * Обновление данных в базе
     * Возращает количество затронутых строк.
     */
    public long update()
    {
        ContentValues contentValues = new ContentValues();

        contentValues.put(CAR_BODY_ID, car_body_id);
        contentValues.put(NAME_RES_ID, name_res_id);
        contentValues.put(PART_NAME, part_name);
        contentValues.put(PART_HIDE_NAME, part_hide_name);
        contentValues.put(X, x);
        contentValues.put(Y, y);
        contentValues.put(Z, z);
        contentValues.put(ANGLE, angle);
        contentValues.put(IS_PART, is_part);
        contentValues.put(CAR_SIDE, car_side);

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

    public void setId(int Id)
    {
        id = Id;
    }

    public int getId()
    {
        return id;
    }

    public void setCarBodyId(int CarBodyId)
    {
        car_body_id = CarBodyId;
    }

    public int getCarBodyId()
    {
        return car_body_id;
    }

    public void setResNameId(int ResNameId)
    {
        name_res_id = ResNameId;
    }

    public int getResNameId()
    {
        return name_res_id;
    }

    public String getNameResString()
    {
        return context.getResources().getString(name_res_id);
    }

    public void setPartName(String PartName)
    {
        part_name = PartName;
    }

    public String getPartName()
    {
        return part_name;
    }

    public void setPartHideName(String PartHideName)
    {
        part_hide_name = PartHideName;
    }

    public String getPartHideName()
    {
        return part_hide_name;
    }

    public void setX(float X)
    {
        x = X;
    }

    public float getX()
    {
        return x;
    }

    public void setY(float Y)
    {
        y = Y;
    }

    public float getY()
    {
        return y;
    }

    public void setZ(float Z)
    {
        z = Z;
    }

    public float getZ()
    {
        return z;
    }

    public void setAngle(float Angle)
    {
        angle = Angle;
    }

    public float getAngle()
    {
        return angle;
    }

    public void setIsPart(boolean IsPart)
    {
        is_part = IsPart;
    }

    public boolean getIsPart()
    {
        return is_part;
    }

    public void setCarSide(int CarSide)
    {
        car_side = CarSide;
    }

    public int getCarSide()
    {
        return car_side;
    }
}
