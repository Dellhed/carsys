package ru.carsys.dpm_555;

import static androidx.core.text.HtmlCompat.fromHtml;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ScaleDrawable;
import android.graphics.drawable.VectorDrawable;
import android.graphics.pdf.PdfDocument;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.provider.Settings;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.FileProvider;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.devs.vectorchildfinder.VectorChildFinder;
import com.devs.vectorchildfinder.VectorDrawableCompat;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ExecutionException;

import ru.carsys.dpm_555.DataBase.Brand;
import ru.carsys.dpm_555.DataBase.CarBody;
import ru.carsys.dpm_555.DataBase.CarPart;
import ru.carsys.dpm_555.DataBase.CarPartImg;
import ru.carsys.dpm_555.DataBase.CarPoint;
import ru.carsys.dpm_555.DataBase.Company;
import ru.carsys.dpm_555.DataBase.Expert;
import ru.carsys.dpm_555.DataBase.Measure;
import ru.carsys.dpm_555.DataBase.Model;
import ru.carsys.dpm_555.DataBase.Report;
import ru.carsys.dpm_555.DataBase.Setting;
import ru.carsys.dpm_555.DataBase.SqlIte;
import ru.carsys.dpm_555.ui.Ble;
import ru.carsys.dpm_555.ui.CompanyListAdapter;
import ru.carsys.dpm_555.ui.CustomAlertDialog;
import ru.carsys.dpm_555.ui.CustomToast;
import ru.carsys.dpm_555.ui.DateTime;
import ru.carsys.dpm_555.ui.ExpertListAdapter;
import ru.carsys.dpm_555.ui.ImageTools;
import ru.carsys.dpm_555.ui.MeasureStruct;
import ru.carsys.dpm_555.ui.ReportStruct;
import ru.carsys.dpm_555.ui.WaitDialog;

public class ReportActivity extends AppCompatActivity {

    String TAG = "ReportActivity";
    EditText eText_ReportName;
    TextView tView_DateTime;
    TextView tView_ModelName;
    EditText eText_Color;
    EditText eText_Mileage;
    EditText eText_Plate;
    EditText eText_VIN;
    EditText eText_Year;
    EditText eText_Phone;
    EditText eText_Name;
    EditText eText_Comment;
    TextView tView_DeviseSN;
    TextView tView_DeviceName;

    TextView eText_CompanyName;

    TextView eText_ExpertName;

    ScrollView sView_Root;

    Report report;

    CarBody carBody;

    Company company;

    Expert expert;

    int PageNum = 1;

    public String file_path;

    @SuppressLint({"SetTextI18n", "ClickableViewAccessibility"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_report);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Bundle arguments = getIntent().getExtras();
        int ReportId = Integer.parseInt(arguments.get("report_id").toString());

        sView_Root = findViewById(R.id.sView_Root);

        tView_DateTime = findViewById(R.id.tView_DateTime);
        eText_ReportName = findViewById(R.id.eText_ReportName);
        tView_ModelName = findViewById(R.id.tView_ModelName);
        eText_Color = findViewById(R.id.eText_Color);
        eText_Mileage = findViewById(R.id.eText_Mileage);
        eText_Plate = findViewById(R.id.eText_Plate);
        eText_Year = findViewById(R.id.eText_Year);
        eText_Phone = findViewById(R.id.eText_Phone);
        eText_Name = findViewById(R.id.eText_Name);
        eText_VIN = findViewById(R.id.eText_VIN);
        eText_Comment = findViewById(R.id.eText_Comment);
        tView_DeviseSN = findViewById(R.id.tView_DeviseSN);
        tView_DeviceName = findViewById(R.id.tView_DeviceName);

        eText_CompanyName = findViewById(R.id.eText_CompanyName);

        eText_ExpertName = findViewById(R.id.eText_ExpertName);

        report = new Report(ReportActivity.this);
        report.readItem(ReportId);
        //Log.d(TAG, " report id: \"" + ReportId + "\", Model name: \"" + report.getModelName() + "\", Brand name: \"" + report.getBrandName() + "\"");

        carBody = new CarBody(ReportActivity.this);
        carBody.readItem(report.getCarBodyId());

        tView_DateTime.setText(DateTime.RawToString(report.getDateTime()));

        eText_ReportName.setText(report.getName());


        tView_ModelName.setText(report.getBrandName() + " " + report.getModelName());
        eText_Color.setText(report.getColor());
        if(report.getMileage() != 0)
        {
            eText_Mileage.setText("" + report.getMileage());
        }

        eText_Plate.setText(report.getPlate());
        eText_Year.setText(report.getYear());
        eText_Phone.setText(report.getOwnerPhone());
        eText_Name.setText(report.getOwnerName());
        eText_VIN.setText(report.getVin());

        company = new Company(ReportActivity.this);
        company.readItem(report.getCompanyId());
        eText_CompanyName.setText(company.getName());

        expert = new Expert(ReportActivity.this);
        expert.readItem(report.getExpertId());
        eText_ExpertName.setText(expert.getName());

        eText_Comment.setText(report.getComment());
        tView_DeviseSN.setText(report.getSnDevice());
        tView_DeviceName.setText(report.getNameDevice());
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data)
    {
        super.onActivityResult(requestCode, resultCode, data);
        if(requestCode == 100)
        {
            if(DebugActivity.DEBUG)
            {
                Log.d(TAG, " . onActivityResult 100: \"" + file_path + "\"");
            }
        }
        else if(requestCode == 101)
        {
            if(DebugActivity.DEBUG)
            {
                Log.d(TAG, " . onActivityResult 101: \"" + file_path + "\"");
            }
        }
        FileTools.DeleteFile(file_path);
    }

    public void onClick_pB_Back(View view) {
        ReportUpdate();
        Intent data = new Intent();
        setResult(Activity.RESULT_OK, data);
        this.finish();
    }

