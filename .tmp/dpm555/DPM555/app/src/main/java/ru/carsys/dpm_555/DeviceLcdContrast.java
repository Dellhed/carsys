package ru.carsys.dpm_555;

import android.util.Log;

import ru.carsys.dpm_555.ui.Ble;

public class DeviceLcdContrast {
    private static final String TAG = "DeviceLcdContrast";
    private static int Current;
    private static int Max;
    private static int Min;
    private static int Default;
    private static int TypeLcd;

    private static boolean IsLoad = false;

    public static void Clear()
    {
        Current = 0;
        Max = 0;
        Min = 0;
        Default = 0;
        TypeLcd = 0;
        IsLoad = false;
    }

    public static void Load(Report report)
    {
        Current = report.getWord(0);
        Max = report.getWord(1);
        Min = report.getWord(2);
        Default = report.getWord(3);
        TypeLcd = report.getWord(4);
        if(DebugActivity.DEBUG)
        {
            Log.i(TAG, " . Current: " + Current + ", Max: " + Max + ", Min: " + Min + ", Default: " + Default + ", TypeLcd: " + TypeLcd);
        }

        IsLoad = true;
    }

    public static boolean isLoad()
    {
        return IsLoad;
    }

    public static int getCurrent()
    {
        return Current;
    }
    public static int getMax()
    {
        return Max;
    }
    public static int getMin()
    {
        return Min;
    }
    public static int getDefault()
    {
        return Default;
    }

    public static void setCurrent(short value)
    {
        Current = value;
    }
    public static int getTypeLcd()
    {
        return TypeLcd;
    }
    public static void sendRead()
    {
        Report report = new Report(CMD.DEV_LCD_CONTRAST, CMD.READ);
        Clear();
        Ble.send(report);
    }

    public static void sendWrite()
    {
        Report report = new Report(CMD.DEV_LCD_CONTRAST, CMD.WRITE);

        report.setWord(0, (short) Current);

        Ble.send(report);
    }
}
