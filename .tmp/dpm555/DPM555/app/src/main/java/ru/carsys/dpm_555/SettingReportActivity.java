package ru.carsys.dpm_555;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import ru.carsys.dpm_555.ui.CustomToast;


public class SettingReportActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_setting_report);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

    }

    Button Dialog_pB_Ok;
    Button Dialog_pB_Cancel;
    AlertDialog alertDialog;

    private void ShowDialog(String title, String message)
    {
        final View DialogLayout = getLayoutInflater().inflate(R.layout.activity_dialog, null);
        Dialog_pB_Ok = DialogLayout.findViewById(R.id.pB_Ok);
        Dialog_pB_Cancel = DialogLayout.findViewById(R.id.pB_Cancel);
        TextView tView_Title = DialogLayout.findViewById(R.id.tView_Title);
        tView_Title.setText(title);
        TextView eText_Message = DialogLayout.findViewById(R.id.eText_Message);
        eText_Message.setText(message);

        final AlertDialog.Builder builder = new AlertDialog.Builder(SettingReportActivity.this,R.style.CustomAlertDialog);
        builder.setView(DialogLayout);
        alertDialog = builder.create();
        alertDialog.setCanceledOnTouchOutside(false);
    }

    public void onClick_ViewSettingModel(View view) {
        Intent intent = new Intent(SettingReportActivity.this, ModelViewActivity.class);
        startActivity(intent);
    }

    public void onClick_ViewSettingBrand(View view) {
        Intent intent = new Intent(SettingReportActivity.this, BrandViewActivity.class);
        startActivity(intent);
    }

    public void onClick_pB_Back(View view) {
        finish();
    }

    public void onClick_ViewResettingCarSettings(View view) {
        ShowDialog(getResources().getString(R.string.Warning), getResources().getString(R.string.Reset) + "?");
        Dialog_pB_Ok.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                //Cars.DefInit(SettingTemplateActivity.this, MainActivity.reportDbHelper);
                new CustomToast(getApplicationContext(),"SettingTemplateActivity\nФункция отключена!", getColor(R.color.red)).show();
                alertDialog.dismiss();
            }
        });
        Dialog_pB_Cancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                alertDialog.dismiss();
            }
        });

        alertDialog.show();
    }

    public void onClick_ViewSettingCompany(View view) {
        Intent intent = new Intent(SettingReportActivity.this, SettingCompanyActivity.class);
        startActivity(intent);
    }

    public void onClick_ViewSettingExpert(View view) {

        Intent intent = new Intent(SettingReportActivity.this, ExpertViewActivity.class);
        startActivity(intent);
    }

    public void onClick_ViewMeasurementPoints(View view) {
        Intent intent = new Intent(SettingReportActivity.this, CarBodyViewActivity.class);
        startActivity(intent);
    }


}