    String Query;
    public void onClick_actionButton_Del(View view) {
        CarPartImg parPartImg = new CarPartImg(ReportActivity.this);
        Query = "SELECT * FROM " + CarPartImg.TABLE_NAME + " WHERE " + CarPartImg.REPORT_ID + "=" + report.getId();
        List<CarPartImg> ListCarPartImg = parPartImg.readItemsQuery(Query);
        for (CarPartImg ItemCarPartImg : ListCarPartImg)
        {
            FileTools.DeleteFile(ItemCarPartImg.getImgUrl());
            if(ItemCarPartImg.delItem())
            {
                new CustomToast(ReportActivity.this, getString(R.string.Removed), Color.GREEN).show();
            }
            else
            {
                new CustomToast(ReportActivity.this, getString(R.string.Error), Color.RED).show();
                return;
            }
        }

        Measure measure = new Measure(ReportActivity.this);
        Query = "SELECT * FROM " + Measure.TABLE_NAME + " WHERE " + Measure.REPORT_ID + "=" + report.getId();
        List<Measure> ListMeasure = measure.readItemsQuery(Query);
        for(Measure ItemMeasure : ListMeasure)
        {
            ItemMeasure.delItem();
        }
        if(report.delItem())
        {
            new CustomToast(ReportActivity.this, getString(R.string.Removed), Color.GREEN).show();
        }
        else
        {
            new CustomToast(ReportActivity.this, getString(R.string.Error), Color.RED).show();
            return;
        }

        Intent data = new Intent();
        setResult(5, data);
        this.finish();
    }

    public void ReportUpdate()
    {
        report.setName(eText_ReportName.getText().toString());
        report.setColor(eText_Color.getText().toString());
        if(!eText_Mileage.getText().toString().equals(""))
        {
            report.setMileage(Integer.parseInt(eText_Mileage.getText().toString()));
        }

        report.setPlate(eText_Plate.getText().toString());
        report.setYear(eText_Year.getText().toString());
        report.setOwnerPhone(eText_Phone.getText().toString());
        report.setOwnerName(eText_Name.getText().toString());
        report.setVin(eText_VIN.getText().toString());
        report.setComment(eText_Comment.getText().toString());
        report.update();
        //Log.d(TAG, " report: " + report.getModelName() + " " + report.getBrandName());
    }

    public void onClick_actionButton_PDF(View view) {
        ReportUpdate();
        CreatePdfTask createPdfTask = new CreatePdfTask();
        createPdfTask.execute(ReportActivity.this.getApplicationContext());
    }


    private void createTxtFile()
    {
        ReportUpdate();

        CreateTxtTask createTxtTask = new CreateTxtTask();
        createTxtTask.execute(ReportActivity.this.getApplicationContext());
    }

    public void onClick_actionButton_TXT(View view) {
        ReportUpdate();
        createTxtFile();
    }

