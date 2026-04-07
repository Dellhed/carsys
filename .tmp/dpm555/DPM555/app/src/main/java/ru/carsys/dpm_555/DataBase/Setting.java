package ru.carsys.dpm_555.DataBase;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.content.res.Configuration;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import java.util.Locale;
import java.util.Objects;

import ru.carsys.dpm_555.R;
import ru.carsys.dpm_555.SettingFragment;

public class Setting {
    public static final String TABLE_NAME = "setting";

    public static final String NAME = "name";
    public static final String DB_VERSION = "db_version";
    public static final String LANGUAGE = "language";
    public static final String THEMES_ID = "themes_id";
    public static final String TEMPLATE_ID = "template_id";
    public static final String SCREEN_OFF = "screen_off";
    public static final String ANIMATION_SPEED = "animation_speed";
    public static final String DEVICE_SETTING = "device_settings";
    public static final String SOUND_NOTIFICATIONS = "sound_notifications";
    public static final String UNITS_OF_MEASUREMENT_ID = "units_of_measurement_id";
    public static final String GALVANIZATION_DETECTOR = "galvanization_detector";
    public static final String MAGNETIC_PUTTY_DETECTOR = "magnetic_putty_detector";
    public static final String BLE_MAC = "ble_mac";


    private static final String name = "Setting";
    private static int db_version;
    private static String language;
    private static int themes_id;
    private static int template_id;
    private static int screen_off;
    private static int animation_speed;
    private static int device_settings;
    private static int sound_notifications;
    private static int units_of_measurement_id;
    private static int galvanization_detector;
    private static int magnetic_putty_detector;
    private static String ble_mac;

    public static String[] Unit_List = new String[2];
    private static Context MyContext;


    public static void Init(Context context)
    {
        MyContext = context;
        Unit_List[0] = context.getResources().getString(R.string.UnitMM);
        Unit_List[1] =  context.getResources().getString(R.string.UnitMKM);
    }

    public static long insert()
    {
        ContentValues contentValues = new ContentValues();
        contentValues.put(NAME, name);
        contentValues.put(DB_VERSION, db_version);
        contentValues.put(LANGUAGE, language);
        contentValues.put(THEMES_ID, themes_id);
        contentValues.put(TEMPLATE_ID, template_id);
        contentValues.put(SCREEN_OFF, screen_off);
        contentValues.put(ANIMATION_SPEED, animation_speed);
        contentValues.put(DEVICE_SETTING, device_settings);
        contentValues.put(SOUND_NOTIFICATIONS, sound_notifications);
        contentValues.put(UNITS_OF_MEASUREMENT_ID, units_of_measurement_id);
        contentValues.put(GALVANIZATION_DETECTOR, galvanization_detector);
        contentValues.put(MAGNETIC_PUTTY_DETECTOR, magnetic_putty_detector);
        contentValues.put(BLE_MAC, ble_mac);

        return  SqlIte.dbSetting.insert(TABLE_NAME, null , contentValues);
    }

    @SuppressLint("Range")
    public static int read()
    {

        String[] columns = {
                DB_VERSION,
                LANGUAGE,
                THEMES_ID,
                TEMPLATE_ID,
                SCREEN_OFF,
                ANIMATION_SPEED,
                DEVICE_SETTING,
                SOUND_NOTIFICATIONS,
                UNITS_OF_MEASUREMENT_ID,
                GALVANIZATION_DETECTOR,
                MAGNETIC_PUTTY_DETECTOR,
                BLE_MAC
        };
        try {

            @SuppressLint("Recycle") Cursor cursor = SqlIte.dbSetting.query(TABLE_NAME,columns,null,null,null,null,null);
            //LogAdapter.AddLine("Count row: " + String.valueOf(cursor.getCount()));
            while (cursor.moveToNext())
            {
                db_version = cursor.getInt(cursor.getColumnIndex(DB_VERSION));
                language = cursor.getString(cursor.getColumnIndex(LANGUAGE));
                themes_id = cursor.getInt(cursor.getColumnIndex(THEMES_ID));
                template_id = cursor.getInt(cursor.getColumnIndex(TEMPLATE_ID));
                screen_off = cursor.getInt(cursor.getColumnIndex(SCREEN_OFF));
                animation_speed = cursor.getInt(cursor.getColumnIndex(ANIMATION_SPEED));
                device_settings = cursor.getInt(cursor.getColumnIndex(DEVICE_SETTING));
                sound_notifications = cursor.getInt(cursor.getColumnIndex(SOUND_NOTIFICATIONS));
                units_of_measurement_id = cursor.getInt(cursor.getColumnIndex(UNITS_OF_MEASUREMENT_ID));
                galvanization_detector = cursor.getInt(cursor.getColumnIndex(GALVANIZATION_DETECTOR));
                magnetic_putty_detector = cursor.getInt(cursor.getColumnIndex(MAGNETIC_PUTTY_DETECTOR));
                ble_mac = cursor.getString(cursor.getColumnIndex(BLE_MAC));
            }
            cursor.close();
            return cursor.getCount();
        } catch (Exception e) {
            //throw new RuntimeException(e);
            Log.e("Setting", " . read error: " + e.getMessage());
        }
        return -1;
    }

