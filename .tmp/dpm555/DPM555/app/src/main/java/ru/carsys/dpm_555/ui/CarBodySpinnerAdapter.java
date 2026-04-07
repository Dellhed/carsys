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

public class CarBodySpinnerAdapter extends BaseAdapter {
    List<CarBody> ListCarBody;
    private final LayoutInflater inflater;

    public CarBodySpinnerAdapter(Context applicationContext, List<CarBody> CarBody_List)
    {
        this.ListCarBody = CarBody_List;
        inflater = (LayoutInflater.from(applicationContext));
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

    public View getView(int position, View convertView, ViewGroup parent)
    {
        View view = inflater.inflate(R.layout.spinner_item, null);

        @SuppressLint({"MissingInflatedId", "LocalSuppress"}) TextView tView_Name = view.findViewById(R.id.tView_Name);
        tView_Name.setText(this.ListCarBody.get(position).getNameResString());
        return view;
    }
}