    public void on_pB_Close(View view) {
        ReportUpdate();
        Intent intent = new Intent(this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        startActivity(intent);
        finish(); // Опционально
    }

    @SuppressLint("StaticFieldLeak")
    public class CreateTxtTask extends AsyncTask<Context, Void, String> {
        private Context context;
        private String Query;

        private String Parser(String Str)
        {
            Str = Str.replace('\\', '_');
            Str = Str.replace('/', '_');
            Str = Str.replace('*', '_');
            Str = Str.replace(':', '_');
            Str = Str.replace('@', '_');
            Str = Str.replace('\"', '_');
            Str = Str.replace('\'', '_');
            Str = Str.replace('%', '_');
            Str = Str.replace('$', '_');
            Str = Str.replace('~', '_');
            return Str;
        }
        @Override
        protected String doInBackground(Context... pContext) {

            context = pContext[0];

            Configuration configuration = new Configuration();
            Locale locale = new Locale(Setting.getLanguage());
            configuration.setLocale(locale);
            context = createConfigurationContext(configuration);

            File file = new File(getFilesDir().getAbsolutePath(), "/" + Parser(report.getName())+ " " + DateTime.getName(report.getDateTime())  + ".txt");
            if(DebugActivity.DEBUG) {
                Log.d(TAG, " . Path: " + file.getPath());
            }

            StringBuilder text = new StringBuilder(getString(R.string.Report) + "\n");
            text.append(getString(R.string.Company)).append(":\t").append(company.getName()).append(".\n\n");
            text.append(getString(R.string.CarData)).append("\n");
            text.append(getString(R.string.Brand)).append(":\t").append(report.getBrandName()).append("\n");
            text.append(getString(R.string.Model)).append(":\t").append(report.getModelName()).append("\n");
            text.append(getString(R.string.TypeCarBody)).append(":\t").append(carBody.getNameResString()).append("\n");
            text.append(getString(R.string.Color)).append(":\t").append(report.getColor()).append("\n");
            text.append(getString(R.string.Year)).append(":\t").append(report.getYear()).append("\n");
            text.append(getString(R.string.Mileage)).append(":\t").append(report.getMileage()).append("\n");
            text.append(getString(R.string.Number)).append(":\t").append(report.getPlate()).append("\n");
            text.append("VIN:\t").append(report.getVin()).append("\n\n");
            text.append(getString(R.string.OwnerInformation)).append("\n");
            text.append(getString(R.string.Number)).append(":\t").append(report.getOwnerPhone()).append("\n");
            text.append(getString(R.string.Name)).append(":\t").append(report.getOwnerName()).append("\n\n");
            text.append(getString(R.string.DetailedMeasurements)).append("\n");

            List<MeasureStruct> ListMeasureStruct = new ArrayList<>();
            Query = "SELECT * FROM " + CarPart.TABLE_NAME + " WHERE " + CarPart.CAR_BODY_ID + "=" + carBody.getId();

            CarPart carPart = new CarPart(context);
            List<CarPart> ListCarPart = carPart.readItemsQuery(Query);
            for(CarPart CarPartItem : ListCarPart)
            {
                CarPoint carPoint = new CarPoint(context);
                Query = "SELECT * FROM " + CarPoint.TABLE_NAME + " WHERE " + CarPoint.CAR_PART_ID + "=" + CarPartItem.getId() + " ORDER BY " + CarPoint.NUM;
                List<CarPoint> ListCarPoint = carPoint.readItemsQuery(Query);

                MeasureStruct measureStruct =  new MeasureStruct(CarPartItem.getNameResString(), "");;

                for(CarPoint CarPointItem : ListCarPoint)
                {
                    Query = "SELECT * FROM " + Measure.TABLE_NAME + " WHERE " + Measure.CAR_POINT_ID + "=" + CarPointItem.getId() + " AND " + Measure.REPORT_ID + "=" + report.getId();
                    Measure measure = new Measure(context);
                    List<Measure> ListMeasure = measure.readItemsQuery(Query);
                    if(!ListMeasure.isEmpty()) {
                        for (Measure MeasureItem : ListMeasure) {
                            MeasureItem.setPointNum(CarPointItem.getNum());
                            measureStruct.ListMeasure.add(MeasureItem);
                            //Log.d(TAG, " Point num: \"" + CarPointItem.getNum() + "\", value: \"" + MeasureItem.getValue() + "\"");
                        }
                    }
                }
                ListMeasureStruct.add(measureStruct);
            }

            for(MeasureStruct measure: ListMeasureStruct)
            {
                if(!measure.ListMeasure.isEmpty())
                {
                    text.append(measure.PartName).append("\n");
                    text.append("#\t");
                    text.append(getString(R.string.Thickness));
                    text.append(" ");
                    text.append("(");
                    text.append(getString(R.string.UnitMKM));
                    text.append(")");
                    text.append("\t");
                    text.append(getString(R.string.SubstrateMetalType));
                    text.append("\t");
                    text.append(getString(R.string.Notes));
                    text.append("\n");


                    for(Measure MeasureItem : measure.ListMeasure) {

                        text.append(MeasureItem.getPointNum());
                        text.append("\t");

                        text.append(MeasureItem.getValue());
                        text.append("\t");

                        if((MeasureItem.getFlags() & DeviceMeasure.FLAG_AM_FE) == DeviceMeasure.FLAG_AM_FE)
                        {
                            text.append(getString(R.string.FE));
                            text.append(" ");
                        }
                        else
                        {
                            text.append(getString(R.string.NFE));
                            text.append(" ");
                        }

                        if((MeasureItem.getFlags() & DeviceMeasure.FLAG_PUTTY) == DeviceMeasure.FLAG_PUTTY)
                        {
                            text.append(getString(R.string.MetalTypePUTTY));
                        }
                        else if((MeasureItem.getFlags() & DeviceMeasure.FLAG_ZN) == DeviceMeasure.FLAG_ZN)
                        {
                            text.append(getString(R.string.MetalTypeZN));
                        }
                        text.append("\t");
                        text.append(MeasureItem.getNote());
                        text.append("\n");
                    }
                    text.append("\n");
                }

            }
            text.append("\n");
            text.append(getString(R.string.Notes)).append("\n");
            text.append(report.getComment());
            text.append("\n\n");
            text.append(getString(R.string.ReportCreated)).append(" ").append(DateTime.RawToStringDate(report.getDateTime())).append("\n\n");

            text.append(getString(R.string.FIO)).append(":\t").append(expert.getName()).append("\n");
            text.append(getString(R.string.Position)).append(":\t").append(expert.getPosition()).append("\n");

            text.append(getString(R.string.DeviceName)).append(":\t").append(report.getNameDevice()).append("\n");
            text.append(getString(R.string.SerialNumber)).append(":\t").append(report.getSnDevice()).append("\n");

            FileTools.storeText(text.toString(), file);
            return file.getPath();
        }

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            WaitDialog.Start(ReportActivity.this, getString(R.string.CreatingReport));
        }

        @Override
        protected void onPostExecute(String result) {
            WaitDialog.Stop();


            file_path = result;
            Intent intent = new Intent(ReportActivity.this, TextViewActivity.class);
            intent.putExtra("url_txt", Uri.parse(result));
            startActivityForResult(intent, 100);
        }
    }

    @SuppressLint("StaticFieldLeak")
    public class CreatePdfTask extends AsyncTask<Context, Void, String> {
        private Context context;
        private int PageNum = 1;
        private String Query;

        private float ReSize(int size)
        {
            return size * 1.46f;
        }

        private String Parser(String Str)
        {
            Str = Str.replace('\\', '_');
            Str = Str.replace('/', '_');
            Str = Str.replace('*', '_');
            Str = Str.replace(':', '_');
            Str = Str.replace('@', '_');
            Str = Str.replace('\"', '_');
            Str = Str.replace('\'', '_');
            Str = Str.replace('%', '_');
            Str = Str.replace('$', '_');
            Str = Str.replace('~', '_');
            return Str;
        }

        private Typeface SetFont(int weight)
        {
            Typeface typefaceA = Typeface.DEFAULT;
            return Typeface.create(typefaceA, weight, false);
        }

        private void DrawNumPage(Canvas canvas, int x)
        {
            Paint paint = new Paint();
            paint.setTypeface(SetFont(400));
            paint.setColor(Color.BLACK);
            paint.setTextSize(28.0f);
            paint.setTextAlign(Paint.Align.CENTER);
            canvas.drawText(context.getString(R.string.Page) + " " + PageNum, x, 1720, paint);
        }

