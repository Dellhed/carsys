package ru.carsys.dpm_555;

import static androidx.core.content.ContextCompat.getSystemService;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Bundle;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.ScrollView;
import android.widget.TextView;

import com.devs.vectorchildfinder.VectorChildFinder;

import java.util.List;
import java.util.Objects;

import cn.wch.ch9140lib.utils.LogUtil;
import ru.carsys.dpm_555.DataBase.Brand;
import ru.carsys.dpm_555.DataBase.CarBody;
import ru.carsys.dpm_555.DataBase.Company;
import ru.carsys.dpm_555.DataBase.Expert;
import ru.carsys.dpm_555.DataBase.Model;
import ru.carsys.dpm_555.DataBase.Report;
import ru.carsys.dpm_555.ui.Ble;
import ru.carsys.dpm_555.ui.BrandListAdapter;
import ru.carsys.dpm_555.ui.CarBodyListAdapter;
import ru.carsys.dpm_555.ui.CompanyListAdapter;
import ru.carsys.dpm_555.ui.CustomAlertDialog;
import ru.carsys.dpm_555.ui.CustomToast;
import ru.carsys.dpm_555.ui.DateTime;
import ru.carsys.dpm_555.ui.ExpertListAdapter;
import ru.carsys.dpm_555.ui.ImageTools;
import ru.carsys.dpm_555.ui.ModelListAdapter;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link ReportFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class ReportFragment extends Fragment {

    private final String TAG = "ReportFragment";
    ListView list_Model;
    ConstraintLayout ConstraintLayout_Model;
    EditText tView_ModelName;

    ListView list_Brand;
    ConstraintLayout ConstraintLayout_Brand;
    EditText tView_BrandName;

    ListView list_Company;
    ConstraintLayout ConstraintLayout_Company;
    TextView tView_CompanyName;

    ListView list_Expert;
    ConstraintLayout ConstraintLayout_Expert;
    TextView tView_ExpertName;

    ListView list_CarBody;
    ConstraintLayout ConstraintLayout_CarBody;
    TextView tView_CarBodyName;

    ScrollView sView_Root;

    Model model;
    Brand brand;
    CarBody carBody;
    Company company;
    Expert expert;

    Report report;

    Button pB_StartMeasuring;

    ImageView iView_Car;
    FrameLayout fLayout_root;

    BrandListAdapter brandListAdapter;
    ModelListAdapter modelListAdapter;
    CompanyListAdapter companyListAdapter;
    ExpertListAdapter expertListAdapter;
    CarBodyListAdapter carBodyListAdapter;

    boolean model_visible = false;
    boolean brand_visible = false;
    boolean car_body_visible = false;
    boolean company_visible = false;
    boolean expert_visible = false;

    public ReportFragment() {
        // Required empty public constructor
    }

    // TODO: Rename and change types and number of parameters
    public static ReportFragment newInstance(String param1, String param2) {
        ReportFragment fragment = new ReportFragment();
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @SuppressLint({"MissingInflatedId", "ClickableViewAccessibility"})
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_report, container, false);



        Visible = true;

        report = new Report(getContext());

        sView_Root = view.findViewById(R.id.sView_Root);

        ConstraintLayout_Brand = view.findViewById(R.id.ConstraintLayout_Brand);
        tView_BrandName = view.findViewById(R.id.tView_BrandName);
        list_Brand = view.findViewById(R.id.list_Brand);
        list_Brand.setVisibility(View.VISIBLE);

        Log.d(TAG, " . onCreateView()");

        ConstraintLayout_Model = view.findViewById(R.id.ConstraintLayout_Model);
        ConstraintLayout_Model.setVisibility(View.GONE);
        tView_ModelName = view.findViewById(R.id.tView_ModelName);
        list_Model = view.findViewById(R.id.list_Model);

        ConstraintLayout_CarBody = view.findViewById(R.id.ConstraintLayout_CarBody);
        ConstraintLayout_CarBody.setVisibility(View.GONE);
        tView_CarBodyName = view.findViewById(R.id.tView_CarBodyName);
        list_CarBody = view.findViewById(R.id.list_CarBody);

        ConstraintLayout_Company = view.findViewById(R.id.ConstraintLayout_Company);
        ConstraintLayout_Company.setVisibility(View.GONE);
        tView_CompanyName = view.findViewById(R.id.tView_CompanyName);
        list_Company = view.findViewById(R.id.list_Company);

        ConstraintLayout_Expert = view.findViewById(R.id.ConstraintLayout_Expert);
        ConstraintLayout_Expert.setVisibility(View.GONE);
        tView_ExpertName = view.findViewById(R.id.tView_ExpertName);
        list_Expert = view.findViewById(R.id.list_Expert);

        pB_StartMeasuring = view.findViewById(R.id.pB_StartMeasuring);
        iView_Car = view.findViewById(R.id.iView_Car);
        fLayout_root = view.findViewById(R.id.fLayout_root);

        model = new Model(getContext());
        brand = new Brand(getContext());
        carBody = new CarBody(getContext());
        company = new Company(getContext());
        expert = new Expert(getContext());

        BrandListUpdate("");

        tView_BrandName.addTextChangedListener(new TextWatcher() {

            public void afterTextChanged(Editable s) {}

            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            public void onTextChanged(CharSequence s, int start, int before, int count) {
                BrandListUpdate(tView_BrandName.getText().toString());
            }
        });

        tView_BrandName.setOnFocusChangeListener(new View.OnFocusChangeListener() {

            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if(hasFocus) {
                    tView_BrandName.setText("");
                    fLayout_root.setVisibility(View.GONE);
                    ConstraintLayout_Model.setVisibility(View.GONE);

                    list_Brand.setVisibility(View.VISIBLE);

                    list_Model.setVisibility(View.GONE);
                    ConstraintLayout_Model.setVisibility(View.GONE);

                    list_CarBody.setVisibility(View.GONE);
                    ConstraintLayout_CarBody.setVisibility(View.GONE);

                    list_Company.setVisibility(View.GONE);
                    ConstraintLayout_Company.setVisibility(View.GONE);

                    list_Expert.setVisibility(View.GONE);
                    ConstraintLayout_Expert.setVisibility(View.GONE);

                    car_body_visible = false;
                    model_visible = false;
                    brand_visible = true;
                    company_visible = false;
                    expert_visible = false;
                }

            }
        });

        list_Brand.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                sView_Root.requestDisallowInterceptTouchEvent(true);
                int action = event.getActionMasked();
                switch (action) {
                    case MotionEvent.ACTION_UP:
                        sView_Root.requestDisallowInterceptTouchEvent(false);
                        break;
                }
                return false;
            }
        });

        list_Brand.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                brand = (Brand) brandListAdapter.getItem(position);
                tView_BrandName.setText(brand.getName());
                ConstraintLayout_Model.setVisibility(View.VISIBLE);
                list_Brand.setVisibility(View.GONE);
                tView_ModelName.requestFocus();
                brand_visible = false;
                tView_ModelName.setText("");
                tView_CarBodyName.setText(getResources().getString(R.string.NotSelected));
                ModelListUpdate(brand.getId(), "");
                list_CarBody.setAdapter(null);
            }
        });

        tView_ModelName.addTextChangedListener(new TextWatcher() {

            public void afterTextChanged(Editable s) {}

            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            public void onTextChanged(CharSequence s, int start, int before, int count) {
                ModelListUpdate(brand.getId(), tView_ModelName.getText().toString());
            }
        });

        tView_ModelName.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if(hasFocus) {

                    tView_ModelName.setText("");
                    model_visible = true;


                    list_Brand.setVisibility(View.GONE);

                    list_Model.setVisibility(View.VISIBLE);

                    list_CarBody.setVisibility(View.GONE);
                    ConstraintLayout_CarBody.setVisibility(View.GONE);

                    list_Company.setVisibility(View.GONE);
                    ConstraintLayout_Company.setVisibility(View.GONE);

                    list_Expert.setVisibility(View.GONE);
                    ConstraintLayout_Expert.setVisibility(View.GONE);

                    car_body_visible = false;
                    brand_visible = false;
                    company_visible = false;
                    expert_visible = false;
                }
            }
        });


        list_Model.setOnTouchListener(new View.OnTouchListener() {
            @SuppressLint("ClickableViewAccessibility")
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                sView_Root.requestDisallowInterceptTouchEvent(true);
                int action = event.getActionMasked();
                switch (action) {
                    case MotionEvent.ACTION_UP:
                        sView_Root.requestDisallowInterceptTouchEvent(false);
                        break;
                }
                return false;
            }
        });

        list_Model.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {

                model = (Model) modelListAdapter.getItem(position);
                ConstraintLayout_CarBody.setVisibility(View.VISIBLE);

                report.setCarBodyId(model.getDefCarBodyId());
                tView_ModelName.setText(model.getName());

                InputMethodManager imm = (InputMethodManager)getContext().getSystemService(Context.INPUT_METHOD_SERVICE);
                imm.hideSoftInputFromWindow(tView_ModelName.getWindowToken(), 0);
                tView_ModelName.clearFocus();
                list_Model.setVisibility(View.GONE);
                model_visible = false;

                carBody.readItem(model.getDefCarBodyId());
                tView_CarBodyName.setText(carBody.getNameResString());
                tView_CarBodyName.requestFocus();
                ViewCarBody();
                CarBodyListUpdate();
                list_Company.setVisibility(View.GONE);
                ConstraintLayout_Company.setVisibility(View.VISIBLE);

                list_Expert.setVisibility(View.GONE);
                ConstraintLayout_Expert.setVisibility(View.VISIBLE);
            }
        });

        ConstraintLayout_CarBody.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                if(car_body_visible)
                {
                    car_body_visible = false;
                    list_CarBody.setVisibility(View.GONE);
                }
                else
                {
                    car_body_visible = true;
                    list_CarBody.setVisibility(View.VISIBLE);

                    list_Model.setVisibility(View.GONE);
                    list_Brand.setVisibility(View.GONE);
                    list_Company.setVisibility(View.GONE);
                    list_Expert.setVisibility(View.GONE);

                    brand_visible = false;
                    model_visible = false;
                    company_visible = false;
                    expert_visible = false;
                }
            }
        });

        list_CarBody.setOnTouchListener(new View.OnTouchListener() {
            @SuppressLint("ClickableViewAccessibility")
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                sView_Root.requestDisallowInterceptTouchEvent(true);
                int action = event.getActionMasked();
                switch (action) {
                    case MotionEvent.ACTION_UP:
                        sView_Root.requestDisallowInterceptTouchEvent(false);
                        break;
                }
                return false;
            }
        });

        list_CarBody.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                carBody = (CarBody) carBodyListAdapter.getItem(position);
                report.setCarBodyId(carBody.getId());
                tView_CarBodyName.setText(carBody.getNameResString());
                list_CarBody.setVisibility(View.GONE);
                ViewCarBody();
                car_body_visible = false;
            }
        });

        CompanyListUpdate(view);
        ConstraintLayout_Company.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                if(company_visible)
                {
                    company_visible = false;
                    list_Company.setVisibility(View.GONE);
                }
                else
                {
                    company_visible = true;
                    list_Company.setVisibility(View.VISIBLE);

                    list_Model.setVisibility(View.GONE);
                    list_Brand.setVisibility(View.GONE);
                    list_Expert.setVisibility(View.GONE);
                    list_CarBody.setVisibility(View.GONE);
                    car_body_visible = false;
                    model_visible = false;
                    brand_visible = false;
                    expert_visible = false;
                }
            }
        });

        list_Company.setOnTouchListener(new View.OnTouchListener() {
            @SuppressLint("ClickableViewAccessibility")
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                sView_Root.requestDisallowInterceptTouchEvent(true);
                int action = event.getActionMasked();
                switch (action) {
                    case MotionEvent.ACTION_UP:
                        sView_Root.requestDisallowInterceptTouchEvent(false);
                        break;
                }
                return false;
            }
        });

        list_Company.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                company = (Company) companyListAdapter.getItem(position);
                report.setCompanyId(company.getId());
                tView_CompanyName.setText(company.getName());
                company.setAllFalse();
                company.setDef(true);
                company.update();
                list_Company.setVisibility(View.GONE);
                company_visible = false;
            }
        });

        ExpertListUpdate(view);
        ConstraintLayout_Expert.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                if(expert_visible)
                {
                    expert_visible = false;
                    list_Expert.setVisibility(View.GONE);
                }
                else
                {
                    expert_visible = true;
                    list_Expert.setVisibility(View.VISIBLE);

                    list_Model.setVisibility(View.GONE);
                    list_Brand.setVisibility(View.GONE);
                    list_Company.setVisibility(View.GONE);
                    list_CarBody.setVisibility(View.GONE);
                    car_body_visible = false;
                    model_visible = false;
                    brand_visible = false;
                    company_visible = false;
                }
            }
        });

        list_Expert.setOnTouchListener(new View.OnTouchListener() {
            @SuppressLint("ClickableViewAccessibility")
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                sView_Root.requestDisallowInterceptTouchEvent(true);
                int action = event.getActionMasked();
                switch (action) {
                    case MotionEvent.ACTION_UP:
                        sView_Root.requestDisallowInterceptTouchEvent(false);
                        break;
                }
                return false;
            }
        });

        list_Expert.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                expert = (Expert) expertListAdapter.getItem(position);

                report.setExpertId(expert.getId());
                tView_ExpertName.setText(expert.getName());
                expert.setAllFalse();
                expert.setDef(true);
                expert.update();
                list_Expert.setVisibility(View.GONE);
                expert_visible = false;
            }
        });

        pB_StartMeasuring.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                if(isSelected())
                {
                    new CustomToast(getContext(), getString(R.string.SelectAllFields), Color.RED).show();
                    return;
                }
                if(!Ble.isConnected())
                {
                    CustomAlertDialog CustomDialog = new CustomAlertDialog(getContext(), getString(R.string.Message), getString(R.string.ConnectThicknessGauge), true, getString(R.string.Confirm), getString(R.string.Cancel));
                    CustomDialog.pB_Ok.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v)
                        {
                            CustomDialog.dismiss();
                            mConnectedListener.onEvent();
                        }
                    });
                    CustomDialog.pB_Cancel.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v)
                        {
                            CustomDialog.dismiss();
                        }
                    });

                    CustomDialog.show();
                    return;
                }
                StartMeasuring();
            }
        });

        return view;
    }

    @Override
    public void onResume(){
        super.onResume();
        //Log.d(TAG, " . onResume()");
        /*tView_BrandName.setText("");
        fLayout_root.setVisibility(View.GONE);
        ConstraintLayout_Model.setVisibility(View.GONE);

        list_Brand.setVisibility(View.VISIBLE);

        list_Model.setVisibility(View.GONE);
        ConstraintLayout_Model.setVisibility(View.GONE);

        list_CarBody.setVisibility(View.GONE);
        ConstraintLayout_CarBody.setVisibility(View.GONE);

        list_Company.setVisibility(View.GONE);
        ConstraintLayout_Company.setVisibility(View.GONE);

        list_Expert.setVisibility(View.GONE);
        ConstraintLayout_Expert.setVisibility(View.GONE);

        car_body_visible = false;
        model_visible = false;
        brand_visible = true;
        company_visible = false;
        expert_visible = false;*/
    }

    public void ViewCarBody()
    {
        //carBody.readItem(report.getCarBodyId());
        if(carBody.getImageResId() != 0)
        {
            fLayout_root.setVisibility(View.VISIBLE);
            Bitmap CarBodyBitmap = ImageTools.getBitmap(getContext(), carBody.getImagePreResId());

            float Rk = (float) iView_Car.getWidth() / (float) CarBodyBitmap.getWidth();
            int Height = (int)(CarBodyBitmap.getHeight() * Rk);

            //CarBodyBitmap.setHeight(iView_Car.getWidth());
            //CarBodyBitmap.setWidth(Height);

            iView_Car.setClipToOutline(true);
            iView_Car.getLayoutParams().height = Height;
            iView_Car.setBackgroundResource(R.drawable.rounded_color_ui);
            iView_Car.setImageBitmap(CarBodyBitmap);
            //Log.d("TAG"," . size: " + iView_Car.getHeight() + ", " + iView_Car.getWidth());
            //iView_Car.setBackgroundResource(carBody.getImageResId());
            //VectorChildFinder vector = new VectorChildFinder(getContext(), carBody.getImageResId(), iView_Car);
        }
        else
        {
            //fLayout_root.setVisibility(View.GONE);
        }

    }

    public boolean Visible = false;

    public void StartMeasuring()
    {
        report.setName(getString(R.string.Report) + " " + tView_BrandName.getText().toString() + " " + tView_ModelName.getText().toString());
        report.setBrandName(tView_BrandName.getText().toString());
        report.setModelName(tView_ModelName.getText().toString());
        report.setSnDevice(DeviceInfo.getSn() + String.format("%04X", (DeviceInfo.getDeviceNumber() & 0xFFFF)));
        //Log.d("TAG", " . StartMeasuring Model: \"" + report.getModelName() + "\", Brand: \"" + report.getBrandName() + "\"");
        long report_id = report.insert();
        if(report_id == -1)
        {
            new CustomToast(getContext(), getString(R.string.Error), Color.RED).show();
            return;
        }
        Visible = false;
        Intent intent = new Intent(getContext(), MeasuringActivity.class);
        intent.putExtra("report_id", report.getId());
        startActivity(intent);
    }

    private void BrandListUpdate(String SearchString)
    {
        String Query = "SELECT * FROM " + Brand.TABLE_NAME + " WHERE " + Brand.NAME + " LIKE '%" + SearchString + "%'";
        List<Brand> BrandModel = brand.readItemsQuery(Query);

        int ModelCount = BrandModel.size();

        String[] Title = new String[ModelCount];
        boolean System = false;
        boolean Custom = false;

        for(int i = 0;i < BrandModel.size(); i++)
        {
            if(BrandModel.get(i).getName() == null && !System)
            {
                System = true;
                Title[i] = this.getResources().getString(R.string.Systemic);
            }
            else if(BrandModel.get(i).getName() != null &&!Custom)
            {
                Custom = true;
                Title[i] = this.getResources().getString(R.string.Custom);
            }
        }

        brandListAdapter = new BrandListAdapter(getContext(), BrandModel);

        list_Brand.setAdapter(brandListAdapter);
    }

    private void ModelListUpdate(int brand_id, String SearchString)
    {
        //String Query = "SELECT * FROM " + Brand.TABLE_NAME + " WHERE " + Brand.NAME_DEF + " LIKE '%" + SearchString + "%' OR " + Brand.NAME_USER + " LIKE '%" + SearchString + "%'";
        String Query = "SELECT * FROM " + Model.TABLE_NAME + " WHERE " + Model.BRAND_ID + "=" + brand_id + " AND " + Model.NAME + " LIKE '%" + SearchString + "%'";
        LogUtil.d(" . Query: \"" + Query + "\"");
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

        modelListAdapter = new ModelListAdapter(getContext(), ListModel, false);

        list_Model.setAdapter(modelListAdapter);
    }

    private void CarBodyListUpdate()
    {
        List<CarBody> ListCarBody = carBody.getItems(null);
        carBodyListAdapter = new CarBodyListAdapter(getContext(),ListCarBody);
        list_CarBody.setAdapter(carBodyListAdapter);
    }

    private void CompanyListUpdate(View view)
    {
        company.readDef();
        report.setCompanyId(company.getId());
        tView_CompanyName.setText(company.getName());
        List<Company> ListCompany = company.readItems(null);

        companyListAdapter = new CompanyListAdapter(getContext(), ListCompany);

        list_Company.setAdapter(companyListAdapter);
    }

    private void ExpertListUpdate(View view)
    {
        expert.readDef();
        report.setExpertId(expert.getId());
        tView_ExpertName.setText(expert.getName());
        List<Expert> ListExpert = expert.readItems(null);

        expertListAdapter = new ExpertListAdapter(getContext(), ListExpert);

        list_Expert.setAdapter(expertListAdapter);
    }

    boolean isSelected()
    {
        String Text = "";
        return(tView_BrandName.getText().toString().equals(Text) || tView_ModelName.getText().toString().equals(Text) || tView_CarBodyName.getText().toString().equals(Text) || tView_CompanyName.getText().toString().equals(Text) || tView_ExpertName.getText().toString().equals(Text));
    }

    static onConnected mConnectedListener;
    public static interface onConnected {
        void onEvent();
    }
    public static void setConnectedEventListener(onConnected eventListener) {
        mConnectedListener = eventListener;
    }
}