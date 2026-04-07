package ru.carsys.dpm_555.ui;

import android.Manifest;
import android.annotation.SuppressLint;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.pm.PackageManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.core.app.ActivityCompat;

import java.util.ArrayList;
import java.util.List;

import ru.carsys.dpm_555.DataBase.EasyMeasure;
import ru.carsys.dpm_555.R;

public class DeviceListAdapter extends BaseAdapter {

    List<BluetoothDevice> DeviceList;

    private final LayoutInflater inflater;
    private Context context;
    private onClickListener onClickListener;

    public DeviceListAdapter(Context context,onClickListener onClickListener)
    {
        this.context = context;
        inflater = (LayoutInflater.from(context));
        DeviceList = new ArrayList<>();
        this.onClickListener = onClickListener;
    }


    @Override
    public int getCount() {
        return DeviceList.size();
    }

    @Override
    public Object getItem(int position) {
        return DeviceList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return 0;
    }

    public void updateList(BluetoothDevice device, int rssi) {
        if(DeviceList==null){
            return;
        }
        for (int i=0;i<DeviceList.size();i++)
        {
            BluetoothDevice bluetoothDevice = DeviceList.get(i);
            if(bluetoothDevice.getAddress().equalsIgnoreCase(device.getAddress()))
            {
                return;
            }
        }
        DeviceList.add(device);
        notifyDataSetChanged();
    }

    public interface onClickListener{
        void onClick(BluetoothDevice device);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View view = inflater.inflate(R.layout.dialog_devicelist_item, null);
        @SuppressLint({"MissingInflatedId", "LocalSuppress"}) TextView tView_Name = view.findViewById(R.id.tView_Name);
        @SuppressLint({"MissingInflatedId", "LocalSuppress"}) TextView tView_Mac = view.findViewById(R.id.tView_Mac);
        if(!DeviceList.isEmpty())
        {
            tView_Name.setText(DeviceList.get(position).getName());
            tView_Mac.setText(DeviceList.get(position).getAddress());
        }
        view.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(onClickListener!=null){
                    onClickListener.onClick(DeviceList.get(position));
                }
            }
        });
        return view;
    }
}