        @Override
        protected String doInBackground(Context... pContext) {

            context = pContext[0];

            Setting.setLocale(ReportActivity.this, Setting.getLanguage());
            Configuration configuration = new Configuration();
            Locale locale = new Locale(Setting.getLanguage());
            configuration.setLocale(locale);
            context = createConfigurationContext(configuration);

            List<MeasureStruct> ListMeasureStruct = new ArrayList<>();
            Query = "SELECT * FROM " + CarPart.TABLE_NAME + " WHERE " + CarPart.CAR_BODY_ID + "=" + carBody.getId();

            CarPart carPart = new CarPart(context);
            List<CarPart> ListCarPart = carPart.readItemsQuery(Query);

            for(CarPart CarPartItem : ListCarPart)
            {
                CarPoint carPoint = new CarPoint(context);
                Query = "SELECT * FROM " + CarPoint.TABLE_NAME + " WHERE " + CarPoint.CAR_PART_ID + "=" + CarPartItem.getId() + " ORDER BY " + CarPoint.NUM;
                List<CarPoint> ListCarPoint = carPoint.readItemsQuery(Query);

                CarPartImg carPartImg = new CarPartImg(context);
                String QueryImg = "SELECT * FROM " + CarPartImg.TABLE_NAME + " WHERE " + CarPartImg.CAR_PART_ID + "=" + CarPartItem.getId() + " AND " + CarPartImg.REPORT_ID + "=" + report.getId();
                List<CarPartImg> ListCarPartImg = carPartImg.readItemsQuery(QueryImg);
                MeasureStruct measureStruct;
                if(ListCarPartImg.isEmpty())
                {
                    measureStruct = new MeasureStruct(CarPartItem.getNameResString(), "");
                }
                else
                {
                    measureStruct = new MeasureStruct(CarPartItem.getNameResString(), ListCarPartImg.get(0).getImgUrl());
                }
                for(CarPoint CarPointItem : ListCarPoint)
                {
                    Query = "SELECT * FROM " + Measure.TABLE_NAME + " WHERE " + Measure.CAR_POINT_ID + "=" + CarPointItem.getId() + " AND " + Measure.REPORT_ID + "=" + report.getId();
                    Measure measure = new Measure(context);
                    List<Measure> ListMeasure = measure.readItemsQuery(Query);
                    if(!ListMeasure.isEmpty()) {
                        for (Measure MeasureItem : ListMeasure) {
                            MeasureItem.setPointNum(CarPointItem.getNum());
                            measureStruct.ListMeasure.add(MeasureItem);
                            //Log.d(TAG, " Point num: \"" + CarPointItem.getNum() + "\", value: \"" + MeasureItem.getValue() + "\"");
                        }
                    }
                }
                ListMeasureStruct.add(measureStruct);
            }

            ReportStruct reportStruct = new ReportStruct();
            reportStruct.context = context;
            reportStruct.report = report;
            reportStruct.company = company;
            reportStruct.expert = expert;
            reportStruct.carBody = carBody;
            reportStruct.ListMeasure = ListMeasureStruct;

            Paint paint = new Paint();
            Paint titlePaint = new Paint();

            Paint PaintStroke = new Paint();
            PaintStroke.setColor(Color.BLACK);
            PaintStroke.setStyle(Paint.Style.STROKE);
            PaintStroke.setStrokeWidth(1);

            Paint PaintText = new Paint();

            PdfDocument pdfDocument = new PdfDocument();
            PdfDocument.PageInfo pageInfo = new PdfDocument.PageInfo.Builder(1240, 1754, PageNum).create();
            PdfDocument.Page page = pdfDocument.startPage(pageInfo);
            int PageNumPosition = (int)(pageInfo.getPageWidth() / 2.0f);
            Canvas canvas = page.getCanvas();

            DrawNumPage(canvas, PageNumPosition);
            //Log.i(TAG, " . LogoUrl: \"" + reportStruct.company.getLogoUrl() + "\"");

            if(Objects.equals(reportStruct.company.getLogoUrl(), ""))
            {
                File dir_images = new File(getFilesDir().getAbsolutePath() + "/images");
                File source = new File(dir_images.getAbsolutePath() + "/" + "carsys_report.png");
                Bitmap bitmap = ImageTools.getBitmap(context,R.drawable.carsys_report);

                if(!dir_images.exists())
                {
                    dir_images.mkdir();
                }
                FileTools.storeImage(bitmap, source);
                reportStruct.company.setLogoUrl(source.getPath());
            }
            Bitmap CompanyLogoBitmap = ImageTools.scaleBitmap(BitmapFactory.decodeFile(reportStruct.company.getLogoUrl()), 300);
            canvas.drawBitmap(CompanyLogoBitmap, 77, 70, paint);
            int PositionEnd = 70 + CompanyLogoBitmap.getHeight();



            //Bitmap CarBodyFull = ImageTools.scaleBitmap(ImageTools.getBitmap(context, reportStruct.carBody.getImageResId()), 300);
            //Rect CarBodyFullRect = new Rect(741,246,741 + 400,246 + CarBodyFull.getHeight());
            //canvas.drawBitmap(CarBodyFull, null, CarBodyFullRect, paint);

            Bitmap CarBodyFull = ImageTools.getBitmap(context, reportStruct.carBody.getImagePreResId());
            float RkCarBodyFull = (float) CarBodyFull.getHeight() / (float) CarBodyFull.getWidth();
            int CarBodyFullWidth = (int)(550.0f * RkCarBodyFull);
            Rect CarBodyFullRect = new Rect(600,246,600 + 550,246 + CarBodyFullWidth);
            canvas.drawBitmap(CarBodyFull, null, CarBodyFullRect, paint);

            titlePaint.setColor(Color.BLACK);
            titlePaint.setTextSize(48.0f);
            titlePaint.setTextAlign(Paint.Align.CENTER);
            canvas.drawText(context.getResources().getString(R.string.Report), pageInfo.getPageWidth() / 2.0f, ReSize(95), titlePaint);

            paint.setTypeface(SetFont(600));
            paint.setColor(Color.BLACK);
            paint.setTextSize(36.0f);
            paint.setTextAlign(Paint.Align.LEFT);
            canvas.drawText(reportStruct.company.getName(), 75, PositionEnd + 65, paint);

            paint.setTypeface(SetFont(600));
            paint.setColor(Color.BLACK);
            paint.setTextSize(32.0f);
            paint.setTextAlign(Paint.Align.LEFT);
            canvas.drawText(context.getResources().getString(R.string.CarData) + ":", 75, PositionEnd + 121, paint);

            paint.setTypeface(SetFont(400));
            paint.setColor(Color.BLACK);
            paint.setTextSize(32.0f);
            paint.setTextAlign(Paint.Align.LEFT);
            canvas.drawText(context.getResources().getString(R.string.Brand) + ": " + reportStruct.report.getBrandName(), 75, PositionEnd + 169, paint);

            paint.setTypeface(SetFont(400));
            paint.setColor(Color.BLACK);
            paint.setTextSize(32.0f);
            paint.setTextAlign(Paint.Align.LEFT);
            canvas.drawText(context.getResources().getString(R.string.Model) + ": " + reportStruct.report.getModelName(), 75, PositionEnd + 214, paint);

            paint.setTypeface(SetFont(400));
            paint.setColor(Color.BLACK);
            paint.setTextSize(32.0f);
            paint.setTextAlign(Paint.Align.LEFT);
            canvas.drawText(context.getResources().getString(R.string.TypeCarBody) + ": " + reportStruct.carBody.getNameResString(), 75, PositionEnd + 259, paint); // +45

            paint.setTypeface(SetFont(400));
            paint.setColor(Color.BLACK);
            paint.setTextSize(32.0f);
            paint.setTextAlign(Paint.Align.LEFT);
            canvas.drawText(context.getResources().getString(R.string.Color) + ": " + reportStruct.report.getColor(), 75, PositionEnd + 304, paint); // +45

            paint.setTypeface(SetFont(400));
            paint.setColor(Color.BLACK);
            paint.setTextSize(32.0f);
            paint.setTextAlign(Paint.Align.LEFT);
            canvas.drawText(context.getResources().getString(R.string.Year) + ": " + reportStruct.report.getYear(), 75, PositionEnd + 349, paint); // +45

            paint.setTypeface(SetFont(400));
            paint.setColor(Color.BLACK);
            paint.setTextSize(32.0f);
            paint.setTextAlign(Paint.Align.LEFT);
            canvas.drawText(context.getResources().getString(R.string.Mileage) + ": " + reportStruct.report.getMileage(), 75, PositionEnd + 394, paint); // +45

            paint.setTypeface(SetFont(400));
            paint.setColor(Color.BLACK);
            paint.setTextSize(32.0f);
            paint.setTextAlign(Paint.Align.LEFT);
            canvas.drawText(context.getResources().getString(R.string.Number) + ": " + reportStruct.report.getPlate(), 75, PositionEnd + 439, paint); // +45

            paint.setTypeface(SetFont(400));
            paint.setColor(Color.BLACK);
            paint.setTextSize(32.0f);
            paint.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("VIN: " + reportStruct.report.getVin(), 75, PositionEnd + 484, paint); // +45

            paint.setTypeface(SetFont(600));
            paint.setColor(Color.BLACK);
            paint.setTextSize(32.0f);
            paint.setTextAlign(Paint.Align.LEFT);
            canvas.drawText(context.getResources().getString(R.string.OwnerInformation) + ":", 75, PositionEnd + 529, paint);

            paint.setTypeface(SetFont(400));
            paint.setColor(Color.BLACK);
            paint.setTextSize(32.0f);
            paint.setTextAlign(Paint.Align.LEFT);
            canvas.drawText(context.getResources().getString(R.string.Phone) + ": "  + reportStruct.report.getOwnerPhone(), 75, PositionEnd + 574, paint); // +50

            paint.setTypeface(SetFont(400));
            paint.setColor(Color.BLACK);
            paint.setTextSize(32.0f);
            paint.setTextAlign(Paint.Align.LEFT);
            canvas.drawText(context.getResources().getString(R.string.Name) + ": "  + reportStruct.report.getOwnerName(), 75, PositionEnd + 619, paint); // +45

            paint.setTypeface(SetFont(600));
            paint.setColor(Color.BLACK);
            paint.setTextSize(32.0f);
            paint.setTextAlign(Paint.Align.LEFT);
            canvas.drawText(context.getResources().getString(R.string.DetailedMeasurements), 75, PositionEnd + 664, paint);

            PositionEnd += 744;
            for(MeasureStruct measure: reportStruct.ListMeasure)
            {
                if(!measure.ListMeasure.isEmpty())
                {
                    if((PositionEnd + 515) > 1694)
                    {
                        pdfDocument.finishPage(page);
                        pageInfo = new PdfDocument.PageInfo.Builder(1240, 1754, PageNum++).create();
                        page = pdfDocument.startPage(pageInfo);
                        canvas = page.getCanvas();
                        DrawNumPage(canvas, PageNumPosition);
                        PositionEnd = 130;
                    }
                    Paint PaintFillRect = new Paint();
                    PaintFillRect.setColor(0xFFEEEEEE);
                    canvas.drawRect(70, PositionEnd - 40, 1240 - 70, PositionEnd + 20, PaintFillRect);

                    PaintText.setTypeface(SetFont(500));
                    PaintText.setColor(Color.BLACK);
                    PaintText.setTextSize(30.0f);
                    PaintText.setTextAlign(Paint.Align.CENTER);
                    canvas.drawText(measure.PartName, 1240 / 2.0f, PositionEnd, PaintText);

                    PositionEnd += 30;
                    Bitmap CarBodyBitmap = BitmapFactory.decodeFile(measure.PartImg);
                    float RkCarBody = (float) CarBodyBitmap.getHeight() / (float) CarBodyBitmap.getWidth();
                    int CarBodyWidth = (int)(300.0f * RkCarBody);
                    int CarBodyX = (1240 - 300) / 2;
                    Rect CarBodyRect = new Rect(CarBodyX,PositionEnd,CarBodyX + 300,PositionEnd + CarBodyWidth);
                    canvas.drawBitmap(CarBodyBitmap, null, CarBodyRect, paint);

                    PositionEnd += CarBodyWidth + 10;

                    PaintText.setTypeface(SetFont(400));
                    PaintText.setColor(Color.BLACK);
                    PaintText.setTextSize(26.0f);
                    PaintText.setTextAlign(Paint.Align.CENTER);


                    canvas.drawRect(70, PositionEnd, 1240 - 70, PositionEnd + 65, PaintStroke);

                    canvas.drawLine(135, PositionEnd, 135, PositionEnd + 65, PaintStroke);
                    canvas.drawLine(311, PositionEnd, 311, PositionEnd + 65, PaintStroke);
                    canvas.drawLine(661, PositionEnd, 661, PositionEnd + 65, PaintStroke);

                    canvas.drawText("#", 102.5f, PositionEnd + 42, PaintText);

                    canvas.drawText(context.getResources().getString(R.string.Thickness), 223, PositionEnd + 27, PaintText);
                    PaintText.setTypeface(SetFont(400));
                    PaintText.setColor(Color.BLACK);
                    PaintText.setTextSize(20.0f);
                    PaintText.setTextAlign(Paint.Align.CENTER);
                    canvas.drawText("(" + context.getResources().getString(R.string.UnitMKM) + ")", 223, PositionEnd + 52, PaintText);

                    PaintText.setTypeface(SetFont(400));
                    PaintText.setColor(Color.BLACK);
                    PaintText.setTextSize(26.0f);
                    PaintText.setTextAlign(Paint.Align.CENTER);
                    canvas.drawText(context.getResources().getString(R.string.SubstrateMetalType), 496, PositionEnd + 42, PaintText);

                    canvas.drawText(context.getResources().getString(R.string.Notes), 915.5f, PositionEnd + 42, PaintText);

                    PositionEnd += 65;

                    for(Measure MeasureItem : measure.ListMeasure) {
                        if((PositionEnd + 50) > 1694)
                        {
                            pdfDocument.finishPage(page);
                            pageInfo = new PdfDocument.PageInfo.Builder(1240, 1754, PageNum++).create();
                            page = pdfDocument.startPage(pageInfo);
                            canvas = page.getCanvas();
                            DrawNumPage(canvas, PageNumPosition);
                            PositionEnd = 70;
                            canvas.drawRect(70, PositionEnd, 1240 - 70, PositionEnd + 65, PaintStroke);

                            canvas.drawLine(135, PositionEnd, 135, PositionEnd + 65, PaintStroke);
                            canvas.drawLine(311, PositionEnd, 311, PositionEnd + 65, PaintStroke);
                            canvas.drawLine(661, PositionEnd, 661, PositionEnd + 65, PaintStroke);

                            PaintText.setTypeface(SetFont(400));
                            PaintText.setColor(Color.BLACK);
                            PaintText.setTextSize(26.0f);
                            PaintText.setTextAlign(Paint.Align.CENTER);

                            canvas.drawText("#", 102.5f, PositionEnd + 42, PaintText);

                            canvas.drawText(context.getString(R.string.Thickness), 223, PositionEnd + 27, PaintText);
                            PaintText.setTypeface(SetFont(400));
                            PaintText.setColor(Color.BLACK);
                            PaintText.setTextSize(20.0f);
                            PaintText.setTextAlign(Paint.Align.CENTER);
                            canvas.drawText("(" + context.getString(R.string.UnitMKM) + ")", 223, PositionEnd + 52, PaintText);

                            PaintText.setTypeface(SetFont(400));
                            PaintText.setColor(Color.BLACK);
                            PaintText.setTextSize(26.0f);
                            PaintText.setTextAlign(Paint.Align.CENTER);
                            canvas.drawText(context.getString(R.string.SubstrateMetalType), 496, PositionEnd + 42, PaintText);

                            canvas.drawText(context.getString(R.string.Notes), 915.5f, PositionEnd + 42, PaintText);

                            PositionEnd += 65;
                        }
                        canvas.drawRect(70, PositionEnd, 1240 - 70, PositionEnd + 50, PaintStroke);
                        canvas.drawLine(135, PositionEnd, 135, PositionEnd + 50, PaintStroke);
                        canvas.drawLine(311, PositionEnd, 311, PositionEnd + 50, PaintStroke);
                        canvas.drawLine(661, PositionEnd, 661, PositionEnd + 50, PaintStroke);

                        PaintText.setTypeface(SetFont(400));
                        PaintText.setColor(Color.BLACK);
                        PaintText.setTextSize(26.0f);
                        PaintText.setTextAlign(Paint.Align.CENTER);
                        canvas.drawText("" + MeasureItem.getPointNum(), 102.5f, PositionEnd + 35, PaintText);

                        ImageView ImageViewIndicator = new ImageView(context);
                        VectorChildFinder indicator = new VectorChildFinder(context, R.drawable.indicator, ImageViewIndicator);
                        VectorDrawableCompat.VFullPath item = indicator.findPathByName("this");
                        item.setFillColor(Color.parseColor(MeasureItem.getColor()));
                        ImageViewIndicator.invalidate();

                        Drawable Indicator = ImageViewIndicator.getDrawable();
                        int StarIndicatorY = PositionEnd + 11;
                        Rect IndicatorRect = new Rect(165, StarIndicatorY, 165 + 28,StarIndicatorY + 28);
                        canvas.drawBitmap(ImageTools.getBitmap(Indicator), null, IndicatorRect, paint);

                        PaintText.setTypeface(SetFont(400));
                        PaintText.setColor(Color.BLACK);
                        PaintText.setTextSize(26.0f);
                        PaintText.setTextAlign(Paint.Align.LEFT);

                        canvas.drawText("" + MeasureItem.getValue(), 215, PositionEnd + 35, PaintText);
                        Bitmap MaterialBase = null;
                        if((MeasureItem.getFlags() & DeviceMeasure.FLAG_AM_FE) == DeviceMeasure.FLAG_AM_FE) {

                            if (Objects.equals(Setting.getLanguage(), "ru")) {
                                MaterialBase = ImageTools.getBitmap(context, R.drawable.fe_ru);
                            } else {
                                MaterialBase = ImageTools.getBitmap(context, R.drawable.fe_en);
                            }
                        }
                        else {
                            if (Objects.equals(Setting.getLanguage(), "ru")) {
                                MaterialBase = ImageTools.getBitmap(context, R.drawable.nfe_ru);
                            } else {
                                MaterialBase = ImageTools.getBitmap(context, R.drawable.nfe_en);
                            }
                        }
                        float KrMaterialBase = (float) MaterialBase.getWidth() / (float) MaterialBase.getHeight();
                        int MaterialBaseWidth = (int)(37.0f * KrMaterialBase);

                        Bitmap MaterialBaseScale = Bitmap.createScaledBitmap(MaterialBase, MaterialBaseWidth, 37,false);
                        canvas.drawBitmap(MaterialBaseScale, 330, PositionEnd + 7, paint);
                        int Left = MaterialBaseWidth + 330;

                        Bitmap MaterialExt = null;
                        if((MeasureItem.getFlags() & DeviceMeasure.FLAG_PUTTY) == DeviceMeasure.FLAG_PUTTY) {
                            if (Objects.equals(Setting.getLanguage(), "ru")) {
                                MaterialExt = ImageTools.getBitmap(context, R.drawable.f_putty_ru);
                            } else {
                                MaterialExt = ImageTools.getBitmap(context, R.drawable.f_putty_en);
                            }

                        }
                        else if((MeasureItem.getFlags() & DeviceMeasure.FLAG_ZN) == DeviceMeasure.FLAG_ZN) {
                            if (Objects.equals(Setting.getLanguage(), "ru")) {
                                MaterialExt = ImageTools.getBitmap(context, R.drawable.zn_ru);
                            } else {
                                MaterialExt = ImageTools.getBitmap(context, R.drawable.zn_en);
                            }
                        }
                        if(MaterialExt != null) {
                            float KrMaterialExt = (float) MaterialExt.getWidth() / (float) MaterialExt.getHeight();
                            int MaterialExtWidth = (int) (37.0f * KrMaterialExt);

                            Bitmap MaterialExtScale = Bitmap.createScaledBitmap(MaterialExt, MaterialExtWidth, 37, false);
                            canvas.drawBitmap(MaterialExtScale, Left + 5, PositionEnd + 7, paint);
                        }

                        canvas.drawText(MeasureItem.getNote(), 671, PositionEnd + 35, PaintText);
                        PositionEnd += 50;
                    }
                    PositionEnd += 100;
                }
            }
            if((PositionEnd + 200) > 1694)
            {
                pdfDocument.finishPage(page);
                pageInfo = new PdfDocument.PageInfo.Builder(1240, 1754, PageNum++).create();
                page = pdfDocument.startPage(pageInfo);
                canvas = page.getCanvas();
                DrawNumPage(canvas, PageNumPosition);
                PositionEnd = 130;
            }
            int Left = 0;
            Bitmap Material = null;
                if(Objects.equals(Setting.getLanguage(), "ru"))
                {
                    Material = ImageTools.getBitmap(context, R.drawable.nfe_ru);
                }
                else
                {
                    Material = ImageTools.getBitmap(context, R.drawable.nfe_en);
                }

            float KrMaterial = (float) Material.getWidth() / (float) Material.getHeight();
            int MaterialWidth = (int)(37.0f * KrMaterial);

            Bitmap MaterialScale = Bitmap.createScaledBitmap(Material, MaterialWidth, 37,false);
            canvas.drawBitmap(MaterialScale, 70, PositionEnd, paint);
            int Top = PositionEnd;
            Left = MaterialScale.getWidth();
            PositionEnd += 50;

            Material = null;
                if(Objects.equals(Setting.getLanguage(), "ru"))
                {
                    Material = ImageTools.getBitmap(context, R.drawable.zn_ru);
                }
                else
                {
                    Material = ImageTools.getBitmap(context, R.drawable.zn_en);
                }
            KrMaterial = (float) Material.getWidth() / (float) Material.getHeight();
            MaterialWidth = (int)(37.0f * KrMaterial);

            MaterialScale = Bitmap.createScaledBitmap(Material, MaterialWidth, 37,false);
            canvas.drawBitmap(MaterialScale, 70, PositionEnd, paint);

            if(Left < MaterialScale.getWidth())
            {
                Left = MaterialScale.getWidth();
            }

            PositionEnd += 50;

            Material = null;
                if(Objects.equals(Setting.getLanguage(), "ru"))
                {
                    Material = ImageTools.getBitmap(context, R.drawable.f_putty_ru);
                }
                else
                {
                    Material = ImageTools.getBitmap(context, R.drawable.f_putty_en);
                }
            KrMaterial = (float) Material.getWidth() / (float) Material.getHeight();
            MaterialWidth = (int)(37.0f * KrMaterial);

            MaterialScale = Bitmap.createScaledBitmap(Material, MaterialWidth, 37,false);
            canvas.drawBitmap(MaterialScale, 70, PositionEnd, paint);

            if(Left < MaterialScale.getWidth())
            {
                Left = MaterialScale.getWidth();
            }

            PositionEnd += 50;

            Material = null;
                if(Objects.equals(Setting.getLanguage(), "ru"))
                {
                    Material = ImageTools.getBitmap(context, R.drawable.fe_ru);
                }
                else
                {
                    Material = ImageTools.getBitmap(context, R.drawable.fe_en);
                }

            KrMaterial = (float) Material.getWidth() / (float) Material.getHeight();
            MaterialWidth = (int)(37.0f * KrMaterial);

            MaterialScale = Bitmap.createScaledBitmap(Material, MaterialWidth, 37,false);
            canvas.drawBitmap(MaterialScale, 70, PositionEnd, paint);

            if(Left < MaterialScale.getWidth())
            {
                Left = MaterialScale.getWidth();
            }

            PaintText.setTypeface(SetFont(400));
            PaintText.setColor(Color.BLACK);
            PaintText.setTextSize(26.0f);
            PaintText.setTextAlign(Paint.Align.LEFT);

            canvas.drawText("- " + context.getString(R.string.SubstrateMadeOfNonFerrousMetal), Left + 85, Top + 27, PaintText);
            Top += 50;
            canvas.drawText("- " + context.getString(R.string.SignOfThePresenceOfGalvanization), Left + 85, Top + 27, PaintText);
            Top += 50;
            canvas.drawText("- " + context.getString(R.string.SignOfThePresenceOfFerromagneticPutty), Left + 85, Top + 27, PaintText);
            Top += 50;
            canvas.drawText("- " + context.getString(R.string.SubstrateMadeOfFerrousMetal), Left + 85, Top + 27, PaintText);

            PositionEnd += 100;

            PaintText.setTypeface(SetFont(600));
            PaintText.setColor(Color.BLACK);
            PaintText.setTextSize(32.0f);
            PaintText.setTextAlign(Paint.Align.LEFT);
            if((PositionEnd + 32) > 1694)
            {
                pdfDocument.finishPage(page);
                pageInfo = new PdfDocument.PageInfo.Builder(1240, 1754, PageNum++).create();
                page = pdfDocument.startPage(pageInfo);
                canvas = page.getCanvas();
                DrawNumPage(canvas, PageNumPosition);
                PositionEnd = 130;
            }
            canvas.drawText(context.getString(R.string.Notes), 70, PositionEnd, PaintText);

            PositionEnd += 40;

            PaintText.setTypeface(SetFont(400));
            PaintText.setColor(Color.BLACK);
            PaintText.setTextSize(30.0f);
            PaintText.setTextAlign(Paint.Align.LEFT);
            String[] array = reportStruct.report.getComment().split(" ");

            StringBuilder Line = new StringBuilder();
            for(int i = 0;i < array.length;i++)
            {

                if((Line.length() + array[i].length()) > 72)
                {
                    if((PositionEnd + 32) > 1694)
                    {
                        pdfDocument.finishPage(page);
                        pageInfo = new PdfDocument.PageInfo.Builder(1240, 1754, PageNum++).create();
                        page = pdfDocument.startPage(pageInfo);
                        canvas = page.getCanvas();
                        DrawNumPage(canvas, PageNumPosition);
                        PositionEnd = 130;
                    }
                    canvas.drawText(Line.toString(), 70, PositionEnd, PaintText);
                    PositionEnd += 32;
                    Line = new StringBuilder();
                }
                Line.append(array[i]).append(" ");
            }
            if((PositionEnd + 32) > 1694)
            {
                pdfDocument.finishPage(page);
                pageInfo = new PdfDocument.PageInfo.Builder(1240, 1754, PageNum++).create();
                page = pdfDocument.startPage(pageInfo);
                canvas = page.getCanvas();
                DrawNumPage(canvas, PageNumPosition);
                PositionEnd = 130;
            }
            canvas.drawText(Line.toString(), 70, PositionEnd, PaintText);
            PositionEnd += 60;

            if((PositionEnd + 170) > 1694)
            {
                pdfDocument.finishPage(page);
                pageInfo = new PdfDocument.PageInfo.Builder(1240, 1754, PageNum++).create();
                page = pdfDocument.startPage(pageInfo);
                canvas = page.getCanvas();
                DrawNumPage(canvas, PageNumPosition);
                PositionEnd = 130;
            }

            PaintText.setTypeface(SetFont(600));
            PaintText.setColor(Color.BLACK);
            PaintText.setTextSize(30.0f);
            PaintText.setTextAlign(Paint.Align.LEFT);

            canvas.drawText(context.getString(R.string.ReportCreated) + " " + DateTime.RawToStringDate(reportStruct.report.getDateTime()) + " " + context.getString(R.string.G) + " " + context.getString(R.string.OnThe) + " " + PageNum + " " + context.getString(R.string.Pages) + ".", 70, PositionEnd, PaintText);

            PositionEnd += 34;

            PaintText.setTypeface(SetFont(400));
            PaintText.setColor(Color.BLACK);
            PaintText.setTextSize(30.0f);
            PaintText.setTextAlign(Paint.Align.LEFT);
            canvas.drawText(context.getString(R.string.FIO) + ":", 70, PositionEnd, PaintText);
            canvas.drawText(reportStruct.expert.getName(), 410, PositionEnd, PaintText);
            PositionEnd += 34;
            canvas.drawText(context.getString(R.string.Position) + ":", 70, PositionEnd, PaintText);
            canvas.drawText(reportStruct.expert.getPosition(), 410, PositionEnd, PaintText);

            PaintStroke.setStrokeWidth(2);
            canvas.drawLine(860, PositionEnd,1160, PositionEnd, PaintStroke);
            PaintText.setTypeface(SetFont(400));
            PaintText.setColor(Color.BLACK);
            PaintText.setTextSize(20.0f);
            PaintText.setTextAlign(Paint.Align.CENTER);
            canvas.drawText(context.getString(R.string.Sign), 1010, PositionEnd + 20, PaintText);

            PositionEnd += 34;
            PaintText.setTypeface(SetFont(400));
            PaintText.setColor(Color.BLACK);
            PaintText.setTextSize(30.0f);
            PaintText.setTextAlign(Paint.Align.LEFT);
            canvas.drawText(context.getString(R.string.DeviceName) + ":", 70, PositionEnd, PaintText);
            canvas.drawText(reportStruct.report.getNameDevice(), 410, PositionEnd, PaintText);
            PositionEnd += 34;
            canvas.drawText(context.getString(R.string.SerialNumber) + ":", 70, PositionEnd, PaintText);
            canvas.drawText(reportStruct.report.getSnDevice(), 410, PositionEnd, PaintText);
            pdfDocument.finishPage(page);


            File file = new File(context.getFilesDir().getAbsolutePath(), "/" + Parser(report.getName())+ " " + DateTime.getName(report.getDateTime())  + ".pdf");

            try {
                pdfDocument.writeTo(new FileOutputStream(file));

            } catch (FileNotFoundException e) {
                if(DebugActivity.DEBUG) {
                    Log.d("Report", " . Error: \"" + e.getMessage() + "\"");
                }
                //throw new RuntimeException(e);
            } catch (IOException e) {
                if(DebugActivity.DEBUG) {
                    Log.d("Report", " . Error: \"" + e.getMessage() + "\"");
                }
                //throw new RuntimeException(e);
            }
            pdfDocument.close();
            if(DebugActivity.DEBUG) {
                Log.d("Report", " . path: \"" + file.getPath() + "\"");
            }
            return file.getPath();
        }


        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            WaitDialog.Start(ReportActivity.this, getString(R.string.CreatingReport));
        }

        @Override
        protected void onPostExecute(String result) {
            WaitDialog.Stop();
            Intent intent = new Intent(ReportActivity.this, ViewReportActivity.class);
            file_path = result;
            intent.putExtra("url_pdf", Uri.parse(result));
            startActivityForResult(intent, 101);
            //startActivity(intent);
        }

    }

    static onConnected mConnectedListener;
    public static interface onConnected {
        void onEvent(Context context);
    }
    public static void setConnectedEventListener(onConnected eventListener) {
        mConnectedListener = eventListener;
    }
}