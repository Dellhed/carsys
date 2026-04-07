package ru.carsys.dpm_555.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;
import java.util.Objects;

import ru.carsys.dpm_555.DataBase.Brand;
import ru.carsys.dpm_555.R;

public class BrandListAdapter extends BaseAdapter {
    List<Brand> Brand_List;
    private final LayoutInflater inflater;

    public BrandListAdapter(Context applicationContext, List<Brand> Brand_List)
    {
        this.Brand_List = Brand_List;
        inflater = (LayoutInflater.from(applicationContext));
    }

    @Override
    public int getCount() {
        return Brand_List.size();
    }

    @Override
    public Object getItem(int position) {
        return Brand_List.get(position);
    }

    @Override
    public long getItemId(int position) {
        return Brand_List.get(position).getId();
    }

    public View getView(int position, View convertView, ViewGroup parent)
    {
        View view = inflater.inflate(R.layout.brand_item, null);
        TextView tView_Name = view.findViewById(R.id.tView_Name);
        tView_Name.setText(Brand_List.get(position).getName());

        return view;
    }
}
