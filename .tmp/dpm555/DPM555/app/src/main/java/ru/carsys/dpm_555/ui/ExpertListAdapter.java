package ru.carsys.dpm_555.ui;

import static androidx.core.app.ActivityCompat.startActivityForResult;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import java.io.File;
import java.util.List;
import java.util.Objects;

import cn.wch.ch9140lib.utils.LogUtil;
import ru.carsys.dpm_555.CompanyViewActivity;
import ru.carsys.dpm_555.DataBase.Company;
import ru.carsys.dpm_555.DataBase.Expert;
import ru.carsys.dpm_555.ExpertEditActivity;
import ru.carsys.dpm_555.R;
import ru.carsys.dpm_555.SettingCompanyActivity;

public class ExpertListAdapter extends BaseAdapter {
    List<Expert> Expert_List;
    private final LayoutInflater inflater;
    private Context context;
    public ExpertListAdapter(Context applicationContext, List<Expert> Expert_List)
    {
        context = applicationContext;
        this.Expert_List = Expert_List;
        inflater = (LayoutInflater.from(applicationContext));
    }
    @Override
    public int getCount() {
        return Expert_List.size();
    }

    @Override
    public Object getItem(int position) {
        return Expert_List.get(position);
    }

    @Override
    public long getItemId(int position) {
        return Expert_List.get(position).getId();
    }

    @SuppressLint("SetTextI18n")
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View view = inflater.inflate(R.layout.expert_item, null);

        ImageView iView_Avatar = view.findViewById(R.id.iView_Avatar);
        TextView tView_Name = view.findViewById(R.id.tView_Name);
        TextView tView_Position = view.findViewById(R.id.tView_Position);

        if (Expert_List.get(position).getAvatarUrl() == null || Expert_List.get(position).getAvatarUrl().isEmpty())
        {
            iView_Avatar.setImageDrawable(context.getResources().getDrawable(R.drawable.ic_expert));
        }
        else
        {
            File destination = new File(Expert_List.get(position).getAvatarUrl());
            iView_Avatar.setImageURI(Uri.fromFile(destination));
        }

        tView_Name.setText(Expert_List.get(position).getName());
        tView_Position.setText(Expert_List.get(position).getPosition());
        return view;
    }
}