    public static long update()
    {
        ContentValues contentValues = new ContentValues();
        contentValues.put(DB_VERSION, db_version);
        contentValues.put(LANGUAGE, language);
        contentValues.put(THEMES_ID, themes_id);
        contentValues.put(TEMPLATE_ID, template_id);
        contentValues.put(SCREEN_OFF, screen_off);
        contentValues.put(ANIMATION_SPEED, animation_speed);
        contentValues.put(DEVICE_SETTING, device_settings);
        contentValues.put(SOUND_NOTIFICATIONS, sound_notifications);
        contentValues.put(UNITS_OF_MEASUREMENT_ID, units_of_measurement_id);
        contentValues.put(GALVANIZATION_DETECTOR, galvanization_detector);
        contentValues.put(MAGNETIC_PUTTY_DETECTOR, magnetic_putty_detector);
        contentValues.put(BLE_MAC, ble_mac);

        String[] whereArgs = { name };
        return SqlIte.dbSetting.update(TABLE_NAME, contentValues, NAME+" = ?", whereArgs );
    }
    public static boolean delTable()
    {
        try {
            SqlIte.dbSetting.execSQL("DELETE FROM " + TABLE_NAME);
            SqlIte.dbSetting.execSQL("DELETE FROM SQLITE_SEQUENCE WHERE NAME = '" + TABLE_NAME + "'");
            return true;
        }catch (Exception ex)
        {
            return false;
        }
    }

    public static void setDbVersion(int DbVersion)
    {
        db_version = DbVersion;
    }

    public static int getDbVersion()
    {
        return db_version;
    }

    public static void setLocale(Context context, String languageCode) {
        Locale locale = new Locale(languageCode);
        Locale.setDefault(locale);

        Configuration config = new Configuration();
        config.locale = locale;
        context.getResources().updateConfiguration(config, context.getResources().getDisplayMetrics());
    }

    public static void setLanguage(String Language)
    {
        language = Language;
    }

    public static String getLanguage()
    {
        if(Objects.equals(language, ""))
        {
            return Locale.getDefault().getLanguage();
        }
        return language;
    }

    public static void setThemesId(int ThemesId)
    {
        themes_id = ThemesId;
    }

    public static int getThemesId()
    {
        return themes_id;
    }

    public static void setTemplateId(int TemplateId)
    {
        template_id = TemplateId;
    }

    public static int getTemplateId()
    {
        return template_id;
    }

    public static void setScreenOff(int ScreenOff)
    {
        screen_off = ScreenOff;
    }

    public static int getScreenOff()
    {
        return screen_off;
    }

    public static void setAnimationSpeed(int AnimationSpeed)
    {
        animation_speed = AnimationSpeed;
    }

    public static int getAnimationSpeed()
    {
        return animation_speed;
    }

    public static void setDeviceSetting(int DeviceSettings)
    {
        device_settings = DeviceSettings;
    }

    public static int getDeviceSetting()
    {
        return device_settings;
    }

    public static void setSoundNotifications(int SoundNotifications)
    {
        sound_notifications = SoundNotifications;
    }

    public static int getSoundNotifications()
    {
        return sound_notifications;
    }

    public static void setUnitsOfMeasurementID(int SoundNotifications)
    {
        units_of_measurement_id = SoundNotifications;
    }

    public static int getUnitsOfMeasurementID()
    {
        return units_of_measurement_id;
    }

    public static String getUnitsOfMeasurementString()
    {
        Unit_List[0] = MyContext.getResources().getString(R.string.UnitMM);
        Unit_List[1] =  MyContext.getResources().getString(R.string.UnitMKM);
        return Unit_List[units_of_measurement_id];
    }

    public static void setGalvanizationDetector(int GalvanizationDetector)
    {
        galvanization_detector = GalvanizationDetector;
    }

    public static int getGalvanizationDetector()
    {
        return galvanization_detector;
    }

    public static void setMagneticPuttyDetector(int MagneticPuttyDetector)
    {
        magnetic_putty_detector = MagneticPuttyDetector;
    }

    public static int getMagneticPuttyDetector()
    {
        return magnetic_putty_detector;
    }

    public static void setBleMac(String BleMac) {
        ble_mac = BleMac;
    }

    public static String getBleMac()
    {
        return ble_mac;
    }
}
