package ru.carsys.dpm_555;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Locale;
import java.util.Objects;

import DBSetup.DBAssetHelper;
import ru.carsys.dpm_555.DataBase.Brand;
import ru.carsys.dpm_555.DataBase.Model;
import ru.carsys.dpm_555.DataBase.ReportDbHelper;
import ru.carsys.dpm_555.DataBase.Setting;
import ru.carsys.dpm_555.DataBase.SqlIte;
import ru.carsys.dpm_555.ui.CustomAlertDialog;
import ru.carsys.dpm_555.ui.DateTime;

public class SplashActivity extends AppCompatActivity {

    private final String TAG = "SplashActivity";
    TextView tView_Title;

    @SuppressLint({"WrongViewCast", "UnsafeIntentLaunch"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_splash);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        ReportDbHelper.setEventListener(new ReportDbHelper.onSuccess(){
            public void onEvent() {
                finishAffinity();
                Intent intent = new Intent(SplashActivity.this, MainActivity.class);
                startActivity(intent);
            }
        });

        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED);

        tView_Title = findViewById(R.id.tView_Title);
        tView_Title.setText(getString(R.string.PleaseWait) + "\n" + getString(R.string.CreatingDatabase));




        SqlIte.SettingInit(this);
        Setting.Init(this);

        if(Setting.read() != 1)
        {
            Setting.delTable();
            SqlIte.settingDbHelper.onUpgrade(SqlIte.dbSetting, 1, 1);
            Setting.read();
        }

        if(Objects.equals(Setting.getLanguage(), "ru"))
        {
            DateTime.setZone(DateTime.Zone.RU);
        }
        else
        {
            DateTime.setZone(DateTime.Zone.EN);
        }

        Setting.setLocale(this, Setting.getLanguage());

        if (Setting.getThemesId() == 0) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        } else if (Setting.getThemesId() == 1) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
        }

        DBAssetHelper dbSetup = new DBAssetHelper(this);
        dbSetup.getWritableDatabase();

        SqlIte.ReportInit(this);

        //SqlIte.reportDbHelper.onCreate(SqlIte.dbReport);

        if(Setting.getDbVersion() < 3)
        {
            CustomAlertDialog CustomDialog = new CustomAlertDialog(this, getString(R.string.Message), getString(R.string.OutdatedDbFormat), true, getString(R.string.Confirm), getString(R.string.Cancel));
            CustomDialog.pB_Ok.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v)
                {
                    CustomDialog.dismiss();
                    dbSetup.Del(SplashActivity.this);
                    Setting.setDbVersion(3);
                    Setting.update();
                    finishAffinity();
                    finish();
                    SplashActivity.this.startActivity(SplashActivity.this.getIntent());
                }
            });
            CustomDialog.pB_Cancel.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v)
                {
                    CustomDialog.dismiss();
                    finishAffinity();
                    finish();
                }
            });

            CustomDialog.show();
            return;
        }
        SqlIte.reportDbHelper.onCreate(SqlIte.dbReport);
    }
}