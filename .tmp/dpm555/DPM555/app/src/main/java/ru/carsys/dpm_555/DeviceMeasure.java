package ru.carsys.dpm_555;

public class DeviceMeasure {
    public static final char FLAG_FQ_NFE = 0x01;
    public static final char FLAG_AM_FE = 0x02;
    public static final char FLAG_PUTTY = 0x04;
    public static final char FLAG_ZN = 0x08;

    private static int RawValue;
    private static int Value;
    private static int ThresholdMin;
    private static int ThresholdMax;
    private static int Flags;
    private static int Offset;

    private static boolean IsLoad = false;

    public static void Clear()
    {
        RawValue = 0;
        Value = 0;
        ThresholdMin = 0;
        ThresholdMax = 0;
        Flags = 0;
        Offset = 0;

        IsLoad = false;
    }

    public static void Load(Report report)
    {
        RawValue = report.getWord(0);
        Value = report.getWord(1);
        ThresholdMin = report.getWord(2);
        ThresholdMax = report.getWord(3);
        Flags = report.getWord(4) & 0x0F;
        Offset = report.getWord(5);

        IsLoad = true;
    }

    public static boolean isLoad()
    {
        return IsLoad;
    }

    public static int getRawValue()
    {
        return RawValue;
    }

    public static int getValue()
    {
        if(Offset == 0)
        {
            if(Value < 5)
            {
                Value = 0;
            }
        }
        else
        {
            Value -= Offset;
        }
        return Value;
    }

    public static int getThresholdMin()
    {
        return ThresholdMin;
    }

    public static int getThresholdMax()
    {
        return ThresholdMax;
    }

    public static int getFlags()
    {
        return Flags;
    }

    public static int getOffset()
    {
        return Offset;
    }


}
