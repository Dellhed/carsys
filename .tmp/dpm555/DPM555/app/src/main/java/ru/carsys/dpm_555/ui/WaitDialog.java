package ru.carsys.dpm_555.ui;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;

import ru.carsys.dpm_555.MainActivity;
import ru.carsys.dpm_555.R;

public class WaitDialog {
    private static AlertDialog dialog;

    private static boolean Visible = false;

    @SuppressLint("InflateParams")
    public static void Start(Context context, String title) {

        final AlertDialog.Builder builder = new AlertDialog.Builder(context, R.style.CustomAlertDialog);

        final View view = LayoutInflater.from(context).inflate(R.layout.wait_dialog, null);
        TextView tView_Title = view.findViewById(R.id.tView_Title);
        tView_Title.setText(title);

        builder.setView(view);
        builder.setCancelable(false);

        dialog = builder.create();
        dialog.show();
        Visible = true;
    }

    // dismiss method
    public static void Stop() {
        Visible = false;
        dialog.dismiss();
    }

    public static boolean isVisible()
    {
        return Visible;
    }
}
