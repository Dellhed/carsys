package ru.carsys.dpm_555.DataBase;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

import ru.carsys.dpm_555.DeviceInfo;
import ru.carsys.dpm_555.ui.DateTime;

public class Report {
    public static final String TABLE_NAME = "report";
    public static final String ID = "id";
    public static final String BRAND_NAME = "brand_name";
    public static final String MODEL_NAME = "model_name";
    public static final String CAR_BODY_ID = "car_body_id";
    public static final String COMPANY_ID = "company_id";
    public static final String EXPERT_ID = "expert_id";
    public static final String NAME = "name";
    public static final String COLOR = "color";
    public static final String MILEAGE = "mileage";
    public static final String PLATE = "plate";
    public static final String VIN = "vin";
    public static final String YEAR = "year";
    public static final String OWNER_PHONE = "owner_phone";
    public static final String OWNER_NAME = "owner_name";
    public static final String DATE_TIME = "date_time";
    public static final String COMMENT = "comment";
    public static final String SN_DEVICE = "sn_device";
    public static final String NAME_DEVICE = "name_device";

    private int id;
    private String brand_name;
    private String model_name;
    private int car_body_id;
    private int company_id;
    private int expert_id;
    private String name;
    private String color;
    private int mileage;
    private String plate;
    private String vin;
    private String year;
    private String owner_phone;
    private String owner_name;
    private String date_time;
    private String comment;
    private String sn_device;
    private String name_device;

    Context context;

    public Report(Context context)
    {
        this.context = context;

        id = 0;
        brand_name = "";
        model_name = "";
        car_body_id = 0;
        company_id = 0;
        expert_id = 0;
        name = "";
        color = "";
        mileage = 0;
        plate = "";
        vin = "";
        year = "";
        owner_phone ="";
        owner_name = "";
        date_time = DateTime.getCurrentRawString();
        comment = "";
        sn_device = "";
        name_device = "";
    }

    @SuppressLint("Range")
    public List<Report> readItemsQuery(String Query)
    {
        @SuppressLint("Recycle") Cursor cursor = SqlIte.dbReport.rawQuery(Query, null);
        List<Report> ListReport = new ArrayList<>();
        while (cursor.moveToNext())
        {
            Report report = new Report(context);
            report.setId(cursor.getInt(cursor.getColumnIndex(ID)));
            report.setBrandName(cursor.getString(cursor.getColumnIndex(BRAND_NAME)));
            report.setModelName(cursor.getString(cursor.getColumnIndex(MODEL_NAME)));
            report.setCarBodyId(cursor.getInt(cursor.getColumnIndex(CAR_BODY_ID)));
            report.setCompanyId(cursor.getInt(cursor.getColumnIndex(COMPANY_ID)));
            report.setExpertId(cursor.getInt(cursor.getColumnIndex(EXPERT_ID)));
            report.setName(cursor.getString(cursor.getColumnIndex(NAME)));
            report.setColor(cursor.getString(cursor.getColumnIndex(COLOR)));
            report.setMileage(cursor.getInt(cursor.getColumnIndex(MILEAGE)));
            report.setPlate(cursor.getString(cursor.getColumnIndex(PLATE)));
            report.setVin(cursor.getString(cursor.getColumnIndex(VIN)));
            report.setYear(cursor.getString(cursor.getColumnIndex(YEAR)));
            report.setOwnerPhone(cursor.getString(cursor.getColumnIndex(OWNER_PHONE)));
            report.setOwnerName(cursor.getString(cursor.getColumnIndex(OWNER_NAME)));
            report.setDateTime(cursor.getString(cursor.getColumnIndex(DATE_TIME)));
            report.setComment(cursor.getString(cursor.getColumnIndex(COMMENT)));
            report.setSnDevice(cursor.getString(cursor.getColumnIndex(SN_DEVICE)));
            report.setNameDevice(cursor.getString(cursor.getColumnIndex(NAME_DEVICE)));
            ListReport.add(report);
        }
        cursor.close();
        return ListReport;
    }

