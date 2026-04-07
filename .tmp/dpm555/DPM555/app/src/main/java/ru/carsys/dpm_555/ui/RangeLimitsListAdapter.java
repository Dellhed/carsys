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

import java.util.List;

import ru.carsys.dpm_555.DataBase.RangeLimits;
import ru.carsys.dpm_555.DataBase.Setting;
import ru.carsys.dpm_555.R;

public class RangeLimitsListAdapter extends BaseAdapter
{
    List<RangeLimits> list_range_limits;

    private final LayoutInflater inflater;
    private Context context;

    public RangeLimitsListAdapter(Context applicationContext, List<RangeLimits> ListRangeLimits)
    {
        context = applicationContext;
        inflater = LayoutInflater.from(applicationContext);
        list_range_limits = ListRangeLimits;
    }

    @Override
    public int getCount() {
        return list_range_limits.size();
    }

    @Override
    public Object getItem(int position) {
        return list_range_limits.get(position);
    }

    @Override
    public long getItemId(int position) {
        return list_range_limits.get(position).getId();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent)
    {
        View view = inflater.inflate(R.layout.range_limits_list_item, null);

        ImageView view_MinIndicator = view.findViewById(R.id.view_MinIndicator);
        TextView tView_RangeLimitsMin = view.findViewById(R.id.tView_RangeLimitsMin);
        TextView tView_RangeLimitsMax = view.findViewById(R.id.tView_RangeLimitsMax);
        TextView tView_Units = view.findViewById(R.id.tView_Units);
        TextView tView_Info = view.findViewById(R.id.tView_Info);

        view_MinIndicator.setBackground(ImageTools.setTint(context.getDrawable(R.drawable.rounded_indicator_ui), list_range_limits.get(position).getColor()));
        if(Setting.getUnitsOfMeasurementID() == 0)
        {
            tView_RangeLimitsMin.setText(String.format("%.3f", (list_range_limits.get(position).getMin() / 1000.0f)));
            tView_RangeLimitsMax.setText(String.format("%.3f", (list_range_limits.get(position).getMax() / 1000.0f)));
        }
        else
        {
            tView_RangeLimitsMin.setText(String.valueOf(list_range_limits.get(position).getMin()));
            tView_RangeLimitsMax.setText(String.valueOf(list_range_limits.get(position).getMax()));
        }
        tView_Units.setText(Setting.getUnitsOfMeasurementString());

        tView_Info.setText(list_range_limits.get(position).getComment());
        if(list_range_limits.get(position).getEnabled() == 0)
        {
            View view_background = view.findViewById(R.id.view_background);
            view_background.setDrawingCacheEnabled(true);
            if(Setting.getThemesId() == 1)
            {
                String NColor = "#AA000000";
                view_background.setBackgroundColor(Color.parseColor(NColor));
            }
            else
            {
                String LColor = "#AAFFFFFF";
                view_background.setBackgroundColor(Color.parseColor(LColor));
            }
        }
        return view;
    }
}
