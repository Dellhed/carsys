package ru.carsys.dpm_555;

import android.util.Log;

import ru.carsys.dpm_555.ui.Ble;

public class GalvanizationDetector {
    /**
     * Enabled detector
     */
    public static final char ENABLED = 0x01;
    /**
     * Enabled func
     */
    public static final char ENABLED_FUNC = 0x02;
    /**
     * Направление
     */
    public static final char DIR = 0x04;

    private static int Current;
    private static int Max;
    private static int Min;
    private static int Default;
    private static int Div;
    private static boolean Enabled;
    private static boolean EnabledFunc;
    private static boolean Inversion;


    private static boolean IsLoad = false;

    public static void Clear()
    {
        Current = 0;
        Max = 0;
        Min = 0;
        Default = 0;
        Div = 0;
        Enabled = false;
        EnabledFunc = false;
        Inversion = false;

        IsLoad = false;
    }

    public static void Load(Report report)
    {
        Current = report.getWord(0);
        Max = report.getWord(1);
        Min = report.getWord(2);
        Default = report.getWord(3);
        Div = report.getWord(4);
        Enabled = (report.getWord(5) & ENABLED) == ENABLED;
        EnabledFunc = (report.getWord(5) & ENABLED_FUNC) == ENABLED_FUNC;
        Inversion = (report.getWord(5) & DIR) == DIR;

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

    public static int getDiv()
    {
        return Div;
    }

    public static boolean getEnabled()
    {
        return Enabled;
    }

    public static boolean getEnabledFunc()
    {
        return EnabledFunc;
    }

    public static boolean getInversion()
    {
        return Inversion;
    }

    public static void sendRead()
    {
        Report report = new Report(CMD.GALVANIZED_DETECTOR, CMD.READ);
        Clear();
        Ble.send(report);
    }

    public static void sendWrite()
    {
        Report report = new Report(CMD.GALVANIZED_DETECTOR, CMD.WRITE);

        report.setWord(0, (short) Current);

        Ble.send(report);
    }
}
