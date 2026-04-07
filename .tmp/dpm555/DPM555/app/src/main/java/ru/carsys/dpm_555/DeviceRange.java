package ru.carsys.dpm_555;

import android.util.Log;

import ru.carsys.dpm_555.ui.Ble;

public class DeviceRange {

    /**
     * Нет цвета
     */
    public static final char COLOR_N = 0x00;
    /**
     * Красный
     */
    public static final char COLOR_R = 0x01;
    /**
     * Зеленый
     */
    public static final char COLOR_G = 0x02;
    /**
     * Синий
     */
    public static final char COLOR_B = 0x03;
    /**
     * Желтый
     */
    public static final char COLOR_RG = 0x04;
    /**
     * Фиолетовый
     */
    public static final char COLOR_RB = 0x05;
    /**
     * Берюзовый
     */
    public static final char COLOR_GB = 0x06;

    /**
     * Берюзовый
     */
    public static final short COLOR_SOUND_MIN = 0x1000;
    /**
     * Берюзовый
     */
    public static final short COLOR_SOUND_MEDIUM = 0x2000;
    /**
     * Берюзовый
     */
    public static final short COLOR_SOUND_MAX = 0x4000;
    /**
     * Берюзовый
     */
    public static final char COLOR_ON = 0x80;

    private static final char COLOR_MIN = 0;
    private static final char COLOR_MEDIUM = 4;
    private static final char COLOR_MAX = 8;


    private static int ThresholdMax;
    private static int ThresholdMin;
    private static int ThresholdColor;
    private static int DefaultThresholdMax;
    private static int DefaultThresholdMin;
    private static int DefaultThresholdColor;

    private static boolean IsLoad = false;

    public static void Clear()
    {
        ThresholdMax = 0;
        ThresholdMin = 0;
        ThresholdColor = 0;
        DefaultThresholdMax = 0;
        DefaultThresholdMin = 0;
        DefaultThresholdColor = 0;
        IsLoad = false;
    }

    public static void Load(Report report)
    {
        ThresholdMax = report.getWord(0);
        ThresholdMin = report.getWord(1);
        ThresholdColor = report.getWord(2);
        DefaultThresholdMax = report.getWord(3);
        DefaultThresholdMin = report.getWord(4);
        DefaultThresholdColor = report.getWord(5);
        IsLoad = true;
    }

    public static boolean isLoad()
    {
        return IsLoad;
    }

    public static int getThresholdMax()
    {
        return ThresholdMax;
    }
    public static void setThresholdMax(int threshold_max)
    {
        ThresholdMax = threshold_max;
    }
    public static int getThresholdMin()
    {
        return ThresholdMin;
    }
    public static void setThresholdMin(int threshold_min)
    {
        ThresholdMin = threshold_min;
    }
    public static int getThresholdColor()
    {
        return ThresholdColor;
    }
    public static void setThresholdColor(int threshold_color)
    {
        ThresholdColor = (short) threshold_color;
    }

    public static int getDefaultThresholdMax()
    {
        return DefaultThresholdMax;
    }
    public static int getDefaultThresholdMin()
    {
        return DefaultThresholdMin;
    }
    public static int getDefaultThresholdColor()
    {
        return DefaultThresholdColor;
    }

    public static int getThresholdMinColor()
    {
        return (ThresholdColor >> COLOR_MIN) & 0x07;
    }
    public static void setThresholdMinColor(int color)
    {
        ThresholdColor &= ~(0x07 << COLOR_MIN);
        ThresholdColor |= (short)(color << COLOR_MIN);
    }
    public static int getThresholdMediumColor()
    {
        return (ThresholdColor >> COLOR_MEDIUM) & 0x07;
    }
    public static void setThresholdMediumColor(int color)
    {
        ThresholdColor &= ~(0x07 << COLOR_MEDIUM);
        ThresholdColor |= (short)(color << COLOR_MEDIUM);
    }
    public static int getThresholdMaxColor()
    {
        return (ThresholdColor >> COLOR_MAX) & 0x07;
    }
    public static void setThresholdMaxColor(int color)
    {
        ThresholdColor &= ~(0x07 << COLOR_MAX);
        ThresholdColor |= (short)(color << COLOR_MAX);
    }

    public static int getDefaultThresholdMinColor()
    {
            return (DefaultThresholdColor >> COLOR_MIN) & 0x07;
    }
    public static int getDefaultThresholdMediumColor()
    {
            return (DefaultThresholdColor >> COLOR_MEDIUM) & 0x07;
    }
    public static int getDefaultThresholdMaxColor()
    {
            return (DefaultThresholdColor >> COLOR_MAX) & 0x07;
    }

    public static boolean getThresholdMinSound()
    {
        return (DefaultThresholdColor & COLOR_SOUND_MIN) == COLOR_SOUND_MIN;
    }

    public static void setThresholdMinSound(boolean value)
    {
        if(value)
        {
            ThresholdColor |= COLOR_SOUND_MIN;
        }
        else
        {
            ThresholdColor &= ~COLOR_SOUND_MIN;
        }
    }

    public static boolean getThresholdMediumSound()
    {
        return (ThresholdColor & COLOR_SOUND_MEDIUM) == COLOR_SOUND_MEDIUM;
    }

    public static void setThresholdMediumSound(boolean value)
    {
        if(value)
        {
            ThresholdColor |= COLOR_SOUND_MEDIUM;
        }
        else
        {
            ThresholdColor &= ~COLOR_SOUND_MEDIUM;
        }
    }

    public static boolean getThresholdMaxSound()
    {
        return (ThresholdColor & COLOR_SOUND_MAX) == COLOR_SOUND_MAX;
    }

    public static void setThresholdMaxSound(boolean value)
    {
        if(value)
        {
            ThresholdColor |= COLOR_SOUND_MAX;
        }
        else
        {
            ThresholdColor &= ~COLOR_SOUND_MAX;
        }
    }

    public static boolean getThresholdColor_ON()
    {
        return ((ThresholdColor >> 8) & COLOR_ON) == COLOR_ON;
    }

    public static void setThresholdColor_ON(boolean value)
    {
        short bit = (short) (COLOR_ON << 8);
        if(value)
        {
            ThresholdColor |= bit;
        }
        else
        {
            ThresholdColor &= (short) ~bit;
        }
    }

    public static void setDefault()
    {
        ThresholdMax = DefaultThresholdMax;
        ThresholdMin = DefaultThresholdMin;
        ThresholdColor = DefaultThresholdColor;
    }

    public static boolean sendRead()
    {
        Report report = new Report(CMD.DEV_RANGES, CMD.READ);
        Clear();
        return Ble.send(report);
    }

    public static boolean sendWrite()
    {
        Report report = new Report(CMD.DEV_RANGES, CMD.WRITE);

        report.setWord(0, (short) ThresholdMax);
        report.setWord(1, (short) ThresholdMin);
        report.setWord(2, (short) ThresholdColor);
        report.setWord(3, (short) DefaultThresholdMax);
        report.setWord(4, (short) DefaultThresholdMin);
        report.setWord(5, (short) DefaultThresholdColor);

        return Ble.send(report);
    }
}
