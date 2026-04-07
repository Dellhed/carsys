package ru.carsys.dpm_555;

import android.util.Log;

import ru.carsys.dpm_555.ui.Ble;

public class DeviceSetting {

    private static int SensZnDetector;
    private static int SensPuttyDetector;
    private static int LcdContrast;
    private static int Min;
    private static int Max;
    private static int Color;

    private static boolean IsLoad = false;

    public static void Clear()
    {
        SensZnDetector = 0;
        SensPuttyDetector = 0;
        LcdContrast = 0;
        Min = 0;
        Max = 0;
        Color = 0;
        IsLoad = false;
    }

    public static void Load(Report report)
    {
        SensZnDetector = report.getWord(0);
        SensPuttyDetector = report.getWord(1);
        LcdContrast = report.getWord(2);
        Min = report.getWord(3);
        Max = report.getWord(4);
        Color = report.getWord(5);
        IsLoad = true;
    }

    public static boolean isLoad()
    {
        return IsLoad;
    }

    public static int getSensZnDetector()
    {
        return SensZnDetector;
    }
    public static int getSensPuttyDetector()
    {
        return SensPuttyDetector;
    }
    public static int getLcdContrast()
    {
        return LcdContrast;
    }
    public static int getMin()
    {
        return Min;
    }

    public static int getMax()
    {
        return Max;
    }

    public static int getColor()
    {
        return Color;
    }

    public static void sendRead()
    {
        Report report = new Report(CMD.DEV_SETTINGS, CMD.READ);
        Clear();
        Ble.send(report);
    }
}
