package ru.carsys.dpm_555.ui;


import android.view.View;

import java.util.zip.Inflater;

import ru.carsys.dpm_555.DebugActivity;
import ru.carsys.dpm_555.R;

public class LogAdapter {
    private static String LogText = "";

    public static void AddLine(String pLine)
    {
        LogText += pLine + "\r\n";
    }
    public static String GetText()
    {
        return  LogText;
    }
    public static void Clear()
    {
        LogText = "";
    }
}
