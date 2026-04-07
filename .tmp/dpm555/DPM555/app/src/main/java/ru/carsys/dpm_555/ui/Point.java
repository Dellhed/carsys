package ru.carsys.dpm_555.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import ru.carsys.dpm_555.CarPartViewActivity;
import ru.carsys.dpm_555.DataBase.CarPoint;
import ru.carsys.dpm_555.R;

public class Point {
    public TextView tView_Num;
    public CarPoint Data;
    public boolean Action;
    public View Ui;
    public ImageView iView_Point;

    public Point(Context context, int num)
    {
        Ui = LayoutInflater.from(context).inflate(R.layout.point_ui, null);
        iView_Point = Ui.findViewById(R.id.iView_Point);
        tView_Num = Ui.findViewById(R.id.tView_Num);
        tView_Num.setText("" + num);

        Data = new CarPoint(context);
        Action = false;
    }


    public int getId()
    {
        return Integer.parseInt(tView_Num.getText().toString());
    }
}
