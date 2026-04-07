package ru.carsys.dpm_555;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Objects;

import cn.wch.ch9140lib.utils.LogUtil;
import ru.carsys.dpm_555.DataBase.RangeLimits;
import ru.carsys.dpm_555.DataBase.Setting;
import ru.carsys.dpm_555.ui.CustomToast;
import ru.carsys.dpm_555.ui.ImageTools;
import yuku.ambilwarna.AmbilWarnaDialog;

public class RangLimitsEditActivity extends AppCompatActivity {

    private String TAG = "RangLimitsEditActivity";
    ImageView Color;

    EditText StartOfRange;
    EditText EndOfRange;
    EditText MessageText;

    Switch UseRange;

    Button pB_Save;
    Button pB_Delete;

    Button Dialog_pB_Ok;
    Button Dialog_pB_Cancel;
    AlertDialog alertDialog;

    //String ID = "";

    RangeLimits rangeLimits;

    private void ShowDialog(String title, String message)
    {
        final View DialogLayout = getLayoutInflater().inflate(R.layout.activity_dialog, null);
        Dialog_pB_Ok = DialogLayout.findViewById(R.id.pB_Ok);
        Dialog_pB_Cancel = DialogLayout.findViewById(R.id.pB_Cancel);
        TextView tView_Title = DialogLayout.findViewById(R.id.tView_Title);
        tView_Title.setText(title);
        TextView eText_Message = DialogLayout.findViewById(R.id.eText_Message);
        eText_Message.setText(message);

        final AlertDialog.Builder builder = new AlertDialog.Builder(RangLimitsEditActivity.this,R.style.CustomAlertDialog);
        builder.setView(DialogLayout);
        alertDialog = builder.create();
        alertDialog.setCanceledOnTouchOutside(false);
    }

    @Override
    public void onBackPressed() {

        super.onBackPressed();
    }

