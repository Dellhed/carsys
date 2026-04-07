package ru.carsys.dpm_555.DataBase;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.provider.ContactsContract;
import android.util.Log;

import java.util.ArrayList;
import java.util.List;

import ru.carsys.dpm_555.CarPartViewActivity;

public class CarPoint {
    private static final String TAG = "CarPoint";

    public static final String TABLE_NAME = "car_point";
    public static final String ID = "id";
    public static final String CAR_PART_ID = "car_part_id";
    public static final String NUM= "num";
    public static final String X = "x";
    public static final String Y = "y";

    private int id;
    private int car_part_id;
    private int num;
    private float x;
    private float y;

    Context context;

    public CarPoint(Context context)
    {
        this.context = context;

        this.id = 0;
        this.car_part_id = 0;
        this.num = 0;
        this.x = 0;
        this.y = 0;
    }

    @SuppressLint("Range")
    public List<CarPoint> readItemsQuery(String Query)
    {
        @SuppressLint("Recycle") Cursor cursor = SqlIte.dbReport.rawQuery(Query, null);
        List<CarPoint> ListCarPoint = new ArrayList<>();
        while (cursor.moveToNext())
        {
            CarPoint carPoint = new CarPoint(context);
            carPoint.setId(cursor.getInt(cursor.getColumnIndex(ID)));
            carPoint.setCarPartId(cursor.getInt(cursor.getColumnIndex(CAR_PART_ID)));
            carPoint.setNum(cursor.getInt(cursor.getColumnIndex(NUM)));
            carPoint.setX(cursor.getFloat(cursor.getColumnIndex(X)));
            carPoint.setY(cursor.getFloat(cursor.getColumnIndex(Y)));

            ListCarPoint.add(carPoint);
        }
        cursor.close();
        return ListCarPoint;
    }

    @SuppressLint("Range")
    public List<CarPoint> readItems(String orderBy)
    {
        String[] columns = {
                ID,
                CAR_PART_ID,
                X,
                Y
        };

        @SuppressLint("Recycle") Cursor cursor = SqlIte.dbReport.query(TABLE_NAME, columns,null,null,null,null,orderBy);
        List<CarPoint> ListCarPoint = new ArrayList<>();
        while (cursor.moveToNext())
        {
            CarPoint carPoint = new CarPoint(this.context);
            carPoint.setId(cursor.getInt(cursor.getColumnIndex(ID)));
            carPoint.setCarPartId(cursor.getInt(cursor.getColumnIndex(CAR_PART_ID)));
            carPoint.setNum(cursor.getInt(cursor.getColumnIndex(NUM)));
            carPoint.setX(cursor.getFloat(cursor.getColumnIndex(X)));
            carPoint.setY(cursor.getFloat(cursor.getColumnIndex(Y)));

            ListCarPoint.add(carPoint);
        }
        cursor.close();
        return ListCarPoint;
    }

    @SuppressLint("Range")
    public void readItem(int Id)
    {
        String Query = "SELECT * FROM " + TABLE_NAME + " WHERE " + ID + "=" + Id;
        @SuppressLint("Recycle") Cursor cursor = SqlIte.dbReport.rawQuery(Query, null);
        if (cursor.moveToFirst())
        {
            id = cursor.getInt(cursor.getColumnIndex(ID));
            car_part_id = cursor.getInt(cursor.getColumnIndex(CAR_PART_ID));
            num = cursor.getInt(cursor.getColumnIndex(NUM));
            x = cursor.getFloat(cursor.getColumnIndex(X));
            y = cursor.getFloat(cursor.getColumnIndex(Y));
        }
        cursor.close();
    }

    public long insert(int CarPartId, int Num, float pX, float pY)
    {
        ContentValues contentValues = new ContentValues();

        contentValues.put(CAR_PART_ID, CarPartId);
        contentValues.put(NUM, Num);
        contentValues.put(X, pX);
        contentValues.put(Y, pY);

        id = (int)SqlIte.dbReport.insert(TABLE_NAME, null , contentValues);
        return id;
    }

    public long insert()
    {
        ContentValues contentValues = new ContentValues();

        contentValues.put(CAR_PART_ID, car_part_id);
        contentValues.put(NUM, num);
        contentValues.put(X, x);
        contentValues.put(Y, y);

        id = (int)SqlIte.dbReport.insert(TABLE_NAME, null , contentValues);
        return id;
    }

    public long update()
    {
        ContentValues contentValues = new ContentValues();

        contentValues.put(CAR_PART_ID, car_part_id);
        contentValues.put(NUM, num);
        contentValues.put(X, x);
        contentValues.put(Y, y);

        String[] whereArgs = {String.valueOf(this.id)};
        return SqlIte.dbReport.update(TABLE_NAME, contentValues, ID + " = ? ", whereArgs );
    }

    public boolean delete(String whereClause)
    {
        return SqlIte.dbReport.delete(TABLE_NAME, whereClause, null) > 0;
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

    public void setDef(int CarBodyId, int CarPartId)
    {
        Log.d(TAG, " . CarBodyId: \"" + CarBodyId + "\", CarBody.SUV: \"" + CarBody.SUV + "\"");
        if(CarBodyId == CarBody.SUV)
        {
            Log.d(TAG, " . setDef=\"SUV\"");
            QueryCarPoint.createSUV(SqlIte.dbReport, CarPartId);
        }
        if(CarBodyId == CarBody.Sedan)
        {
            Log.d(TAG, " . setDef=\"Sedan\"");
            QueryCarPoint.createSedan(SqlIte.dbReport, CarPartId);
        }
        if(CarBodyId == CarBody.StationWagon)
        {
            Log.d(TAG, " . setDef=\"StationWagon\"");
            QueryCarPoint.createStationWagon(SqlIte.dbReport, CarPartId);
        }
        if(CarBodyId == CarBody.Hatchback)
        {
            Log.d(TAG, " . setDef=\"Hatchback\"");
            QueryCarPoint.createHatchback(SqlIte.dbReport, CarPartId);
        }
        if(CarBodyId == CarBody.Minivan)
        {
            Log.d(TAG, " . setDef=\"Minivan\"");
            QueryCarPoint.createMinivan(SqlIte.dbReport, CarPartId);
        }
        if(CarBodyId == CarBody.Liftback)
        {
            Log.d(TAG, " . setDef=\"Liftback\"");
            QueryCarPoint.createLiftback(SqlIte.dbReport, CarPartId);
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

    public int getCarPartId()
    {
        return car_part_id;
    }

    public void setCarPartId(int CarPartId)
    {
        car_part_id = CarPartId;
    }

    public int getNum()
    {
        return num;
    }

    public void setNum(int Num)
    {
        num = Num;
    }

    public float getX()
    {
        return x;
    }

    public void setX(float pX)
    {
        x = pX;
    }

    public float getY()
    {
        return y;
    }

    public void setY(float pY)
    {
        y = pY;
    }
}
