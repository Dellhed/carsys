package ru.carsys.dpm_555;

import android.content.Context;

public class Status {

    public static final char FLAG_UNIT_MKM = 0x00;
    public static final char FLAG_UNIT_MIL = 0x01;
    public static final char FLAG_UNIT_MM = 0x02;


    public static final int CONTINUES_MODE = 0x40;
    public static final int TURBO_MODE = 0x80;
    public static final int MODE_A = 0x00;
    public static final int MODE_F = 0x04;
    public static final int MODE_N = 0x08;

    private static int status;
    private static boolean IsLoad = false;

    public static void Clear()
    {
        status = 0;

        IsLoad = false;
    }

    public static void Load(Report report)
    {
        status = report.getStatus();
        IsLoad = true;
    }

    public static boolean isLoad()
    {
        return IsLoad;
    }
    public static String getUnitString(Context context)
    {
        if(getStatusFlag(FLAG_UNIT_MKM))
        {
            return  context.getResources().getString(R.string.UnitMKM);
        }
        else if(getStatusFlag(FLAG_UNIT_MM))
        {
            return context.getResources().getString(R.string.UnitMM);
        }
        return null;
    }

    public static int getUnit()
    {
        return status & 0x03;
    }

    private static boolean getStatusFlag(int Flag)
    {
        return ((status & Flag) == Flag);
    }

    public static int getMode()
    {
        return status & 0x3C;
    }

    public static int getContinuesMode()
    {
        return status & 0x40;
    }

    public static int getTurbo()
    {
        return status & 0x80;
    }

    public static void setStatus(char Status)
    {
        status = Status;
    }
}
