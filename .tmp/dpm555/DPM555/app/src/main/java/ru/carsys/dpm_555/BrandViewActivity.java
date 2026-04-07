package ru.carsys.dpm_555;

import android.app.AlertDialog;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.List;

import ru.carsys.dpm_555.DataBase.Brand;
import ru.carsys.dpm_555.ui.BrandListAdapter;
import ru.carsys.dpm_555.ui.CustomToast;

public class BrandViewActivity extends AppCompatActivity {

    Brand brand;
    BrandListAdapter brandListAdapter;

    Button Dialog_pB_Ok;
    Button Dialog_pB_Cancel;
    Button Dialog_pB_Delete;
    AlertDialog alertDialog;
    EditText eText_Name;
    ListView lView_ListModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_brand_view);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        lView_ListModel = findViewById(R.id.lView_ListBrand);
        brand = new Brand(BrandViewActivity.this);

        BrandListUpdate();
        lView_ListModel.setOnItemClickListener(new AdapterView.OnItemClickListener()
        {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id)
            {
                brand = (Brand) brandListAdapter.getItem(position);
                ShowDialogEdit(getString(R.string.BrandName), brand.getName(), true);
                alertDialog.show();

                Dialog_pB_Ok.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v)
                    {
                        String Query = "SELECT * FROM " + Brand.TABLE_NAME + " WHERE " + Brand.NAME + "='" + eText_Name.getText().toString() + "' AND " + Brand.ID + "!=" + brand.getId();
                        //Log.d("TAG", " . Query: \"" + Query + "\"");
                        //String Query = "SELECT * FROM " + Brand.TABLE_NAME + " WHERE " + Brand.NAME_USER + "='" + eText_Name.getText().toString() + "'";
                        if(!brand.readItemsQuery(Query).isEmpty())
                        {
                            new CustomToast(BrandViewActivity.this, getString(R.string.NameExists), getColor(R.color.red)).show();
                            return;
                        }
                        if(eText_Name.getText().toString().isEmpty())
                        {
                            new CustomToast(BrandViewActivity.this, getString(R.string.TheNameEmpty), Color.RED).show();
                            return;
                        }

                        //brand.setNameDef(eText_Name.getText().toString());
                        brand.setName(eText_Name.getText().toString());
                        brand.update();
                        new CustomToast(BrandViewActivity.this, getString(R.string.Completed), Color.GREEN).show();
                        BrandListUpdate();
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

                Dialog_pB_Delete.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v)
                    {
                        if(brand.delItem())
                        {
                            new CustomToast(BrandViewActivity.this, getString(R.string.Completed), Color.GREEN).show();
                        }
                        else
                        {
                            new CustomToast(BrandViewActivity.this, getString(R.string.BrandRemovalMessage), getColor(R.color.textColorPrimary)).show();
                        }
                        BrandListUpdate();
                        alertDialog.dismiss();
                    }
                });

            }
        });
    }



    private void BrandListUpdate()
    {
        String Query = "SELECT * FROM " + Brand.TABLE_NAME + " ORDER BY " + Brand.NAME + " ASC";
        List<Brand> ListBrand = brand.readItemsQuery(Query);

        brandListAdapter = new BrandListAdapter(this, ListBrand);

        lView_ListModel.setAdapter(brandListAdapter);
    }

    private void ShowDialogEdit(String title, String Name, boolean pB_DeleteEN)
    {
        final View DialogLayout = getLayoutInflater().inflate(R.layout.brand_edit_dialog, null);

        Dialog_pB_Ok = DialogLayout.findViewById(R.id.pB_Ok);
        Dialog_pB_Cancel = DialogLayout.findViewById(R.id.pB_Cancel);
        Dialog_pB_Delete = DialogLayout.findViewById(R.id.pB_Delete);
        if(pB_DeleteEN)
        {
            Dialog_pB_Delete.setEnabled(pB_DeleteEN);
            Dialog_pB_Delete.setVisibility(View.VISIBLE);
        }
        else
        {
            Dialog_pB_Delete.setEnabled(pB_DeleteEN);
            Dialog_pB_Delete.setVisibility(View.INVISIBLE);
        }

        eText_Name = DialogLayout.findViewById(R.id.eText_ReportName);

        TextView tView_Title = DialogLayout.findViewById(R.id.tView_Title);
        tView_Title.setText(title);
        EditText eText_Message = DialogLayout.findViewById(R.id.eText_ReportName);
        eText_Message.setText(Name);

        final AlertDialog.Builder builder = new AlertDialog.Builder(BrandViewActivity.this,R.style.CustomAlertDialog);
        builder.setView(DialogLayout);
        alertDialog = builder.create();
        alertDialog.setCanceledOnTouchOutside(false);
    }

    public void onClick_pB_Back(View view) {
        finish();
    }

    public void onClick_pB_AddBrand(View view) {

        ShowDialogEdit(getString(R.string.BrandName), "", false);
        alertDialog.show();

        Dialog_pB_Ok.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                String Query = "SELECT * FROM " + Brand.TABLE_NAME + " WHERE " + Brand.NAME + "='" + eText_Name.getText().toString() + "'";
                //Log.d("TAG", " . Query: \"" + Query + "\"");
                if(!brand.readItemsQuery(Query).isEmpty())
                {
                    new CustomToast(BrandViewActivity.this, getString(R.string.NameExists), getColor(R.color.red)).show();
                    return;
                }
                if(eText_Name.getText().toString().isEmpty())
                {
                    new CustomToast(BrandViewActivity.this, getString(R.string.TheNameEmpty), Color.RED).show();
                    return;
                }
                Brand brand = new Brand(BrandViewActivity.this);
                brand.setName(eText_Name.getText().toString());
                if(brand.insert() == -1)
                {
                    new CustomToast(BrandViewActivity.this, getString(R.string.Error), Color.RED).show();
                    return;
                }
                new CustomToast(BrandViewActivity.this, getString(R.string.Completed), Color.GREEN).show();
                BrandListUpdate();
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

        Dialog_pB_Delete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                alertDialog.dismiss();
            }
        });

    }
}