package ru.carsys.dpm_555.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import androidx.constraintlayout.widget.ConstraintLayout;

import java.util.Arrays;
import java.util.List;

import ru.carsys.dpm_555.DataBase.CarBody;
import ru.carsys.dpm_555.DataBase.CarPart;
import ru.carsys.dpm_555.R;

public class CarPartListAdapter extends BaseAdapter {
    List<CarPart> listCarPart;
    private boolean[] selections;
    Context context;
    private final LayoutInflater inflater;

    public CarPartListAdapter(Context applicationContext, List<CarPart> ListCarPart)
    {
        context = applicationContext;
        inflater = LayoutInflater.from(applicationContext);
        listCarPart = ListCarPart;
        selections = new boolean[ListCarPart.size() + 1];
    }

    public void switchSelection(int position){
        Arrays.fill(selections, false);
        selections[position] = true;
        notifyDataSetChanged();
    }

    @Override
    public int getCount() {
        return listCarPart.size();
    }

    @Override
    public Object getItem(int position) {
        return listCarPart.get(position);
    }

    @Override
    public long getItemId(int position) {
        return listCarPart.get(position).getId();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        @SuppressLint("ViewHolder") View view = inflater.inflate(R.layout.car_part_item, null);
        TextView tView_CarPartName = view.findViewById(R.id.tView_CarPartName);
        ConstraintLayout itemLayout = view.findViewById(R.id.itemLayout);

        boolean isSelected = selections[position];
        tView_CarPartName.setText(listCarPart.get(position).getNameResString());
        if (isSelected)
        {
            if (itemLayout != null) {
                itemLayout.setBackground(context.getDrawable(R.drawable.rounded_select_items_ui));
            }
        }else {
            if (itemLayout != null) {
                itemLayout.setBackground(context.getDrawable(R.drawable.rounded_items_ui));
            }
        }
        return view;
    }
}
