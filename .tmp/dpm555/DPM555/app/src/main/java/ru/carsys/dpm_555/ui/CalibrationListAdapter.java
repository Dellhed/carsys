package ru.carsys.dpm_555.ui;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import ru.carsys.dpm_555.R;

public class CalibrationListAdapter  extends BaseAdapter {
    int[] value_list;
    int[] display_list;
    String unit;

    private final LayoutInflater inflater;

    public CalibrationListAdapter(Context applicationContext,
                                  int[] ValueList,
                                  int[] DisplayList,
                                  String Unit
    )
    {
        inflater = (LayoutInflater.from(applicationContext));

        value_list = ValueList;
        display_list = DisplayList;
        unit = Unit;
    }

    @Override
    public int getCount() {
        return value_list.length;
    }

    @Override
    public Object getItem(int position) {
        return null;
    }

    @Override
    public long getItemId(int position) {
        return 0;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent)
    {
        View view = inflater.inflate(R.layout.calibration_item, null);

        TextView ID = (TextView)view.findViewById(R.id.tView_ID);
        TextView CurrentValue = (TextView)view.findViewById(R.id.tView_CurrentValue);
        TextView CurrentUnits = (TextView)view.findViewById(R.id.tView_CurrentUnits);

        TextView CalibrationValue = (TextView)view.findViewById(R.id.tView_CalibrationValue);
        TextView CalibrationUnits = (TextView)view.findViewById(R.id.tView_CalibrationUnits);

        ID.setText("" + (position + 1));
        if(value_list[position] < 0)
        {
            CurrentValue.setText("---");
        }
        else
        {
            CurrentValue.setText("" + value_list[position]);
        }

        CurrentUnits.setText(unit);

        if(display_list[position] < 0)
        {
            CalibrationValue.setText("---");
        }
        else
        {
            CalibrationValue.setText("" + display_list[position]);
        }

        CalibrationUnits.setText(unit);

        return view;
    }
}
