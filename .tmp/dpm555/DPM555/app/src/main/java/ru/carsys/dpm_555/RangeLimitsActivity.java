package ru.carsys.dpm_555;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.List;

import cn.wch.ch9140lib.utils.LogUtil;
import ru.carsys.dpm_555.DataBase.QueryRangeLimits;
import ru.carsys.dpm_555.DataBase.RangeLimits;
import ru.carsys.dpm_555.DataBase.Setting;
import ru.carsys.dpm_555.DataBase.SettingDbHelper;
import ru.carsys.dpm_555.DataBase.SqlIte;
import ru.carsys.dpm_555.ui.CustomToast;
import ru.carsys.dpm_555.ui.ImageTools;
import ru.carsys.dpm_555.ui.RangeLimitsListAdapter;

public class RangeLimitsActivity extends AppCompatActivity {

    private final String TAG = "RangeLimitsActivity";

    RangeLimits rangeLimits;
    ListView List_RangeLimits;
    RangeLimitsListAdapter rangeLimitsListAdapter;

    @SuppressLint({"MissingInflatedId", "UseCompatLoadingForDrawables"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_range_limits);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        rangeLimits = new RangeLimits(RangeLimitsActivity.this);
        List_RangeLimits = findViewById(R.id.lView_ListRangLimit);

        LoadRangLimits();
    }

    private void LoadRangLimits()
    {
        Setting.read();

        String orderBy = RangeLimits.MIN + " ASC";
        //LogUtil.d("orderBy: " + orderBy);

        List<RangeLimits> ListRangeLimits = rangeLimits.readItems(orderBy);
        if(ListRangeLimits.isEmpty())
        {
            return;
        }

        rangeLimitsListAdapter = new RangeLimitsListAdapter(RangeLimitsActivity.this, ListRangeLimits);
        List_RangeLimits.setAdapter(rangeLimitsListAdapter);

        List_RangeLimits.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id)
            {

                //Log.d(TAG, " . getItemId: " + rangeLimitsListAdapter.getItemId(position));
                Intent intent = new Intent(RangeLimitsActivity.this, RangLimitsEditActivity.class);
                intent.putExtra("ID", rangeLimitsListAdapter.getItemId(position));
                startActivityForResult(intent, 99);
                //startActivity(intent);
                //finish();
            }
        });
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data)
    {
        super.onActivityResult(requestCode, resultCode, data);
        //LogUtil.d(" . Activity update.");
        LoadRangLimits();
    }

    public void onClick_pB_Back(View view)
    {
        finish();
    }

    public void onClick_pB_AddRangLimit(View view)
    {
        Intent intent = new Intent(RangeLimitsActivity.this, RangLimitsEditActivity.class);
        intent.putExtra("ID", 0);
        startActivityForResult(intent, 99);
        //finish();
    }

    public void onClick_pB_DefaultRangLimit(View view) {
        rangeLimits.delTable();
        //new CustomToast(RangeLimitsActivity.this, getString(R.string.Ok), Color.GREEN).show();
        SettingDbHelper.setRangeLimitsDef(SqlIte.dbSetting);
        LoadRangLimits();
    }
}