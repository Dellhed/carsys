package ru.carsys.dpm_555;

import android.app.AlertDialog;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.List;

import cn.wch.ch9140lib.utils.LogUtil;
import ru.carsys.dpm_555.DataBase.Brand;
import ru.carsys.dpm_555.DataBase.CarBody;
import ru.carsys.dpm_555.DataBase.Model;
import ru.carsys.dpm_555.ui.BrandSpinnerAdapter;
import ru.carsys.dpm_555.ui.CarBodySpinnerAdapter;
import ru.carsys.dpm_555.ui.CustomToast;
import ru.carsys.dpm_555.ui.ModelListAdapter;

public class ModelViewActivity extends AppCompatActivity {


    Brand brand;
    Model model;
    CarBody carBody;
    Button Dialog_pB_Ok;
    Button Dialog_pB_Cancel;
    Button Dialog_pB_Delete;
    AlertDialog alertDialog;
    Spinner spinner_CarBody;
    EditText eText_Name;
    ListView lView_ListModel;
    BrandSpinnerAdapter brandSpinnerAdapter;
    ModelListAdapter modelListAdapter;
    CarBodySpinnerAdapter carBodySpinnerAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_model_view);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        model = new Model(ModelViewActivity.this);
        brand = new Brand(ModelViewActivity.this);
        carBody = new CarBody(ModelViewActivity.this);

        String Query = "SELECT * FROM " + Brand.TABLE_NAME + " ORDER BY " + Brand.NAME;

        brandSpinnerAdapter = new BrandSpinnerAdapter(this, brand.readItemsQuery(Query));
        Spinner spinner = findViewById(R.id.spinner_SelectBrand);
        spinner.setAdapter(brandSpinnerAdapter);

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int p, long l)
            {
                brand = (Brand)brandSpinnerAdapter.getItem(p);
                ModelListUpdate();
                lView_ListModel.setOnItemClickListener(new AdapterView.OnItemClickListener()
                {
                    public void onItemClick(AdapterView<?> parent, View view, int position, long id)
                    {

                        model = (Model) modelListAdapter.getItem(position);

                        carBody.readItem(model.getDefCarBodyId());
                        ShowDialogEdit(getString(R.string.Editor), model.getName(), carBody.getId(), true);
                        alertDialog.show();

                        spinner_CarBody.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener()
                        {
                            @Override
                            public void onItemSelected(AdapterView<?> adapterView, View view, int p, long l)
                            {
                                carBody = (CarBody) carBodySpinnerAdapter.getItem(p);
                            }

                            @Override
                            public void onNothingSelected(AdapterView<?> parent) {

                            }
                        });
                        Dialog_pB_Ok.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v)
                            {
                                if(eText_Name.getText().toString().isEmpty())
                                {
                                    new CustomToast(ModelViewActivity.this, getString(R.string.TheNameEmpty), getColor(R.color.red)).show();
                                    return;
                                }
                                model.setDefCarBodyId(carBody.getId());
                                model.setName(eText_Name.getText().toString());

                                model.update();
                                ModelListUpdate();
                                alertDialog.dismiss();
                                new CustomToast(ModelViewActivity.this, getString(R.string.Completed), Color.GREEN).show();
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
                                if(model.delItem())
                                {
                                    new CustomToast(ModelViewActivity.this, getString(R.string.Completed), Color.GREEN).show();
                                }
                                else
                                {
                                    new CustomToast(ModelViewActivity.this, getString(R.string.ModelDeletionMessage), getColor(R.color.textColorPrimary)).show();
                                }

                                ModelListUpdate();

                                alertDialog.dismiss();
                            }
                        });
                    }
                });

            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
    }

    private void ShowDialogEdit(String title, String Name, int CarBodyItem, boolean pB_Delete)
    {
        final View DialogLayout = getLayoutInflater().inflate(R.layout.model_edit_dialog, null);

        Dialog_pB_Ok = DialogLayout.findViewById(R.id.pB_Ok);
        Dialog_pB_Cancel = DialogLayout.findViewById(R.id.pB_Cancel);
        Dialog_pB_Delete = DialogLayout.findViewById(R.id.pB_Delete);
        if(pB_Delete)
        {
            Dialog_pB_Delete.setEnabled(pB_Delete);
            Dialog_pB_Delete.setVisibility(View.VISIBLE);
        }
        else
        {
            Dialog_pB_Delete.setEnabled(pB_Delete);
            Dialog_pB_Delete.setVisibility(View.INVISIBLE);
        }

        spinner_CarBody = DialogLayout.findViewById(R.id.spinner_CarBody);
        eText_Name = DialogLayout.findViewById(R.id.eText_ReportName);

        TextView tView_Title = DialogLayout.findViewById(R.id.tView_Title);

        tView_Title.setText(title);

        List<CarBody> ListCarBody = new CarBody(ModelViewActivity.this).getItems(null);
        carBodySpinnerAdapter = new CarBodySpinnerAdapter(ModelViewActivity.this, ListCarBody);
        spinner_CarBody.setAdapter(carBodySpinnerAdapter);
        spinner_CarBody.setSelection(CarBodyItem - 1);
        eText_Name.setText(Name);

        final AlertDialog.Builder builder = new AlertDialog.Builder(ModelViewActivity.this,R.style.CustomAlertDialog);
        builder.setView(DialogLayout);
        alertDialog = builder.create();
        alertDialog.setCanceledOnTouchOutside(false);
    }

    private void ModelListUpdate()
    {
        //Cars.ReadAll(MainActivity.reportDbHelper);
        String Query = "SELECT * FROM " + Model.TABLE_NAME + " WHERE " + Model.BRAND_ID + "=" + brand.getId() + " ORDER BY " + Model.NAME;
        //LogUtil.d(" . Query: \"" + Query + "\"");
        List<Model> ListModel = model.readItemsQuery(Query);

        int ModelCount = ListModel.size();

        String[] Title = new String[ModelCount];
        boolean System = false;
        boolean Custom = false;

        for(int i = 0;i < ListModel.size(); i++)
        {
            if(ListModel.get(i).getName() == null && !System)
            {
                System = true;
                Title[i] = this.getResources().getString(R.string.Systemic);
            }
            else if(ListModel.get(i).getName() != null &&!Custom)
            {
                Custom = true;
                Title[i] = this.getResources().getString(R.string.Custom);
            }
        }

        modelListAdapter = new ModelListAdapter(ModelViewActivity.this, ListModel, true);
        lView_ListModel = findViewById(R.id.lView_ListModel);
        lView_ListModel.setAdapter(modelListAdapter);
    }


    public void onClick_pB_Back(View view)
    {
        finish();
    }

    public void onClick_pB_AddModel(View view) {

        //brand.readItem(Integer.parseInt(BrandID.getText().toString()));
        ShowDialogEdit(brand.getName(), "", 1, false);
        alertDialog.show();

        spinner_CarBody.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int p, long l)
            {
                //LogUtil.d(" . onItemSelected. on!");
                carBody = (CarBody)  carBodySpinnerAdapter.getItem(p);
                //LogUtil.d(" . CarBodyID=\"" + CarBodyID.getText().toString() + "\".");
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        Dialog_pB_Ok.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                if(eText_Name.getText().toString().isEmpty())
                {
                    new CustomToast(ModelViewActivity.this, getString(R.string.TheNameEmpty), getColor(R.color.red)).show();
                    return;
                }

                //LogUtil.d(" . BrandID=\"" + BrandID.getText().toString() + "\", CarBodyID=\"" + CarBodyID.getText().toString() + "\", Name=\"" + eText_Name.getText().toString() + "\".");

                model.setBrandId(brand.getId());
                model.setDefCarBodyId(carBody.getId());
                model.setName(eText_Name.getText().toString());
                model.insert();
                new CustomToast(ModelViewActivity.this, getString(R.string.Completed), Color.GREEN).show();
                ModelListUpdate();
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