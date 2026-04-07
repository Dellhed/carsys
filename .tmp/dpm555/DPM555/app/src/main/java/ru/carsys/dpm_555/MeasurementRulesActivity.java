package ru.carsys.dpm_555;

import android.annotation.SuppressLint;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Locale;
import java.util.Objects;

import ru.carsys.dpm_555.DataBase.Setting;

public class MeasurementRulesActivity extends AppCompatActivity {

    @SuppressLint("SetJavaScriptEnabled")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_measurement_rules);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        @SuppressLint({"MissingInflatedId", "LocalSuppress"}) WebView WebView_HTML = findViewById(R.id.WebView_HTML);
        WebView_HTML.getSettings().setJavaScriptEnabled(true);

        if(Objects.equals(Setting.getLanguage(), "ru"))
        {
            WebView_HTML.loadUrl("file:///android_asset/html/measurement_rules_ru.html");
        }
        else
        {
            WebView_HTML.loadUrl("file:///android_asset/html/measurement_rules_en.html");
        }
    }

    public void onClick_pB_Back(View view) {
        finish();
    }
}