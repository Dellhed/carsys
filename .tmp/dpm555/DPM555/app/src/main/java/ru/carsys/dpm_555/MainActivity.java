package ru.carsys.dpm_555;

import android.app.Activity;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothManager;
import android.content.pm.PackageInfo;
import android.content.res.Configuration;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.media.ToneGenerator;
import android.os.Handler;
import android.Manifest;
import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.provider.Settings;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;


import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

import cn.wch.ch9140lib.CH9140BluetoothManager;
import cn.wch.ch9140lib.callback.CH9140MTUCallback;
import cn.wch.ch9140lib.callback.ConnectStatus;
import cn.wch.ch9140lib.callback.EnumResult;
import cn.wch.ch9140lib.exception.CH9140LibException;
import cn.wch.ch9140lib.utils.Location;
import ru.carsys.dpm_555.DataBase.Brand;
import ru.carsys.dpm_555.DataBase.CarBody;
import ru.carsys.dpm_555.DataBase.Company;
import ru.carsys.dpm_555.DataBase.EasyMeasure;
import ru.carsys.dpm_555.DataBase.Expert;
import ru.carsys.dpm_555.DataBase.Model;
import ru.carsys.dpm_555.DataBase.RangeLimits;
import ru.carsys.dpm_555.DataBase.ReportDbHelper;
import ru.carsys.dpm_555.DataBase.Setting;
import ru.carsys.dpm_555.DataBase.SqlIte;
import ru.carsys.dpm_555.databinding.ActivityMainBinding;
import ru.carsys.dpm_555.ui.Ble;
import ru.carsys.dpm_555.ui.CustomAlertDialog;
import ru.carsys.dpm_555.ui.CustomToast;
import ru.carsys.dpm_555.ui.DateTime;
import ru.carsys.dpm_555.ui.DeviceDialog;
import ru.carsys.dpm_555.ui.ImageTools;
import ru.carsys.dpm_555.ui.LogAdapter;
import ru.carsys.dpm_555.ui.WaitDialog;

@RequiresApi(api = Build.VERSION_CODES.TIRAMISU)
public class MainActivity extends AppCompatActivity implements BottomNavigationView.OnNavigationItemSelectedListener{

    private final String TAG = "MainActivity";
    private ActivityMainBinding binding;

    BottomNavigationView bottomNavigationView;
    HomeFragment homeFragment = new HomeFragment();
    SettingFragment settingFragment = new SettingFragment();
    ConnectFragment connectFragment = new ConnectFragment();
    ArchiveFragment archiveFragment = new ArchiveFragment();
    ReportFragment reportFragment = new ReportFragment();

    Model model;
    Brand brand;
    CarBody carBody;
    RangeLimits rangeLimits;
    Company company;
    Expert expert;

    Context BleContext;

    private Handler custom_handler;;

    private final Handler handler = new Handler(Looper.getMainLooper());

    private final int REQUEST_BLUETOOTH_CODE = 111;
    private final int REQUEST_FILE_CODE = 110;

    String[] permissions_ble;

    private Runnable transitionRunnable;
    private DeviceDialog deviceDialog;

    protected  String address;
    private AlertDialog alertDialog;

    private CustomAlertDialog CustomDialog;

    @SuppressLint({"MissingInflatedId", "WrongConstant"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        SqlIte.SettingInit(this);
        if(SqlIte.dbSetting.isOpen())
        {
            Log.d(TAG, " . SqlIte.dbSetting: Open");
        }
        else
        {
            Log.d(TAG, " . SqlIte.dbSetting: Close");
        }
        Setting.Init(this);

        if(Setting.read() != 1)
        {
            Setting.delTable();
            SqlIte.settingDbHelper.onUpgrade(SqlIte.dbSetting, 1, 1);
            Setting.read();
        }

        Locale locale = new Locale(Setting.getLanguage());
        if(Objects.equals(Setting.getLanguage(), "ru"))
        {
            DateTime.setZone(DateTime.Zone.RU);
        }
        else
        {
            DateTime.setZone(DateTime.Zone.EN);
        }

        Locale.setDefault(locale);
        Configuration config = new Configuration();
        config.setLocale(locale);
        getBaseContext().getResources().updateConfiguration(config, null);

        if (Setting.getThemesId() == 0) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        } else if (Setting.getThemesId() == 1) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
        }


        model = new Model(this);
        brand = new Brand(this);
        carBody = new CarBody(this);
        rangeLimits = new RangeLimits(this);
        company = new Company(this);
        expert = new Expert(this);

