package ru.carsys.dpm_555;

import android.content.Intent;
import android.os.Bundle;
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
import ru.carsys.dpm_555.DataBase.CarBody;
import ru.carsys.dpm_555.ui.CarBodyListAdapter;

public class CarBodyViewActivity extends AppCompatActivity {

    ListView lView_ListCarBody;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_car_body_view);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        List<CarBody> ListCarBody = new CarBody(CarBodyViewActivity.this).getItems(null);

        lView_ListCarBody = (ListView)this.findViewById(R.id.lView_ListCarBody);
        CarBodyListAdapter carBodyListAdapter = new CarBodyListAdapter(CarBodyViewActivity.this, ListCarBody);
        lView_ListCarBody.setAdapter(carBodyListAdapter);

        lView_ListCarBody.setOnItemClickListener(new AdapterView.OnItemClickListener()
        {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id)
            {
                Intent intent = new Intent(CarBodyViewActivity.this, CarPartViewActivity.class);
                intent.putExtra("car_body_id", carBodyListAdapter.getItemId(position));
                startActivityForResult(intent, 99);
            }
        });
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data)
    {
        super.onActivityResult(requestCode, resultCode, data);
        //LogUtil.d(" . Activity update.");
    }

    public void onClick_Back(View view) {
        finish();
    }
}