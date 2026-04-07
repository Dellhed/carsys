package ru.carsys.dpm_555.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.io.File;
import java.util.List;
import java.util.Objects;

import cn.wch.ch9140lib.utils.LogUtil;
import ru.carsys.dpm_555.DataBase.Brand;
import ru.carsys.dpm_555.DataBase.Company;
import ru.carsys.dpm_555.DataBase.Expert;
import ru.carsys.dpm_555.MainActivity;
import ru.carsys.dpm_555.R;

public class CompanyListAdapter extends BaseAdapter {
    List<Company> Company_List;
    private final LayoutInflater inflater;

    public CompanyListAdapter(Context applicationContext, List<Company> Company_List)
    {
        this.Company_List = Company_List;
        inflater = (LayoutInflater.from(applicationContext));
    }

    @Override
    public int getCount() {
        return Company_List.size();
    }

    @Override
    public Object getItem(int position) {
        return Company_List.get(position);
    }

    @Override
    public long getItemId(int position) {
        return Company_List.get(position).getId();
    }

    @SuppressLint("SetTextI18n")
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        @SuppressLint("ViewHolder") View view = inflater.inflate(R.layout.company_item, null);

        ImageView iView_Logo = view.findViewById(R.id.iView_Logo);
        TextView tView_Name = view.findViewById(R.id.tView_Name);

        if(!Objects.equals(Company_List.get(position).getLogoUrl(), ""))
        {
            File destination = new File(Company_List.get(position).getLogoUrl());
            iView_Logo.setImageURI(Uri.fromFile(destination));
        }
        tView_Name.setText(Company_List.get(position).getName());
        return view;
    }
}