        Log.d(TAG, " . SDK: " + Build.VERSION.SDK_INT);
        LogAdapter.AddLine(" . SDK API: " + Build.VERSION.SDK_INT);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            permissions_ble = new String[]{
                    Manifest.permission.BLUETOOTH_CONNECT,
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION,
                    Manifest.permission.BLUETOOTH,
                    Manifest.permission.BLUETOOTH_ADMIN,
                    Manifest.permission.BLUETOOTH_SCAN,
            };
        } else {
            CustomDialog = new CustomAlertDialog(MainActivity.this, getString(R.string.Message), getString(R.string.ConnectThicknessGauge), true, getString(R.string.Confirm), getString(R.string.Cancel));
            CustomDialog.pB_Ok.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v)
                {
                    CustomDialog.dismiss();
                }
            });
            CustomDialog.pB_Cancel.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v)
                {
                    CustomDialog.dismiss();
                    finishAffinity();
                }
            });

            CustomDialog.show();

            permissions_ble = new String[]{
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION,
                    Manifest.permission.BLUETOOTH,
                    Manifest.permission.BLUETOOTH_ADMIN
            };
        }

        bottomNavigationView = findViewById(R.id.bottomNavigationView);
        bottomNavigationView.setOnNavigationItemSelectedListener(this);
        bottomNavigationView.setSelectedItemId(R.id.pB_Home);
        if (Ble.isConnected()) {
            getSupportFragmentManager().beginTransaction().replace(R.id.flFragment, homeFragment).commit();
            homeFragment.onAttach(this);
        } else {
            getSupportFragmentManager().beginTransaction().replace(R.id.flFragment, connectFragment).commit();
        }


        ReportFragment.setConnectedEventListener(new ReportFragment.onConnected() {
            public void onEvent() {
                BleContext = MainActivity.this;
                initBle();
            }
        });
        ReportActivity.setConnectedEventListener(new ReportActivity.onConnected() {
            public void onEvent(Context context) {
                BleContext = context;
                initBle();
            }
        });
        MeasuringActivity.setConnectedEventListener(new MeasuringActivity.onConnected() {
            public void onEvent(Context context) {
                BleContext = context;
                initBle();
            }
        });

        OnBackPressedCallback callback = new OnBackPressedCallback(true)
        {

            @Override public void handleOnBackPressed()
            {
                CustomDialog = new CustomAlertDialog(MainActivity.this, getString(R.string.Warning), getString(R.string.LogOutNow), true, getString(R.string.Confirm), getString(R.string.Cancel));
                CustomDialog.show();

                CustomDialog.pB_Ok.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v)
                    {
                        CustomDialog.dismiss();
                        finishAffinity();
                        finish();
                    }
                });
                CustomDialog.pB_Cancel.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v)
                    {
                        CustomDialog.dismiss();
                    }
                });
            }
        };
        getOnBackPressedDispatcher().addCallback(this, callback);
        //FileTools.PermissionFile(this, REQUEST_FILE_CODE);
    }


    public void start_Probe_SW_Connect()
    {
        custom_handler = new Handler();
        custom_handler.postDelayed(updateTimerThread, 250);

    }

    public void stop_Probe_SW_Connect()
    {
        if(custom_handler != null) {
            custom_handler.removeCallbacks(updateTimerThread);
        }
    }

    private final Runnable updateTimerThread = new Runnable() {

        public void run() {
            DeviceInfo.sendRead();
            custom_handler.postDelayed(this, 250);
        }
    };


    @Override
    public void onRequestPermissionsResult(int requestCode,
                                           @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == REQUEST_FILE_CODE) {
            List<String> deniedPermissions = new ArrayList<>();
            for (int i = 0; i < permissions.length; i++) {
                if (grantResults[i] != PackageManager.PERMISSION_GRANTED) {
                    deniedPermissions.add(permissions[i]);
                }
            }

            if (deniedPermissions.isEmpty()) {
                LogAdapter.AddLine(" . Все разрешения доступа к файловой системе предоставлены.");
                if (DebugActivity.DEBUG) {
                    Log.d(TAG, " . onRequestPermissionsResult(), All permissions granted");
                }
            } else {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                    LogAdapter.AddLine(" . Нет разрешений доступа к файловой системе: " + deniedPermissions);
                    if (DebugActivity.DEBUG) {
                        Log.d(TAG, " . onRequestPermissionsResult(), Permissions denied: " + deniedPermissions);
                    }
                }
            }
        }
        else
        if (requestCode == REQUEST_BLUETOOTH_CODE)
        {
            List<String> deniedPermissions = new ArrayList<>();
            for (int i = 0; i < permissions.length; i++) {
                if (grantResults[i] != PackageManager.PERMISSION_GRANTED) {
                    deniedPermissions.add(permissions[i]);
                }
            }

            if (deniedPermissions.isEmpty())
            {
                LogAdapter.AddLine(" . Все разрешения доступа к BLUETOOTH предоставлены.");
                if(DebugActivity.DEBUG)
                {
                    Log.d(TAG, " . onRequest(), All BLUETOOTH access permissions granted");
                }
                initBle();
            } else
            {
                LogAdapter.AddLine(" . Нет разрешений доступа к BLUETOOTH: " + deniedPermissions);
                if(DebugActivity.DEBUG) {
                    Log.d(TAG, " . onRequest(), Permissions BLUETOOTH denied: " + deniedPermissions);
                }
            }
        }
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item)
    {
        int item_id = item.getItemId();//reportFragment
        if (item_id == R.id.pB_Home)
        {
            if(Ble.isConnected())
            {
                getSupportFragmentManager().beginTransaction().replace(R.id.flFragment, homeFragment).commit();
            }
            else
            {
                getSupportFragmentManager().beginTransaction().replace(R.id.flFragment, connectFragment).commit();
            }

            return true;
        }
        else if (item_id == R.id.pB_Report)
        {
            getSupportFragmentManager().beginTransaction().replace(R.id.flFragment, reportFragment).commit();
            return true;
        }
        else if (item_id == R.id.pB_Archive)
        {
            getSupportFragmentManager().beginTransaction().replace(R.id.flFragment, archiveFragment).commit();
            return true;
        }
        else if (item_id == R.id.pB_Setting)
        {
            getSupportFragmentManager().beginTransaction().replace(R.id.flFragment, settingFragment).commit();
            return true;
        }
        return false;
    }


    private void show_LanguageDialog()
    {
        final String[] Language_List = {getString(R.string.LikeInTheSystem), getString(R.string.Language_RU), getString(R.string.Language_EN)};

        AlertDialog.Builder builder = new AlertDialog.Builder(this, R.style.CustomAlertDialog);
        builder.setTitle(getResources().getString(R.string.SelectLanguage));
        int Id = 0;
        if(Objects.equals(Setting.getLanguage(), "ru"))
        {
            Id = 1;
        }
        else if(Objects.equals(Setting.getLanguage(), "en"))
        {
            Id = 2;
        }
        builder.setSingleChoiceItems(Language_List, Id, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                @SuppressLint("WrongViewCast") TextView tView_Language = findViewById(R.id.tView_Language);

                dialog.dismiss();
                if(which == 0)
                {
                    Setting.setLanguage("");
                }
                else
                if(which == 1)
                {
                    Setting.setLanguage("ru");
                }
                else if(which == 2)
                {
                    Setting.setLanguage("en");
                }
                Setting.update();

                Ble.setConnected(false);
                try {
                    CH9140BluetoothManager.getInstance().closeDevice(Setting.getBleMac(),false);
                } catch (CH9140LibException e) {
                    LogAdapter.AddLine(" . Ошибка: " + e.getMessage());
                    if(DebugActivity.DEBUG) {
                        Log.d(TAG, " . Error: " + e.getMessage());
                    }
                }
                restartActivityLegacy();
            }
        });
        AlertDialog dialog = builder.create();
        dialog.setCanceledOnTouchOutside(true);
        dialog.show();
    }
    public void onClick_SettingTemplate(View view)
    {
        Intent intent = new Intent(MainActivity.this, SettingReportActivity.class);
        startActivity(intent);
    }

    public void onClick_SelectLanguage(View view)
    {
        show_LanguageDialog();
    }

    private void show_ThemesDialog()
    {

        final String[] Themes_List = {getResources().getString(R.string.Light), getResources().getString(R.string.Dark)};

        AlertDialog.Builder builder = new AlertDialog.Builder(this, R.style.CustomAlertDialog);
        builder.setTitle(getResources().getString(R.string.SelectThemes));
        builder.setSingleChoiceItems(Themes_List, Setting.getThemesId(), new DialogInterface.OnClickListener()
        {
            public void onClick(DialogInterface dialog, int which)
            {
                @SuppressLint("WrongViewCast") TextView tView_Themes = findViewById(R.id.tView_Themes);
                tView_Themes.setText(Themes_List[which]);
                dialog.dismiss();

                Setting.setThemesId(which);
                Setting.update();

                Ble.setConnected(false);
                try {
                    CH9140BluetoothManager.getInstance().closeDevice(Setting.getBleMac(),false);
                } catch (CH9140LibException e) {
                    LogAdapter.AddLine(" . Ошибка: " + e.getMessage());
                    if(DebugActivity.DEBUG) {
                        Log.d(TAG, " . Error: " + e.getMessage());
                    }
                }
                restartActivityLegacy();
            }
        });
        AlertDialog dialog = builder.create();
        dialog.setCanceledOnTouchOutside(true);
        dialog.show();
    }

    private void restartActivityLegacy() {
        finishAffinity();
        Intent intent = new Intent(MainActivity.this, SplashActivity.class);
        startActivity(intent);
    }

    public void onClick_SelectThemes(View view)
    {
        show_ThemesDialog();
    }

    private void show_TemplateDialog()
    {
        final String[] Template_List = {getString(R.string.DefaultReportTemplate)};

        AlertDialog.Builder builder = new AlertDialog.Builder(this, R.style.CustomAlertDialog);
        builder.setTitle(R.string.SelectATemplate);
        builder.setSingleChoiceItems(Template_List, 0, new DialogInterface.OnClickListener()
        {
            public void onClick(DialogInterface dialog, int which)
            {
                @SuppressLint("WrongViewCast") TextView tView_Template = findViewById(R.id.tView_Template);
                tView_Template.setText(Template_List[which ]);
                dialog.dismiss();
            }
        });
        AlertDialog dialog = builder.create();
        dialog.setCanceledOnTouchOutside(true);
        dialog.show();
    }

    public void onClick_SelectTemplate(View view)
    {
        show_TemplateDialog();
    }
    public void on_SwitchScreenOff(View view)
    {
        @SuppressLint("UseSwitchCompatOrMaterialCode") Switch switch_ScreenOff = view.findViewById(R.id.switch_ScreenOff);
        switch_ScreenOff.setChecked(Setting.getScreenOff() != 0);

        switch_ScreenOff.setChecked(!switch_ScreenOff.isChecked());
        Setting.setScreenOff(switch_ScreenOff.isChecked() ? 1 : 0);
        Setting.update();
        ImageTools.setSwitchColor(switch_ScreenOff);
    }

    public void onClick_SwitchSoundNotifications(View view)
    {
        Setting.read();
        @SuppressLint("UseSwitchCompatOrMaterialCode") Switch switch_SoundNotifications = view.findViewById(R.id.switch_SoundNotifications);
        switch_SoundNotifications.setChecked(Setting.getSoundNotifications() != 0);

        switch_SoundNotifications.setChecked(!switch_SoundNotifications.isChecked());
        Setting.setSoundNotifications(switch_SoundNotifications.isChecked() ? 1 : 0);
        Setting.update();
        ImageTools.setSwitchColor(switch_SoundNotifications);
    }

    private void show_UnitDialog()
    {
        Setting.read();

        AlertDialog.Builder builder = new AlertDialog.Builder(this, R.style.CustomAlertDialog);

        builder.setTitle(R.string.SelectUnitsOfMeasurement);
        builder.setSingleChoiceItems(Setting.Unit_List, Setting.getUnitsOfMeasurementID(), new DialogInterface.OnClickListener()
        {
            public void onClick(DialogInterface dialog, int which)
            {
                @SuppressLint("WrongViewCast") TextView tView_Unit = findViewById(R.id.tView_Unit);
                tView_Unit.setText(Setting.Unit_List[which]);
                dialog.dismiss();
                Setting.setUnitsOfMeasurementID(which);
                Setting.update();
            }
        });
        AlertDialog dialog = builder.create();
        dialog.setCanceledOnTouchOutside(true);
        dialog.show();
    }

    public void onClick_SelectUnit(View view)
    {
        show_UnitDialog();
    }


    public void show_GalvanizationDetectorDialog()
    {
        final View DetectorDialogLayout = getLayoutInflater().inflate(R.layout.detector_dialog, null);

        TextView tView_Title = DetectorDialogLayout.findViewById(R.id.tView_Title);
        TextView tView_Value = DetectorDialogLayout.findViewById(R.id.tView_Value);
        Button pB_Ok = DetectorDialogLayout.findViewById(R.id.pB_Ok);
        Button pB_Cancel = DetectorDialogLayout.findViewById(R.id.pB_Cancel);
        Button pB_Default = DetectorDialogLayout.findViewById(R.id.pB_Default);
        SeekBar seekBar = DetectorDialogLayout.findViewById(R.id.seekBar);
        Switch switch_OnOff = DetectorDialogLayout.findViewById(R.id.switch_OnOff);

        tView_Title.setText(getResources().getString(R.string.GalvanizationDetector));
        if(GalvanizationDetector.getInversion())
        {
            seekBar.setMax(GalvanizationDetector.getMax() - GalvanizationDetector.getMin());
            seekBar.setMin(0);
            seekBar.setProgress(GalvanizationDetector.getMax() - GalvanizationDetector.getCurrent());
        }
        else
        {
            seekBar.setMax(GalvanizationDetector.getMax());
            seekBar.setMin(GalvanizationDetector.getMin());
            seekBar.setProgress(GalvanizationDetector.getCurrent());
        }

        tView_Value.setText("" + (int)(seekBar.getProgress() / GalvanizationDetector.getDiv()));
        int step = GalvanizationDetector.getDiv();

        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                int roundedProgress = (progress / step) * step;
                if (roundedProgress != seekBar.getProgress()) {
                    if(roundedProgress < seekBar.getMin())
                    {
                        roundedProgress = seekBar.getMin();
                    }
                    seekBar.setProgress(roundedProgress);

                }
                tView_Value.setText("" + roundedProgress / step);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        });

        if(GalvanizationDetector.getEnabledFunc())
        {
            switch_OnOff.setVisibility(View.VISIBLE);
        }
        else
        {
            switch_OnOff.setVisibility(View.GONE);
            switch_OnOff.setChecked(GalvanizationDetector.getEnabled());
        }

        final AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this,R.style.CustomAlertDialog);
        builder.setView(DetectorDialogLayout);


        alertDialog = builder.create();
        alertDialog.setCanceledOnTouchOutside(true);

        pB_Default.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                if(GalvanizationDetector.getInversion())
                {
                    seekBar.setProgress(GalvanizationDetector.getMax() - GalvanizationDetector.getDefault());
                }
                else
                {
                    seekBar.setProgress(GalvanizationDetector.getDefault());
                }
                tView_Value.setText("" + (int)(seekBar.getProgress() / GalvanizationDetector.getDiv()));
            }
        });

        pB_Ok.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {

                if(GalvanizationDetector.getInversion())
                {
                    GalvanizationDetector.setCurrent((short) (GalvanizationDetector.getMax() - seekBar.getProgress()));
                }
                else
                {
                    GalvanizationDetector.setCurrent((short) seekBar.getProgress());
                }
                GalvanizationDetector.sendWrite();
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

    public void show_MagneticPuttyDetectorDialog()
    {
        final View DetectorDialogLayout = getLayoutInflater().inflate(R.layout.detector_dialog, null);

        TextView tView_Title = DetectorDialogLayout.findViewById(R.id.tView_Title);
        TextView tView_Value = DetectorDialogLayout.findViewById(R.id.tView_Value);
        Button pB_Ok = DetectorDialogLayout.findViewById(R.id.pB_Ok);
        Button pB_Cancel = DetectorDialogLayout.findViewById(R.id.pB_Cancel);
        Button pB_Default = DetectorDialogLayout.findViewById(R.id.pB_Default);
        SeekBar seekBar = DetectorDialogLayout.findViewById(R.id.seekBar);
        Switch switch_OnOff = DetectorDialogLayout.findViewById(R.id.switch_OnOff);


        tView_Title.setText(getResources().getString(R.string.MagneticPuttyDetector));
        if(MagneticPuttyDetector.getInversion())
        {
            seekBar.setMax(MagneticPuttyDetector.getMax() - MagneticPuttyDetector.getMin());
            seekBar.setMin(0);
            seekBar.setProgress(MagneticPuttyDetector.getMax() - MagneticPuttyDetector.getCurrent());
        }
        else
        {
            seekBar.setMax(MagneticPuttyDetector.getMax());
            seekBar.setMin(MagneticPuttyDetector.getMin());
            seekBar.setProgress(MagneticPuttyDetector.getCurrent());
        }
        tView_Value.setText("" + (int)(seekBar.getProgress() / MagneticPuttyDetector.getDiv()));

        int step = MagneticPuttyDetector.getDiv();

        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                int roundedProgress = (progress / step) * step;
                if (roundedProgress != seekBar.getProgress()) {
                    if(roundedProgress < seekBar.getMin())
                    {
                        roundedProgress = seekBar.getMin();
                    }
                    seekBar.setProgress(roundedProgress);
                }
                tView_Value.setText("" + roundedProgress / step);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        });

        if(MagneticPuttyDetector.getEnabledFunc())
        {
            switch_OnOff.setVisibility(View.VISIBLE);
        }
        else
        {
            switch_OnOff.setVisibility(View.GONE);
            switch_OnOff.setChecked(MagneticPuttyDetector.getEnabled());
        }

        final AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this,R.style.CustomAlertDialog);
        builder.setView(DetectorDialogLayout);
        alertDialog = builder.create();
        alertDialog.setCanceledOnTouchOutside(true);

        pB_Default.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                if(MagneticPuttyDetector.getInversion())
                {
                    seekBar.setProgress(MagneticPuttyDetector.getMax() - MagneticPuttyDetector.getDefault());
                }
                else
                {
                    seekBar.setProgress(MagneticPuttyDetector.getDefault());
                }
                tView_Value.setText("" + (int)(seekBar.getProgress() / MagneticPuttyDetector.getDiv()));
            }
        });

        pB_Ok.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {

                if(MagneticPuttyDetector.getInversion())
                {
                    MagneticPuttyDetector.setCurrent((short) (MagneticPuttyDetector.getMax() - seekBar.getProgress()));
                }
                else
                {
                    MagneticPuttyDetector.setCurrent((short) seekBar.getProgress());
                }
                MagneticPuttyDetector.sendWrite();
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

    public void show_ContrastDialog()
    {

        final View DetectorDialogLayout = getLayoutInflater().inflate(R.layout.contrast_dialog, null);

        TextView tView_Title = DetectorDialogLayout.findViewById(R.id.tView_Title);
        Button pB_Ok = DetectorDialogLayout.findViewById(R.id.pB_Ok);
        Button pB_Cancel = DetectorDialogLayout.findViewById(R.id.pB_Cancel);
        Button pB_Default = DetectorDialogLayout.findViewById(R.id.pB_Default);
        SeekBar seekBar = DetectorDialogLayout.findViewById(R.id.seekBar);

        seekBar.setMin(DeviceLcdContrast.getMin());
        seekBar.setMax(DeviceLcdContrast.getMax());
        seekBar.setProgress(DeviceLcdContrast.getCurrent());


        if(DeviceLcdContrast.getTypeLcd() == 1)
        {
            tView_Title.setText(getResources().getString(R.string.ContrastLcd));
        }
        else
        {
            tView_Title.setText(getResources().getString(R.string.BrightnessLcd));
        }

        final AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this,R.style.CustomAlertDialog);
        builder.setView(DetectorDialogLayout);
        alertDialog = builder.create();
        alertDialog.setCanceledOnTouchOutside(true);

        pB_Default.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                seekBar.setProgress(DeviceLcdContrast.getDefault());
            }
        });

        pB_Ok.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                DeviceLcdContrast.setCurrent((short) seekBar.getProgress());
                DeviceLcdContrast.sendWrite();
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

    public void onClick_SelectInformationAboutThicknessGauge(View view)
    {
        String SoftwareVersion;
        if(DeviceInfo.getSoftwareVersion() == 0)
        {
            SoftwareVersion = "-";
        }
        else
        {
            SoftwareVersion = String.format("%04X", (DeviceInfo.getSoftwareVersion() & 0xFFFF));
        }

        String DateProduced;
        if(DeviceInfo.getDateProduced() == 0)
        {
            DateProduced = "-";
        }
        else
        {
            DateProduced = String.format("%04X", (DeviceInfo.getDateProduced() & 0xFFFF));
        }

        String DeviceNumber;
        if(DeviceInfo.getDeviceNumber() == 0)
        {
            DeviceNumber = "-";
        }
        else
        {
            DeviceNumber = String.format("%04X", (DeviceInfo.getDeviceNumber() & 0xFFFF));
        }
        String DeviceName;
        if(DeviceInfo.getNameResId() != 0)
        {
            DeviceName = getString(DeviceInfo.getNameResId());
        }
        else
        {
            DeviceName = "-";
        }
        
        CustomDialog = new CustomAlertDialog(MainActivity.this, getString(R.string.InformationAboutThicknessGauge),
                getString(R.string.SoftwareVersion) + ": " + SoftwareVersion + DateProduced +
                        "\n" + getString(R.string.DeviceNumber) + ": " + DeviceNumber +
                        "\n" + getString(R.string.DeviceName) + ": " + DeviceName,
                false, getString(R.string.Confirm), getString(R.string.Close));

        CustomDialog.pB_Ok.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                CustomDialog.dismiss();
            }
        });
        CustomDialog.pB_Cancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                CustomDialog.dismiss();
            }
        });

        CustomDialog.show();
    }

    public void onClick_SelectAboutTheApplication(View view) throws PackageManager.NameNotFoundException {
        PackageInfo packageInfo = getPackageManager().getPackageInfo(getPackageName(), 0);
        String versionName = packageInfo.versionName;

        CustomDialog = new CustomAlertDialog(MainActivity.this, getString(R.string.AboutTheApplication),
                getString(R.string.SupportedDevices) + ":\n\t" + getString(R.string.CarSysAvtopodbor) + "\n\t" + getString(R.string.CarSysAvtoexpert) + "\n\n" + getString(R.string.Version) + ": " + versionName + ", DB: " + Setting.getDbVersion(),
                false, getString(R.string.Confirm), getString(R.string.Close));
        CustomDialog.show();

        CustomDialog.pB_Ok.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                CustomDialog.dismiss();
                finish();
            }
        });
        CustomDialog.pB_Cancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                CustomDialog.dismiss();
            }
        });
    }

    public void onClick_SelectDebugInformation(View view)
    {
        Intent intent = new Intent(MainActivity.this, DebugActivity.class);
        startActivity(intent);
    }

    public void onClick_pB_Connect(View view)
    {
        BleContext = MainActivity.this;
        initBle();
    }

    public static boolean isSupportBle(Context context)
    {
        PackageManager packageManager = context.getPackageManager();
        return BluetoothAdapter.getDefaultAdapter() != null && packageManager != null && packageManager.hasSystemFeature(PackageManager.FEATURE_BLUETOOTH_LE);
    }

    public void requestPermission()
    {
        Log.d(TAG, " . requestPermission()");
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S)
        {
            if (ActivityCompat.checkSelfPermission(this, Manifest.permission.BLUETOOTH_CONNECT) != PackageManager.PERMISSION_GRANTED)
            {
                CustomDialog = new CustomAlertDialog(MainActivity.this, getString(R.string.Warning), getString(R.string.HelpLocationPermising), true, getString(R.string.Confirm), getString(R.string.Cancel));
                CustomDialog.show();

                CustomDialog.pB_Ok.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v)
                    {
                        CustomDialog.dismiss();
                        ActivityCompat.requestPermissions(MainActivity.this, permissions_ble, REQUEST_BLUETOOTH_CODE);
                        finish();
                    }
                });
                CustomDialog.pB_Cancel.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v)
                    {
                        CustomDialog.dismiss();
                    }
                });
                return;
            }
        }
        openBlueAdapter();
    }

    private void openBlueAdapter()
    {
        if (BluetoothAdapter.getDefaultAdapter().isEnabled())
        {
            checkAutoStart();
        }
        else
        {
            if (ActivityCompat.checkSelfPermission(this, Manifest.permission.BLUETOOTH_CONNECT) != PackageManager.PERMISSION_GRANTED)
            {
                ActivityCompat.requestPermissions(this, permissions_ble, REQUEST_BLUETOOTH_CODE);

                CustomDialog = new CustomAlertDialog(MainActivity.this, getString(R.string.Warning), getString(R.string.NoAccessToBLUETOOTH), false, getString(R.string.Confirm), getString(R.string.Close));
                CustomDialog.show();

                CustomDialog.pB_Ok.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v)
                    {
                        CustomDialog.dismiss();
                    }
                });
                CustomDialog.pB_Cancel.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v)
                    {
                        CustomDialog.dismiss();
                    }
                });
                return;
            }

            CustomDialog = new CustomAlertDialog(MainActivity.this, getString(R.string.Message), getString(R.string.TurnOnBLUETOOTH), true, getString(R.string.Confirm), getString(R.string.Cancel));
            CustomDialog.show();

            CustomDialog.pB_Ok.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v)
                {
                    CustomDialog.dismiss();
                    Intent intent = new Intent(Settings.ACTION_BLUETOOTH_SETTINGS);
                    startActivity(intent);
                }
            });
            CustomDialog.pB_Cancel.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v)
                {
                    CustomDialog.dismiss();
                }
            });
        }
    }

    private void checkAutoStart()
    {
        if(!BluetoothAdapter.getDefaultAdapter().isEnabled())
        {
            LogAdapter.AddLine(" . Адаптер Bluetooth закрыт, отключите автозапуск.");
            if(DebugActivity.DEBUG)
            {
                Log.d(TAG, " . checkAutoStart(), Adapter is closed, disable autostart");
            }

            return;
        }
        //permission
        for (String permission : permissions_ble)
        {
            if(ActivityCompat.checkSelfPermission(this, permission) != PackageManager.PERMISSION_GRANTED) {
                CustomDialog = new CustomAlertDialog(MainActivity.this, getString(R.string.Warning), getString(R.string.HelpLocationPermising), true, getString(R.string.Confirm), getString(R.string.Cancel));
                CustomDialog.show();

                CustomDialog.pB_Ok.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v)
                    {
                        CustomDialog.dismiss();
                        ActivityCompat.requestPermissions(MainActivity.this, permissions_ble, REQUEST_BLUETOOTH_CODE);
                    }
                });
                CustomDialog.pB_Cancel.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v)
                    {
                        CustomDialog.dismiss();
                    }
                });

                return;
            }
        }
        startScan();
    }

    private void  initBle()
    {
        try
        {
            CH9140BluetoothManager.getInstance().init(this.getApplication());
        }
        catch (CH9140LibException e)
        {
            LogAdapter.AddLine(" . Ошибка initBle(): " + e.getMessage());
            if(DebugActivity.DEBUG)
            {
                Log.d(TAG, " . initBle(), ERROR initBle(): " + e.getMessage());
            }

            return;
        }

        if (!isSupportBle(this))
        {
            CustomDialog = new CustomAlertDialog(MainActivity.this, getString(R.string.Message), getString(R.string.NotSupportBLE), false, getString(R.string.Confirm), getString(R.string.Close));
            CustomDialog.show();

            CustomDialog.pB_Ok.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v)
                {
                    CustomDialog.dismiss();
                }
            });
            CustomDialog.pB_Cancel.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v)
                {
                    CustomDialog.dismiss();
                }
            });
            return;
        }
        requestPermission();
    }

    private void startScan() {
        Log.d(TAG, " . startScan()");
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (!Location.isLocationEnable(this)) {
                CustomDialog = new CustomAlertDialog(MainActivity.this, getString(R.string.Message), getString(R.string.LocationInformationToEnabled), true, getString(R.string.Confirm), getString(R.string.Cancel));
                CustomDialog.show();

                CustomDialog.pB_Ok.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v)
                    {
                        CustomDialog.dismiss();
                        Intent intent = new Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS);
                        startActivity(intent);
                    }
                });
                CustomDialog.pB_Cancel.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v)
                    {
                        CustomDialog.dismiss();
                    }
                });

                return;
            }
        }

        if (!checkBtEnabled()) {
            CustomDialog = new CustomAlertDialog(MainActivity.this, getString(R.string.Message), getString(R.string.TurnOnBLUETOOTH), true, getString(R.string.Confirm), getString(R.string.Cancel));
            CustomDialog.show();

            CustomDialog.pB_Ok.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v)
                {
                    CustomDialog.dismiss();
                    Intent intent = new Intent(Settings.ACTION_BLUETOOTH_SETTINGS);
                    startActivity(intent);
                }
            });
            CustomDialog.pB_Cancel.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v)
                {
                    CustomDialog.dismiss();
                }
            });

            return;
        }
        if (transitionRunnable != null) {
            handler.removeCallbacks(transitionRunnable);
            transitionRunnable = null;
        }

        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            CustomDialog = new CustomAlertDialog(MainActivity.this, getString(R.string.Message), getString(R.string.LocationInformationToEnabled), true, getString(R.string.Confirm), getString(R.string.Cancel));
            CustomDialog.show();

            CustomDialog.pB_Ok.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v)
                {
                    CustomDialog.dismiss();
                    Intent intent = new Intent(Settings.ACTION_BLUETOOTH_SETTINGS);
                    startActivity(intent);
                }
            });
            CustomDialog.pB_Cancel.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v)
                {
                    CustomDialog.dismiss();
                }
            });

            return;
        }
        try {
            CH9140BluetoothManager.getInstance().startEnumDevices(enumResult);
        } catch (CH9140LibException e) {
            LogAdapter.AddLine(" . Ошибка startScan(): " + e.getMessage());
            if (DebugActivity.DEBUG) {
                Log.d(TAG, " . startScan(), ERROR: " + e.getMessage());
            }
        }

        transitionRunnable = new Runnable() {
            @Override
            public void run() {
                LogAdapter.AddLine(" . Сканирование завершено.");
                if (DebugActivity.DEBUG) {
                    Log.d(TAG, " . startScan(), Scanning complete.");
                }
                if (WaitDialog.isVisible()) {
                    WaitDialog.Stop();
                }

                deviceDialog = new DeviceDialog(BleContext);
                deviceDialog.show();
                deviceDialog.setOnClickListener(new DeviceDialog.OnClick() {
                    @Override
                    public void onClick(String mac) {
                        connectBLE(mac);
                    }

                    @Override
                    public void onCancel() {
                        stopScan();
                    }
                });
                transitionRunnable = null;
            }
        };
        long transitionTime = 3000;
        handler.postDelayed(transitionRunnable, transitionTime);
        if (DebugActivity.DEBUG) {
            LogAdapter.AddLine(" . Сканирование...");
            Log.d(TAG, " . startScan(), Scanning...");
        }

        if (WaitDialog.isVisible()) {
            WaitDialog.Stop();
        }
        WaitDialog.Start(BleContext, getString(R.string.Scanning));
    }

    private final EnumResult enumResult = new EnumResult()
    {
        @Override
        public void onResult(BluetoothDevice bluetoothDevice, int i, byte[] bytes)
        {
            String mac = bluetoothDevice.getAddress();

            if(deviceDialog != null && deviceDialog.isVisible()) {
                deviceDialog.update(bluetoothDevice, i);
                if(Objects.equals(Setting.getBleMac(), mac))
                {
                    if(deviceDialog != null && deviceDialog.isVisible()) {
                        connectBLE(mac);
                        stopScan();
                    }
                }
            }
        }
    };

    private boolean checkBtEnabled()
    {
        Log.d(TAG, " . checkBtEnabled()");
        boolean enabled = BluetoothAdapter.getDefaultAdapter().isEnabled();
        if (!enabled)
        {
            Intent intent = new Intent(BluetoothAdapter.ACTION_REQUEST_ENABLE);
            if (ActivityCompat.checkSelfPermission(this, Manifest.permission.BLUETOOTH_CONNECT) != PackageManager.PERMISSION_GRANTED)
            {
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.BLUETOOTH_CONNECT}, REQUEST_BLUETOOTH_CODE);
                return false;
            }
        }
        return enabled;
    }

    private void stopScan()
    {
        try
        {
            CH9140BluetoothManager.getInstance().stopEnumDevices();
        }
        catch (CH9140LibException e)
        {
            LogAdapter.AddLine(getString(R.string.Error) + ": " + e.getMessage());
            if(DebugActivity.DEBUG)
            {
                Log.d(TAG," . stopScan(), Error: " + e.getMessage());
            }
            new CustomToast(this, getString(R.string.Error) + ": " + e.getMessage(), getColor(R.color.red)).show();
        }
    }

    protected void connectBLE(String mac)
    {
        if (deviceDialog != null && deviceDialog.isVisible()) {
            deviceDialog.stop();;
        }

        LogAdapter.AddLine( " . Подключение BLE, MAC: " + mac);
        if(DebugActivity.DEBUG)
        {
            Log.d(TAG, " . connectBLE(), MAC: " + mac);
        }

        try
        {
            LogAdapter.AddLine( " . Подключение...");
            if(DebugActivity.DEBUG)
            {
                Log.d(TAG," . connectBLE(), connect...");
            }

            CH9140BluetoothManager.getInstance().openDevice(mac,10000,connectStatus);
            Setting.setBleMac(mac);
            Setting.update();
        }
        catch (CH9140LibException e)
        {
            LogAdapter.AddLine(" . Ошибка: " + e.getMessage());
            if(DebugActivity.DEBUG)
            {
                Log.d(TAG," . connectBLE(), ERROR: " + e.getMessage());
            }
            new CustomToast(this, getString(R.string.Error) + ": " + e.getMessage(), getColor(R.color.red)).show();
        }
    }

    private final ConnectStatus connectStatus = new ConnectStatus()
    {
        @Override
        public void OnError(Throwable t)
        {
            LogAdapter.AddLine(" . OnError().");
            if(WaitDialog.isVisible())
            {
                WaitDialog.Stop();
            }
            runOnUiThread(new Runnable() {
                @Override
                public void run()
                {
                    Ble.setConnected(false);
                    if(settingFragment != null)
                    {
                        settingFragment.updateUi();
                    }
                    WaitDialog.Stop();
                }
            });

        }

        @Override
        public void OnConnecting()
        {
            runOnUiThread(new Runnable()
            {
                @Override
                public void run()
                {
                    Ble.setConnected(false);
                    if(settingFragment != null)
                    {
                        settingFragment.updateUi();
                    }
                    WaitDialog.Start(MainActivity.this, getString(R.string.Connection));
                }
            });
        }

        @Override
        public void OnConnectSuccess(String mac)
        {
            address = mac;
            LogAdapter.AddLine(" . Bluetooth-соединение успешно установлено.");
            if(DebugActivity.DEBUG)
            {
                Log.d(TAG," . OnConnectSuccess(), Bluetooth connection successful");
            }


            runOnUiThread(new Runnable()
            {
                @Override
                public void run()
                {
                    soundPlay(R.raw.pda);
                    //LogAdapter.AddLine(" . Подключено!");
                    if(DebugActivity.DEBUG)
                    {
                        Log.d(TAG," . OnConnectSuccess(), Connected!");
                    }
                    Ble.setHW_Connected(true);
                    if (deviceDialog != null && deviceDialog.isVisible()) {
                        deviceDialog.stop();;
                    }
                    if(WaitDialog.isVisible())
                    {
                        WaitDialog.Stop();
                    }


                    if(Setting.getScreenOff() != 0)
                    {
                        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
                    }
                    else
                    {
                        getWindow().clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
                    }
                    start_Probe_SW_Connect();

                }
            });
            syncMtu();
        }

        private void syncMtu()
        {
            handler.post(new Runnable()
            {
                @Override
                public void run()
                {
                    setMtu(247);
                }
            });
        }

        protected void setMtu(int mtu)
        {
            try {
                CH9140BluetoothManager.getInstance().setMTU(mtu, new CH9140MTUCallback()
                {
                    @Override
                    public void onMTUChanged(BluetoothGatt gatt, int mtu, int status)
                    {
                        if(status== BluetoothGatt.GATT_SUCCESS)
                        {
                            if(DebugActivity.DEBUG)
                            {
                                Log.d(TAG," . setMtu(), The MTU size is set to " + mtu);
                            }
                            //LogAdapter.AddLine(" . Размер MTU установлен на " + mtu);
                        }
                        else
                        {
                            if(DebugActivity.DEBUG)
                            {
                                Log.d(TAG," . setMtu(), Failed to set MTU size");
                            }
                            LogAdapter.AddLine(" . Не удалось установить размер MTU.");
                        }
                    }
                });
            }
            catch (CH9140LibException e)
            {
                LogAdapter.AddLine(" . Ошибка: " + e.getMessage());
                if(DebugActivity.DEBUG)
                {
                    Log.d(TAG," . setMtu(), ERROR: " + e.getMessage());
                }
                new CustomToast(MainActivity.this, getString(R.string.Error) + ": " + e.getMessage(), getColor(R.color.red)).show();
            }
        }

        @Override
        public void onInvalidDevice(String mac)
        {
            LogAdapter.AddLine(getString(R.string.Error) + ": " + getString(R.string.InvalidDevice));
            if(DebugActivity.DEBUG)
            {
                Log.d(TAG," . onInvalidDevice(), This Bluetooth device is not CH9141.");
            }
            new CustomToast(MainActivity.this, getString(R.string.Error) + ": " + getString(R.string.InvalidDevice), getColor(R.color.red)).show();
            try
            {
                CH9140BluetoothManager.getInstance().closeDevice(mac,false);
            }
            catch (CH9140LibException e)
            {
                if(DebugActivity.DEBUG)
                {
                    Log.d(TAG," . onInvalidDevice(), ERROR: " + e.getMessage());
                }
                LogAdapter.AddLine("ERROR onInvalidDevice(): " + e.getMessage());
                new CustomToast(MainActivity.this, getString(R.string.Error) + ": " + e.getMessage(), getColor(R.color.red)).show();
            }
            runOnUiThread(new Runnable()
            {
                @Override
                public void run()
                {
                    Ble.setConnected(false);
                    if(settingFragment != null)
                    {
                        settingFragment.updateUi();
                    }

                    WaitDialog.Stop();
                }
            });
        }

        @Override
        public void OnConnectTimeout(String mac)
        {
            WaitDialog.Stop();
            LogAdapter.AddLine(" . OnConnectTimeout().");
            if(DebugActivity.DEBUG)
            {
                Log.d(TAG," . OnConnectTimeout()");
            }
            LogAdapter.AddLine(getString(R.string.Error) + ": " + getString(R.string.ConnectTimeout));
            new CustomToast(MainActivity.this, getString(R.string.Error) + ": " + getString(R.string.ConnectTimeout), getColor(R.color.red)).show();
            runOnUiThread(new Runnable()
            {
                @Override
                public void run()
                {
                    Ble.setConnected(false);
                    if(settingFragment != null)
                    {
                        settingFragment.updateUi();
                    }
                    WaitDialog.Stop();
                }
            });
        }



        @Override
        public void OnDisconnect(String mac,int status)
        {
            if(DebugActivity.DEBUG)
            {
                Log.d(TAG," . OnDisconnect(), Mac: " + mac + ", Status: " + status);
            }
            LogAdapter.AddLine(" . OnDisconnect().");
            LogAdapter.AddLine(" . Mac: " + mac + ", статус: " + status);
            runOnUiThread(new Runnable()
            {
                @Override
                public void run()
                {
                    if(WaitDialog.isVisible())
                    {
                        WaitDialog.Stop();
                    }
                    getWindow().clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
                    Ble.setConnected(false);
                    DeviceInfo.Clear();
                    if(settingFragment != null)
                    {
                        settingFragment.updateUi();
                    }
                    if(mDisconnectListener != null)
                    {
                        mDisconnectListener.onEvent();
                    }
                    if (bottomNavigationView.getSelectedItemId() == R.id.pB_Home)
                    {
                        bottomNavigationView.setSelectedItemId(R.id.pB_Home);
                    }
                }
            });

        }

        @Override
        public void onSerialReadData(byte[] data)
        {
            onSerialData(data);
        }
    };

    protected void onSerialData(byte[] data)
    {
        handler.post(new Runnable()
        {
            @Override
            public void run()
            {
                if(DebugActivity.DEBUG)
                {
                    LogAdapter.AddLine("\r\nRX: " + String.format("%02X %02X %02X %02X %02X %02X %02X %02X %02X %02X %02X %02X %02X %02X %02X %02X", data[0], data[1], data[2], data[3], data[4], data[5], data[6], data[7], data[8], data[9], data[10], data[11], data[12], data[13], data[14], data[15] ));
                }

                Report report = ReportBLE.Load(data);
                if(report == null)
                {
                    if(DebugActivity.DEBUG)
                    {
                        Log.d(TAG, " . Invalid start byte, or Checksum.");
                    }
                    LogAdapter.AddLine(" . Неверный начальный байт или контрольная сумма.");
                    return;
                }

                if(report.getCommand() == CMD.ERROR)
                {
                    if(DebugActivity.DEBUG)
                    {
                        Log.d(TAG, " . CMD \"ERROR\" (0xE0).");
                        LogAdapter.AddLine(" . CMD \"ERROR\" (0xE0).");
                    }
                    if(Error.get() == Error.ERR_COMMAND_UNKNOWN)
                    {
                        new CustomToast(MainActivity.this, getString(R.string.TheFunctionIsNotSupported), getColor(R.color.red)).show();
                    }
                    return;
                }

                if(report.getCommand() == CMD.MEASUREMENT) {
                    if(DebugActivity.DEBUG)
                    {
                        Log.d("onSerialData", " . CMD \"MEASUREMENT\" (0x71).");
                        LogAdapter.AddLine(" . CMD \"MEASUREMENT\" (0x71).");
                    }
                    if(mMeasuringListener != null)
                    {
                        if(DeviceMeasure.getOffset() == 0)
                        {
                            mMeasuringListener.onEvent();
                        }
                        else
                        {
                            new CustomToast(MainActivity.this, getString(R.string.ComparisonModeEenabled), getColor(R.color.red)).show();
                        }

                    }

                    if (homeFragment.isVisible()) {

                        //Log.d("onSerialData", " . homeFragment Visible()");
                        EasyMeasure pEasyMeasure = new EasyMeasure(MainActivity.this);
                        pEasyMeasure.setValue(DeviceMeasure.getValue());
                        pEasyMeasure.setFlags(DeviceMeasure.getFlags());
                        pEasyMeasure.setUnit(Status.getUnit());
                        pEasyMeasure.setMode(Status.getMode());
                        pEasyMeasure.setTurbo(Status.getTurbo());
                        pEasyMeasure.setOffset(DeviceMeasure.getOffset());
                        pEasyMeasure.insert();
                        //Log.d("onSerialData", " . getOffset: " + DeviceMeasure.getOffset());

                        if ((pEasyMeasure.getFlags() & DeviceMeasure.FLAG_PUTTY) == DeviceMeasure.FLAG_PUTTY) {
                            if (Setting.getSoundNotifications() != 0) {
                                soundPlay(R.raw.warning_signal);
                            }
                        } else {
                            if (Setting.getSoundNotifications() != 0) {
                                soundPlay(R.raw.signal_4000hz);
                            }
                        }
                        homeFragment.setContext(MainActivity.this);
                        homeFragment.MeasureListUpdate();
                    }
                }
                else if(report.getCommand() == CMD.DEV_INFO || report.getCommand() == CMD.PARAM)
                {
                    Ble.setConnected(true);
                    stop_Probe_SW_Connect();
                    //new CustomToast(MainActivity.this, "SN: " + DeviceInfo.getSn(), getColor(R.color.red)).show();
                    if(DebugActivity.DEBUG)
                    {
                        Log.d(TAG, " . CMD: INFO (0x81), PARAM (0x72)..");
                        LogAdapter.AddLine(" . CMD: INFO (0x81) или PARAM (0x72)");
                    }
                    if (connectFragment.isVisible() && connectFragment != null)
                    {
                        getSupportFragmentManager().beginTransaction().replace(R.id.flFragment, homeFragment).commit();
                        homeFragment.setContext(MainActivity.this);
                        homeFragment.onAttach(MainActivity.this);
                        homeFragment.InfoUpdate();
                    }
                    else if (homeFragment.isVisible() && homeFragment != null)
                    {
                        homeFragment.setContext(MainActivity.this);
                        homeFragment.onAttach(MainActivity.this);
                        homeFragment.InfoUpdate();
                    }
                    else if(reportFragment != null && reportFragment.Visible && report.getCommand() == CMD.DEV_INFO)
                    {
                        reportFragment.StartMeasuring();
                    }
                    if(settingFragment != null)
                    {
                        settingFragment.updateUi();
                    }

                    if(mConnectListener != null)
                    {
                        mConnectListener.onEvent();
                    }
                }
                else if(report.getCommand() == CMD.DEV_SETTINGS)
                {
                    if(DebugActivity.DEBUG)
                    {
                        Log.d("onSerialData", " . CMD \"SETTINGS\" (0x82).");
                        LogAdapter.AddLine(" . CMD \"SETTINGS\" (0x82).");
                    }
                }
                else if(report.getCommand() == CMD.DEV_LCD_CONTRAST)
                {
                    if(DebugActivity.DEBUG)
                    {
                        Log.d("onSerialData", " . CMD \"CONTRAST\" (0x83).");
                        LogAdapter.AddLine(" . CMD \"CONTRAST\" (0x83).");
                    }

                    if(alertDialog != null && alertDialog.isShowing())
                    {
                        Log.d("onSerialData", " . CMD \"CONTRAST\" (0x83).");
                        alertDialog.dismiss();
                    }
                    else
                    {
                        show_ContrastDialog();
                    }

                }
                else if(report.getCommand() == CMD.GALVANIZED_DETECTOR)
                {
                    if(DebugActivity.DEBUG)
                    {
                        Log.d("onSerialData"," . CMD \"GALVANIZED_DETECTOR\" (0x84).");
                        LogAdapter.AddLine(" . CMD \"GALVANIZED_DETECTOR\" (0x84).");
                    }
                    if(alertDialog != null && alertDialog.isShowing())
                    {
                        alertDialog.dismiss();
                    }
                    else
                    {
                        show_GalvanizationDetectorDialog();
                    }
                }
                else if(report.getCommand() == CMD.MAGNETIC_PUTTY_DETECTOR)
                {
                    if(DebugActivity.DEBUG)
                    {
                        Log.d("onSerialData"," . CMD \"MAGNETIC_PUTTY_DETECTOR\" (0x85).");
                        LogAdapter.AddLine(" . CMD \"MAGNETIC_PUTTY_DETECTOR\" (0x85).");
                    }
                    if(alertDialog != null && alertDialog.isShowing())
                    {
                        alertDialog.dismiss();
                    }
                    else
                    {
                        show_MagneticPuttyDetectorDialog();
                    }
                }

                else if(report.getCommand() == CMD.DEV_RANGES)
                {
                    if(DebugActivity.DEBUG)
                    {
                        Log.d("onSerialData"," . CMD \"RANGES\" (0x86).");
                        LogAdapter.AddLine(" . CMD \"DEV_RANGES\" (0x86).");
                    }
                    mListener.onEvent();

                }
                else if(report.getCommand() == CMD.DEV_FE_CAL)
                {
                    if(DebugActivity.DEBUG)
                    {
                        Log.d("onSerialData"," . CMD \"DEV_FE_CAL\" (0x87).");
                        LogAdapter.AddLine(" . CMD \"DEV_FE_CAL\" (0x87).");
                    }
                    mCalibrationReadListener.onEvent();
                }
                else if(report.getCommand() == CMD.DEV_NFE_CAL)
                {
                    if(DebugActivity.DEBUG)
                    {
                        Log.d("onSerialData"," . CMD \"DEV_NFE_CAL\" (0x88).");
                        LogAdapter.AddLine(" . CMD \"DEV_NFE_CAL\" (0x88).");
                    }
                    mCalibrationReadListener.onEvent();
                }
                else
                {
                    if(DebugActivity.DEBUG)
                    {
                        Log.d("onSerialData"," . Unknown CMD: " + String.format("0x%02X", (0xFF & report.getCommand())));
                    }
                    LogAdapter.AddLine("Unknown CMD: " + String.format("0x%02X", (0xFF & report.getCommand())));
                }
            }
        });

    }

    //private MediaPlayer mediaPlayer;

    void soundPlay(int res_id)
    {
        //Log.d("onSerialData"," . soundPlay()");
        MediaPlayer mediaPlayer = MediaPlayer.create(this, res_id);
        mediaPlayer.start();
    }

    static onSerialRead mListener;
    public static interface onSerialRead {
        void onEvent();
    }
    public static void setCustomEventListener(onSerialRead eventListener) {
        mListener = eventListener;
    }

    static onCalibrationRead mCalibrationReadListener;
    public static interface onCalibrationRead {
        void onEvent();
    }
    public static void setReadEventListener(onCalibrationRead eventListener) {
        mCalibrationReadListener = eventListener;
    }

    static onMeasuring mMeasuringListener;
    public static interface onMeasuring {
        void onEvent();
    }
    public static void setMeasuringEventListener(onMeasuring eventListener) {
        mMeasuringListener = eventListener;
    }

    static onConnect mConnectListener;
    public static interface onConnect {
        void onEvent();
    }
    public static void setConnectEventListener(onConnect eventListener) {
        mConnectListener = eventListener;
    }

    static onDisconnect mDisconnectListener;
    public static interface onDisconnect {
        void onEvent();
    }
    public static void setDisconnectEventListener(onDisconnect eventListener) {
        mDisconnectListener = eventListener;
    }
}