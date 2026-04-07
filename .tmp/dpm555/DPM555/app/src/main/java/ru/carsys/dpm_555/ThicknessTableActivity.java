package ru.carsys.dpm_555;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.webkit.WebView;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Locale;
import java.util.Objects;

public class ThicknessTableActivity extends AppCompatActivity {

    EditText tView_Find;
    @SuppressLint("SetJavaScriptEnabled")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_thickness_table);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        @SuppressLint({"MissingInflatedId", "LocalSuppress"}) WebView WebView_HTML = findViewById(R.id.WebView_HTML);
        WebView_HTML.getSettings().setJavaScriptEnabled(true);

        WebView_HTML.loadUrl("file:///android_asset/html/tolshchina_lkp.html");

        tView_Find = findViewById(R.id.tView_Find);

        tView_Find.addTextChangedListener(new TextWatcher() {

            public void afterTextChanged(Editable s) {}

            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                WebView_HTML.findAllAsync(tView_Find.getText().toString());

            }
        });

        tView_Find.setOnFocusChangeListener(new View.OnFocusChangeListener() {

            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if(hasFocus) {
                    tView_Find.setText("");
                    WebView_HTML.clearMatches();
                }
            }
        });
    }

    public void onClick_pB_Back(View view) {
        finish();
    }
}