package ru.carsys.dpm_555.ui;

import android.content.Context;
import android.graphics.Color;
import android.util.DisplayMetrics;

import ru.carsys.dpm_555.ReportBLE;

public class Convert {
    public static float DpToPixel(Context context, float dp) {
        return dp * ((float) context.getResources().getDisplayMetrics().densityDpi / DisplayMetrics.DENSITY_DEFAULT);
    }

    public static float PixelsToDp(Context context, float px) {
        return px / ((float) context.getResources().getDisplayMetrics().densityDpi / DisplayMetrics.DENSITY_DEFAULT);
    }

}
