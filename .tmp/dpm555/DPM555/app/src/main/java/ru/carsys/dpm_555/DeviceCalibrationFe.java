package ru.carsys.dpm_555;

import android.util.Log;

import ru.carsys.dpm_555.ui.Ble;

public class DeviceCalibrationFe {
    private static final String TAG = "DeviceCalibrationFe";

    public static final int PACK_1 = 0x01;
    public static final int PACK_2 = 0x02;
    public static final int PACK_3 = 0x11;
    public static final int PACK_4 = 0x12;

    private static int[] Value = new int[10];
    private static int[] Display = new int[10];

    private static int IsLoad = 0;

    public static void Clear()
    {
        Value = new int[10];
        Display = new int[10];

        IsLoad = 0;
    }

    public static void Load(Report report)
    {
        if(report.getWord(5) == PACK_1)
        {
            Value[0] = report.getWord(0);
            Value[1] = report.getWord(1);
            Value[2] = report.getWord(2);
            Value[3] = report.getWord(3);
            Value[4] = report.getWord(4);

            IsLoad = 1;
        }
        else if(report.getWord(5) == PACK_2)
        {
            Value[5] = report.getWord(0);
            Value[6] = report.getWord(1);
            Value[7] = report.getWord(2);
            Value[8] = report.getWord(3);
            Value[9] = report.getWord(4);

            IsLoad = 2;
        }
        else if(report.getWord(5) == PACK_3)
        {
            Display[0] = report.getWord(0);
            Display[1] = report.getWord(1);
            Display[2] = report.getWord(2);
            Display[3] = report.getWord(3);
            Display[4] = report.getWord(4);

            IsLoad = 3;
        }
        else if(report.getWord(5) == PACK_4)
        {
            Display[5] = report.getWord(0);
            Display[6] = report.getWord(1);
            Display[7] = report.getWord(2);
            Display[8] = report.getWord(3);
            Display[9] = report.getWord(4);

            IsLoad = 4;
        }
    }

    public static int isLoad()
    {
        return IsLoad;
    }

    public static void setValue(int index,int value)
    {
        Value[index] = value;
    }

    public static int getValue(int index)
    {
        return Value[index];
    }

    public static void setDisplay(int index,int value)
    {
        Display[index] = value;
    }

    public static int getDisplay(int index)
    {
        return Display[index];
    }

    public static void sendRead(int PackIndex)
    {
        Report report = new Report(CMD.DEV_FE_CAL, CMD.READ);
        report.setWord(5, (short) PackIndex);
        Ble.send(report);
    }

    public static void sendWrite(int PackIndex)
    {
        Report report = new Report(CMD.DEV_FE_CAL, CMD.WRITE);
        /*if(PackIndex == PACK_1)
        {
            report.setWord(0, (short) Value[0]);
            report.setWord(1, (short) Value[1]);
            report.setWord(2, (short) Value[2]);
            report.setWord(3, (short) Value[3]);
            report.setWord(4, (short) Value[4]);
        }
        else if(PackIndex == PACK_2)
        {
            report.setWord(0, (short) Value[5]);
            report.setWord(1, (short) Value[6]);
            report.setWord(2, (short) Value[7]);
            report.setWord(3, (short) Value[8]);
            report.setWord(4, (short) Value[9]);
        }
        else if(PackIndex == PACK_3)
        {
            report.setWord(0, (short) Display[0]);
            report.setWord(1, (short) Display[1]);
            report.setWord(2, (short) Display[2]);
            report.setWord(3, (short) Display[3]);
            report.setWord(4, (short) Display[4]);
        }
        else if(PackIndex == PACK_4)
        {
            report.setWord(0, (short) Display[5]);
            report.setWord(1, (short) Display[6]);
            report.setWord(2, (short) Display[7]);
            report.setWord(3, (short) Display[8]);
            report.setWord(4, (short) Display[9]);
        }*/
        report.setWord(5, (short) PackIndex);
        Ble.send(report);
    }
}