    @SuppressLint("Range")
    public List<Report> readItems(String orderBy)
    {
        String[] columns = {
                ID,
                BRAND_NAME,
                MODEL_NAME,
                CAR_BODY_ID,
                COMPANY_ID,
                EXPERT_ID,
                NAME,
                COLOR,
                MILEAGE,
                PLATE,
                VIN,
                YEAR,
                OWNER_PHONE,
                OWNER_NAME,
                DATE_TIME,
                COMMENT,
                SN_DEVICE,
                NAME_DEVICE
        };

        @SuppressLint("Recycle") Cursor cursor = SqlIte.dbReport.query(TABLE_NAME, columns,null,null,null,null,orderBy);
        List<Report> ListReport = new ArrayList<>();
        while (cursor.moveToNext())
        {
            Report report = new Report(this.context);
            report.setId(cursor.getInt(cursor.getColumnIndex(ID)));
            report.setBrandName(cursor.getString(cursor.getColumnIndex(BRAND_NAME)));
            report.setModelName(cursor.getString(cursor.getColumnIndex(MODEL_NAME)));
            report.setCarBodyId(cursor.getInt(cursor.getColumnIndex(CAR_BODY_ID)));
            report.setCompanyId(cursor.getInt(cursor.getColumnIndex(COMPANY_ID)));
            report.setExpertId(cursor.getInt(cursor.getColumnIndex(EXPERT_ID)));
            report.setColor(cursor.getString(cursor.getColumnIndex(COLOR)));
            report.setMileage(cursor.getInt(cursor.getColumnIndex(MILEAGE)));
            report.setPlate(cursor.getString(cursor.getColumnIndex(PLATE)));
            report.setVin(cursor.getString(cursor.getColumnIndex(NAME)));
            report.setVin(cursor.getString(cursor.getColumnIndex(VIN)));
            report.setYear(cursor.getString(cursor.getColumnIndex(YEAR)));
            report.setOwnerPhone(cursor.getString(cursor.getColumnIndex(OWNER_PHONE)));
            report.setOwnerName(cursor.getString(cursor.getColumnIndex(OWNER_NAME)));
            report.setDateTime(cursor.getString(cursor.getColumnIndex(DATE_TIME)));
            report.setComment(cursor.getString(cursor.getColumnIndex(COMMENT)));
            report.setSnDevice(cursor.getString(cursor.getColumnIndex(SN_DEVICE)));
            report.setNameDevice(cursor.getString(cursor.getColumnIndex(NAME_DEVICE)));
            ListReport.add(report);
        }
        cursor.close();
        return ListReport;
    }

    @SuppressLint("Range")
    public void readItem(int Id)
    {
        String Query = "SELECT * FROM " + TABLE_NAME + " WHERE " + ID + "=" + Id;
        @SuppressLint("Recycle") Cursor cursor = SqlIte.dbReport.rawQuery(Query, null);
        if (cursor.moveToFirst())
        {
            id = cursor.getInt(cursor.getColumnIndex(ID));
            brand_name = cursor.getString(cursor.getColumnIndex(BRAND_NAME));
            model_name = cursor.getString(cursor.getColumnIndex(MODEL_NAME));
            car_body_id = cursor.getInt(cursor.getColumnIndex(CAR_BODY_ID));
            company_id = cursor.getInt(cursor.getColumnIndex(COMPANY_ID));
            expert_id = cursor.getInt(cursor.getColumnIndex(EXPERT_ID));
            name = cursor.getString(cursor.getColumnIndex(NAME));
            color = cursor.getString(cursor.getColumnIndex(COLOR));
            mileage = cursor.getInt(cursor.getColumnIndex(MILEAGE));
            plate = cursor.getString(cursor.getColumnIndex(PLATE));
            vin = cursor.getString(cursor.getColumnIndex(VIN));
            year = cursor.getString(cursor.getColumnIndex(YEAR));
            owner_phone = cursor.getString(cursor.getColumnIndex(OWNER_PHONE));
            owner_name = cursor.getString(cursor.getColumnIndex(OWNER_NAME));
            date_time = cursor.getString(cursor.getColumnIndex(DATE_TIME));
            comment = cursor.getString(cursor.getColumnIndex(COMMENT));
            sn_device = cursor.getString(cursor.getColumnIndex(SN_DEVICE));
            name_device = cursor.getString(cursor.getColumnIndex(NAME_DEVICE));
        }
        cursor.close();
    }

