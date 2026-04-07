package ru.carsys.dpm_555;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Switch;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import ru.carsys.dpm_555.ui.Ble;
import ru.carsys.dpm_555.ui.CustomToast;
import ru.carsys.dpm_555.ui.ImageTools;

public class RangeEditActivity extends AppCompatActivity {

    EditText eT_StartOfRange;
    EditText eT_EndOfRange;
    //View v_ColorSelect;
    ImageView iView_Color;
    Switch s_ColorON;
    Switch s_SoundON;
    Button pB_Save;
    String RangeName;
    TextView tView_StartOfRange;
    TextView tView_EndOfRange;

    boolean IsValidate = true;

    private int SelectColor;

    private final int[] COLOR = {
            Color.rgb(0,0,0),
            Color.rgb(255,0,0),
            Color.rgb(0,255,0),
            Color.rgb(0,0,255),
            Color.rgb(255,255,0),
            Color.rgb(255,0,255),
            Color.rgb(0,255,255)
    };

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_rande_edit);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        eT_StartOfRange = findViewById(R.id.eT_StartOfRange);
        eT_EndOfRange = findViewById(R.id.eT_EndOfRange);
        //v_ColorSelect = findViewById(R.id.v_ColorSelect);
        iView_Color = findViewById(R.id.iView_Color);
        s_ColorON = findViewById(R.id.s_ColorON);
        s_SoundON = findViewById(R.id.s_SoundON);
        pB_Save = findViewById(R.id.pB_Save);

        tView_StartOfRange = findViewById(R.id.tView_StartOfRange);
        tView_StartOfRange.setText(getString(R.string.StartOfRange) + " (" + getString(R.string.UnitMKM) + ")");

        tView_EndOfRange = findViewById(R.id.tView_EndOfRange);
        tView_EndOfRange.setText(getString(R.string.EndOfRange) + " (" + getString(R.string.UnitMKM) + ")");

        eT_StartOfRange.addTextChangedListener(new TextWatcher() {
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                try {
                    if(IsValidate())
                    {
                        IsValidate = true;
                        eT_StartOfRange.setTextColor(getColor(R.color.textColorPrimary));
                        eT_EndOfRange.setTextColor(getColor(R.color.textColorPrimary));
                    }
                    else {
                        IsValidate = false;
                        //new CustomToast(RangeEditActivity.this, "Неверное значение").show();
                        eT_StartOfRange.setTextColor(Color.RED);
                    }
                } catch (Exception e){}


            }

            @Override
            public void afterTextChanged(Editable s) {

            }

            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }
        });

        eT_EndOfRange.addTextChangedListener(new TextWatcher() {
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                try {
                    if (IsValidate()) {
                        eT_StartOfRange.setTextColor(getColor(R.color.textColorPrimary));
                        eT_EndOfRange.setTextColor(getColor(R.color.textColorPrimary));
                        IsValidate = true;
                    } else {
                        //new CustomToast(RangeEditActivity.this, "Неверное значение").show();
                        eT_EndOfRange.setTextColor(Color.RED);
                        IsValidate = false;
                    }
                } catch (Exception e) {
                }
            }

            @Override
            public void afterTextChanged(Editable s) {

            }

            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }
        });

        pB_Save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if(!IsValidate)
                {
                    new CustomToast(RangeEditActivity.this, getString(R.string.IncorrectValues), getColor(R.color.red)).show();
                    return;
                }
                if(!DeviceRange.sendWrite())
                {
                    new CustomToast(RangeEditActivity.this, getString(R.string.TheThicknessGaugeIsNotConnected), getColor(R.color.red)).show();
                    return;
                }
                new CustomToast(RangeEditActivity.this, getString(R.string.Saved), Color.GREEN).show();
            }
        });

        iView_Color.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showPaletteDialog(iView_Color);
            }
        });

        s_ColorON.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (s_ColorON.isChecked()) {
                    switch (RangeName) {
                        case "Min":
                            ImageTools.setColor(RangeEditActivity.this, iView_Color, R.drawable.indicator, COLOR[DeviceRange.getDefaultThresholdMinColor()], "this");
                            DeviceRange.setThresholdMinColor(DeviceRange.getDefaultThresholdMinColor());
                            break;
                        case "Medium":
                            ImageTools.setColor(RangeEditActivity.this, iView_Color, R.drawable.indicator, COLOR[DeviceRange.getDefaultThresholdMediumColor()], "this");
                            DeviceRange.setThresholdMediumColor(DeviceRange.getDefaultThresholdMediumColor());
                            break;
                        case "Max":
                            ImageTools.setColor(RangeEditActivity.this, iView_Color, R.drawable.indicator, COLOR[DeviceRange.getDefaultThresholdMaxColor()], "this");
                            DeviceRange.setThresholdMaxColor(DeviceRange.getDefaultThresholdMaxColor());
                            break;
                    }
                } else {
                    ImageTools.setColor(RangeEditActivity.this, iView_Color, R.drawable.indicator, COLOR[DeviceRange.COLOR_N], "this");
                    switch (RangeName) {
                        case "Min":
                            DeviceRange.setThresholdMinColor(DeviceRange.COLOR_N);
                            break;
                        case "Medium":
                            DeviceRange.setThresholdMediumColor(DeviceRange.COLOR_N);
                            break;
                        case "Max":
                            DeviceRange.setThresholdMaxColor(DeviceRange.COLOR_N);
                            break;
                    }

                }
                ImageTools.setSwitchColor(s_ColorON);
            }
        });
        s_SoundON.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                switch (RangeName) {
                    case "Min":
                        DeviceRange.setThresholdMinSound(s_SoundON.isChecked());
                        break;
                    case "Medium":
                        DeviceRange.setThresholdMediumSound(s_SoundON.isChecked());
                        break;
                    case "Max":
                        DeviceRange.setThresholdMaxSound(s_SoundON.isChecked());
                        break;
                }
                ImageTools.setSwitchColor(s_SoundON);
            }
        });


        Bundle arguments = getIntent().getExtras();
        RangeName = arguments.get("Name").toString();

        switch (RangeName) {
            case "Min":
                eT_StartOfRange.setText("0");
                eT_StartOfRange.setEnabled(false);
                eT_EndOfRange.setEnabled(true);
                eT_EndOfRange.setText("" + DeviceRange.getThresholdMin());
                ImageTools.setColor(RangeEditActivity.this, iView_Color, R.drawable.indicator, COLOR[DeviceRange.getThresholdMinColor()], "this");
                s_ColorON.setChecked(DeviceRange.getThresholdMinColor() != DeviceRange.COLOR_N);
                ImageTools.setSwitchColor(s_ColorON);
                s_SoundON.setChecked(DeviceRange.getThresholdMinSound());
                ImageTools.setSwitchColor(s_SoundON);
                break;
            case "Medium":
                eT_StartOfRange.setText("" + DeviceRange.getThresholdMin());
                eT_StartOfRange.setEnabled(true);
                eT_EndOfRange.setEnabled(true);
                eT_EndOfRange.setText("" + DeviceRange.getThresholdMax());
                ImageTools.setColor(RangeEditActivity.this, iView_Color, R.drawable.indicator, COLOR[DeviceRange.getThresholdMediumColor()], "this");
                s_ColorON.setChecked(DeviceRange.getThresholdMediumColor() != DeviceRange.COLOR_N);
                ImageTools.setSwitchColor(s_ColorON);
                s_SoundON.setChecked(DeviceRange.getThresholdMediumSound());
                ImageTools.setSwitchColor(s_SoundON);
                break;
            case "Max":
                eT_StartOfRange.setText("" + DeviceRange.getThresholdMax());
                eT_StartOfRange.setEnabled(true);
                eT_EndOfRange.setEnabled(false);
                eT_EndOfRange.setText("" + (DeviceInfo.getMaxMeasureThick() - 1));
                ImageTools.setColor(RangeEditActivity.this, iView_Color, R.drawable.indicator, COLOR[DeviceRange.getThresholdMaxColor()], "this");
                s_ColorON.setChecked(DeviceRange.getThresholdMaxColor() != DeviceRange.COLOR_N);
                ImageTools.setSwitchColor(s_ColorON);
                s_SoundON.setChecked(DeviceRange.getThresholdMaxSound());
                ImageTools.setSwitchColor(s_SoundON);
                break;
        }
    }

    private boolean IsValidate()
    {
        int min = Integer.parseInt(eT_StartOfRange.getText().toString());
        int max = Integer.parseInt(eT_EndOfRange.getText().toString());
        switch (RangeName) {
            case "Min":
                if (max < DeviceRange.getThresholdMax())
                {
                    DeviceRange.setThresholdMin(max);
                    return true;
                }
                break;
            case "Medium":
                if (min < max && max < DeviceInfo.getMaxMeasureThick())
                {
                    DeviceRange.setThresholdMin(min);
                    DeviceRange.setThresholdMax(max);
                    return true;
                }
                break;
            case "Max":
                if (min > DeviceRange.getThresholdMin() && min < DeviceInfo.getMaxMeasureThick())
                {
                    DeviceRange.setThresholdMax(min);
                    return true;
                }
                break;
        }
        return false;
    }
        public void showPaletteDialog(ImageView image_view) {
            final View DetectorDialogLayout = getLayoutInflater().inflate(R.layout.dev_range_palette_dialog, null);

            Button pB_Ok = DetectorDialogLayout.findViewById(R.id.pB_Ok);
            Button pB_Cancel = DetectorDialogLayout.findViewById(R.id.pB_Cancel);

            ImageView vColor_N = DetectorDialogLayout.findViewById(R.id.vColor_N);
            ImageTools.setColor(RangeEditActivity.this, vColor_N, R.drawable.indicator, COLOR[0], "this");

            ImageView vColor_R = DetectorDialogLayout.findViewById(R.id.vColor_R);
            ImageTools.setColor(RangeEditActivity.this, vColor_R, R.drawable.indicator, COLOR[1], "this");

            ImageView vColor_G = DetectorDialogLayout.findViewById(R.id.vColor_G);
            ImageTools.setColor(RangeEditActivity.this, vColor_G, R.drawable.indicator, COLOR[2], "this");

            ImageView vColor_B = DetectorDialogLayout.findViewById(R.id.vColor_B);
            ImageTools.setColor(RangeEditActivity.this, vColor_B, R.drawable.indicator, COLOR[3], "this");

            ImageView vColor_RG = DetectorDialogLayout.findViewById(R.id.vColor_RG);
            ImageTools.setColor(RangeEditActivity.this, vColor_RG, R.drawable.indicator, COLOR[4], "this");

            ImageView vColor_RB = DetectorDialogLayout.findViewById(R.id.vColor_RB);
            ImageTools.setColor(RangeEditActivity.this, vColor_RB, R.drawable.indicator, COLOR[5], "this");

            ImageView vColor_GB = DetectorDialogLayout.findViewById(R.id.vColor_GB);
            ImageTools.setColor(RangeEditActivity.this, vColor_GB, R.drawable.indicator, COLOR[6], "this");

            final AlertDialog.Builder builder = new AlertDialog.Builder(this, R.style.CustomAlertDialog);
            builder.setView(DetectorDialogLayout);
            AlertDialog alertDialog = builder.create();
            alertDialog.setCanceledOnTouchOutside(true);

            vColor_N.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    ImageTools.animate(vColor_N, 1.3f);
                    ImageTools.animate(vColor_R, 1f);
                    ImageTools.animate(vColor_G, 1f);
                    ImageTools.animate(vColor_B, 1f);
                    ImageTools.animate(vColor_RG, 1f);
                    ImageTools.animate(vColor_RB, 1f);
                    ImageTools.animate(vColor_GB, 1f);
                    SelectColor = 0;
                }
            });

            vColor_R.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    ImageTools.animate(vColor_N, 1f);
                    ImageTools.animate(vColor_R, 1.3f);
                    ImageTools.animate(vColor_G, 1f);
                    ImageTools.animate(vColor_B, 1f);
                    ImageTools.animate(vColor_RG, 1f);
                    ImageTools.animate(vColor_RB, 1f);
                    ImageTools.animate(vColor_GB, 1f);
                    SelectColor = 1;
                }
            });

            vColor_G.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    ImageTools.animate(vColor_N, 1f);
                    ImageTools.animate(vColor_R, 1f);
                    ImageTools.animate(vColor_G, 1.3f);
                    ImageTools.animate(vColor_B, 1f);
                    ImageTools.animate(vColor_RG, 1f);
                    ImageTools.animate(vColor_RB, 1f);
                    ImageTools.animate(vColor_GB, 1f);
                    SelectColor = 2;
                }
            });

            vColor_B.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    ImageTools.animate(vColor_N, 1f);
                    ImageTools.animate(vColor_R, 1f);
                    ImageTools.animate(vColor_G, 1f);
                    ImageTools.animate(vColor_B, 1.3f);
                    ImageTools.animate(vColor_RG, 1f);
                    ImageTools.animate(vColor_RB, 1f);
                    ImageTools.animate(vColor_GB, 1f);
                    SelectColor = 3;
                }
            });

            vColor_RG.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    ImageTools.animate(vColor_N, 1f);
                    ImageTools.animate(vColor_R, 1f);
                    ImageTools.animate(vColor_G, 1f);
                    ImageTools.animate(vColor_B, 1f);
                    ImageTools.animate(vColor_RG, 1.3f);
                    ImageTools.animate(vColor_RB, 1f);
                    ImageTools.animate(vColor_GB, 1f);
                    SelectColor = 4;
                }
            });

            vColor_RB.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    ImageTools.animate(vColor_N, 1f);
                    ImageTools.animate(vColor_R, 1f);
                    ImageTools.animate(vColor_G, 1f);
                    ImageTools.animate(vColor_B, 1f);
                    ImageTools.animate(vColor_RG, 1f);
                    ImageTools.animate(vColor_RB, 1.3f);
                    ImageTools.animate(vColor_GB, 1f);
                    SelectColor = 5;
                }
            });

            vColor_GB.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    ImageTools.animate(vColor_N, 1f);
                    ImageTools.animate(vColor_R, 1f);
                    ImageTools.animate(vColor_G, 1f);
                    ImageTools.animate(vColor_B, 1f);
                    ImageTools.animate(vColor_RG, 1f);
                    ImageTools.animate(vColor_RB, 1f);
                    ImageTools.animate(vColor_GB, 1.3f);
                    SelectColor = 6;
                }
            });

            pB_Ok.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    alertDialog.dismiss();
                    ImageTools.setColor(RangeEditActivity.this, image_view, R.drawable.indicator, COLOR[SelectColor], "this");
                    s_ColorON.setChecked(SelectColor != DeviceRange.COLOR_N);
                    ImageTools.setSwitchColor(s_ColorON);
                    switch (RangeName) {
                        case "Min":
                            DeviceRange.setThresholdMinColor(SelectColor);
                            break;
                        case "Medium":
                            DeviceRange.setThresholdMediumColor(SelectColor);
                            break;
                        case "Max":
                            DeviceRange.setThresholdMaxColor(SelectColor);
                            break;
                    }

                }
            });
            pB_Cancel.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    alertDialog.dismiss();
                }
            });
            alertDialog.show();
        }

    public void onClick_pB_Back(View view) {
        finish();
    }
}