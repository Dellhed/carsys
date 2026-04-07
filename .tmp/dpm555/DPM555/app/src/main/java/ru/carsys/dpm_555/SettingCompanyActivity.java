package ru.carsys.dpm_555;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import cn.wch.ch9140lib.utils.LogUtil;
import ru.carsys.dpm_555.DataBase.Company;
import ru.carsys.dpm_555.ui.CompanyListAdapter;

public class SettingCompanyActivity extends AppCompatActivity {

    Company company;
    ListView lView_ListCompany;
    CompanyListAdapter companyListAdapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_setting_company);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        company = new Company(SettingCompanyActivity.this);
        ListCompanyUpdate();

        lView_ListCompany.setOnItemClickListener(new AdapterView.OnItemClickListener()
        {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id)
            {
                Intent intent = new Intent(SettingCompanyActivity.this, CompanyViewActivity.class);
                intent.putExtra("company_id", companyListAdapter.getItemId(position));
                startActivityForResult(intent, 99);
            }
        });
    }
    public void onActivityResult(int requestCode, int resultCode, Intent data)
    {
        super.onActivityResult(requestCode, resultCode, data);
        //LogUtil.d(" . Activity update.");
        ListCompanyUpdate();
    }

    public void ListCompanyUpdate()
    {
        List<Company> ListCompany = company.readItems(null);
        companyListAdapter = new CompanyListAdapter(SettingCompanyActivity.this, ListCompany);

        lView_ListCompany = findViewById(R.id.lView_ListCompany);
        lView_ListCompany.setAdapter(companyListAdapter);
    }

    public void onClick_Back(View view) {
        this.finish();
    }

    public void onClick_AddCompany(View view) {
        Intent intent = new Intent(SettingCompanyActivity.this, CompanyViewActivity.class);
        intent.putExtra("company_id", "");
        startActivityForResult(intent, 99);
    }
}