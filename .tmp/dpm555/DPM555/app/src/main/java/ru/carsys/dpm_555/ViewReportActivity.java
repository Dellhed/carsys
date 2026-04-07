package ru.carsys.dpm_555;

import android.annotation.SuppressLint;
import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.util.Log;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.github.barteksc.pdfviewer.PDFView;

import java.io.File;
import java.util.Objects;

public class ViewReportActivity extends AppCompatActivity {

    String TAG = "ViewReportActivity";
    PDFView PdfView;
    File file;

    @SuppressLint({"MissingInflatedId", "SetJavaScriptEnabled"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_view_report);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Bundle arguments = getIntent().getExtras();
        String url_pdf = arguments.get("url_pdf").toString();

        PdfView = findViewById(R.id.PDFView);
        String url = "file://" + url_pdf;


        file = new File(url_pdf);
        if(!file.exists())
        {
            if(DebugActivity.DEBUG) {
                Log.d(TAG, " . File not found, URL: \"" + url + "\"");
            }
            return;
        }
        if(DebugActivity.DEBUG) {
            Log.d(TAG, " . File ok, URL: \"" + url + "\"");
        }

        PdfView.fromFile(file).load();
    }


    public void onClick_pB_Back(View view) {
        this.finish();
    }

    public void open_file(File file) {
        Uri uri = FileProvider.getUriForFile(this, "ru.carsys.dpm_555.fileprovider", file);

        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.putExtra(Intent.EXTRA_STREAM, uri);
        intent.setType("application/pdf");
        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        startActivity(Intent.createChooser(intent, "Share file"));
    }

    public void onClick_pB_Ok(View view) {

        open_file(file);
    }
}