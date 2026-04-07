package ru.carsys.dpm_555.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ScaleDrawable;
import android.graphics.drawable.VectorDrawable;
import android.media.Image;
import android.util.Log;
import android.view.Gravity;
import android.widget.ImageView;
import android.widget.Switch;

import androidx.core.graphics.drawable.DrawableCompat;

import com.devs.vectorchildfinder.VectorChildFinder;
import com.devs.vectorchildfinder.VectorDrawableCompat;

import ru.carsys.dpm_555.R;

public class ImageTools {

    public static Drawable setTint(Drawable d, String color) {
        Drawable wrappedDrawable = DrawableCompat.wrap(d);
        DrawableCompat.setTint(wrappedDrawable, Color.parseColor(color));
        return wrappedDrawable;
    }
    public static Drawable setTint(Drawable d, int color) {
        Drawable wrappedDrawable = DrawableCompat.wrap(d);
        DrawableCompat.setTint(wrappedDrawable, color);
        return wrappedDrawable;
    }

    public static void inverseColors(Bitmap bitmap) {

        for (int i = 0; i < bitmap.getWidth(); i++) {
            for (int j = 0; j < bitmap.getHeight(); j++) {
                bitmap.setPixel(i, j, bitmap.getPixel(i, j) ^ 0x00ffffff);
            }
        }
    }


    public static Bitmap getBitmap(Drawable drawable) {
        Canvas canvas = new Canvas();
        Bitmap bitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        canvas.setBitmap(bitmap);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        drawable.draw(canvas);

        return bitmap;
    }

    public static Bitmap getBitmap(Context Context, int drawableRes) {
        @SuppressLint("UseCompatLoadingForDrawables") Drawable drawable = Context.getDrawable(drawableRes);
        Canvas canvas = new Canvas();
        Bitmap bitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        canvas.setBitmap(bitmap);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        drawable.draw(canvas);

        return bitmap;
    }

    public static void setSwitchColor(Switch pSwitch)
    {
        if(pSwitch.isChecked())
        {
            pSwitch.getThumbDrawable().setColorFilter(Color.rgb(0,255,0), PorterDuff.Mode.MULTIPLY);
        }
        else
        {
            pSwitch.getThumbDrawable().setColorFilter(Color.rgb(150,150,150), PorterDuff.Mode.MULTIPLY);
        }
    }

    public static void setColor(Context context, ImageView image_view, int vectorRes, int color, String name)
    {
        VectorChildFinder indicator = new VectorChildFinder(context, vectorRes, image_view);
        VectorDrawableCompat.VFullPath vector = indicator.findPathByName(name);
        vector.setFillColor(color);
        image_view.invalidate();
    }

    public static Bitmap scaleBitmap(Bitmap bitmap, int Width)
    {
        float RkBitmap = (float) bitmap.getHeight() / (float) bitmap.getWidth();
        int Height = (int)((float)Width * RkBitmap);

        return Bitmap.createScaledBitmap(bitmap, Width, Height,false);
    }

    public static void animate(ImageView image_view, float scale)
    {
        image_view.animate().scaleY(scale).setDuration(300).start();
        image_view.animate().scaleX(scale).setDuration(300).start();
    }
}
