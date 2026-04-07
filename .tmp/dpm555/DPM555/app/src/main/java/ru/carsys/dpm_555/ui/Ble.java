package ru.carsys.dpm_555.ui;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.MotionEvent;

import cn.wch.ch9140lib.CH9140BluetoothManager;
import cn.wch.ch9140lib.exception.CH9140LibException;
import ru.carsys.dpm_555.DataBase.Setting;
import ru.carsys.dpm_555.DebugActivity;
import ru.carsys.dpm_555.MainActivity;
import ru.carsys.dpm_555.Report;
import ru.carsys.dpm_555.ReportBLE;

public class Ble {

    private static String TAG = "Ble";
    private static final Handler handler = new Handler(Looper.getMainLooper());

    private static boolean HW_Connected = false;
    private static boolean SW_Connected = false;

    public static boolean send(Report report)
    {
        if(!HW_Connected)
        {
            if(DebugActivity.DEBUG)
            {
                Log.i(TAG, " . No Connected: ");
            }
            return false;
        }
        if(DebugActivity.DEBUG)
        {
            Log.i(TAG, " . writeCMD: " + String.format("0x%02X", (0xFF & report.getCommand())));
        }

        handler.post(new Runnable()
        {
            @Override
            public void run()
            {
                int status = CH9140BluetoothManager.getInstance().write(report.ToByteArray(), report.getLen());
                //Log.i(TAG, " . write status: " + status + ", mac: " + Setting.getBleMac());
                if(status == 0)
                {
                    setConnected(false);
                    try {
                        CH9140BluetoothManager.getInstance().closeDevice(Setting.getBleMac(), false);
                    } catch (CH9140LibException e) {
                        Log.i(TAG, " . closeDevice: " + e.getMessage());
                    }
                }
            }
        });
        return true;
    }
    public static void setConnected(boolean connected)
    {
        SW_Connected = connected;
        HW_Connected = connected;
    }

    public static boolean isConnected()
    {

        return SW_Connected && HW_Connected;
    }

    public static void setHW_Connected(boolean connected)
    {
        HW_Connected = connected;
    }

    public static boolean isHW_Connected()
    {
        return HW_Connected;
    }
    public static void setSW_Connected(boolean connected)
    {
        SW_Connected = connected;
    }

    public static boolean isSW_Connected()
    {
        return SW_Connected;
    }
}
