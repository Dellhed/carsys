package ru.carsys.dpm_555.DataBase;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class CarPartImg {
    public static final String TABLE_NAME = "car_part_img";
    public static final String ID = "id";
    public static final String CAR_PART_ID = "car_part_id";
    public static final String REPORT_ID = "report_id";
    public static final String IMG_URL = "img_url";

    private int id;
    private int car_part_id;
    private int report_id;
    private String img_url;

    Context context;

    public CarPartImg(Context context)
    {
        this.context = context;

        this.id = 0;
        this.car_part_id = 0;
        this.report_id = 0;
        this.img_url = "";
    }

    /**
     * Чтение из базы данных по SQL запросу.
     */
    @SuppressLint("Range")
    public List<CarPartImg> readItemsQuery(String Query)
    {

        @SuppressLint("Recycle") Cursor cursor = SqlIte.dbReport.rawQuery(Query, null);
        List<CarPartImg> ListCarPartImg = new ArrayList<>();
        while (cursor.moveToNext())
        {
            CarPartImg carPartImg = new CarPartImg(this.context);
            carPartImg.setId(cursor.getInt(cursor.getColumnIndex(ID)));
            carPartImg.setCarPartId(cursor.getInt(cursor.getColumnIndex(CAR_PART_ID)));
            carPartImg.setReportId(cursor.getInt(cursor.getColumnIndex(REPORT_ID)));
            carPartImg.setImgUrl(cursor.getString(cursor.getColumnIndex(IMG_URL)));

            ListCarPartImg.add(carPartImg);
        }
        cursor.close();
        return ListCarPartImg;
    }

    /**
     * Чтение из базы данных по SQL запросу.
     */
    @SuppressLint("Range")
    public List<CarPartImg> readItems(String orderBy)
    {
        String[] columns = {
                ID,
                CAR_PART_ID,
                REPORT_ID,
                IMG_URL
        };

        @SuppressLint("Recycle") Cursor cursor = SqlIte.dbReport.query(TABLE_NAME, columns,null,null,null,null,orderBy);
        List<CarPartImg> ListCarPartImg = new ArrayList<>();
        while (cursor.moveToNext())
        {
            CarPartImg carPartImg = new CarPartImg(this.context);
            carPartImg.setId(cursor.getInt(cursor.getColumnIndex(ID)));
            carPartImg.setCarPartId(cursor.getInt(cursor.getColumnIndex(CAR_PART_ID)));
            carPartImg.setReportId(cursor.getInt(cursor.getColumnIndex(REPORT_ID)));
            carPartImg.setImgUrl(cursor.getString(cursor.getColumnIndex(IMG_URL)));

            ListCarPartImg.add(carPartImg);
        }
        cursor.close();
        return ListCarPartImg;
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
            setCarPartId(cursor.getInt(cursor.getColumnIndex(CAR_PART_ID)));
            setReportId(cursor.getInt(cursor.getColumnIndex(REPORT_ID)));
            setImgUrl(cursor.getString(cursor.getColumnIndex(IMG_URL)));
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

        contentValues.put(CAR_PART_ID, car_part_id);
        contentValues.put(REPORT_ID, report_id);
        contentValues.put(IMG_URL, img_url);

        return  SqlIte.dbReport.insert(TABLE_NAME, null , contentValues);
    }

    /**
     * Обновление данных в базе
     * Возращает количество затронутых строк.
     */
    public long update()
    {
        ContentValues contentValues = new ContentValues();

        contentValues.put(CAR_PART_ID, car_part_id);
        contentValues.put(REPORT_ID, report_id);
        contentValues.put(IMG_URL, img_url);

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
     * Удаляет таблицу.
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

    public void setCarPartId(int CarPartId)
    {
        car_part_id = CarPartId;
    }

    public int getCarPartId()
    {
        return car_part_id;
    }

    public void setReportId(int ReportId)
    {
        report_id = ReportId;
    }

    public int getReportId()
    {
        return report_id;
    }

    public void setImgUrl(String ImgUrl)
    {
        img_url = ImgUrl;
    }

    public String getImgUrl()
    {
        return img_url;
    }
}
