package ru.carsys.dpm_555;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import ru.carsys.dpm_555.ui.Ble;
import ru.carsys.dpm_555.ui.CalibrationListAdapter;
import ru.carsys.dpm_555.ui.CustomToast;
import ru.carsys.dpm_555.ui.WaitDialog;

public class SettingUpCalibrationsActivity extends AppCompatActivity {

    private String Type;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_setting_up_calibrations);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Bundle arguments = getIntent().getExtras();
        Type = arguments.get("Type").toString();
        TextView tView_Title = findViewById(R.id.tView_Title);
        if(Type.equals("Fe"))
        {
            DeviceCalibrationFe.Clear();
            DeviceCalibrationFe.sendRead(DeviceCalibrationFe.PACK_1);
            readCalibrationFe();
            tView_Title.setText(R.string.CalibrationsFe);
        }
        else if(Type.equals("NFe"))
        {
            DeviceCalibrationNFe.Clear();
            DeviceCalibrationNFe.sendRead(DeviceCalibrationNFe.PACK_1);
            readCalibrationNFe();
            tView_Title.setText(R.string.CalibrationsNFe);
        }

        /*ListCalibration.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id)
            {
                final View DialogLayout = getLayoutInflater().inflate(R.layout.activity_calibration_edit_dialog, null);

                TextView tView_Title = DialogLayout.findViewById(R.id.tView_Title);
                Button pB_Ok = DialogLayout.findViewById(R.id.pB_Ok);
                Button pB_Cancel = DialogLayout.findViewById(R.id.pB_Cancel);
                EditText  eText_CurrentValue = DialogLayout.findViewById(R.id.eText_CurrentValue);
                EditText  eText_CalibrationValue = DialogLayout.findViewById(R.id.eText_CalibrationValue);

                tView_Title.setText("Точка калибровки: " + (position + 1));
                eText_CurrentValue.setText(CurrentValue_List[position]);
                eText_CalibrationValue.setText(CalibrationValue_List[position]);

                final AlertDialog.Builder builder = new AlertDialog.Builder(SettingUpCalibrationsActivity.this,R.style.CustomAlertDialog);
                builder.setView(DialogLayout);
                AlertDialog alertDialog = builder.create();
                alertDialog.setCanceledOnTouchOutside(false);

                pB_Ok.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v)
                    {
                        alertDialog.dismiss();
                    }
                });
                pB_Cancel.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v)
                    {
                        alertDialog.dismiss();
                    }
                });

                alertDialog.show();
            }
        });*/
    }

    private void readCalibrationFe()
    {
        WaitDialog.Start(SettingUpCalibrationsActivity.this, getString(R.string.PleaseWait));

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            MainActivity.setReadEventListener(new MainActivity.onCalibrationRead() {
                public void onEvent() {
                    if(DeviceCalibrationFe.isLoad() == 1)
                    {
                        DeviceCalibrationFe.sendRead(DeviceCalibrationFe.PACK_2);
                    }
                    else if(DeviceCalibrationFe.isLoad() == 2)
                    {
                        DeviceCalibrationFe.sendRead(DeviceCalibrationFe.PACK_3);
                    }
                    else if(DeviceCalibrationFe.isLoad() == 3)
                    {
                        DeviceCalibrationFe.sendRead(DeviceCalibrationFe.PACK_4);
                    }
                    else if(DeviceCalibrationFe.isLoad() == 4)
                    {
                        updateUi();
                    }
                }
            });
        }
        //}
    }

    private void readCalibrationNFe()
    {
        WaitDialog.Start(SettingUpCalibrationsActivity.this, getString(R.string.PleaseWait));

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            MainActivity.setReadEventListener(new MainActivity.onCalibrationRead() {
                public void onEvent() {
                    if(DeviceCalibrationNFe.isLoad() == 1)
                    {
                        DeviceCalibrationNFe.sendRead(DeviceCalibrationNFe.PACK_2);
                    }
                    else if(DeviceCalibrationNFe.isLoad() == 2)
                    {
                        DeviceCalibrationNFe.sendRead(DeviceCalibrationNFe.PACK_3);
                    }
                    else if(DeviceCalibrationNFe.isLoad() == 3)
                    {
                        DeviceCalibrationNFe.sendRead(DeviceCalibrationNFe.PACK_4);
                    }
                    else if(DeviceCalibrationNFe.isLoad() == 4)
                    {
                        updateUi();
                    }
                }
            });
        }
    }

    public void onClick_pB_Back(View view) {
        finish();
    }

    public void onClick_pB_Clear(View view) {
        if(!Ble.isConnected())
        {
            new CustomToast(SettingUpCalibrationsActivity.this, getString(R.string.TheThicknessGaugeIsNotConnected), getColor(R.color.red)).show();
            return;
        }
        if(Type.equals("Fe"))
        {
            DeviceCalibrationFe.Clear();
            DeviceCalibrationFe.sendWrite(DeviceCalibrationFe.PACK_1);

            readCalibrationFe();
        }
        else if(Type.equals("NFe"))
        {
            DeviceCalibrationNFe.Clear();
            DeviceCalibrationNFe.sendWrite(DeviceCalibrationNFe.PACK_1);
            readCalibrationNFe();
        }
    }

    public void onClick_pB_Reload(View view) {
        if(!Ble.isConnected())
        {
            new CustomToast(SettingUpCalibrationsActivity.this, getString(R.string.TheThicknessGaugeIsNotConnected), getColor(R.color.red)).show();
            return;
        }
        if(Type.equals("Fe"))
        {
            DeviceCalibrationFe.Clear();
            DeviceCalibrationFe.sendRead(DeviceCalibrationFe.PACK_1);
            readCalibrationFe();
        }
        else if(Type.equals("NFe"))
        {
            DeviceCalibrationNFe.Clear();
            DeviceCalibrationNFe.sendRead(DeviceCalibrationNFe.PACK_1);
            readCalibrationNFe();
        }
    }

    public void updateUi()
    {
        int[] IdList = new int[10];
        int[] ValueList = new int[10];
        int[] DisplayList = new int[10];

        if(Type.equals("Fe"))
        {
            for(int i = 0;i < 10;i++)
            {
                IdList[i] = i;
                ValueList[i] = DeviceCalibrationFe.getValue(i);
                DisplayList[i] =  DeviceCalibrationFe.getDisplay(i);
                //Log.d("onSerialData"," . Fe: Num: " + i + ", Value: " + DeviceCalibrationFe.getValue(i) + ", Display: " + DeviceCalibrationFe.getDisplay(i));
            }
        }
        else if(Type.equals("NFe"))
        {
            for(int i = 0;i < 10;i++)
            {
                IdList[i] = i;
                ValueList[i] = DeviceCalibrationNFe.getValue(i);
                DisplayList[i] =  DeviceCalibrationNFe.getDisplay(i);
                //Log.d("onSerialData"," . NFe: Num: " + i + ", Value: " + DeviceCalibrationNFe.getValue(i) + ", Display: " + DeviceCalibrationNFe.getDisplay(i));
            }
        }
        CalibrationListAdapter calibrationListAdapter = new CalibrationListAdapter(this, ValueList, DisplayList, getString(R.string.UnitMKM));
        ListView ListCalibration = this.findViewById(R.id.lView_ListCalibration);
        ListCalibration.setAdapter(calibrationListAdapter);
        WaitDialog.Stop();
    }


}