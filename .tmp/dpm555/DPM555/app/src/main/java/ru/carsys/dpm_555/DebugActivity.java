package ru.carsys.dpm_555;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import cn.wch.ch9140lib.utils.LogUtil;
import ru.carsys.dpm_555.ui.LogAdapter;

public class DebugActivity extends AppCompatActivity {

    ClipboardManager clipboardManager;
    ClipData clipData;
    TextView tView_Log;
    public static final boolean DEBUG = false;

    SeekBar seekBar_FontSize;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_debug);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tView_Log = this.findViewById(R.id.tView_Log);
        if(tView_Log == null)
        {
            //LogUtil.d("tView_Log == null");
            return;
        }

        seekBar_FontSize = this.findViewById(R.id.seekBar_FontSize);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            //seekBar_FontSize.setMin(12);

        }
        seekBar_FontSize.setMax(20);
        seekBar_FontSize.setProgress(12);

        seekBar_FontSize.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                // Called when the progress level has changed.
                // fromUser is true if the change was initiated by the user.
                tView_Log.setTextSize(progress);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });

        //LogUtil.d(" . Start DebugActivity()");

        tView_Log.setText(LogAdapter.GetText());
        int offset = tView_Log.getLineCount() * tView_Log.getLineHeight();
        int height = tView_Log.getHeight();
        if (offset > height)
        {
            tView_Log.scrollTo(0, offset - tView_Log.getHeight() + tView_Log.getLineHeight());
        }
    }

    public void onClick_pB_LogClear(View view) {
        LogAdapter.Clear();
        tView_Log.setText(LogAdapter.GetText());
    }

    public void onClick_pB_LogCopy(View view) {
        clipboardManager = (ClipboardManager)getSystemService(CLIPBOARD_SERVICE);

        clipData = ClipData.newPlainText("text",LogAdapter.GetText());
        clipboardManager.setPrimaryClip(clipData);
    }

    public void LogUpdate()
    {
        TextView tView_Log;
        tView_Log = this.findViewById(R.id.tView_Log);
        if(tView_Log == null)
        {
            LogUtil.d("tView_Log == null");
            return;
        }
        tView_Log.setText(LogAdapter.GetText());
        int offset = tView_Log.getLineCount() * tView_Log.getLineHeight();
        int height = tView_Log.getHeight();
        if (offset > height)
        {
            tView_Log.scrollTo(0, offset - tView_Log.getHeight() + tView_Log.getLineHeight());
        }
    }

    public void onClick_pB_Back(View view) {
        this.finish();
    }
}