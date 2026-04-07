package ru.carsys.dpm_555.ui;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.devs.vectorchildfinder.VectorChildFinder;
import com.devs.vectorchildfinder.VectorDrawableCompat;

import java.util.List;

import ru.carsys.dpm_555.DataBase.EasyMeasure;
import ru.carsys.dpm_555.DataBase.RangeLimits;
import ru.carsys.dpm_555.DataBase.Setting;
import ru.carsys.dpm_555.DeviceMeasure;
import ru.carsys.dpm_555.R;
import ru.carsys.dpm_555.ReportBLE;

public class MeasureListAdapter extends BaseAdapter {

    List<EasyMeasure> easy_measure_list;
    RangeLimits rangeLimits;
    private final LayoutInflater inflater;
    Context thisContext;

    public MeasureListAdapter(Context context, List<EasyMeasure> pEasyMeasureList)
    {
        thisContext = context;
        inflater = (LayoutInflater.from(thisContext));
        easy_measure_list = pEasyMeasureList;
        rangeLimits = new RangeLimits(thisContext);
    }

    @Override
    public int getCount() {
        return easy_measure_list.size();
    }

    @Override
    public Object getItem(int position) {
        return easy_measure_list.get(position);
    }

    @Override
    public long getItemId(int position) {
        return easy_measure_list.get(position).getId();
    }

    public void updateList(List<EasyMeasure> pEasyMeasureList) {
        this.easy_measure_list = pEasyMeasureList;
        notifyDataSetChanged();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent)
    {
        View view = inflater.inflate(R.layout.measure_list_item, null);
        TextView ID = view.findViewById(R.id.tView_ID);
        ImageView Indicator = view.findViewById(R.id.view_MinIndicator);
        TextView Value = view.findViewById(R.id.tView_Value);
        TextView Unit = view.findViewById(R.id.tView_Unit);
        TextView tView_DateTime = view.findViewById(R.id.tView_DateTime);
        TextView BaseMaterial = view.findViewById(R.id.tView_BaseMaterial);
        TextView ExtMaterial = view.findViewById(R.id.tView_ExtMaterial);



        RangeLimits rangeLimits = new RangeLimits(thisContext);
        RangeLimits range = rangeLimits.getRang(easy_measure_list.get(position).getValue());

        if(range != null)
        {
            if(easy_measure_list.get(position).getOffset() == 0)
            {
                VectorChildFinder indicator = new VectorChildFinder(thisContext, R.drawable.indicator, Indicator);
                VectorDrawableCompat.VFullPath item = indicator.findPathByName("this");
                item.setFillColor(Color.parseColor(range.getColor()));
            }
            else
            {
                //item.setFillColor(Color.WHITE);
                Indicator.setImageDrawable(thisContext.getDrawable(R.drawable.ic_indicator_offset));
            }
        }
        else
        {
            if(easy_measure_list.get(position).getOffset() == 0)
            {
                VectorChildFinder indicator = new VectorChildFinder(thisContext, R.drawable.indicator, Indicator);
                VectorDrawableCompat.VFullPath item = indicator.findPathByName("this");
                item.setFillColor(Color.WHITE);
            }
            else
            {
                //item.setFillColor(Color.WHITE);
                Indicator.setImageDrawable(thisContext.getDrawable(R.drawable.ic_indicator_offset));
            }
        }
        Indicator.invalidate();

        ID.setText("" + easy_measure_list.get(position).getNum());
        if(Setting.getUnitsOfMeasurementID() == 0)
        {
            Value.setText("" + (float)((float)easy_measure_list.get(position).getValue() / 1000.0f));
        }
        else
        {
            Value.setText("" + easy_measure_list.get(position).getValue());
        }

        Unit.setText(Setting.getUnitsOfMeasurementString());
        tView_DateTime.setText(DateTime.RawToString(easy_measure_list.get(position).getDateTime()));

        BaseMaterial.setText(easy_measure_list.get(position).getBaseMaterial());
        ExtMaterial.setText(easy_measure_list.get(position).getExtMaterial());
        if((easy_measure_list.get(position).getFlags() & DeviceMeasure.FLAG_PUTTY) == DeviceMeasure.FLAG_PUTTY)
        {
            ExtMaterial.setTextColor(Color.RED);
        }
        return view;
    }
}