    public long insert()
    {
        ContentValues contentValues = new ContentValues();
        contentValues.put(BRAND_NAME, brand_name);
        contentValues.put(MODEL_NAME, model_name);
        contentValues.put(CAR_BODY_ID, car_body_id);
        contentValues.put(COMPANY_ID, company_id);
        contentValues.put(EXPERT_ID, expert_id);
        contentValues.put(NAME, name);
        contentValues.put(COLOR, color);
        contentValues.put(MILEAGE, mileage);
        contentValues.put(PLATE, plate);
        contentValues.put(VIN, vin);
        contentValues.put(YEAR, year);
        contentValues.put(OWNER_PHONE, owner_phone);
        contentValues.put(OWNER_NAME, owner_name);
        contentValues.put(DATE_TIME, date_time);
        contentValues.put(COMMENT, comment);
        contentValues.put(SN_DEVICE, sn_device);
        contentValues.put(NAME_DEVICE, name_device);

        id = (int)SqlIte.dbReport.insert(TABLE_NAME, null , contentValues);
        return id;
    }

    public long update()
    {
        ContentValues contentValues = new ContentValues();

        contentValues.put(BRAND_NAME, brand_name);
        contentValues.put(MODEL_NAME, model_name);
        contentValues.put(CAR_BODY_ID, car_body_id);
        contentValues.put(COMPANY_ID, company_id);
        contentValues.put(EXPERT_ID, expert_id);
        contentValues.put(NAME, name);
        contentValues.put(COLOR, color);
        contentValues.put(MILEAGE, mileage);
        contentValues.put(PLATE, plate);
        contentValues.put(VIN, vin);
        contentValues.put(OWNER_PHONE, owner_phone);
        contentValues.put(OWNER_NAME, owner_name);
        contentValues.put(YEAR, year);
        contentValues.put(DATE_TIME, date_time);
        contentValues.put(COMMENT, comment);
        contentValues.put(SN_DEVICE, sn_device);
        contentValues.put(NAME_DEVICE, name_device);

        String[] whereArgs = {String.valueOf(id)};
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

    public void setBrandName(String BrandName)
    {
        brand_name = BrandName;
    }

    public String getBrandName()
    {
        return brand_name;
    }

    public void setModelName(String ModelName)
    {
        model_name = ModelName;
    }

    public String getModelName()
    {
        return model_name;
    }

    public void setCarBodyId(int CarBodyId)
    {
        car_body_id = CarBodyId;
    }

    public int getCarBodyId()
    {
        return car_body_id;
    }

    public void setCompanyId(int CompanyId)
    {
        company_id = CompanyId;
    }

    public int getCompanyId()
    {
        return company_id;
    }

    public void setExpertId(int ExpertId)
    {
        expert_id = ExpertId;
    }

    public int getExpertId()
    {
        return expert_id;
    }

    public void setName(String Name)
    {
        name = Name;
    }

    public String getName()
    {
        return name;
    }

    public void setColor(String Color)
    {
        color = Color;
    }

    public String getColor()
    {
        return color;
    }

    public void setMileage(int Mileage)
    {
        mileage = Mileage;
    }

    public int getMileage()
    {
        return mileage;
    }

    public void setPlate(String Plate)
    {
        plate = Plate;
    }

    public String getPlate()
    {
        return plate;
    }

    public void setVin(String Vin)
    {
        vin = Vin;
    }

    public String getVin()
    {
        return vin;
    }

    public void setYear(String Year)
    {
        year = Year;
    }

    public String getYear()
    {
        return year;
    }

    public void setOwnerPhone(String OwnerPhone)
    {
        owner_phone = OwnerPhone;
    }

    public String getOwnerPhone()
    {
        return owner_phone;
    }

    public void setOwnerName(String OwnerName)
    {
        owner_name = OwnerName;
    }

    public String getOwnerName()
    {
        return owner_name;
    }

    public void setDateTime(String DateTime)
    {
        date_time = DateTime;
    }

    public String getDateTime()
    {
        return date_time;
    }

    public void setComment(String Comment)
    {
        comment = Comment;
    }

    public String getComment()
    {
        return comment;
    }

    public void setSnDevice(String SnDevice)
    {
        sn_device = SnDevice;
    }

    public String getSnDevice()
    {
        return sn_device;
    }

    public void setNameDevice(String NameDevice)
    {
        name_device = NameDevice;
    }

    public String getNameDevice()
    {
        return name_device;
    }

}
