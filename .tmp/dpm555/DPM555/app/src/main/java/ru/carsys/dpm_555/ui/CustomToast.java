package ru.carsys.dpm_555.ui;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import ru.carsys.dpm_555.R;

public class CustomToast extends Toast {

    public CustomToast(Context context, String message, int text_color) {
        super(context);

        final View ToastLayout = LayoutInflater.from(context).inflate(R.layout.toast, null);
        TextView textView = ToastLayout.findViewById(R.id.txt_message);
        textView.setText(message);
        textView.setTextColor(text_color);
        setGravity(Gravity.TOP, 0, 250);
        setView(ToastLayout);
        setDuration(Toast.LENGTH_SHORT);
    }
}
