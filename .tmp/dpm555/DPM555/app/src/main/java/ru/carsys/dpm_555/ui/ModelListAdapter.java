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
import ru.carsys.dpm_555.DataBase.CarBody;
import ru.carsys.dpm_555.DataBase.Model;
import ru.carsys.dpm_555.R;

public class ModelListAdapter extends BaseAdapter {
    Brand brand;
    CarBody carBody;
    List<Model> ListModel;

    boolean car_body_visible = false;

    private final LayoutInflater inflater;
    Context context;

    public ModelListAdapter(Context applicationContext, List<Model> ListModel, boolean CarBodyVisible)
    {
        context = applicationContext;
        brand = new Brand(context);
        carBody = new CarBody(context);

        this.ListModel = ListModel;
        car_body_visible = CarBodyVisible;

        inflater = (LayoutInflater.from(context));
    }

    @Override
    public int getCount() {
        return ListModel.size();
    }

    @Override
    public Object getItem(int position) {
        return ListModel.get(position);
    }

    @Override
    public long getItemId(int position) {
        return ListModel.get(position).getId();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent)
    {
        View view = inflater.inflate(R.layout.model_item, null);

        TextView tView_Name = view.findViewById(R.id.tView_Name);
        TextView tView_CarBody = view.findViewById(R.id.tView_CarBody);

        tView_Name.setText(ListModel.get(position).getName());

        if(car_body_visible)
        {
            tView_CarBody.setVisibility(View.VISIBLE);
            carBody.readItem(ListModel.get(position).getDefCarBodyId());
            String CarBodyName = carBody.getNameResString();
            tView_CarBody.setText(CarBodyName);
        }
        else
        {
            tView_CarBody.setVisibility(View.INVISIBLE);
        }
        return view;
    }
}
