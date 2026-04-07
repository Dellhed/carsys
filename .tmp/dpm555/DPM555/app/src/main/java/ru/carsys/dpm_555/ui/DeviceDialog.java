package ru.carsys.dpm_555.ui;

import android.app.Activity;
import android.app.AlertDialog;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;

import ru.carsys.dpm_555.R;

public class DeviceDialog {
    //private Activity activity;
    private AlertDialog dialog;

    private DeviceListAdapter deviceListAdapter;
    Context context;

    View view;

    ListView lView_Device;
    Button pB_Cancel;
    private OnClick onClick;

    private boolean Visible = false;

    public DeviceDialog(Context pContext) {
        context = pContext;
        LayoutInflater inflater = (LayoutInflater.from(context));
        view = inflater.inflate(R.layout.device_list_dialog, null);

        deviceListAdapter = new DeviceListAdapter(context, new DeviceListAdapter.onClickListener()
        {
            @Override
            public void onClick(BluetoothDevice device)
            {
                stop();
                if(onClick!=null)
                {
                    onClick.onClick(device.getAddress());
                }

            }
        });

        lView_Device = view.findViewById(R.id.lView_Device);
        lView_Device.setAdapter(deviceListAdapter);
        pB_Cancel = view.findViewById(R.id.pB_Cancel);



        pB_Cancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                stop();
            }
        });
    }

    public void show()
    {
        final AlertDialog.Builder builder = new AlertDialog.Builder(context, R.style.CustomAlertDialog);
        builder.setView(view);
        builder.setCancelable(false);

        dialog = builder.create();
        dialog.show();
        Visible = true;
    }

    public void setOnClickListener(OnClick onClickListener){
        onClick = onClickListener;
    }

    public void update(BluetoothDevice device, int rssi)
    {
        deviceListAdapter.updateList(device, rssi);
    }

    public void stop() {
        Visible = false;
        if(onClick!=null){
            onClick.onCancel();
        }
        dialog.dismiss();
    }

    public boolean isVisible()
    {
        return Visible;
    }

    public static interface OnClick{
        void onClick(String mac);
        void onCancel();
    }
}
