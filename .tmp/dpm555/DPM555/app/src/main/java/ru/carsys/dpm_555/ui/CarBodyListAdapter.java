package ru.carsys.dpm_555.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.List;

import ru.carsys.dpm_555.DataBase.CarBody;
import ru.carsys.dpm_555.R;

public class CarBodyListAdapter extends BaseAdapter {
    List<CarBody> ListCarBody;
    private final LayoutInflater inflater;

    public CarBodyListAdapter(Context applicationContext, List<CarBody> ListCarBody)
    {
        this.inflater = (LayoutInflater.from(applicationContext));
        this.ListCarBody = ListCarBody;
    }

    @Override
    public int getCount() {
        return ListCarBody.size();
    }

    @Override
    public Object getItem(int position) {
        return ListCarBody.get(position);
    }

    @Override
    public long getItemId(int position) {
        return ListCarBody.get(position).getId();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        @SuppressLint("ViewHolder") View view = inflater.inflate(R.layout.car_body_item, null);

        TextView tView_CarBodyName = (TextView)view.findViewById(R.id.tView_CarBodyName);
        tView_CarBodyName.setText(this.ListCarBody.get(position).getNameResString());
        return view;
    }
}
