package ru.carsys.dpm_555;

import android.graphics.Color;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.widget.ImageView;

import com.devs.vectorchildfinder.VectorDrawableCompat;

public class ToggleItem {

    private static final String TAG = "ToggleItem";
    private static ImageView image_view;
    private static VectorDrawableCompat.VFullPath toggle_vector;
    private static VectorDrawableCompat.VFullPath hide_vector;

    private static Handler custom_handler;

    private static boolean color_direct = true;

    public static boolean IsRun = false;

    private static int stock_toggle_vector_color;
    private static int stock_hide_vector_color;

    private static int  alfa_color;

    private static long Milliseconds;

    public static void ToggleItemInit(ImageView imageView, VectorDrawableCompat.VFullPath ToggleVector, VectorDrawableCompat.VFullPath HideVector)
    {
        image_view = imageView;

        if(ToggleVector == null)
        {
            return;
        }

        toggle_vector = ToggleVector;
        stock_toggle_vector_color = toggle_vector.getStrokeColor();

        if(HideVector != null)
        {
            hide_vector = HideVector;
            stock_hide_vector_color = hide_vector.getStrokeColor();
            hide_vector.setStrokeColor(Color.argb(0, 0, 0, 0));
            image_view.invalidate();
        }

        alfa_color = 0;
    }

    public static void Start(long milliseconds)
    {
        Milliseconds = milliseconds;
        custom_handler = new Handler();
        IsRun = true;
        if (hide_vector != null)
        {
            hide_vector.setStrokeColor(Color.argb(0, 0, 0, 0));
            image_view.invalidate();
        }
        custom_handler.postDelayed(updateTimerThread, Milliseconds);
    }

    public static void Stop(boolean ShowHideVector)
    {
        if (hide_vector != null && ShowHideVector)
        {
            hide_vector.setStrokeColor(stock_hide_vector_color);
            hide_vector = null;
            image_view.invalidate();
        }
        IsRun = false;
    }

    private static final Runnable updateTimerThread = new Runnable() {

        public void run() {
            toggle_vector.setStrokeColor(Color.argb(alfa_color, 0, 255, 0));
            toggle_vector.setStrokeWidth(5);
            image_view.invalidate();
            if(color_direct)
            {
                alfa_color += 15;
                if(alfa_color >= 180)
                {
                    alfa_color = 180;
                    color_direct = false;
                }
            }
            else
            {
                alfa_color -= 15;
                if(alfa_color <= 0)
                {
                    alfa_color = 0;
                    color_direct = true;
                }
            }

            if(IsRun)
            {
                custom_handler.postDelayed(this, Milliseconds);
            }
            else {
                toggle_vector.setStrokeWidth(1);
                toggle_vector.setStrokeColor(stock_toggle_vector_color);

                image_view.invalidate();
            }
        }

    };
}
