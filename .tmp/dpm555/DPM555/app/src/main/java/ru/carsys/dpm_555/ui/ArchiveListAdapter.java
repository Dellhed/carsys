package ru.carsys.dpm_555.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.List;
import java.util.Objects;

import ru.carsys.dpm_555.DataBase.Brand;
import ru.carsys.dpm_555.DataBase.Model;
import ru.carsys.dpm_555.DataBase.Report;
import ru.carsys.dpm_555.R;

public class ArchiveListAdapter extends BaseAdapter {
    List<Report> list_report;

    private final LayoutInflater inflater;
    Context context;

    public ArchiveListAdapter(Context applicationContext, List<Report> ListReport)
    {
        context = applicationContext;
        inflater = (LayoutInflater.from(applicationContext));
        list_report = ListReport;
    }

    @Override
    public int getCount() {
        return list_report.size();
    }

    @Override
    public Object getItem(int position) {
        return list_report.get(position);
    }

    @Override
    public long getItemId(int position) {
        return list_report.get(position).getId();
    }

    @SuppressLint("SetTextI18n")
    @Override
    public View getView(int position, View convertView, ViewGroup parent)
    {
        View view = inflater.inflate(R.layout.archive_item, null);

        TextView tView_Name = view.findViewById(R.id.tView_Name);
        TextView tView_DateTime = view.findViewById(R.id.tView_DateTime);
        TextView tView_Brand = view.findViewById(R.id.tView_Brand);

        tView_Brand.setText(list_report.get(position).getBrandName() + " " + list_report.get(position).getModelName());

        if(!Objects.equals(list_report.get(position).getName(), ""))
        {
            tView_Name.setText(list_report.get(position).getName());
        }
        else
        {
            tView_Name.setText("No name");
        }

        tView_DateTime.setText(DateTime.RawToString(list_report.get(position).getDateTime()));
        return view;
    }
}
