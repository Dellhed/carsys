package ru.carsys.dpm_555;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.Debug;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.devs.vectorchildfinder.VectorChildFinder;
import com.devs.vectorchildfinder.VectorDrawableCompat;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import ru.carsys.dpm_555.DataBase.CarBody;
import ru.carsys.dpm_555.DataBase.CarPart;
import ru.carsys.dpm_555.DataBase.CarPartImg;
import ru.carsys.dpm_555.DataBase.CarPoint;
import ru.carsys.dpm_555.DataBase.Measure;
import ru.carsys.dpm_555.DataBase.Model;
import ru.carsys.dpm_555.DataBase.RangeLimits;
import ru.carsys.dpm_555.DataBase.Report;
import ru.carsys.dpm_555.DataBase.Setting;
import ru.carsys.dpm_555.ui.Ble;
import ru.carsys.dpm_555.ui.CarPartListAdapter;
import ru.carsys.dpm_555.ui.Convert;
import ru.carsys.dpm_555.ui.CustomAlertDialog;
import ru.carsys.dpm_555.ui.CustomToast;
import ru.carsys.dpm_555.ui.DateTime;
import ru.carsys.dpm_555.ui.LogAdapter;
import ru.carsys.dpm_555.ui.Point;
import ru.carsys.dpm_555.ui.Randomizer;

public class MeasuringActivity extends AppCompatActivity {

    private final String TAG = "MeasuringActivity";
    ImageView iView_Car;
    FrameLayout fLayout_root;
    ListView lView_ListCarPart;
    CarPart carPart;
    Measure measure;
    CarBody carBody;
    ConstraintLayout cLayout_Measure;
    ConstraintLayout cLayout_Connect;

    List<CarPoint> ListCarPoint;

    Report report;
    Model model;
    int CarPointId;
    int PointNum;

    int CatPartPosition = 0;

    List<Point> ListPoint = new ArrayList<>();

    TextView tView_PointNum;
    TextView tView_MeasureDate;
    TextView tView_MeasureTime;
    ImageView view_MeasureIndicator;
    TextView tView_MeasureValue;
    TextView tView_MeasureUnit;
    TextView tView_MeasureBaseMaterial;
    TextView tView_MeasureExtMaterial;

    CarPartListAdapter carPartListAdapter;
    List<CarPart> ListCarPart;
    VectorChildFinder vector;

