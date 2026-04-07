package ru.carsys.dpm_555;

import android.content.Intent;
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

import ru.carsys.dpm_555.DataBase.Company;
import ru.carsys.dpm_555.DataBase.Expert;
import ru.carsys.dpm_555.ui.CompanyListAdapter;
import ru.carsys.dpm_555.ui.ExpertListAdapter;

public class ExpertViewActivity extends AppCompatActivity {

    Expert expert;
    ListView lView_ListExpert;
    ExpertListAdapter expertListAdapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_expert_view);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        expert = new Expert(ExpertViewActivity.this);
        ListExpertUpdate();

        lView_ListExpert.setOnItemClickListener(new AdapterView.OnItemClickListener()
        {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id)
            {
                Intent intent = new Intent(ExpertViewActivity.this, ExpertEditActivity.class);
                intent.putExtra("expert_id", expertListAdapter.getItemId(position));
                startActivityForResult(intent, 99);
                //startActivity(intent);
            }
        });
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data)
    {
        super.onActivityResult(requestCode, resultCode, data);
        //LogUtil.d(" . Activity update.");
        ListExpertUpdate();
    }

    public void ListExpertUpdate()
    {
        List<Expert> ListExpert = expert.readItems(null);
        expertListAdapter = new ExpertListAdapter(ExpertViewActivity.this, ListExpert);
        lView_ListExpert = findViewById(R.id.lView_ListExpert);
        lView_ListExpert.setAdapter(expertListAdapter);
    }

    public void onClick_AddExpert(View view) {
        Intent intent = new Intent(ExpertViewActivity.this, ExpertEditActivity.class);
        intent.putExtra("expert_id", "");
        startActivityForResult(intent, 99);
    }

    public void onClick_Back(View view) {
        this.finish();
    }
}