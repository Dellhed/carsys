package ru.carsys.dpm_555;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;

import java.util.Locale;
import java.util.Objects;

import ru.carsys.dpm_555.DataBase.Setting;
import ru.carsys.dpm_555.ui.Ble;
import ru.carsys.dpm_555.ui.ImageTools;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link SettingFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class SettingFragment extends Fragment {

    Button pB_UserManual;

    TextView tView_DevSetting;
    View div_DevSetting;
    ConstraintLayout CLayout_Contrast;
    ConstraintLayout CLayout_CalibrationFe;
    ConstraintLayout CLayout_CalibrationNFe;
    ConstraintLayout CLayout_GalvanizationDetector;
    ConstraintLayout CLayout_MagneticPuttyDetector;
    ConstraintLayout CLayout_Range;
    ConstraintLayout CLayout_AnimationSpeed;

    ConstraintLayout CLayout_TechnicalSupport;
    ConstraintLayout CLayout_MeasurementRules;
    ConstraintLayout CLayout_ThicknessTable;
    ConstraintLayout CLayout_Buy;

    ConstraintLayout CLayout_Rangelimits;

    private final String TAG = "SettingFragment";
    public SettingFragment() {
        // Required empty public constructor
    }

    public static SettingFragment newInstance(String param1, String param2) {
        SettingFragment fragment = new SettingFragment();
        Bundle args = new Bundle();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @SuppressLint("MissingInflatedId")
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // Inflate the layout for this fragment

        View view = inflater.inflate(R.layout.fragment_setting, container, false);

        Setting.read();

        pB_UserManual = view.findViewById(R.id.pB_UserManual);

        tView_DevSetting = view.findViewById(R.id.tView_DevSetting);
        div_DevSetting = view.findViewById(R.id.div_DevSetting);
        CLayout_Contrast = view.findViewById(R.id.CLayout_Contrast);
        CLayout_CalibrationFe = view.findViewById(R.id.CLayout_CalibrationFe);
        CLayout_CalibrationNFe = view.findViewById(R.id.CLayout_CalibrationNFe);
        CLayout_GalvanizationDetector = view.findViewById(R.id.CLayout_GalvanizationDetector);
        CLayout_MagneticPuttyDetector = view.findViewById(R.id.CLayout_MagneticPuttyDetector);
        CLayout_Range = view.findViewById(R.id.CLayout_Range);
        CLayout_AnimationSpeed = view.findViewById(R.id.CLayout_AnimationSpeed);

        CLayout_TechnicalSupport = view.findViewById(R.id.CLayout_TechnicalSupport);
        CLayout_MeasurementRules = view.findViewById(R.id.CLayout_MeasurementRules);
        CLayout_ThicknessTable = view.findViewById(R.id.CLayout_ThicknessTable);
        CLayout_Buy = view.findViewById(R.id.CLayout_Buy);

        CLayout_Rangelimits = view.findViewById(R.id.CLayout_Rangelimits);

        CLayout_AnimationSpeed.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                show_AnimationSpeedDialog();
            }
        });

        CLayout_Rangelimits.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                Intent intent = new Intent(getContext(), RangeLimitsActivity.class);
                startActivity(intent);
            }
        });

        CLayout_Range.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                Intent intent = new Intent(getContext(), DevRangeActivity.class);
                startActivity(intent);
            }
        });

        CLayout_CalibrationFe.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                Intent intent = new Intent(getContext(), SettingUpCalibrationsActivity.class);
                intent.putExtra("Type", "Fe");
                startActivity(intent);
            }
        });

        CLayout_CalibrationNFe.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                Intent intent = new Intent(getContext(), SettingUpCalibrationsActivity.class);
                intent.putExtra("Type", "NFe");
                startActivity(intent);
            }
        });

        CLayout_Buy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                Uri uriUrl;
                if(Objects.equals(Setting.getLanguage(), "ru"))
                {
                    uriUrl = Uri.parse("https://car-sys.com/ru/");
                }
                else
                {
                    uriUrl = Uri.parse("https://car-sys.com/ru/");
                }
                Intent launchBrowser = new Intent(Intent.ACTION_VIEW, uriUrl);
                startActivity(launchBrowser);
            }
        });

        CLayout_TechnicalSupport.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                Uri uriUrl;
                if(Objects.equals(Setting.getLanguage(), "ru"))
                {
                    uriUrl = Uri.parse("https://car-sys.com/ru/garantia/");
                }
                else
                {
                    uriUrl = Uri.parse("https://car-sys.com/ru/garantia/");
                }
                Intent launchBrowser = new Intent(Intent.ACTION_VIEW, uriUrl);
                startActivity(launchBrowser);
            }
        });

        CLayout_MeasurementRules.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                Intent intent = new Intent(getContext(), MeasurementRulesActivity.class);
                startActivity(intent);
            }
        });

        CLayout_ThicknessTable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                Intent intent = new Intent(getContext(), ThicknessTableActivity.class);
                startActivity(intent);
            }
        });

        pB_UserManual.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                Uri uriUrl;
                if(Objects.equals(Setting.getLanguage(), "ru"))
                {
                    uriUrl = Uri.parse("https://car-sys.com/ru/android-app-ru/");
                }
                else
                {
                    uriUrl = Uri.parse("https://car-sys.com/ru/android-app-ru/");
                }
                Intent launchBrowser = new Intent(Intent.ACTION_VIEW, uriUrl);
                startActivity(launchBrowser);
            }
        });

        CLayout_Contrast.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                DeviceLcdContrast.sendRead();
            }
        });

        CLayout_GalvanizationDetector.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                GalvanizationDetector.sendRead();
            }
        });

        CLayout_MagneticPuttyDetector.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                MagneticPuttyDetector.sendRead();
            }
        });

        updateUi();
        DeviceSetting.sendRead();

        TextView tView_Language = view.findViewById(R.id.tView_Language);
        if(Objects.equals(Setting.getLanguage(), ""))
        {
            tView_Language.setText(getString(R.string.LikeInTheSystem));
        }
        else if(Objects.equals(Setting.getLanguage(), "en"))
        {
            tView_Language.setText(getString(R.string.Language_EN));
        }
        if(Objects.equals(Setting.getLanguage(), "ru"))
        {
            tView_Language.setText(getString(R.string.Language_RU));
        }

        final String[] Themes_List = {getString(R.string.Light), getString(R.string.Dark)};
        TextView tView_Themes = view.findViewById(R.id.tView_Themes);
        tView_Themes.setText(Themes_List[Setting.getThemesId()]);

        @SuppressLint("UseSwitchCompatOrMaterialCode") Switch switch_ScreenOff = view.findViewById(R.id.switch_ScreenOff);
        switch_ScreenOff.setChecked(Setting.getScreenOff() != 0);
        ImageTools.setSwitchColor(switch_ScreenOff);

        @SuppressLint("UseSwitchCompatOrMaterialCode") Switch switch_SoundNotifications = view.findViewById(R.id.switch_SoundNotifications);
        switch_SoundNotifications.setChecked(Setting.getSoundNotifications() != 0);
        ImageTools.setSwitchColor(switch_SoundNotifications);

        TextView tView_Unit = view.findViewById(R.id.tView_Unit);
        tView_Unit.setText(Setting.getUnitsOfMeasurementString());

        return view;
    }

    private void setVisibility(boolean value)
    {
        if(value)
        {
            tView_DevSetting.setVisibility(View.VISIBLE);
            div_DevSetting.setVisibility(View.VISIBLE);

            CLayout_Contrast.animate().scaleY(1).setDuration(100).start();
            CLayout_Contrast.setVisibility(View.VISIBLE);

            CLayout_CalibrationFe.animate().scaleY(1).setDuration(100).start();
            CLayout_CalibrationFe.setVisibility(View.VISIBLE);

            CLayout_CalibrationNFe.animate().scaleY(1).setDuration(100).start();
            CLayout_CalibrationNFe.setVisibility(View.VISIBLE);

            CLayout_GalvanizationDetector.animate().scaleY(1).setDuration(100).start();
            CLayout_GalvanizationDetector.setVisibility(View.VISIBLE);

            CLayout_MagneticPuttyDetector.animate().scaleY(1).setDuration(100).start();
            CLayout_MagneticPuttyDetector.setVisibility(View.VISIBLE);

            CLayout_Range.animate().scaleY(1).setDuration(100).start();
            CLayout_Range.setVisibility(View.VISIBLE);
        }
        else
        {
            CLayout_Contrast.animate().scaleY(0).setDuration(100);
            CLayout_Contrast.animate().withEndAction(() -> {
                CLayout_Contrast.setVisibility(View.GONE);
            }).start();

            CLayout_CalibrationFe.animate().scaleY(0).setDuration(100);
            CLayout_CalibrationFe.animate().withEndAction(() -> {
                CLayout_CalibrationFe.setVisibility(View.GONE);
            }).start();

            CLayout_CalibrationNFe.animate().scaleY(0).setDuration(100);
            CLayout_CalibrationNFe.animate().withEndAction(() -> {
                CLayout_CalibrationNFe.setVisibility(View.GONE);
            }).start();

            CLayout_GalvanizationDetector.animate().scaleY(0).setDuration(100);
            CLayout_GalvanizationDetector.animate().withEndAction(() -> {
                CLayout_GalvanizationDetector.setVisibility(View.GONE);
            }).start();

            CLayout_MagneticPuttyDetector.animate().scaleY(0).setDuration(100);
            CLayout_MagneticPuttyDetector.animate().withEndAction(() -> {
                CLayout_MagneticPuttyDetector.setVisibility(View.GONE);
            }).start();

            CLayout_Range.animate().scaleY(0).setDuration(100);
            CLayout_Range.animate().withEndAction(() -> {
                CLayout_Range.setVisibility(View.GONE);
            }).start();

            tView_DevSetting.setVisibility(View.GONE);
            div_DevSetting.setVisibility(View.GONE);
        }
    }

    public void show_AnimationSpeedDialog() {
        final AlertDialog.Builder builder = new AlertDialog.Builder(getContext(), R.style.CustomAlertDialog);
        View DetectorDialogLayout = getLayoutInflater().inflate(R.layout.animation_speed_dialog, null);
        builder.setView(DetectorDialogLayout);
        AlertDialog alertDialog = builder.create();
        alertDialog.setCanceledOnTouchOutside(true);

        //TextView tView_Title = DetectorDialogLayout.findViewById(R.id.tView_Title);
        TextView tView_Value = DetectorDialogLayout.findViewById(R.id.tView_Value);
        Button pB_Ok = DetectorDialogLayout.findViewById(R.id.pB_Ok);
        Button pB_Cancel = DetectorDialogLayout.findViewById(R.id.pB_Cancel);
        SeekBar seekBar = DetectorDialogLayout.findViewById(R.id.seekBar);

        seekBar.setMin(6);
        seekBar.setMax(10);
        seekBar.setProgress((1500 - Setting.getAnimationSpeed()) / 100);
        tView_Value.setText("" + (seekBar.getProgress() - 5) + "X");

        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {

                tView_Value.setText("" + (seekBar.getProgress() - 5) + "X");
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        });

        pB_Ok.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Setting.setAnimationSpeed(1500 - (seekBar.getProgress() * 100));
                Setting.update();
                alertDialog.dismiss();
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

    public void updateUi()
    {
        if(CLayout_Contrast == null)
        {
            return;
        }
        setVisibility(Ble.isConnected());
    }

}