    @SuppressLint("UseCompatLoadingForDrawables")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_measuring);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        OnBackPressedCallback callback = new OnBackPressedCallback(true)
        {

            @Override public void handleOnBackPressed()
            {
                CustomAlertDialog dialog = new CustomAlertDialog(MeasuringActivity.this, getString(R.string.Warning), getString(R.string.SaveReport), true, getString(R.string.Save), getString(R.string.Cancel));
                dialog.show();

                dialog.pB_Ok.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v)
                    {
                        dialog.dismiss();
                        Intent data = new Intent();
                        setResult(5, data);
                        finish();
                    }
                });
                dialog.pB_Cancel.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v)
                    {
                        report.delItem();
                        dialog.dismiss();
                        Intent data = new Intent();
                        setResult(5, data);
                        finish();
                    }
                });
            }
        };

        getOnBackPressedDispatcher().addCallback(this, callback);

        if(Setting.getScreenOff() != 0 && Ble.isConnected())
        {
            getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
            if(DebugActivity.DEBUG)
            {
                Log.i(TAG, " . Set: FLAG_KEEP_SCREEN_ON");
            }

        }

        Bundle arguments = getIntent().getExtras();
        int ReportId = Integer.parseInt(arguments.get("report_id").toString());
        Log.i(TAG, " . Id: " + ReportId);
        report = new Report(MeasuringActivity.this);
        report.readItem(ReportId);

        tView_PointNum = findViewById(R.id.tView_PointNum);
        tView_MeasureDate = findViewById(R.id.tView_MeasureDate);
        tView_MeasureTime = findViewById(R.id.tView_MeasureTime);
        view_MeasureIndicator = findViewById(R.id.view_MeasureIndicator);
        tView_MeasureValue = findViewById(R.id.tView_MeasureValue);
        tView_MeasureUnit = findViewById(R.id.tView_MeasureUnit);
        tView_MeasureBaseMaterial = findViewById(R.id.tView_MeasureBaseMaterial);
        tView_MeasureExtMaterial = findViewById(R.id.tView_MeasureExtMaterial);

        iView_Car = findViewById(R.id.iView_Car);
        iView_Car.setImageDrawable(getDrawable(R.drawable.sedan));
        fLayout_root = findViewById(R.id.fLayout_root);

        cLayout_Measure  = findViewById(R.id.cLayout_Measure);
        //cLayout_Measure.setVisibility(View.GONE);
        cLayout_Connect  = findViewById(R.id.cLayout_Connect);
        cLayout_Connect.setVisibility(View.GONE);


        model = new Model(MeasuringActivity.this);
        carBody = new CarBody(MeasuringActivity.this);

        carBody.readItem(report.getCarBodyId());
        vector = new VectorChildFinder(this, carBody.getImageResId(), iView_Car);

        //Log.i("TAG", " . CarBodyId=" + carBody.getId());

        carPart = new CarPart(MeasuringActivity.this);

        String Query = "SELECT * FROM " + CarPart.TABLE_NAME + " WHERE " + CarPart.CAR_BODY_ID + "=" + carBody.getId();

        ListCarPart = carPart.readItemsQuery(Query);

        lView_ListCarPart = findViewById(R.id.lView_ListCarPart);
        carPartListAdapter = new CarPartListAdapter(MeasuringActivity.this, ListCarPart);
        lView_ListCarPart.setAdapter(carPartListAdapter);

        lView_ListCarPart.setOnItemClickListener(new AdapterView.OnItemClickListener()
        {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id)
            {
                //Log.i(TAG, " . ListCarPart onItemClick() position: \"" + position + "\"");
                SelectItemCarPart(position);
            }
        });

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            MainActivity.setMeasuringEventListener(new MainActivity.onMeasuring() {
                public void onEvent() {
                    //Log.d(TAG, " . onMeasuring()");

                    Measure();
                }
            });

            MainActivity.setConnectEventListener(new MainActivity.onConnect() {
                public void onEvent() {
                    cLayout_Connect.setVisibility(View.GONE);
                    if(Setting.getScreenOff() != 0 && Ble.isConnected())
                    {
                        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
                        //Log.i(TAG, " . Set: FLAG_KEEP_SCREEN_ON");
                    }
                }
            });
            MainActivity.setDisconnectEventListener(new MainActivity.onDisconnect() {
                public void onEvent() {
                    //Log.d(TAG, " . onDisconnect()");
                    cLayout_Connect.setVisibility(View.VISIBLE);
                    getWindow().clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
                }
            });
        }
    }

    public  void SelectItemCarPart(int position)
    {

        //Log.d(TAG, " . carPartListAdapter.getCount(): " + carPartListAdapter.getCount() + ", CatPartPosition: " + CatPartPosition);
        if(position >= carPartListAdapter.getCount())
        {
            MeasureFillZero();

            carPart = new CarPart(MeasuringActivity.this);
            CatPartPosition = 0;

            carPartListAdapter.switchSelection(position);


            fLayout_root.removeAllViews();
            fLayout_root.addView(iView_Car);
            if(ToggleItem.IsRun)
            {
                ToggleItem.Stop(true);
            }

            iView_Car.animate().rotation(0);

            iView_Car.animate().x(0);
            iView_Car.animate().y(0);

            iView_Car.animate().scaleY(1);
            iView_Car.animate().scaleX(1);
            return;
        }
        CatPartPosition = position;
        carPart = (CarPart)carPartListAdapter.getItem(position);

        //cLayout_Measure.setVisibility(View.GONE);
        carPartListAdapter.switchSelection(position);

        fLayout_root.removeAllViews();
        fLayout_root.addView(iView_Car);
        if(ToggleItem.IsRun)
        {
            ToggleItem.Stop(true);
        }


        iView_Car.animate().rotation(carPart.getAngle()).setDuration(Setting.getAnimationSpeed());

        iView_Car.animate().x(Convert.DpToPixel(MeasuringActivity.this, carPart.getX())).setDuration(Setting.getAnimationSpeed());
        iView_Car.animate().y(Convert.DpToPixel(MeasuringActivity.this, carPart.getY())).setDuration(Setting.getAnimationSpeed());

        iView_Car.animate().scaleY(carPart.getZ()).setDuration(Setting.getAnimationSpeed());
        iView_Car.animate().scaleX(carPart.getZ()).setDuration(Setting.getAnimationSpeed());

        iView_Car.animate().withEndAction(() -> {
            VectorDrawableCompat.VFullPath ToggleVector = vector.findPathByName(carPart.getPartName());
            VectorDrawableCompat.VFullPath HideVector = vector.findPathByName(carPart.getPartHideName());
            LoadPoints();

            Handler handler = new Handler(Looper.getMainLooper());
            handler.postDelayed(new Runnable() {
                @Override
                public void run() {
                    if(ToggleItem.IsRun)
                    {
                        ToggleItem.Stop(true);
                    }
                    ToggleItem.ToggleItemInit(iView_Car, ToggleVector, HideVector);
                    ToggleItem.Start(40);
                }
            }, 900 );
        }).start();
    }


    int getIdRightSide(int side)
    {
        int new_side = side & 0x0F | CarPart.SIDE_RIGHT;
        String NewQuery = "SELECT * FROM " + CarPart.TABLE_NAME + " WHERE " + CarPart.CAR_SIDE + "=" + new_side;
        CarPart NewCarPart = new CarPart(this);
        List<CarPart> ListCarPart = NewCarPart.readItemsQuery(NewQuery);
        if(ListCarPart.isEmpty())
        {
            return -1;
        }
        return ListCarPart.get(0).getId();
    }

    int getIdLeftSide(int side)
    {
        int new_side = side & 0x0F | CarPart.SIDE_LEFT;
        String NewQuery = "SELECT * FROM " + CarPart.TABLE_NAME + " WHERE " + CarPart.CAR_SIDE + "=" + new_side;
        CarPart NewCarPart = new CarPart(this);
        List<CarPart> ListCarPart = NewCarPart.readItemsQuery(NewQuery);
        if(ListCarPart.isEmpty())
        {
            return -1;
        }
        return ListCarPart.get(0).getId();
    }

    void LoadPoints()
    {
        if(carPart == null)
        {
            return;
        }
        CarPoint carPoint = new CarPoint(MeasuringActivity.this);
        String Query = "SELECT * FROM " + CarPoint.TABLE_NAME + " WHERE " + CarPoint.CAR_PART_ID + "=" + carPart.getId() + " ORDER BY " + CarPoint.NUM;
        ListCarPoint = carPoint.readItemsQuery(Query);
        ListPoint.clear();
        if(ListCarPoint.isEmpty())
        {
            return;
        }
        fLayout_root.removeAllViews();
        fLayout_root.addView(iView_Car);
        for(CarPoint ItemPoint : ListCarPoint)
        {
            Point point = new Point(MeasuringActivity.this, ItemPoint.getNum());
            point.Data = ItemPoint;
            point.Ui.setX(Convert.DpToPixel(MeasuringActivity.this, ItemPoint.getX()) * 1);
            point.Ui.setY(Convert.DpToPixel(MeasuringActivity.this, ItemPoint.getY()) * 1);
            point.Ui.setDrawingCacheEnabled(true);
            Measure measure = new Measure(MeasuringActivity.this);
            //String Query = "SELECT * FROM " + CarPartImg.TABLE_NAME + " WHERE " + CarPartImg.CAR_PART_ID + "=" + carPart.getId() + " AND " + CarPartImg.REPORT_ID + "=" + report.getId();
            String MeasureQuery = "SELECT * FROM " + Measure.TABLE_NAME + " WHERE " + Measure.CAR_POINT_ID + "=" + point.Data.getId()  + " AND " + Measure.REPORT_ID + "=" + report.getId();
            measure.readItemQuery(MeasureQuery);
            setPointColor(point, Color.BLACK, Color.parseColor(measure.getColor()));
            ListPoint.add(point);


            fLayout_root.addView(point.Ui, (int) Convert.DpToPixel(MeasuringActivity.this, 32.0f), (int)Convert.DpToPixel(MeasuringActivity.this, 32.0f));
            if(point.Data.getNum() == 1)
            {
                SelectPoint(point);
            }

            point.Ui.setOnTouchListener(new View.OnTouchListener()
            {
                @SuppressLint("UseCompatLoadingForDrawables")
                @Override
                public boolean onTouch(View v, MotionEvent event) {
                    if(handler != null)
                    {
                        handler.removeCallbacks(RunNextPoint);
                        handler = null;
                        NextPoint();
                    }
                    for(Point point : ListPoint)
                    {
                        point.Action = false;
                    }
                    SelectPoint(point);
                    return true;
                }
            });
        }
    }

    public void setPointColor(Point point, int BorderColor, int FillColor) {

        VectorChildFinder iView_Point = new VectorChildFinder(MeasuringActivity.this, R.drawable.icon_point, point.iView_Point);
        VectorDrawableCompat.VFullPath BorderItem = iView_Point.findPathByName("Point");
        BorderItem.setFillColor(BorderColor);
        VectorDrawableCompat.VFullPath FillItem = iView_Point.findPathByName("Point_fill");
        FillItem.setFillColor(FillColor);
        FillItem.setFillAlpha(0.5f);
        point.iView_Point.invalidate();
    }

    public void setActionPointBackground(int Color)
    {
        for(Point point :  ListPoint)
        {
            if(point.Action) {
                VectorChildFinder iView_Point = new VectorChildFinder(MeasuringActivity.this, R.drawable.icon_point, point.iView_Point);
                VectorDrawableCompat.VFullPath item = iView_Point.findPathByName("Point_fill");
                item.setFillColor(Color);
                item.setFillAlpha(0.5f);
                VectorDrawableCompat.VFullPath BorderItem = iView_Point.findPathByName("Point");
                BorderItem.setFillColor(getColor(R.color.red));
                point.iView_Point.invalidate();
            }
        }
    }

    public Bitmap getBitmapFromView() {
        fLayout_root.setDrawingCacheEnabled(true);
        Bitmap bitmap = Bitmap.createBitmap(fLayout_root.getDrawingCache());
        fLayout_root.setDrawingCacheEnabled(false);
        return bitmap;
    }

    public void CreateScreenshot()
    {
        if(ToggleItem.IsRun)
        {
            ToggleItem.Stop(false);
        }
        File dir_images = new File(getFilesDir().getAbsolutePath() + "/images");
        File source = new File(dir_images.getAbsolutePath() + "/" + DateTime.getFileName(".png"));
        Bitmap bitmap = getBitmapFromView();

        if(!dir_images.exists())
        {
            if(!dir_images.mkdir())
            {
                return;
            }
        }
        FileTools.storeImage(bitmap, source);

        CarPartImg carPartImg = new CarPartImg(MeasuringActivity.this);

        String Query = "SELECT * FROM " + CarPartImg.TABLE_NAME + " WHERE " + CarPartImg.CAR_PART_ID + "=" + carPart.getId() + " AND " + CarPartImg.REPORT_ID + "=" + report.getId();
        //Log.d("MeasuringActivity", " . Query: \"" + Query + "\"");
        List<CarPartImg> ListCarPartImg = carPartImg.readItemsQuery(Query);
        if(ListCarPartImg.isEmpty())
        {
            carPartImg.setImgUrl(source.getPath());
            carPartImg.setCarPartId(carPart.getId());
            carPartImg.setReportId(report.getId());
            carPartImg.insert();
            //Log.d("MeasuringActivity", " . Insert file.");
        }
        else
        {
            FileTools.DeleteFile(ListCarPartImg.get(0).getImgUrl());
            ListCarPartImg.get(0).setImgUrl(source.getPath());
            ListCarPartImg.get(0).update();
            //Log.d("MeasuringActivity", " . Update file.");
        }
        Handler handler = new Handler(Looper.getMainLooper());
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                ToggleItem.Start(40);
            }
        }, 900 );
    }

    public void SelectPoint(Point point)
    {
        measure = new Measure(MeasuringActivity.this);
        String Query = "SELECT * FROM " + Measure.TABLE_NAME + " WHERE " + Measure.CAR_POINT_ID + "=" + point.Data.getId() + " AND " + Measure.REPORT_ID + "=" + report.getId();
        Log.d(TAG, " . CAR_POINT_ID: " + point.Data.getId() + ", REPORT_ID: " + report.getId());
        measure.readItemQuery(Query);

        point.Action = true;
        PointNum = point.Data.getNum();
        CarPointId = point.Data.getId();

        for(Point PointItem :  ListPoint)
        {
            Measure measure = new Measure(MeasuringActivity.this);
            String MeasureQuery = "SELECT * FROM " + Measure.TABLE_NAME + " WHERE " + Measure.CAR_POINT_ID + "=" + PointItem.Data.getId() + " AND " + Measure.REPORT_ID + "=" + report.getId();
            measure.readItemQuery(MeasureQuery);
            //Log.d(TAG, " . Measure color: " + measure.getColor());
            setPointColor(PointItem, Color.BLACK, Color.parseColor(measure.getColor()));
        }

        if(measure.getId() != 0)
        {
            setPointColor(point, Color.RED, Color.parseColor(measure.getColor()));
            MeasureFill();
        }
        else
        {
            setPointColor(point, Color.RED, Color.WHITE);
            MeasureFillZero();
        }
        //cLayout_Measure.setVisibility(View.VISIBLE);
    }
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if(resultCode == 5)
        {
            Intent intent = new Intent();
            setResult(Activity.RESULT_OK, intent);
            this.finish();
        }
        //Log.d(TAG, " . onActivityResult()");
    }

    public void onClick_pB_Back(View view) {
        CustomAlertDialog dialog = new CustomAlertDialog(MeasuringActivity.this, getString(R.string.Warning), getString(R.string.SaveReport), true, getString(R.string.Save), getString(R.string.Cancel));
        dialog.show();

        dialog.pB_Ok.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                dialog.dismiss();
                finish();
            }
        });
        dialog.pB_Cancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                report.delItem();
                dialog.dismiss();
                finish();
            }
        });

    }

    public void MeasureFill()
    {

        tView_MeasureUnit.setText(Setting.getUnitsOfMeasurementString());

        VectorChildFinder indicator = new VectorChildFinder(this, R.drawable.indicator, view_MeasureIndicator);
        VectorDrawableCompat.VFullPath item = indicator.findPathByName("this");
        item.setFillColor(Color.parseColor(measure.getColor()));
        view_MeasureIndicator.invalidate();

        tView_MeasureDate.setText(measure.getDate());
        tView_MeasureTime.setText(measure.getTime());
        tView_PointNum.setText("#" + PointNum);

        if(Setting.getUnitsOfMeasurementID() == 0)
        {
            tView_MeasureValue.setText("" + (float)(measure.getValue() / 100.0f));
        }
        else
        {
            tView_MeasureValue.setText("" + measure.getValue());
        }

        if((measure.getFlags() & DeviceMeasure.FLAG_AM_FE) == DeviceMeasure.FLAG_AM_FE)
        {
            tView_MeasureBaseMaterial.setText(getResources().getString(R.string.MetalTypeFE));
        }
        else if((measure.getFlags() & DeviceMeasure.FLAG_FQ_NFE) == DeviceMeasure.FLAG_FQ_NFE)
        {
            tView_MeasureBaseMaterial.setText(getResources().getString(R.string.MetalTypeNFE));
        }
        else
        {
            tView_MeasureBaseMaterial.setText("---");
        }


        if((measure.getFlags() & DeviceMeasure.FLAG_PUTTY) == DeviceMeasure.FLAG_PUTTY)
        {
            tView_MeasureExtMaterial.setText(getResources().getString(R.string.MetalTypePUTTY));
            tView_MeasureExtMaterial.setTextColor(Color.RED);
        }
        else if((measure.getFlags() & DeviceMeasure.FLAG_ZN) == DeviceMeasure.FLAG_ZN)
        {
            tView_MeasureExtMaterial.setText(getResources().getString(R.string.MetalTypeZN));
            tView_MeasureExtMaterial.setTextColor(getColor(R.color.textColorPrimary));
        }
        else
        {
            tView_MeasureExtMaterial.setText("---");
            tView_MeasureExtMaterial.setTextColor(getColor(R.color.textColorPrimary));
        }
    }

    Runnable RunNextPoint = new Runnable() {
        public void run() {
            NextPoint();
            handler.removeCallbacks(RunNextPoint);
            handler = null;
        }
    };

    public void NextPoint()
    {

        for (int i = ListPoint.size() - 1; i >= 0; i--)
        {
            Point point = ListPoint.get(i);
            point.Ui.invalidate();
            if (point.Action && (i + 1) < ListPoint.size()) {
                point.Action = false;
                SelectPoint(ListPoint.get(i + 1));
            }
            if (point.Action && (i + 1) >= ListPoint.size())
            {
                SelectItemCarPart(CatPartPosition + 1);
            }
        }
    }

    public void MeasureFillZero()
    {
        tView_MeasureUnit.setText(Setting.getUnitsOfMeasurementString());

        tView_MeasureDate.setText("--.--.----");
        tView_MeasureTime.setText("--:--:--");
        tView_PointNum.setText("#-");
        tView_MeasureValue.setText("----");
        tView_MeasureBaseMaterial.setText("");
        tView_MeasureExtMaterial.setText("");
        tView_MeasureExtMaterial.setTextColor(getColor(R.color.textColorPrimary));

        VectorChildFinder indicator = new VectorChildFinder(this, R.drawable.indicator, view_MeasureIndicator);
        VectorDrawableCompat.VFullPath item = indicator.findPathByName("this");
        //item.setFillColor(Color.WHITE);
        view_MeasureIndicator.invalidate();
    }

    Handler handler;
    public void Measure() {

        if(carPart == null || carPart.getId() == 0 || measure == null)
        {
            new CustomToast(this, getString(R.string.SelectPart), getColor(R.color.textColorPrimary)).show();
            return;
        }

        //if(handler != null)
        //{
            //handler.removeCallbacks(RunNextPoint);
            //handler = null;
            //NextPoint();
        //}

        measure.setCurrentDate();
        measure.setCurrentTime();
        measure.setValue(DeviceMeasure.getValue());
        measure.setFlags(DeviceMeasure.getFlags());

        if((DeviceMeasure.getFlags() & DeviceMeasure.FLAG_PUTTY) == DeviceMeasure.FLAG_PUTTY)
        {
            setActionPointBackground(Color.parseColor("#FF0000"));
            measure.setNote(getString(R.string.MetalTypePUTTY));
            measure.setColor("#FF0000");
        }
        else
        {
            RangeLimits rangeLimits = new RangeLimits(MeasuringActivity.this);
            RangeLimits range = rangeLimits.getRang(DeviceMeasure.getValue());
            if(range != null)
            {
                setActionPointBackground(Color.parseColor(range.getColor()));
                measure.setColor(range.getColor());
                measure.setNote(range.getComment());
            }
            else
            {
                setActionPointBackground(Color.WHITE);
                measure.setColor("#FFFFFF");
                measure.setNote("");
            }
        }

        CreateScreenshot();
        measure.setReportId(report.getId());
        measure.setCarPointId(CarPointId);
        if (measure.getId() != 0) {
            measure.update();
        } else {
            measure.insert();
        }
        MeasureFill();
        if(handler == null) {
            handler = new Handler();
            Thread t = new Thread(new Runnable() {
                public void run() {
                    handler.postDelayed(RunNextPoint, 2000);
                }
            });
            t.start();
        }
    }

    public void on_cLayout_Measure(View view)
    {
        if(measure.getId() == 0)
        {
            return;
        }
        ShowDialogEdit(getString(R.string.Editor));
        alertDialog.show();
        Dialog_pB_Ok.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {

                measure.setNote(Dialog_Note.getText().toString());
                measure.update();
                alertDialog.dismiss();
                for(Point point : ListPoint)
                {
                    if(point.Action)
                    {
                        SelectPoint(point);
                    }
                }
            }
        });
        Dialog_pB_Cancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                alertDialog.dismiss();
            }
        });

        Dialog_pB_Clear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                alertDialog.dismiss();
                measure.delItem();
                measure = new Measure(MeasuringActivity.this);
                //LoadPoints();
                for(Point point : ListPoint)
                {
                    if(point.Action)
                    {
                        SelectPoint(point);
                    }
                }

            }
        });
    }

    AlertDialog alertDialog;
    Button Dialog_pB_Ok;
    Button Dialog_pB_Cancel;
    Button Dialog_pB_Clear;

    EditText Dialog_Note;

    @SuppressLint("ResourceAsColor")
    private void ShowDialogEdit(String title)
    {
        final View DialogLayout = getLayoutInflater().inflate(R.layout.measure_edit_dialog, null);

        Dialog_pB_Ok = DialogLayout.findViewById(R.id.pB_Ok);
        Dialog_pB_Cancel = DialogLayout.findViewById(R.id.pB_Cancel);
        Dialog_pB_Clear = DialogLayout.findViewById(R.id.pB_Clear);

        ImageView view_Indicator = DialogLayout.findViewById(R.id.view_MinIndicator);

        TextView tView_Value = DialogLayout.findViewById(R.id.tView_Value);
        tView_Value.setText("" + measure.getValue());

        TextView tView_Unit = DialogLayout.findViewById(R.id.tView_Unit);

        tView_Unit.setText(Setting.getUnitsOfMeasurementString());

        TextView tView_Time = DialogLayout.findViewById(R.id.tView_DateTime);
        tView_Time.setText(measure.getTime());

        TextView tView_Date = DialogLayout.findViewById(R.id.tView_DateTime);
        tView_Date.setText(measure.getDate());

        TextView tView_BaseMaterial = DialogLayout.findViewById(R.id.tView_BaseMaterial);
        if((measure.getFlags() & DeviceMeasure.FLAG_AM_FE) == DeviceMeasure.FLAG_AM_FE)
        {
            tView_BaseMaterial.setText(getResources().getString(R.string.MetalTypeFE));
        }
        else if((measure.getFlags() & DeviceMeasure.FLAG_FQ_NFE) == DeviceMeasure.FLAG_FQ_NFE)
        {
            tView_BaseMaterial.setText(getResources().getString(R.string.MetalTypeNFE));
        }

        TextView tView_ExtMaterial = DialogLayout.findViewById(R.id.tView_ExtMaterial);
        if((measure.getFlags() & DeviceMeasure.FLAG_PUTTY) == DeviceMeasure.FLAG_PUTTY)
        {

            tView_ExtMaterial.setText(getResources().getString(R.string.MetalTypePUTTY));
            tView_ExtMaterial.setTextColor(Color.RED);
        }
        else if((measure.getFlags() & DeviceMeasure.FLAG_ZN) == DeviceMeasure.FLAG_ZN)
        {
            tView_ExtMaterial.setText(getResources().getString(R.string.MetalTypeZN));
            tView_ExtMaterial.setTextColor(R.color.textColorPrimary);
        }
        else
        {
            tView_ExtMaterial.setText("---");
        }

        Dialog_Note = DialogLayout.findViewById(R.id.eText_Note);
        Dialog_Note.setText(measure.getNote());

        final AlertDialog.Builder builder = new AlertDialog.Builder(MeasuringActivity.this,R.style.CustomAlertDialog);
        builder.setView(DialogLayout);
        alertDialog = builder.create();
        alertDialog.setCanceledOnTouchOutside(false);
    }

    public void onClick_pB_Next(View view) {
        if(DeviceInfo.getNameResId() != 0)
        {
            report.setNameDevice(getString(DeviceInfo.getNameResId()));
            report.update();
        }

        Intent intent = new Intent(MeasuringActivity.this, ReportActivity.class);
        intent.putExtra("report_id", report.getId());
        startActivityForResult(intent, 1);
    }

    static MeasuringActivity.onConnected mConnectedListener;

    public void onClick_pB_Connect(View view) {
        mConnectedListener.onEvent(MeasuringActivity.this);
    }

    public static interface onConnected {
        void onEvent(Context context);
    }
    public static void setConnectedEventListener(MeasuringActivity.onConnected eventListener) {
        mConnectedListener = eventListener;
    }
}