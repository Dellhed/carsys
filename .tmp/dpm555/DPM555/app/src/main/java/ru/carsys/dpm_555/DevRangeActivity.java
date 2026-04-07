package ru.carsys.dpm_555;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Switch;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import ru.carsys.dpm_555.ui.Ble;
import ru.carsys.dpm_555.ui.CustomToast;
import ru.carsys.dpm_555.ui.ImageTools;

public class DevRangeActivity extends AppCompatActivity {

    private final String TAG = "DevRangeActivity";
    private final int[] COLOR = {
            Color.rgb(0,0,0),
            Color.rgb(255,0,0),
            Color.rgb(0,255,0),
            Color.rgb(0,0,255),
            Color.rgb(255,255,0),
            Color.rgb(255,0,255),
            Color.rgb(0,255,255)
    };

    ImageView vMin_Indicator;
    ImageView vMedium_Indicator;
    ImageView vMax_Indicator;

    TextView tViewMin_Min;
    TextView tViewMin_Max;

    TextView tViewMedium_Min;
    TextView tViewMedium_Max;

    TextView tViewMax_Min;
    TextView tViewMax_Max;
    Button pB_Default;
    Button pB_Ok;
    Switch s_ThresholdColor_ON;

    ConstraintLayout CLayout_Min;
    ConstraintLayout CLayout_Medium;
    ConstraintLayout CLayout_Max;



    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_dev_range);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        vMin_Indicator = findViewById(R.id.vMin_Indicator);
        vMedium_Indicator = findViewById(R.id.vMedium_Indicator);
        vMax_Indicator = findViewById(R.id.vMax_Indicator);

        tViewMin_Min = findViewById(R.id.tViewMin_Min);
        tViewMin_Max = findViewById(R.id.tViewMin_Max);

        tViewMedium_Min = findViewById(R.id.tViewMedium_Min);
        tViewMedium_Max = findViewById(R.id.tViewMedium_Max);

        tViewMax_Min = findViewById(R.id.tViewMax_Min);
        tViewMax_Max = findViewById(R.id.tViewMax_Max);

        pB_Default = findViewById(R.id.pB_Default);
        pB_Ok = findViewById(R.id.pB_Ok);
        s_ThresholdColor_ON = findViewById(R.id.s_ThresholdColor_ON);

        CLayout_Min = findViewById(R.id.CLayout_Min);
        CLayout_Medium = findViewById(R.id.CLayout_Medium);
        CLayout_Max = findViewById(R.id.CLayout_Max);

        CLayout_Min.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                Intent intent = new Intent(DevRangeActivity.this, RangeEditActivity.class);
                intent.putExtra("Name", "Min");
                startActivity(intent);
                //finish();
            }
        });

        CLayout_Medium.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                Intent intent = new Intent(DevRangeActivity.this, RangeEditActivity.class);
                intent.putExtra("Name", "Medium");
                startActivity(intent);
                //finish();
            }
        });

        CLayout_Max.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                Intent intent = new Intent(DevRangeActivity.this, RangeEditActivity.class);
                intent.putExtra("Name", "Max");
                startActivity(intent);
                //finish();
            }
        });

        s_ThresholdColor_ON.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                ImageTools.setSwitchColor(s_ThresholdColor_ON);
                DeviceRange.setThresholdColor_ON(s_ThresholdColor_ON.isChecked());
            }
        });

        pB_Ok.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                if(!DeviceRange.sendWrite())
                {
                    new CustomToast(DevRangeActivity.this, getString(R.string.TheThicknessGaugeIsNotConnected), getColor(R.color.red)).show();
                    return;
                }
                finish();
            }
        });

        pB_Default.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                DeviceRange.setDefault();
                updateUi();
            }
        });

        if(!DeviceRange.sendRead())
        {
            new CustomToast(DevRangeActivity.this, getString(R.string.TheThicknessGaugeIsNotConnected), getColor(R.color.red)).show();
            return;
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            MainActivity.setCustomEventListener(new MainActivity.onSerialRead() {
                public void onEvent() {
                    updateUi();
                }
            });
        }

    }

    public void onClick_pB_Back(View view) {
        finish();
    }

    public void updateUi()
    {
        ImageTools.setColor(DevRangeActivity.this, vMin_Indicator, R.drawable.indicator, COLOR[DeviceRange.getThresholdMinColor()], "this");
        ImageTools.setColor(DevRangeActivity.this, vMedium_Indicator, R.drawable.indicator, COLOR[DeviceRange.getThresholdMediumColor()], "this");
        ImageTools.setColor(DevRangeActivity.this, vMax_Indicator, R.drawable.indicator, COLOR[DeviceRange.getThresholdMaxColor()], "this");

        tViewMin_Min.setText("0");
        tViewMin_Max.setText("" + DeviceRange.getThresholdMin());

        tViewMedium_Min.setText("" + DeviceRange.getThresholdMin());
        tViewMedium_Max.setText("" + DeviceRange.getThresholdMax());

        tViewMax_Min.setText("" + DeviceRange.getThresholdMax());
        tViewMax_Max.setText("" + (DeviceInfo.getMaxMeasureThick() - 1));

        s_ThresholdColor_ON.setChecked(DeviceRange.getThresholdColor_ON());

        ImageTools.setSwitchColor(s_ThresholdColor_ON);
    }
}