    @SuppressLint("UseCompatLoadingForDrawables")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_rang_limits_edit);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        rangeLimits = new RangeLimits(RangLimitsEditActivity.this);

        StartOfRange = findViewById(R.id.eTextNumberDecimal_StartOfRange);
        EndOfRange = findViewById(R.id.eTextNumberDecimal_EndOfRange);
        MessageText = findViewById(R.id.eText_MessageText);
        Color = findViewById(R.id.iView_Color);
        UseRange = findViewById(R.id.switch_UseRange);
        pB_Save = findViewById(R.id.pB_Save);
        pB_Delete = findViewById(R.id.pB_Delete);

        Bundle arguments = getIntent().getExtras();
        if(arguments != null)
        {
            String id = Objects.requireNonNull(arguments.get("ID")).toString();
            rangeLimits.readItem(Integer.parseInt(id));
            if(rangeLimits.getId() != 0)
            {
                Color.setBackground(ImageTools.setTint(getResources().getDrawable(R.drawable.rounded_indicator_ui), rangeLimits.getColor()));
                color = android.graphics.Color.parseColor(rangeLimits.getColor());
                if(Setting.getUnitsOfMeasurementID() == 0)
                {
                    StartOfRange.setText("" + rangeLimits.getMin() / 1000.0f);
                    EndOfRange.setText("" + rangeLimits.getMax() / 1000.0f);
                }
                else
                {
                    StartOfRange.setText("" + rangeLimits.getMin());
                    EndOfRange.setText("" + rangeLimits.getMax());
                }
                MessageText.setText("" + rangeLimits.getComment());
                UseRange.setChecked(rangeLimits.getEnabled() != 0);
                ImageTools.setSwitchColor(UseRange);
            }
            else
            {
                Color.setBackground(ImageTools.setTint(getDrawable(R.drawable.rounded_indicator_ui), "#F0F0F0"));
                color = android.graphics.Color.parseColor("#F0F0F0");
                pB_Delete.setVisibility(View.INVISIBLE);
            }
        }
        else
        {
            Color.setBackground(ImageTools.setTint(getDrawable(R.drawable.rounded_indicator_ui), "#F0F0F0"));
            color = android.graphics.Color.parseColor("#F0F0F0");
            pB_Delete.setVisibility(View.INVISIBLE);
        }

        UseRange.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ImageTools.setSwitchColor(UseRange);
            }
        });

        StartOfRange.addTextChangedListener(new TextWatcher() {

            @SuppressLint("SetTextI18n")
            public void afterTextChanged(Editable s) {
                if(Setting.getUnitsOfMeasurementID() == 0)
                {
                    float value;
                    try {
                        value = Float.parseFloat(s.toString());
                        if(value > 10.000f)
                        {
                            StartOfRange.setText("10.000");
                        }
                    }
                    catch (Exception Ex) {

                    }
                }
                else
                {
                    int value;

                    try {
                        value = Integer.parseInt(s.toString());
                        if(value > 10000)
                        {
                            StartOfRange.setText("10000");
                        }
                    }
                    catch (Exception Ex) {

                    }
                }
            }

            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }
        });

        EndOfRange.addTextChangedListener(new TextWatcher() {

            @SuppressLint("SetTextI18n")
            public void afterTextChanged(Editable s) {
                if(Setting.getUnitsOfMeasurementID() == 0)
                {
                    float value;
                    try {
                        value = Float.parseFloat(s.toString());
                        if(value > 10.000f)
                        {
                            EndOfRange.setText("10.000");
                        }
                    }
                    catch (Exception Ex) {

                    }
                }
                else
                {
                    int value;

                    try {
                        value = Integer.parseInt(s.toString());
                        if(value > 10000)
                        {
                            EndOfRange.setText("10000");
                        }
                    }
                    catch (Exception Ex) {

                    }
                }
            }

            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }
        });



        pB_Save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    if (Setting.getUnitsOfMeasurementID() == 0) {
                        rangeLimits.setMin((int) ((Float.parseFloat(StartOfRange.getText().toString())) * 1000.0f));
                        rangeLimits.setMax((int) ((Float.parseFloat(EndOfRange.getText().toString())) * 1000.0f));
                    } else {
                        rangeLimits.setMin(Integer.parseInt(StartOfRange.getText().toString()));
                        rangeLimits.setMax(Integer.parseInt(EndOfRange.getText().toString()));
                    }

                    rangeLimits.setMessage(MessageText.getText().toString());
                    rangeLimits.setColor(String.format("#%06X", (0xFFFFFF & color)));
                    rangeLimits.setEnabled(UseRange.isChecked() ? 1 : 0);
                    rangeLimits.setMessageDefResId(0);

                    if (rangeLimits.isValidation())
                    {
                        if (rangeLimits.getId() == 0)
                        {
                            rangeLimits.insert();
                        } else
                        {
                            rangeLimits.update();
                        }
                        finish();
                    } else {
                        new CustomToast(RangLimitsEditActivity.this, getString(R.string.IncorrectValuesEntered), getColor(R.color.red)).show();
                    }
                } catch (Exception Ex) {
                    new CustomToast(RangLimitsEditActivity.this, getString(R.string.IncorrectValuesEntered), getColor(R.color.red)).show();
                }
            }
        });
        pB_Delete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                ShowDialog(getString(R.string.Confirmation), getString(R.string.Delete) + "?");
                Dialog_pB_Ok.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v)
                    {

                        if(rangeLimits.delItem())
                        {
                            new CustomToast(RangLimitsEditActivity.this, getString(R.string.Removed), getColor(R.color.green)).show();
                        }
                        else
                        {
                            new CustomToast(RangLimitsEditActivity.this, "Неудалось удалить!", getColor(R.color.red)).show();
                        }
                        alertDialog.dismiss();
                        finish();
                    }
                });
                Dialog_pB_Cancel.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v)
                    {
                        alertDialog.dismiss();
                    }
                });
                alertDialog.show();
            }
        });
    }

    public void onClick_SelectColor(View view)
    {
        openDialog();
    }

    int color = 0xffffff00;

    void openDialog() {
        AmbilWarnaDialog dialog = new AmbilWarnaDialog(RangLimitsEditActivity.this, color, false, new AmbilWarnaDialog.OnAmbilWarnaListener() {
            @Override
            public void onOk(AmbilWarnaDialog dialog, int color)
            {
                //Toast.makeText(getApplicationContext(), "ok", Toast.LENGTH_SHORT).show();
                RangLimitsEditActivity.this.color = color;
                SetColor();
            }

            @Override
            public void onCancel(AmbilWarnaDialog dialog)
            {
                //Toast.makeText(getApplicationContext(), "cancel", Toast.LENGTH_SHORT).show();
            }
        });
        dialog.show();
    }

    @SuppressLint("UseCompatLoadingForDrawables")
    void SetColor()
    {
        Color.setBackground(ImageTools.setTint(getResources().getDrawable(R.drawable.rounded_indicator_ui), color));
    }

    public void onClick_pB_Back(View view) {
        finish();
    }
}