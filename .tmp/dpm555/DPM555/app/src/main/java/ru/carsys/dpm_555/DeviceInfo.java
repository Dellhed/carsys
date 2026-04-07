package ru.carsys.dpm_555;

import android.util.Log;

import ru.carsys.dpm_555.ui.Ble;

public class DeviceInfo {
    private static String TAG = "DeviceInfo";
    private static int SoftwareVersion;
    private static int DateProduced;
    private static int DeviceNumber;
    private static int MaxMeasureThick;
    private static int LowBatteryThreshold;
    private static int BatteryResult;

    private static boolean IsLoad = false;

    public static void Clear()
    {
        SoftwareVersion = 0;
        DateProduced = 0;
        DeviceNumber = 0;
        MaxMeasureThick = 0;
        LowBatteryThreshold = 0;
        BatteryResult = 0;
        IsLoad = false;
    }

    public static void Load(Report report)
    {
        SoftwareVersion = report.getWord(0);
        DateProduced = report.getWord(1);
        DeviceNumber = report.getWord(2);
        MaxMeasureThick = report.getWord(3);
        LowBatteryThreshold = report.getWord(4);
        BatteryResult = report.getWord(5);
        IsLoad = true;
    }

    public static boolean isLoad()
    {
        return IsLoad;
    }

    public static int getSoftwareVersion()
    {
        return SoftwareVersion;
    }

    public static int getDateProduced()
    {
        return DateProduced;
    }

    public static int getDeviceNumber()
    {
        return DeviceNumber;
    }

    public static int getMaxMeasureThick()
    {
        return MaxMeasureThick;
    }

    public static int getLowBatteryThreshold()
    {
        return LowBatteryThreshold;
    }

    public static int getBatteryResult()
    {
        return BatteryResult;
    }

    public static void sendRead()
    {
        Report report = new Report(CMD.DEV_INFO, CMD.READ);
        //Clear();
        Ble.send(report);
    }

    public static String getSn()
    {
        return String.format("%04X", (DeviceInfo.getSoftwareVersion() & 0xFFFF)) + String.format("%04X", (DeviceInfo.getDateProduced() & 0xFFFF));
    }

    public static int getNameResId()
    {
        if(DebugActivity.DEBUG)
        {
            Log.i(TAG, " . Software ver: " + String.format("%04X", (DeviceInfo.getSoftwareVersion() >> 8 & 0xFF)));
        }

        if((DeviceInfo.getSoftwareVersion() >> 8 & 0xFF) == 0x1F)
        {
            return R.string.CarSysAvtopodbor;
        }
        else if((DeviceInfo.getSoftwareVersion() >> 8 & 0xFF) == 0x2F)
        {
            return R.string.CarSysAvtoexpert;
        }
        return 0;
    }
}
