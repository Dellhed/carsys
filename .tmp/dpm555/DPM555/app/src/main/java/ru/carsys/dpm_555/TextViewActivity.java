package ru.carsys.dpm_555;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;

public class TextViewActivity extends AppCompatActivity {
    String TAG = "TextViewActivity";
    File file;
    TextView tView_TXT;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_text_view);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Bundle arguments = getIntent().getExtras();
        String url_txt = arguments.get("url_txt").toString();

        tView_TXT = findViewById(R.id.tView_TXT);


        file = new File(url_txt);
        if (!file.exists()) {
            if(DebugActivity.DEBUG) {
                Log.d(TAG, " . File not found, URL: \"" + file.getPath() + "\"");
            }
            return;
        }
        if(DebugActivity.DEBUG) {
            Log.d(TAG, " . File ok, URL: \"" + file.getPath() + "\"");
        }

        FileInputStream inputStream = null;
        try {
            inputStream = new FileInputStream(file);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        StringBuilder stringBuilder = new StringBuilder();
        String line;
        try {
            while ((line = bufferedReader.readLine()) != null) {
                stringBuilder.append(line + "\n");
            }

            tView_TXT.setText(stringBuilder);
        } catch (IOException e) {
            if(DebugActivity.DEBUG) {
                Log.d(TAG, " . IOException: " + e.getMessage());
            }
        }
    }

    public void onClick_pB_Back(View view) {
        Intent data = new Intent();
        setResult(Activity.RESULT_OK, data);
        finish();
    }

    public void onClick_pB_Ok(View view) {
        Uri uri = FileProvider.getUriForFile(this, "ru.carsys.dpm_555.fileprovider", file);

        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.putExtra(Intent.EXTRA_STREAM, uri);
        intent.setType("application/txt");
        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        startActivity(Intent.createChooser(intent, "Share file"));
    }
}