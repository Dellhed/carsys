package ru.carsys.dpm_555.DataBase;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.net.Uri;
import android.os.AsyncTask;

import DBSetup.DBAssetHelper;
import cn.wch.ch9140lib.utils.LogUtil;
import ru.carsys.dpm_555.MainActivity;
import ru.carsys.dpm_555.R;
import ru.carsys.dpm_555.ReportActivity;
import ru.carsys.dpm_555.TextViewActivity;
import ru.carsys.dpm_555.ui.LogAdapter;
import ru.carsys.dpm_555.ui.WaitDialog;

public class ReportDbHelper  extends SQLiteOpenHelper {

    private static Context pContext;


    private static final String TAG = "SQLiteOpenHelper";


    private static final String REPORT_IMG_EXISTS_TABLE ="DROP TABLE IF EXISTS [main].[report_img];";
    /**
     * Table creation query string "report_img"
     **/
    private static final String REPORT_IMG_CREATE_TABLE = "CREATE TABLE [main].[report_img] (" +
            "[id] INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE, " +
            "[report_id] INTEGER NOT NULL REFERENCES [report]([id]) ON DELETE CASCADE ON UPDATE CASCADE, " +
            "[url] CHAR(255));";

    public ReportDbHelper(Context context)
    {
        super(context, SqlIte.DBName, null, SqlIte.DBVersion);
        pContext = context;
    }

    public void resetDatabase(Context context) {
        context.deleteDatabase(SqlIte.DBName);
    }

    static onSuccess mSuccess;
    public static interface onSuccess {
        void onEvent();
    }
    public static void setEventListener(onSuccess eventListener) {
        mSuccess = eventListener;
    }

    @SuppressLint("StaticFieldLeak")
    public class CreateDbTask extends AsyncTask<SQLiteDatabase, Void, Integer>
    {
        @Override
        protected Integer doInBackground(SQLiteDatabase... sqLiteDatabases) {

            SQLiteDatabase db = sqLiteDatabases[0];
            try {
                createBrands(db);
                db.execSQL(QueryCarBody.CREATE_TABLE);
                db.execSQL(QueryCarBody.CreateInsert(R.string.SUV, R.drawable.suv, R.drawable.suv_pr));
                db.execSQL(QueryCarBody.CreateInsert(R.string.Minivan, R.drawable.minivan, R.drawable.minivan_pr));
                db.execSQL(QueryCarBody.CreateInsert(R.string.Microvan, R.drawable.microvan, R.drawable.microvan_pr));
                db.execSQL(QueryCarBody.CreateInsert(R.string.Sedan, R.drawable.sedan, R.drawable.sedan_pr));
                db.execSQL(QueryCarBody.CreateInsert(R.string.Coupe, R.drawable.coupe, R.drawable.coupe_pr));
                db.execSQL(QueryCarBody.CreateInsert(R.string.Hatchback, R.drawable.hatchback, R.drawable.hatchback_pr));
                db.execSQL(QueryCarBody.CreateInsert(R.string.Liftback, R.drawable.liftback, R.drawable.liftback_pr));
                db.execSQL(QueryCarBody.CreateInsert(R.string.StationWagon, R.drawable.station_wagon, R.drawable.station_wagon_pr));
                db.execSQL(QueryCarBody.CreateInsert(R.string.Pickup_4_Doors, R.drawable.pickup_4_doors, R.drawable.pickup_4_doors_pr));
                db.execSQL(QueryCarBody.CreateInsert(R.string.Pickup_2_Doors, R.drawable.pickup_2_doors, R.drawable.pickup_2_doors_pr));
                db.execSQL(QueryCarBody.CreateInsert(R.string.Van, R.drawable.van, R.drawable.van_pr));
                db.execSQL(QueryCarBody.CreateInsert(R.string.Cabriolet, R.drawable.cabriolet, R.drawable.cabriolet_pr));
                //db.execSQL(QueryCarBody.CreateInsert(Limousine, R.drawable.sedan));
                //db.execSQL(QueryCarBody.CreateInsert(Cargo, 0));

                CarBody.SUV = QueryCarBody.getId(db, R.string.SUV);
                CarBody.Minivan = QueryCarBody.getId(db, R.string.Minivan);
                CarBody.Microvan = QueryCarBody.getId(db, R.string.Microvan);
                CarBody.Sedan = QueryCarBody.getId(db, R.string.Sedan);
                CarBody.Coupe = QueryCarBody.getId(db, R.string.Coupe);
                CarBody.Hatchback = QueryCarBody.getId(db, R.string.Hatchback);
                CarBody.Liftback = QueryCarBody.getId(db, R.string.Liftback);
                CarBody.StationWagon = QueryCarBody.getId(db, R.string.StationWagon);
                CarBody.Pickup_4_Doors = QueryCarBody.getId(db, R.string.Pickup_4_Doors);
                CarBody.Pickup_2_Doors = QueryCarBody.getId(db, R.string.Pickup_2_Doors);
                CarBody.Van = QueryCarBody.getId(db, R.string.Van);
                CarBody.Cabriolet = QueryCarBody.getId(db, R.string.Cabriolet);
                //CarBody.Limousine = QueryCarBody.getId(db, Limousine);
                //CarBody.Cargo = QueryCarBody.getId(db, Cargo);

                db.execSQL(QueryModel.CREATE_TABLE);
                int BrandId = QueryBrand.getId(db, "Abarth");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "124 Spider"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "500"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "600e"));
                }

                BrandId = QueryBrand.getId(db, "AC");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Ace"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Aceca"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Cobra"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Zagato"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Cobra GT"));
                }

                BrandId = QueryBrand.getId(db, "Acura");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "ADX"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "CDX"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "CL"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "CSX"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "EL"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "ILX"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Liftback, "Integra"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Legend"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "MDX"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "NSX"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "RDX"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "RL"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "RLX"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "RSX"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "SLX"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "TL"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "TLX"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "TSX"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "ZDX"));
                }

                BrandId = QueryBrand.getId(db, "Aito");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "M5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "M7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "M8"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "M9"));
                }

                BrandId = QueryBrand.getId(db, "Alfa Romeo");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "4C"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Junior"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Tonale"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Stelvio"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "33"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "33 Stradale"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "75"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "90"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "105/115"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "145"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "146"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "147"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "155"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "156"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "159"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "164"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "166"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "1900"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "2600"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Alfasud"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Alfetta"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Arna"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Brera"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "DiscoVolante"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "GT"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "GTA Coupe"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "GTV"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Giulia"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Giulietta"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "MiTo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Montreal"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Spider"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Sprint"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "SZ"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Tonale"));
                }

                BrandId = QueryBrand.getId(db, "Alpina");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "B10"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "B11"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "B12"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "B3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "B4"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "B5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "B6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "B7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "B8"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "B9"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "C1"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "C2"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "D10"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "D3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "D4"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "D5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Roadster"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "XB7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "XD3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "XD4"));
                }

                BrandId = QueryBrand.getId(db, "Alpine");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "A110"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "A290"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "A310"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "A390"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "A610"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "GTA"));
                }

                BrandId = QueryBrand.getId(db, "AMC");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Eagle"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Gremlin"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Hornet"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Matador"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Rambler Ambassador"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Rambler Classic"));
                }

                BrandId = QueryBrand.getId(db, "Asia");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Retona"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Rocsta"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Topic"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Towner"));
                }

                BrandId = QueryBrand.getId(db, "Aston Martin");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Bulldog"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Cygnet"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "DB5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "DB6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "DB7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "DB9"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "DB11"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "DB12"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "DBS"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "DBX"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "DB AR1"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Lagonda"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "LagondaTaraf"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "One 77"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "TickfordCapri"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "V8 Vantage"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "V8 Zagato"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "V12 Speedster"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "V12 Vantage"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "V12 Zagato"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Vanquish"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Valhalla"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Valiant"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Valkyrie"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Valour"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Virage"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Vulcan"));
                }

                BrandId = QueryBrand.getId(db, "Audi");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "50"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "80"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "90"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "100"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "200"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "920"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "A1"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "A2"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "A3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "A4"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "A4 allroad"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "A5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "A6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "A6 e-tron"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Liftback, "A7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "A8"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "A6 allroad"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Coupe"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "E5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "e-tron"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "50"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "80"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "90"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "100"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "200"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "920"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "A1"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "A2"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "A3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "A4"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "A4 allroad"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "A5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "A6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "A6 allroad"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Liftback, "A7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "A8"));
                    //db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Cabriolet, "Cabriolet"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Coupe"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "E5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "e-tron"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "e-tron GT"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Q2"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Q3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Q3 Sportback"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Q4 e-tron"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Q4 Sportback e-tron"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Q5 e-tron"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Q5 Sportback"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Q6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Q6 e-tron"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Q6 Sportback e-tron"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Q7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Q8"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Q8 e-tron"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Q8 Sportback e-tron"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Quattro"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "R8"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "RS-2"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "RS-3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "RS-4"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "RS-5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "RS-6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "RS-7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "RS Q3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "RS Q3 Sportback"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "RS Q8"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "S1"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "S2"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "S3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "S4"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "S5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "S6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "S7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "S8"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "SQ2"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "SQ5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "SQ5 Sportback"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "SQ6 e-tron"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "SQ6 Sportback e-tron"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "SQ7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "SQ8"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "SQ8 e-tron"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "SQ8 Sportback e-tron"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "TT"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "TTS"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "TT RS"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "V8"));
                }

                BrandId = QueryBrand.getId(db, "Aurus");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Komendant"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Lafet"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Senat"));
                }

                BrandId = QueryBrand.getId(db, "Avatr");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "06"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "07"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "11"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "12"));
                }

                BrandId = QueryBrand.getId(db, "BAIC");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "A1"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "BJ2021"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "BJ2025F"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "BJ2030"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "BJ30"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "BJ40"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "BJ60"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "BJ80"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "BJ90"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "BJ2020"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "BJ2026"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "BJ212"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "EC3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "EU"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "EU5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "EU7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "EX3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "EX5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Jeep 2500"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Kenbo 600"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Luba"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Ruixiang X5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "U5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "U5 Plus"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "U7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X35"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X55"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X75"));
                }

                BrandId = QueryBrand.getId(db, "Baojun");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "510"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "530"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "E100"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "E300"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Kiwi EV"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "RC5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Liftback, "RC6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "RM5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "RS3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "RS5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Valli"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Yep"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "YepPlus"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Yunduo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Yunhai"));
                }

                BrandId = QueryBrand.getId(db, "BAW");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "212"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "212 T01"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Ace M7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Calorie F7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Jiabao"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "MPV"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Pony"));
                }

                BrandId = QueryBrand.getId(db, "Belgee");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "S50"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X50"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X70"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X80"));
                }

                BrandId = QueryBrand.getId(db, "Bentley");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Arnage"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Azure"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Bentayga"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Brooklands"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "CFS"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Continental"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Continental GT"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Eight"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "FlyingSpu"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Mark VI"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "MullinerBacalar"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "MullinerBatur"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Mulsanne"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "R Type"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "S"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "TurboR"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "T Series"));
                }

                BrandId = QueryBrand.getId(db, "Bestune");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "B70"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "T55"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "T77"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "T90"));
                }

                BrandId = QueryBrand.getId(db, "BMW");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "02 E10"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "315"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "321"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "326"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "327"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "340"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "501"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "502"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "503"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "507"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "600"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "700"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "3200"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "1 series"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "2 series"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "2 series Active Tourer"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "2 series Gran Tourer"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "3 series"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "4 series"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "5 series"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "6 series"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "7 series"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "8 series"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "1M"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "E3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "E9"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "i3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "i4"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "i5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "i7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "i8"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Isetta"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "iX"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "iX1"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "iX2"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "iX3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "iX5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "M2"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "M3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "M4"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "M5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "M6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "M8"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Nazca"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "NewClass"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X1"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X2"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X3 M"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X4"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X4 M"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X5 M"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X6 M"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "XM"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Z1"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Z3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Z3 M"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Z4"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Z4 M"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Z8"));
                }

                BrandId = QueryBrand.getId(db, "Borgward");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "2000"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "BX5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "BX7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Hansa 1100"));
                }

                BrandId = QueryBrand.getId(db, "Brilliance");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "FRV"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "H230"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "H530"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "M1"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "M2"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "M3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "V3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "BV5"));
                }

                BrandId = QueryBrand.getId(db, "Bugatti");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Bolide"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Centodieci"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Chiron"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Divo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "EB 110"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "EB 112"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "EB Veyron"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Tourbillon"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Type 55"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "W16 Mistral"));
                }

                BrandId = QueryBrand.getId(db, "Buick");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Bolide"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Century"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Electra"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Electra E4"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Electra E5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Enclave"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Encore"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Encore GX"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "EncorePlus"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Envision"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Envista"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "EstateWagon"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Excelle"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "GL6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "GL8"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "GS"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "LaCrosse"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "LeSabre"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Limited"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Lucerne"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "ParkAvenue"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Rainier"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Reatta"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Regal"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Rendezvous"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Riviera"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Roadmaster"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Skyhawk"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Skylark"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Special"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Super"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Terraza"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Velite 6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Verano"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Wildcat"));
                }

                BrandId = QueryBrand.getId(db, "BYD");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Atto 2"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Chazor"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "D1"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Destroyer 05"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Dolphin"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "E1"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "E2"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "E3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "E5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "E6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "E7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "E9"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "F0"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "F3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "F5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "F6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "F8"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Leopard 5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Leopard 8"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Titanium 3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Titanium 7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Flyer"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Frigate 07"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "G3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "G6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Han"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "HanL"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "L3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "M6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Qin"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "S6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Seagull"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Seal"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Seal 05"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Seal 06"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Liftback, "Seal 06 GT"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Seal 07"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "SeaLion 05"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "SeaLion 06"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "SeaLion 07"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Shark"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Song"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "SongEV"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "SongL"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "SongMax"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "SongPlus"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "SongPro"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Tang"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "TangL"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Xia"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Yangwang U7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Yangwang U8"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Yangwang U9"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Yuan"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "YuanPlus"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "YuanUp"));
                }
                BrandId = QueryBrand.getId(db, "Cadillac");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Allante"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "ATS"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "ATS V"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "BLS"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Brougham"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Catera"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Celestiq"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "CT4"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "CT4 V"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "CT5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "CT5 V"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "CT6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "CTS"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "CTS V"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "DeVille"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "DTS"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Eldorado"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "ELR"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Escalade"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Escalade iQ"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Escalade V"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Fleetwood"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "GT4"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Lyriq"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Lyriq V"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Model30"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Optiq"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Optiq V"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Series62"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Series314"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Series341"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Seville"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "SixtySpecial"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "SRX"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "STS"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "STS V"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Vistiq"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "XLR"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "XT4"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "XT5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "XT6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "XTS"));
                }

                BrandId = QueryBrand.getId(db, "Changan");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Alsvin"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Alsvin V7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Auchan A600 EV"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Benben E Star"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Benni"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Benni EC EV"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "CM 8"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "CS15"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "CS35"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "CS35 Plus"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "CS55"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "CS55 Plus"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "CS75"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "CS75 Plus"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "CS85"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "CS95"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "CS95 Plus"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "CX20"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Deepal G318"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Deepal L06"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Deepal L07"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Deepal S05"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Deepal S09"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Eado"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Eado Plus"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Hunter"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Hunter Plus"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Kaicene F70"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Lamore"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Linmax"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Lumin"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Oushan Changxing"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Raeton"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Raeton CC"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Raeton Plus"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Deepal S07"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Deepal SL03"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "UNI K"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "UNI L"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "UNI S"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "UNI T"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "UNI V"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "UNI Z"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X5 Plus"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X7 Plus"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Yida"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Z Shine"));
                }

                BrandId = QueryBrand.getId(db, "Changhe");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Freedom"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Ideal"));
                }

                BrandId = QueryBrand.getId(db, "Chery");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Amulet"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Arrizo 3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Arrizo 5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Arrizo 5 GT"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Arrizo 5 Plus"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Arrizo 7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Arrizo 8"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Arrizo 8 Pro"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "B13"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Bonus"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Bonus 3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "CrossEastar"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Domi"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "E5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "eQ1"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "eQ5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "eQ7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Explore 06"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Face"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Fora"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Fulwin A8"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Fulwin A9L"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Fulwin T6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Fulwin T8"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Fulwin T9"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Fulwin T10"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Fulwin X3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "IndiS"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Karry"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Kimo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "M11"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Omoda 5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Oriental Son"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Q22"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Sweet"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "QQ6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "QQme"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "QQ Ice Cream"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Rely R08"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Tiggo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Tiggo 2"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Tiggo 2 Pro"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Tiggo 3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Tiggo 3x"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Tiggo 3xe"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Tiggo 4"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Tiggo 4 Pro"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Tiggo 5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Tiggo 5x"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Tiggo 7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Tiggo 7L"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Tiggo 7 Plust"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Tiggo 7 Pro"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Tiggo 7 Pro Max"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Tiggo 7 Pro PlugIn Hybrid"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Tiggo 8"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Tiggo 8L"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Tiggo 8 Plus"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Tiggo 8 Pro"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Tiggo 8 Pro e"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Tiggo 8 Pro Max"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Tiggo 8 Pro PlugIn Hybrid"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Tiggo_9"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Tiggo_E"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Very"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Windcloud"));
                }

                BrandId = QueryBrand.getId(db, "Chevrolet");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "3000 Series"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Alero"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_2_Doors, "Apache"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Astra"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Astro"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Avalanche"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Aveo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Bel_Air"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Beretta"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Blazer"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Blazer EV"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Bolt"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Bolt EUV"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Camaro"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Caprice"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Captiva"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Captiva_Sport"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Cavalier"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Celebrity"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Celta"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Chevelle"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Chevette"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Citation"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_2_Doors, "C/K"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Classic"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Matiz"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Cobalt"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Colorado"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Corsa"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Corsica"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Corvair"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Corvette"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Cruze"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Cruze HR"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Damas"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Deluxe"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_2_Doors, "El Camino"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Epica"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Equinox"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Evanda"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Express"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Fleetmaster"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Groove"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "HHR"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Impala"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Blazer K5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Kalos"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Lacetti"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Lanos"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Lumina"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Lumina APV"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "LUV D MAX"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Malibu"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Master"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Menlo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Metro"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Monte Carlo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Monza"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "MW"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Nexia"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Niva"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Nova"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Nubira"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Omega"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Onix"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Orlando"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Prizm"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Rezzo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Sail"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Seeker"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Silverado"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Sonic"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Spark"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Spark EUV"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Special DeLuxe"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Spin"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_2_Doors, "S 10 Pickup"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Tacuma"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Tahoe"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Tavera"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Tracker"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "TrailBlazer"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Trans Sport"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Traverse"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Trax"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Uplander"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Van"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Vectra"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Venture"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Viva"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Volt"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Zafira"));
                }

                BrandId = QueryBrand.getId(db, "Chrysler");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "180"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "200"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "300"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "300C"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "300M"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "300 Letter Series"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Aspen"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Cirrus"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Concorde"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Cordoba"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Crossfire"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Daytona"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Dynasty"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "ES"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Fifth_Avenue"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Imperial"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Imperial Crown"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Intrepid"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "LeBaron"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "LHS"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Nassau"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Neon"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Newport"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "New Yorker"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Pacifica"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Prowler"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "PT Cruiser"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Saratoga"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Sebring"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Six"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Stratus"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "TC by Maserati"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Town Country"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Viper"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Vision"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Voyager"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Windsor"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Ypsilon"));
                }

                BrandId = QueryBrand.getId(db, "Citroen");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "2 CV"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Ami EV"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Basalt"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Berlingo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "BX"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "C1"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "C2"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "C3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "C3L"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "C3 Aircross"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "C3 Picasso"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "C3 XR"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "C4"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "C4 Aircross"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "C4 Cactus"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "C4 Picasso"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "C4 SpaceTourer"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "C5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "C5 Aircross"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Liftback, "C5 X"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "C6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "C8"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "C Elysee"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "C Quatre"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "C Triomphe"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "C ZERO"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "DS3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "DS4"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "DS5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Dyane"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Evasion"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "E Mehari"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "GS"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Jumpy"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "LN"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Nemo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Saxo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "SM"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "SpaceTourer"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Traction Avant"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Visa"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Xantia"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "XM"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Xsara"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Xsara Picasso"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "ZX"));
                }

                BrandId = QueryBrand.getId(db, "Cupra");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Ateca"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Born"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Formentor"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Leon"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Tavascan"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Terramar"));
                }

                BrandId = QueryBrand.getId(db, "Dacia");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "1300"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "1310"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "1410"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Bigster"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "Dokker"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Duster"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Jogger"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Lodgy"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Logan"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Nova"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_2_Doors, "PickUp"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Sandero"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Solenza"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Spring"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "SuperNova"));
                }

                BrandId = QueryBrand.getId(db, "Dadi");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "City Leading"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Shuttle"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Smoothing"));
                }

                BrandId = QueryBrand.getId(db, "Daewoo");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Alpheon"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Arcadia"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Chairman"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Damas"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Espero"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Evanda"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "G2X"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Gentra"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Kalos"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Korando"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Lacetti"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Lacetti Premiere"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Lanos"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Leganza"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "LeMans"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Magnus"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Matiz"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Matiz Creative"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Musso"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Nexia"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Prince"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Racer"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Rezzo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Royale"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Sens"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Tacuma"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Tico"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Tosca"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Winstorm"));
                }

                BrandId = QueryBrand.getId(db, "Daihatsu");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Applause"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Atrai"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Bee"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Be-go"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Boon"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Boon Luminas"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Cast"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Ceria"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Charade"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Charmant"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Coo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Copen"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Cuore"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Delta Wagon"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Esse"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "Extol"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Fellow"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Feroza"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Gran Move"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Hijet"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Hijet Caddie"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Leeza"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Materia"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "MAX"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Microvan, "Mebius"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_2_Doors, "Midget"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Mira"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Mira Cocoa"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Mira eS"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Mira Gino"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Mira Tocot"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Move"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Move Canbus"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Move Conte"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Move Latte"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Naked"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Opti"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Pyzar"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Rocky"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Rugger"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Sirion"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Sonica"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Storia"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Taft"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Tanto"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Tanto Exe"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Terios"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Thor"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Trevis"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "Wake"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Wildcat"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Xenia"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "YRV"));
                }

                BrandId = QueryBrand.getId(db, "Datsun");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "200/220/260/280C"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "240Z"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "240Z"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "280Z"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "280ZX"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_2_Doors, "620"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_2_Doors, "720"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Bluebird"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Cherry"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "GO"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "GO Plus"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Laurel"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "mi DO"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "on DO"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Stanza"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Sunny"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Urvan"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Violet"));
                }

                BrandId = QueryBrand.getId(db, "DeLorean");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "DMC 12"));
                }

                BrandId = QueryBrand.getId(db, "Denza");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "500"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "D9"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "N7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "N8"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "N8L"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "N9"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "X"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Z9"));
                }

                BrandId = QueryBrand.getId(db, "Derways");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Antelope"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Aurora"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Cowboy"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Crown"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Plutus"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Saladin"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Shuttle"));
                }

                BrandId = QueryBrand.getId(db, "Dodge");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "600"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Aries"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Avenger"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Caliber"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Caravan"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Challenger"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Charger"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Charger Daytona"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Colt"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Coronet"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Custom Royal"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "D8"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_2_Doors, "Dakota"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Dart"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Daytona"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Diplomat"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Durango"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_2_Doors, "D/W Series"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Dynasty"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Hornet"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Intrepid"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Journey"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Lancer"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Magnum"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Mayfair"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Monaco"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Neon"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Omni"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Polara"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Raider"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "RAM"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "RAM Van"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Ramcharger"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Shadow"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Spirit"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Stealth"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Stratus"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Super Bee"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Viper"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_2_Doors, "WC series"));
                }

                BrandId = QueryBrand.getId(db, "Dongfeng");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "600"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "580"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "A9"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "A30"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Aeolus E70"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Aeolus Haohan"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Aeolus Haoji"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Aeolus L7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Aeolus Yixuan"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Aeolus Yixuan Max"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Aeolus Yixuan GS"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "AX4"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "AX7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Box"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "C36"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "DF6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "DFSK 500"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "DFSK ix5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "DFSK ix7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "E11K"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "EC36"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Fengon 500"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Fengon 560"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Fengon E5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Fengon ix5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Fengon ix7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Fukang ES600"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "H30 Cross"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "Huge"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Mage"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Mengshi M Hero 800"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Mengshi M Hero 817"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Mengshi M Hero 917"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "MPV"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Nammi 01"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Nammi 06"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Nano EX1"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Oting"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Paladin"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Rich"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Rich 7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "S30"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Shine"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Shine GS"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Shine Max"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Sky EV01"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Z9"));
                }

                BrandId = QueryBrand.getId(db, "Doninvest");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Assol"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Kondor"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Orion"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Orion M"));
                }

                BrandId = QueryBrand.getId(db, "DW Hower");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "H3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "H5"));
                }

                BrandId = QueryBrand.getId(db, "Eagle");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Premier"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Summit"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Talon"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Vision"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Vista"));
                }

                BrandId = QueryBrand.getId(db, "Eonyx");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "M2"));
                }

                BrandId = QueryBrand.getId(db, "Evolute");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "i JET"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "i JOY"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "i PRO"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "i SKY"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "i SPACE"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "i VAN"));
                }

                BrandId = QueryBrand.getId(db, "Exeed");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Exlantix ES"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Exlantix ET"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "LX"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "RX"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Sterra_ES"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Sterra ET"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "TX"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "TXL"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "VX"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Yaoguang"));
                }

                BrandId = QueryBrand.getId(db, "FAW");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Bestune B30"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Besturn B70"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Bestune B70S"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Besturn B90"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Bestune M9"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Bestune NAT"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Bestune Pony"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Bestune T33"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Bestune T55"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Bestune T77"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Bestune T90"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Bestune Yueyi 03"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Bestune Yueyi 07"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Besturn B30"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Besturn B50"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Besturn X40"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Besturn X80"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "CA6420"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "D60"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Jinn"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Oley"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "V2"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "V5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Vita"));
                }

                BrandId = QueryBrand.getId(db, "Ferrari");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "12Cilindri"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "208 308"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "250 GTO"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "250 GT Berlinetta"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "288 GTO"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "296"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "328"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "348"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "360"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "365 GTC"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "400"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "412"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "456"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "458"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "488"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "512 M"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "512 BB"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "512 TR"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "550"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "575M"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "599"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "612"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "812"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "849 Testarossa"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Amalfi"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "California"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Daytona SP3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Dino 206 GT"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Dino208 308 GT4"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Dino 246 GT"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Enzo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "F12"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "F355"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "F40"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "F430"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "F50"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "F80"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "F8"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "FF"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "FXX K"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "GTC4Lusso"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "LaFerrari"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Mondial"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Monza SP"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Portofino"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Purosangue"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Roma"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "SF90"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Testarossa"));
                }

                BrandId = QueryBrand.getId(db, "Fiat");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "124"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "124 Spider"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "124 Sport Spider"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "125"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "126"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "127"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "128"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "130"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "131"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "132"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "238"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "500"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "500L"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "500X"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "508"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "600"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "600e"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "850"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "900T"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "1100"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "1500"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "2300"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Albea"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Argenta"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Barchetta"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Brava"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Bravo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Cinquecento"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Coupe"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Croma"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Doblo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Duna"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Egea"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Fiorino"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Freemont"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Fullback"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Grande Panda"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Idea"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Linea"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Marea"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Multipla"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Palio"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Panda"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Punto"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Qubo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Regata"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Ritmo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Scudo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Sedici"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Seicento"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Siena"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Stilo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_2_Doors, "Strada"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Tempra"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Tipo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Topolino"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Ulysse"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Uno"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "X"));
                }

                BrandId = QueryBrand.getId(db, "Ford");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "300"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Aerostar"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Anglia"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Aspire"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Bronco"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Bronco II"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Bronco Sport"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "B MAX"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Capri"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Consul"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Contour"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Cortina"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Cougar"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Country Squire"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Crown Victoria"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Custom"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "C MAX"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "Econoline"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "Econovan"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "EcoSport"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Edge"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Equator"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Equator Sport"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Escape"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Escort"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Escort North America"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Everest"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Evos"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Excursion"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Expedition"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Explorer"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Explorer EV"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Explorer Sport Trac"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Fairlane"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Fairmont"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Falcon"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Festiva"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Fiesta"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Fiesta ST"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Figo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Five Hundred"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "Flex"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Focus"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Focus RS"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Focus ST"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "Freda"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Freestar"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Freestyle"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Fusion"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Fusion North America"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_2_Doors, "F 100"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "F 150"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_2_Doors, "F 2"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Galaxie"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Galaxy"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Granada"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Granada North America"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "GT"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "GT40"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Ikon"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Ixion"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "KA"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Kuga"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Laser"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "LTD"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "LTD Country Squire"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "LTD Crown Victoria"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "M151"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Mainline"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Maverick"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Model A"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Model T"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Mondeo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Mondeo ST"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Mustang"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Mustang Mach E"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Orion"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Probe"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Puma"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Puma ST"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_2_Doors, "Ranchero"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Ranger"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Ranger North America"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Scorpio"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Sierra"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "Spectron"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "S MAX"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Taunus"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Taurus"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Taurus X"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Telstar"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Tempo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Territory"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Thunderbird"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Torino"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "Tourneo Connect"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "Tourneo Courier"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "Tourneo Custom"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "Transit"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "Transit Connect"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "Transit Custom"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "V8"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "Windstar"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Zephyr"));
                }

                BrandId = QueryBrand.getId(db, "Forthing");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "CM7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Friday"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Lingzhi M5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Lingzhi Plus"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "M7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "T5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "T5L"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "T5 EVO"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Thunder"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "U Tour M4"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "V9"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Xinghai S7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Yacht"));
                }

                BrandId = QueryBrand.getId(db, "Foton");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Mars 7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Mars 9"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Midi"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Sauvana"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Tunland"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Tunland G7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Tunland G9"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Tunland V7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Tunland V9"));
                }

                BrandId = QueryBrand.getId(db, "GAC");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Empow"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "GN8"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "GS3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "GS4"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "GS5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "GS8"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "iA5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "M8"));
                }

                BrandId = QueryBrand.getId(db, "GAZ (ГАЗ)");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "3102 Volga"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "31022 Volga"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "310221 Volga"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "31029 Volga"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "3103 Volga"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "3105 Volga"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "3110 Volga"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "31105 Volga"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "3111 Volga"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Volga Siber"));
                }

                BrandId = QueryBrand.getId(db, "Geely");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Atlas"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Atlas Pro"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Azkarra"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Beauty Leopard"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Binrui"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Binrui Cool"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Binyue"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Binyue Cool"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Binyue L"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Boyue"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Boyue Cool"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Boyue Pro"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Cityray"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "CK Otaka"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Coolray"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Cowboy"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Emgrand"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Emgrand 7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Emgrand EC8"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Emgrand EC7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Emgrand GL"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Emgrand GT"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Emgrand L"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Emgrand S"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Emgrand X7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "EX5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "EX5 EM i"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Galaxy A7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Galaxy E5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Galaxy E8"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Galaxy L6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Galaxy L7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Galaxy LEVC L380"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Galaxy M9"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Galaxy Starshine 6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Galaxy Starshine 8"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Galaxy Starship 7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "GC5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "GC6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "GC7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "GC9"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Geometry A"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Geometry E"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Geometry G6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Geometry M6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Geome Xingyuan"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "GS"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "GX3 Pro"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Haoqing"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Haoyue"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Haoyue L"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Haoyue Pro"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Icon"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Jiaji"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Kandi EX3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "LC Panda"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "LC Panda Cross"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "MK"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "MK Cross"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Monjaro"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "MR"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Okavango"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Panda"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Preface"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Radar King Kong"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "SC7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Tugella"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "TX4"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "FC Vision"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Vision X3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Vision X3 Pro"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Vision X6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Vision X6 Pro"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Xingyue"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Xingyue L"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Yuancheng Farizon FX"));
                }

                BrandId = QueryBrand.getId(db, "Genesis");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "G70"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "G80"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "G90"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "GV60"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "GV70"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "GV80"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "GV80 Coupe"));
                }

                BrandId = QueryBrand.getId(db, "Geo");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Metro"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Prizm"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Spectrum"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Storm"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Tracker"));
                }

                BrandId = QueryBrand.getId(db, "GMC");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_2_Doors, "100"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Acadia"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Canyon"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "C/K"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Envoy"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Hummer_EV"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Jimmy"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Safari"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "Savana"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Sierra"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_2_Doors, "Sonoma"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Suburban"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_2_Doors, "Syclone"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Terrain"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Typhoon"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "Vandura"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Yukon"));
                }

                BrandId = QueryBrand.getId(db, "Great Wall");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Coolbear"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Cowry V80"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Deer"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Florid"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Hover H3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Hover H5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Hover H6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Hover M1 Peri 4x4"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Hover M2"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Hover M4"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Hover Pi"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Pegasus"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Peri"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Poer"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Poer King Kong"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Safe"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Sailor"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Shanhai Poer"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Sing RUV"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Socool"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Voleex C10 Phenom"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Voleex C30"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Voleex C50"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Wingle"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Wingle 7"));
                }

                BrandId = QueryBrand.getId(db, "Hafei");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "Brio"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Minyi"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Princip"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Saibao"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Sigma"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "Simbo"));
                }

                BrandId = QueryBrand.getId(db, "Haima");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "2"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "6P"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "7X"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "8S"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Aishang EV"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "E3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Family"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Family F7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Freema"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "M3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "S5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "S5 Young"));
                }

                BrandId = QueryBrand.getId(db, "Haval");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Chitu"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "DaGou Big Dog"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Dargo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "F5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "F7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "F7x"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "F8"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "H1"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "H2"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "H2s"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "H3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "H4"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "H5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "H6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "H6S"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "H6 Coupe"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "H7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "H8"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "H9"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Jolion"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "KuGou"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "M6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Menglong Raptor"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Shenshou"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Xiaolong"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Xiaolong Max"));
                }

                BrandId = QueryBrand.getId(db, "Hawtai");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Boliger"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "B21"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Laville"));
                }

                BrandId = QueryBrand.getId(db, "HiPhi");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "X"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Y"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Z"));
                }

                BrandId = QueryBrand.getId(db, "Honda");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "145"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Accord"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Acty"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Airwave"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Ascot"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Ascot Innova"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Avancier"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Ballade"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Beat"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Breeze"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Brio"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Capa"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "City"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Civic"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Civic Ferio"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Civic Type R"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Concerto"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Crider"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Crossroad"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Crosstour"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "CR V"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "CR X"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "CR Z"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Domani"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Edix"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Element"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Elevate"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Elysion"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Envix"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "e NP1"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "e NP2"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "e NS1"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "e NS2"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "e Ny1"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Clarity"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Fit"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Fit Aria"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Fit Shuttle"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Freed"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "FR V"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Grace"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Horizon"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "HR V"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Insight"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Inspire"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Integra"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Integra SJ"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Jade"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Jazz"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Prologue"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Quint"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Rafaga"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Ridgeline"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "S500"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "S600"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "S660"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "S2000"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Saber"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Shuttle"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Stepwgn"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Stream"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "S MX"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "That S"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Today"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Torneo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "UR V"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Vamos"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Vezel"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Vigor"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "WR V"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "XR V"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Ye P7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Ye S7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Z"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Zest"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "ZR V"));
                }

                BrandId = QueryBrand.getId(db, "Hongqi");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "EH7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "E HS3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "E HS7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "E HS9"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "E QM5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "H5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "H6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "H7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "H9"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "HQ9"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "HS3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "HS5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "HS7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "L1 Guoya"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "L5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "LS7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Tiangong 05"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Tiangong 06"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Tiangong 08"));
                }

                BrandId = QueryBrand.getId(db, "Hozon");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Neta GT"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Neta L"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Neta S"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Neta U"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Neta U II"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Neta v"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Neta X"));
                }

                BrandId = QueryBrand.getId(db, "Hummer");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "H1"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "H2"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "H3"));
                }

                BrandId = QueryBrand.getId(db, "Hycan");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "007"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "A06"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "V09"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Z03"));
                }

                BrandId = QueryBrand.getId(db, "Hyperion");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "XP 1"));
                }

                BrandId = QueryBrand.getId(db, "Hyundai");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Accent"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Alcazar"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Aslan"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Atos"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Avante"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Avante N"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Azera"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Bayon"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Casper"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Celesta"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Centennial"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Click"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Coupe"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Creta"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Custin"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Custo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Dynasty"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Elantra"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Elantra N"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Elexio"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Encino"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "Entourage"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "EON"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Equus"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Excel"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Exter"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Galloper"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Genesis"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Genesis Coupe"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Getz"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Grace"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Grandeur"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Grand Starex"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "HB20"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "H 1"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "i10"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "i20"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "i20 N"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "i30"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "i30 N"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "i40"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Inster"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "IONIQ"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "IONIQ 5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "IONIQ 5 N"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "IONIQ 6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "IONIQ 9"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "ix20"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "ix25"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "ix35"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "ix55"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Kona"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Kona N"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Lafesta"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Lantra"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "Lavita"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Marcia"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Matrix"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Maxcruz"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Mistra"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Mufasa"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Nexo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Palisade"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Pony"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Santamo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Santa Cruz"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Santa Fe"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Santro"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Scoupe"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Solaris"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Sonata"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "Starex"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "Stargazer"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "Staria"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Stellar"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Terracan"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Tiburon"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Trajet"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Tucson"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Tuscani"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Veloster"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Venue"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Veracruz"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Verna"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "XG"));
                }

                BrandId = QueryBrand.getId(db, "iCar");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "03"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "V23"));
                }

                BrandId = QueryBrand.getId(db, "IG");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "2125 Kombi"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "2126 Oda"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "21261 Fabula"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "2715"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "2717"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "27175"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "2125 Moskvich"));
                }

                BrandId = QueryBrand.getId(db, "IM Motors");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "L6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "L7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "LS6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "LS7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "LS9"));
                }

                BrandId = QueryBrand.getId(db, "Ineos");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Grenadier"));
                }

                BrandId = QueryBrand.getId(db, "Infiniti");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "EX"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "FX"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "G"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "I"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "J"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "JX"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "M"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Q"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Q30"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Q40"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Q50"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Q60"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Q70"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "QX30"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "QX4"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "QX50"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "QX55"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "QX56"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "QX60"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "QX70"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "QX80"));
                }

                BrandId = QueryBrand.getId(db, "IranKhodro");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_2_Doors, "Arisun"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Dena"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Paykan"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Runna"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Sahra"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Samand"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Sarir"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Soren"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Tara"));
                }

                BrandId = QueryBrand.getId(db, "Isuzu");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "117"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Amigo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Ascender"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Aska"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Axiom"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Bellett"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Bighorn"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "D Max"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "Fargo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "Fargo Filly"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Florian"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Gemini"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_2_Doors, "Hombre"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Impulse"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "KB"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Lingtuo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Midi"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "MU"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "MU 7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "MU X"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Oasis"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Piazza"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Rodeo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Stylus"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "T17"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "T30 Explorer"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_2_Doors, "TF Pickup"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Trooper"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "VehiCross"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Wizard"));
                }

                BrandId = QueryBrand.getId(db, "Iveco");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Massif"));
                }

                BrandId = QueryBrand.getId(db, "JAC");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "A5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "E30X"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Hunter"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "iEV7L"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "iEV7S"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "iEVA50"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "iEVS4"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "J2 Yueyue"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "J3 Tongyue Tojoy"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "J4 Heyue A30"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "J5 Heyue"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "J6 Heyue RS"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "J7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "J7 Binyue"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Jiayue X7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "JS2"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "JS2 Pro"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "JS3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "JS4"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "JS5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "JS6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "JS9"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "M4"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "M5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "M1 Refine"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Refine L6 Max"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Refine M3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Refine RF8"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "S1 Rein"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "S3 Pro"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "S4"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "S5 Eagle"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "S6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "S7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Sehol A5 Plus"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Sehol Aipao"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Sehol E20X"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Sehol X6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Sehol X8"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Sehol X8 Plus"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "S2"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "S3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "T6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "T8"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "T8 Pro"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "T9"));
                }

                BrandId = QueryBrand.getId(db, "Jaecoo");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "E5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "J7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "J8"));
                }

                BrandId = QueryBrand.getId(db, "Jaguar");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "E Pace"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "E Type"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "F Pace"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "F Type"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "I Pace"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Mark IX"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "S Type"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "XE"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "XF"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "XFR"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "XJ"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "XJ220"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "XJR"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "XJS"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "XK"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "XKR"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "X Type"));
                }

                BrandId = QueryBrand.getId(db, "Jeep");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Avenger"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Cherokee"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "CJ"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_2_Doors, "Comanche"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Commander"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Compass"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Gladiator"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Grand Cherokee"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Grand Commander"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Wagoneer"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Liberty North America"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Liberty Patriot"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Renegade"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Wagoneer S"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Wrangler"));
                }

                BrandId = QueryBrand.getId(db, "JETOUR");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "DASHING"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Freedom"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "G700"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Shanhai L6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Shanhai L7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Shanhai L9"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Shanhai T1"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Shanhai T2"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "T1"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "T2"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Traveller"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X50"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X70"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X70 PLUS"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X70 Pro"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X90"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X90 PLUS"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X90 Pro"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X95"));
                }

                BrandId = QueryBrand.getId(db, "Jetta");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "VA3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "VA7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "VS5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "VS7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "VS8"));
                }

                BrandId = QueryBrand.getId(db, "Jinbei");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Haise"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Haise_S"));
                }

                BrandId = QueryBrand.getId(db, "JMC");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Baodian"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Dadao"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Vigus"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Vigus_Work"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Yuhu_7"));
                }

                BrandId = QueryBrand.getId(db, "Kaiyi");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "E5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Shiyue"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X3_Pro"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X7_Kunlun"));
                }

                BrandId = QueryBrand.getId(db, "KGM");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Actyon"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Korando"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Rexton"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Rexton_Sports"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Tivoli"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Torres"));
                }

                BrandId = QueryBrand.getId(db, "Kia");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Avella"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Borrego"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Cachet"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Cadenza"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Capital"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Carens"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Carnival"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Carstar"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Ceed"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Ceed GT"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Cerato"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Clarus"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Concord"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Elan"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Enterprise"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "EV3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "EV4"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "EV5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "EV6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "EV9"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Forte"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Joice"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "K3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "K4"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "K5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "K7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "K8"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "K9"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "K900"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "KX1"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "KX3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "KX5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "KX7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Lotze"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Magentis"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Mentor"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Mohave"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Morning"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Niro"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Opirus"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Optima"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Pegas"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Picanto"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Potentia"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Pregio"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Pride"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Proceed"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "PV5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Quanlima"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Quoris"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Ray"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Retona"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Rio"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Sedona"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Seltos"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Sephia"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Shuma"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Sonet"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Sorento"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Soul"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Soul EV"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Spectra"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Sportage"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Sportage China"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Stinger"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Stonic"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Syros"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Tasman"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Telluride"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Towner"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Venga"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Visto"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "XCeed"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X Trek"));
                }

                BrandId = QueryBrand.getId(db, "Knewstar");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "001"));
                }

                BrandId = QueryBrand.getId(db, "Koenigsegg");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Agera"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "CC850"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "CC8S"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "CCR"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "CCX"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Gemera"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Jesko"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "One 1"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Regera"));
                }

                BrandId = QueryBrand.getId(db, "Lamborghini");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "350/400 GT"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Aventador"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Centenario"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Countach"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Countach LPI 800 4"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Diablo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Egoista"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Espada"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Fenomeno"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Gallardo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Huracan"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Islero"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Jalpa"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Jarama"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "LM001"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "LM002"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Miura"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Murcielago"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Reventon"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Revuelto"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Sesto Elemento"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Sian"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Temerario"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Urraco"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Urus"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Veneno"));
                }

                BrandId = QueryBrand.getId(db, "Lancia");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Appia"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Aurelia"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "A 112"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Beta"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Dedra"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Delta"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Flaminia"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Flavia"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Fulvia"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Gamma"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Hyena"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Kappa"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Lambda"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Lybra"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Monte Carlo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Musa"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Phedra"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Prisma"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Rally 037"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Stratos"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Thema"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Thesis"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Trevi"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Voyager"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Y10"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Ypsilon"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Zeta"));
                }

                BrandId = QueryBrand.getId(db, "Landwind");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Fashion CV9"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Forward"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "LW X9"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X7"));
                }

                BrandId = QueryBrand.getId(db, "LandRover");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Defender"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Discovery"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Discovery Sport"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Range Rover Evoque"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Freelander"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Range Rove"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Range Rover Sport"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Range Rover Velar"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Series I"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Series II"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Series III"));
                }

                BrandId = QueryBrand.getId(db, "Leapmotor");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "B01"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "B05"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "B10"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "C01"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "C10"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "C11"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "C16"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "S01"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "T03"));
                }

                BrandId = QueryBrand.getId(db, "Lexus");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "CT"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "ES"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "GS"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "GS F"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "GX"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "HS"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "IS"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "IS F"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "LBX"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "LC"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "LFA"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "LM"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "LS"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "LX"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "NX"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "RC"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "RC F"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "RX"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "RZ"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "SC"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "TX"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "UX"));
                }

                BrandId = QueryBrand.getId(db, "Lifan");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "650 EV"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Breez 520"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Cebrium 720"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Celliya 530"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Murman 820"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Myway"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Smily"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Solano"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X50"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X60"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X70"));
                }

                BrandId = QueryBrand.getId(db, "Lincoln");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Aviator"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Blackwood"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Capri"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Continental"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Continental Mark"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Corsair"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "LS"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Mark III"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Mark IV"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Mark LT"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Mark V"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Mark VII"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Mark VIII"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "MKC"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "MKS"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "MKT"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "MKX"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "MKZ"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Nautilus"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Navigator"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Premiere"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Town Car"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Versailles"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Z"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Zephyr"));
                }

                BrandId = QueryBrand.getId(db, "Livan");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "9"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "S6 Pro"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Smurf"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X3 Pro"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X6 Pro"));
                }

                BrandId = QueryBrand.getId(db, "Lixiang");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "i6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "i8"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "L6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "L7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "L8"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "L9"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Mega"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "One"));
                }

                BrandId = QueryBrand.getId(db, "Lotus");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "2 Eleven"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "3 Eleven"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "340R"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Eclat"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Elan"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Eletre"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Elise"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Elite"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Emeya"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Emira"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Esprit"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Europa"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Europa S"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Evija"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Evora"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Excel"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Exige"));
                }

                BrandId = QueryBrand.getId(db, "LuAZ (ЛуАЗ)");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "967"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "969"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "1302"));
                }

                BrandId = QueryBrand.getId(db, "Luxgen");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Luxgen7 MPV"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Luxgen7 SUV"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Luxgen5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "U6 Turbo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "U7 Turbo"));
                }

                BrandId = QueryBrand.getId(db, "Lynk & Co");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "01"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "02"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "03"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "05"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "06"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "07"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "08"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "09"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "10"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "900"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Z10"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Z20"));
                }

                BrandId = QueryBrand.getId(db, "Marussia");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "B1"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "B2"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "F2"));
                }

                BrandId = QueryBrand.getId(db, "Maserati");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "228"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "420"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "3200 GT"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "4200 GT"));
                    //db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Cabriolet, "Barchetta Stradale"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Biturbo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Bora"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Chubasco"));
                    //db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Cabriolet, "Ghibli"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "GranCabrio"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "GranTurismo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Grecale"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "GT2 Stradale"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Indy"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Karif"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Khamsin"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Kyalami"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Levante"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "MC12"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "MC20"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "MCPura"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Merak"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Mexico"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Quattroporte"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Royale"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Shamal"));
                }

                BrandId = QueryBrand.getId(db, "Maxus");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "D60"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "D90"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "EUNIQ 5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "EUNIQ 6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "G10"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "G20"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "G50"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "G50 Max"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "G50 Plus"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "G70"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "G90"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Interstellar"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "MIFA 5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "MIFA 7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "MIFA 9"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "T70"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "T90"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Territory"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "V70"));
                }

                BrandId = QueryBrand.getId(db, "Maybach");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "D60"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "62"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Exelero"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "SW38"));
                }

                BrandId = QueryBrand.getId(db, "Mazda");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "2"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "3 MPS"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "6e"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "6 MPS"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "121"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "323"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "616"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "626"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "818"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "929"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "1000"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "1300"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Atenza"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Autozam AZ 1"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Autozam AZ 3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Autozam Clef"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Axela"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "AZ Offroad"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "AZ Wagon"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Biante"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Bongo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Bongo Friendee"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "BT 50"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_2_Doors, "B series"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Capella"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Carol"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Chantez"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Cosmo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Cronos"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "CX 3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "CX 4"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "CX 5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "CX 7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "CX 8"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "CX 9"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "CX 30"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "CX 50"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "CX 60"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "CX 70"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "CX 80"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "CX 90"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Demio"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Efini MS 6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Efini MS 8"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Efini MS 9"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Etude"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Eunos 100"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Eunos 300"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Eunos 500"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Eunos 800"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Eunos Cosmo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Eunos Presso"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "EZ 6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "EZ 60"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "E Series"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Familia"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Flair"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Flair Crossover"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Flair Wagon"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Lantis"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Laputa"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Luce"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Millenia"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "MPV"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "MX 3"));
                    //db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Cabriolet, "MX_5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "MX 6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "MX 30"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Navajo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Persona"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Premacy"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_2_Doors, "Proceed"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Proceed Levante"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Proceed Marvie"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Protege"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Revue"));
                    //db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Cabriolet, "Roadster"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "RX 5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "RX 7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "RX 8"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "R360"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Savanna RX 7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Scrum"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Sentia"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Spiano"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Tribute"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Verisa"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Xedos 6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Xedos 9"));
                }

                BrandId = QueryBrand.getId(db, "McLaren");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "MP4 12C"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "540C"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "570GT"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "570S"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "600LT"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "650S"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "675LT"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "720S"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "765LT"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Artura"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Elva"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "F1"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "GT"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "GTS"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "P1"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Senna"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "W1"));
                }

                BrandId = QueryBrand.getId(db, "MercedesBenz");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "190"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "190 S"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "220 W187"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "300 SLR"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "GLC Coupe AMG"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "AMG GT"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "AMG ONE"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "AMG PureSpeed"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "A Class"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "A Class AMG"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "B Class"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Citan"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "CLA"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "CLA AMG"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "CLC Class"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "CLE"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "CLE AMG"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "CLK AMG GTR"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "CLK Class"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "CLK Class AMG"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "CLS"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "CLS AMG"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "CL Class"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "CL Class AMG"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "C Class AMG"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "EQA"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "EQB"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "EQC"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "EQE"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "EQE AMG"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "EQE SUV"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "EQE SUV AMG"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "EQS"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "EQS AMG"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "EQS SUV"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "EQT"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "EQV"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "E Class"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "E Class AMG"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "GLA"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "GLA AMG"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "GLB"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "GLB AMG"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "GLC Coupe"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "GLC EQ"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "GLC"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "GLC AMG"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "GLE"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "GLE AMG"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "GLE Coupe"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "GLE Coupe AMG"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "GLK Class"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "GLS"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "GLS AMG"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "GL Class"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "GL Class AMG"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "G Class"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "G Class AMG"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "G Class AMG 6x6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Marco Polo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Maybach EQS SUV"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Maybach GLS"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Maybach G 650 Landaulet"));
                    //db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Cabriolet, "Maybach SL"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Metris"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "M Class"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "M Class AMG"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "R Class"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "R Class AMG"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Simplex"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "SLC"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "SLC AMG"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "SLK Class"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "SLK Class AMG"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "SLR McLaren"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "SLS AMG"));
                    //db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Cabriolet, "SL Class"));
                    //db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Cabriolet, "SL Class AMG"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Maybach S Class"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "S Class"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "S Class AMG"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Typ 630"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "T Class"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Vaneo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Viano"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Vito"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "V Class"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "W21"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "W29"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "W100"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "W105"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "W108"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "W110"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "W111"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "W114"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "W115"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "W120"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "W121"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "W123"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "W124"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "W128"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "W136"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "W138"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "W142"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "W180"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "W186"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "W188"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "W189"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "W191"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "W201"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "X Class"));
                }

                BrandId = QueryBrand.getId(db, "Mercury");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Capri"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Colony Park"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Cougar"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Eight"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Grand Marquis"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Marauder"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Mariner"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Marquis"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Milan"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Montego"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Monterey"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Mountaineer"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Mystique"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Sable"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Topaz"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Tracer"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Villager"));
                }

                BrandId = QueryBrand.getId(db, "MG");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "4 EV"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "5 EV"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "5 Scorpio"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Liftback, "6 Pro"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "8"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "350"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "550"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "750"));
                    //db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Cabriolet, "Cyberster"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "ES5"));
                    //db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Cabriolet, "F"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "GS"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "HS"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Maestro"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Metro"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "MGA"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "MGB"));
                    //db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Cabriolet, "Midget"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Montego"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Mulan"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "One"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Pilot"));
                    //db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Cabriolet, "RV8"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "RX5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "RX8"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "RX9"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "T60"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "TD Midget"));
                    //db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Cabriolet, "TF"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Xpower SV"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "ZR"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "ZS"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "ZT"));
                }

                BrandId = QueryBrand.getId(db, "Mini");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Aceman"));
                    //db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Cabriolet, "Cabrio"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Clubman"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Countryman"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Coupe"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Hatch"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Paceman"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Roadster"));
                }

                BrandId = QueryBrand.getId(db, "Mitsubishi");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "3000 GT"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "500"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Airtrek"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Aspire"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "ASX"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Attrage"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Challenger"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Chariot"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Colt"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Cordia"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Debonair"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Delica"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Delica D2"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Delica D3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Delica D5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Delica Mini"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Destinator"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Diamante"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Dignity"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Dingo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Dion"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Eclipse"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Eclipse Cross"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "eK Active"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "eK Classic"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "eK Custom"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "eK Space"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "eK Sport"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "eK Wagon"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Emeraude"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Endeavor"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Eterna"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Freeca"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "FTO"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Galant"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Galant Fortis"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Grandis"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "GTO"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "i"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "i MiEV"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Jeep J"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "L200"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "L300"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "L400"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Lancer"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Lancer Cargo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Lancer Evolution"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Lancer Ralliart"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Outlander"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Outlander Sport"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Pajero"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Pajero iO"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Pajero Junior"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Pajero Mini"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Pajero Pinin"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Pajero Sport"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Pistachio"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Proudia"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Raider"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "RVR"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Sapporo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Savrin"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Sigma"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Space Gear"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Space Runner"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Space Star"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Space Wagon"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Starion"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Strada"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Toppo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Town Box"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Tredia"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Triton"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Xforce"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Xpander"));
                }

                BrandId = QueryBrand.getId(db, "Mitsuoka");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Bubu Classic SSK"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Buddy"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Galue"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Galue 204"));
                    //db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Cabriolet, "Himiko"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Le Seyde"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Like"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "M55"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "MC 1"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Nouera"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Orochi"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Ray"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Rock Star"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Ryoga"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Ryugi"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Viewt"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Yuga"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Zero 1"));
                }

                BrandId = QueryBrand.getId(db, "Morgan");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "3 Wheeler"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "4x4"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Seater"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Aero Max"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Aero 8"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Aero Coupe"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Aero SuperSports"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Plus 4"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Plus 8"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Plus Six"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Roadster"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Supersport"));
                }

                BrandId = QueryBrand.getId(db, "Moskvich");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "3e"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "8"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "400"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "401"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "402"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "403"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "407"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "408"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "410"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "411"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "412"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "423"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "424"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "426"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "427"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_2_Doors, "430"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_2_Doors, "434P"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "2136"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "2137"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "2140"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "2141"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "2142"));
                    //db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Cabriolet, "Duet"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Ivan_Kalita"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Knyaz_Vladimir"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "M70"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Svyatogor"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Yuriy_Dolgorukiy"));
                }

                BrandId = QueryBrand.getId(db, "M Hero");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "I"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "917"));
                }

                BrandId = QueryBrand.getId(db, "Nio");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "EC6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "EC7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "EL6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "ES6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "ES7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "ES8"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "ET5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "ET7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "ET9"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Firefly"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Onvo L60"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Onvo L90"));
                }

                BrandId = QueryBrand.getId(db, "Nissan");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "100NX"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "180SX"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "200SX"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "240SX"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "280ZX"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "300ZX"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "350Z"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "370Z"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "AD"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Almera"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Almera Classic"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Almera Tino"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Altima"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Ariya"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Armada"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Auster"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Avenir"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Bassara"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "BE 1"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Bluebird"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Bluebird Maxima"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Bluebird Sylphy"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "Caravan"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Cedric"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Cefiro"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Cherry"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Cima"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "NV100 Clipper"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Clipper Rio"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Crew"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Cube"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Datsun"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Dayz"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Dayz Roox"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Dualis"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Elgrand"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Exa"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Expert"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Fairlady Z"));
                    //db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Cabriolet, "Figaro"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Frontier"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Fuga"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Gloria"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "GT R"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "Homy"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Hypermini"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Juke"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Juke Nismo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Kicks"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Kix"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Kubistar"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Lafesta"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Langley"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Lannia"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Largo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Latio"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Laurel"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Laurel Spirit"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Leaf"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Leopard"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Liberta Villa"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Liberty"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Livina"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Lucino"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Magnite"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "March"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Maxima"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Micra"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Mistral"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Moco"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Murano"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "N6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "N7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Navara Frontier"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Note"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "NP200"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "NP300"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "NV200"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "NV300"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "NV350 Caravan"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "NX Coupe"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Otti"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Pao"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Pathfinder"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Patrol"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Pino"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Pixo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Prairie"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Presage"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Presea"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "President"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "Primastar"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Primera"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Pulsar"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Qashqai"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Qashqai 2"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Quest"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Rasheen"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Rnessa"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "NRogue"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Rogue Sport"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Roox"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Safari"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Sakura"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Sentra"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Serena"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Silvia"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Skyline"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Skyline Crossover"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Stagea"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Stanza"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Sunny"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Sylphy"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Teana"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Terra"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Terrano"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Terrano Regulus"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Tiida"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Tino"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Titan"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "Urvan"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "Vanette"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Versa"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Versa Note"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Wingroad"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Xterra"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X Terra"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X Trail"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Z"));
                }

                BrandId = QueryBrand.getId(db, "Oldsmobile");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "442"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Achieva"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Alero"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Aurora"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Bravada"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Custom Cruiser"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Cutlass"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Cutlass Calais"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Cutlass Ciera"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Cutlass Supreme"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Delta 88"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Eighty Eight"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Firenza"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Intrigue"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Ninety Eight"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Omega"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Series 60"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Series 70"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Silhouette"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Starfire"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Toronado"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Vista Cruiser"));
                }

                BrandId = QueryBrand.getId(db, "Omoda");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "C5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "C7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "C9"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "E5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "S5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "S5 GT"));
                }

                BrandId = QueryBrand.getId(db, "Opel");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "4 8 PS"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Adam"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Admiral"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Agila"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Liftback, "Ampera"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Antara"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Ascona"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Astra"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Astra OPC"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Calibra"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Campo"));
                    //db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Cabriolet, "Cascada"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Combo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Commodore"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Corsa"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Corsa OPC"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Crossland X"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Diplomat"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Frontera"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Grandland"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "GT"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Insignia"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Liftback, "Insignia OPC"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Kadett"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Kapitan"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Karl"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Lotus Omega"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Manta"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Meriva"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Meriva OPC"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Mokka"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Monterey"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Monza"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Olympia"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Omega"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "P4"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Rekord"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Rocks Electric"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Senator"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Liftback, "Signum"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Sintra"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Speedster"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Super Six"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Tigra"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Vectra"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Liftback, "Vectra OPC"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Vita"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "Vivaro"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Zafira"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Zafira Life"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Zafira OPC"));
                }

                BrandId = QueryBrand.getId(db, "Ora");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "03"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Ballet Cat"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Black Cat"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Good Cat"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "iQ"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Lightning Cat"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "SAR Mecha Dragon"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "White Cat"));
                }

                BrandId = QueryBrand.getId(db, "Oshan");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "COS1"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Cosmos"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X5 Plus"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X7 Plus"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Z6"));
                }

                BrandId = QueryBrand.getId(db, "Oting");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Paladin"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Palasso"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Rich 7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Z9"));
                }

                BrandId = QueryBrand.getId(db, "Packard");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "200 250"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Caribbean"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Clipper"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Custom Eight"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "One Ten"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "One Twenty"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Six"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Super Eight"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Twelve"));
                }

                BrandId = QueryBrand.getId(db, "Pagani");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Huayra"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Utopia"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Zonda"));
                }

                BrandId = QueryBrand.getId(db, "Peugeot");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "104"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "106"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "107"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "108"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "201"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "202"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "203"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "204"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "205"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "205 GTi"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "206"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "207"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "207i Khodro"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "208"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "208 GTi"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "301"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "304"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "305"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "306"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "307"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "308"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "308 GTi"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "309"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "402"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "403"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "404"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "405"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "406"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "407"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "408"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "504"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "505"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "508"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "604"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "605"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "607"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "806"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "807"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "1007"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "2008"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "3008"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "4007"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "4008"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "5008"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Bipper"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Expert"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "iOn"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Landtrek"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Partner"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Pick Up"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "RCZ"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Rifter"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Traveller"));
                }

                BrandId = QueryBrand.getId(db, "Plymouth");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Acclaim"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Barracuda"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Breeze"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Caravelle"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Colt Vista"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Cranbrook"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "De Luxe"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Fury"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Gran Fury"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Horizon"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Laser"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Neon"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Prowler"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Reliant"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Road Runner"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Satellite"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Sundance"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Turismo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Valiant"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Volare"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Voyager"));
                }

                BrandId = QueryBrand.getId(db, "PolarStone");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "01"));
                }

                BrandId = QueryBrand.getId(db, "Polestar");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "1"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "2"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "4"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "5"));
                }

                BrandId = QueryBrand.getId(db, "Pontiac");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "6000"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Aztek"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Bonneville"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Catalina"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Fiero"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Firebird"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Firefly"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "G4"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "G5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "G6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "G8"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Grand AM"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Grand Prix"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "GTO"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Laurentian"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "LeMans"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Montana"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Parisienne"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Phoenix"));
                    //db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Cabriolet, "Solstice"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Sunbird"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Sunfire"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Sunrunner"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Tempest"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Torpedo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Torrent"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Trans Sport"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Vibe"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Wave"));
                }

                BrandId = QueryBrand.getId(db, "Porsche");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "356"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "718 Spyder"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "911"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "911 GT2"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "911 GT3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "911 R"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "911 ST"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "912"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "914"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "918 Spyder"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "924"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "928"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "944"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "959"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "968"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Boxster"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Carrera GT"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Cayenne"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Cayman"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Cayman GT4"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Macan"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Panamera"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Taycan"));
                }

                BrandId = QueryBrand.getId(db, "Proton");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_2_Doors, "Arena"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Exora"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Gen 2"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Inspira"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Iriz"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Juara"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Perdana"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Persona"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Preve"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Putra"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Saga"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Satria"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Savvy"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Tiara"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Waja"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Wira"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X50"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X70"));
                }

                BrandId = QueryBrand.getId(db, "Qiantu");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "K50"));
                }

                BrandId = QueryBrand.getId(db, "Qingling");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Taga H"));
                }

                BrandId = QueryBrand.getId(db, "Qoros");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "5"));
                }

                BrandId = QueryBrand.getId(db, "Qvale");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Mangusta"));
                }

                BrandId = QueryBrand.getId(db, "Ram");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "1500"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "ProMaster City"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Rampage"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "V1000"));
                }

                BrandId = QueryBrand.getId(db, "Ravon");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Gentra"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Matiz"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "RNexia R3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "R2"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "R4"));
                }

                BrandId = QueryBrand.getId(db, "Renault");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "4"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "4CV"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "8"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "9"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "10"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "11"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "12"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "14"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "15"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "16"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "17"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "18"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "19"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "20"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "21"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "25"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "40"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Alaskan"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Arkana"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Austral"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Avantime"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Boreal"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Captur"));
                    //db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Cabriolet, "Caravelle"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Celtaquatre"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "City K ZE"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Clio"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Clio RS"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Symbol"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Clio V6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Dauphine"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Dokker"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Duster"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Espace"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Express"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Floride"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Fluence"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Fregate"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Fuego"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Grand Koleos"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Kadjar"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Kangoo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Kaptur"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Kardian"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Kiger"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Koleos"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "KWID"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Laguna"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Latitude"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Lodgy"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Logan"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Lutecia"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Megane"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Megane E Tech"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Megane RS"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Modus"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "QM6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Rafale"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Rodeo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Safrane"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Sandero"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Sandero RS"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Scenic"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Sport Spider"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Symbioz"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Taliant"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Talisman"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "Trafic"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Triber"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Twingo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Twizy"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Vel Satis"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Vivastella"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Wind"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "ZOE"));
                }

                BrandId = QueryBrand.getId(db, "Rising Auto");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "F7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Marvel R"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "R7"));
                }

                BrandId = QueryBrand.getId(db, "Roewe");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "750"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Clever"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "D6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "D7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "E50"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "i5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "i6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "i6 Max"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "iMAX8"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "M7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Marvel X"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "RX3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "RX3 Pro"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "RX5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "RX5 Max"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "RX8"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "RX9"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Whale"));
                }

                BrandId = QueryBrand.getId(db, "Rolls Royce");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "20"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "20 25"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Tail"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Camargue"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Corniche"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Cullinan"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Dawn"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Ghost"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Park Ward"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Phantom"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Silver Cloud"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Silver Ghost"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Silver Seraph"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Silver Shadow"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Silver Spirit"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Silver Spur"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Silver Wraith"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Spectre"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Wraith"));
                }

                BrandId = QueryBrand.getId(db, "Rover");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "14"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "25"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "45"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "75"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "100"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "200"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "400"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "600"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "800"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Maestro"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Metro"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Mini"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Montego"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "P3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "P4"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "P6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "SD1"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Streetwise"));
                }

                BrandId = QueryBrand.getId(db, "Rox");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "01"));
                }

                BrandId = QueryBrand.getId(db, "Saab");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "90"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "93"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "95"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "96"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "99"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "600"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "900"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "9000"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "9 2X"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "9 3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "9 4X"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "9 5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "9 7X"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Sonett"));
                }

                BrandId = QueryBrand.getId(db, "Saipa");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Quick"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Saina"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Shahin"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Tiba"));
                }

                BrandId = QueryBrand.getId(db, "Samsung");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "QM3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "QM5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "QM6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "SM3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "SM5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "SM6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "SM7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "XM3"));
                }

                BrandId = QueryBrand.getId(db, "Saturn");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Astra"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Aura"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "ION"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "LS"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "LW"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Outlook"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Relay"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "SC"));
                    //db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Cabriolet, "Sky"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "SL"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "SW"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "VUE"));
                }

                BrandId = QueryBrand.getId(db, "Scion");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "FR S"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "iA"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "iM"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "iQ"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "tC"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "xA"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "xB"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "xD"));
                }

                BrandId = QueryBrand.getId(db, "Seres");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "M5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "M7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "M9"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "SF5"));
                }

                BrandId = QueryBrand.getId(db, "Shuang Huan");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Noble"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Sceo"));
                }

                BrandId = QueryBrand.getId(db, "Skoda");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "100 Series"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "105"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "120"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "1200"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "440"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "445"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Citigo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Elroq"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Elroq RS"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Enyaq"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Enyaq Coupe"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Enyaq Coupe RS"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Enyaq RS"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Fabia"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Fabia RS"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Favorit"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Felicia"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Forman"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Kamiq"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Karoq"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Kodiaq"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Kodiaq GT"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Kodiaq RS"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Kushaq"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Kylaq"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Octavia"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Octavia RS"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Popular"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Rapid"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Roomster"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Scala"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Slavia"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Superb"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Yeti"));
                }

                BrandId = QueryBrand.getId(db, "Skywell");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "ET5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "HT i"));
                }

                BrandId = QueryBrand.getId(db, "Smart");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Forfour"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Fortwo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "1"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Smart Roadster"));
                }

                BrandId = QueryBrand.getId(db, "Solaris");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "HC"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "HS"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "KRS"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "KRX"));
                }

                BrandId = QueryBrand.getId(db, "Sollers");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "SP7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "ST6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "ST8"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "ST9"));
                }

                BrandId = QueryBrand.getId(db, "Soueast");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "A5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "DX3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "DX5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "DX7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "DX8"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "DX8S"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Lioncel"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "S06"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "S07"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "S09"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Soveran"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "V3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "V5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "V6 Cross"));
                }

                BrandId = QueryBrand.getId(db, "SsangYong");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Actyon"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Actyon Sports"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Chairman"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Istana"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Kallista"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Korando"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Korando Family"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Korando Sports"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Korando Turismo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Kyron"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Musso"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Nomad"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Rexton"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Rexton Sports"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Rodius"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Stavic"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Tivoli"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "XLV"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Torres"));
                }

                BrandId = QueryBrand.getId(db, "Subaru");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "1000"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "360"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Alcyone"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Ascent"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Tribeca"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Baja"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Bighorn"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Bistro"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Brat"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "BRZ"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Subaru_Chiffon"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Crosstrek"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Dex"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "Dias Wagon"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Domingo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Exiga"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Forester"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Impreza"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Impreza WRX"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Impreza WRX STi"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Justy"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Legacy"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Legacy Lancaster"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Leone"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Levorg"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Libero"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Lucra"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Outback"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Pleo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Pleo Plus"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "R1"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "R2"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Rex"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "Sambar"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Solterra"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "Stella"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "SVX"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "Traviq"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Trezia"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Vivio"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "WRX"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "WRX STi"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "XT"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "XV"));
                }

                BrandId = QueryBrand.getId(db, "Suzuki");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Across"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Aerio"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Alto"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Alto_Lapin"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "APV"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Baleno"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Beidouxing"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Cappuccino"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Cara"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "Carry"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Celerio"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Cervo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Ciaz"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Cultus"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "DZire"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Eeco"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Equator"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Ertiga"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Escudo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Esteem"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Every"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "e Vitara"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Forenza"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Fronte"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Fronx"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Grand Vitara"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Hustler"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Ignis"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Jimny"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Kei"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Kizashi"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Landy"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Liana"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "MR Wagon"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Palette"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Reno"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Samurai"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Sidekick"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Solio"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Spacia"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Splash"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Swace"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Swift"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "SX4"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "S Presso"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Twin"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Verona"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Victoris"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Vitara"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Wagon_R"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Wagon_R_P"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Xbee"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "XL7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "X 90"));
                }

                BrandId = QueryBrand.getId(db, "SWM");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "G01"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "G01F"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "G03F"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "G05"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "G05 Pro"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Tiger"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Shineray X30"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X7"));
                }

                BrandId = QueryBrand.getId(db, "Tank");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "300"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "400"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "500"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "700"));
                }

                BrandId = QueryBrand.getId(db, "TagAZ (ТагАЗ)");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Aquila"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "C10"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "C190"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "C 30"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Vega"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Road Partner"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Tager"));
                }

                BrandId = QueryBrand.getId(db, "Tata");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Aria"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Curvv"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Estate"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Indica"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Indigo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Nano"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Safari"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Sierra"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Sumo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Sumo_Grande"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Telcoline"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Xenon"));
                }

                BrandId = QueryBrand.getId(db, "Tenet");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "T4"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "T7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "T8"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "T9"));
                }

                BrandId = QueryBrand.getId(db, "Tianma");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Century"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Dragon"));
                }

                BrandId = QueryBrand.getId(db, "Tianye");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Admiral"));
                }

                BrandId = QueryBrand.getId(db, "Tesla");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Cybertruck"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Model 3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Model S"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Model X"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Model Y"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Roadster"));
                }

                BrandId = QueryBrand.getId(db, "Toyota");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "2000GT"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "4Runner"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Agya"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Allex"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Allion"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Alphard"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Altezza"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Aqua"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Aristo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Aurion"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Auris"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Avalon"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Avanza"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Avensis"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Avensis Verso"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Aygo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Aygo X"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "bB"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Belta"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Blade"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Blizzard"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Brevis"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "bZ4X"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "bZ3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "bZ3C"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "bZ3X"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "bZ5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Caldina"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Cami"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Camry"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Camry Solara"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Carina"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Carina E"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Carina ED"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Cavalier"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Celica"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Celsior"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Century"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Chaser"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Classic"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Comfort"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "COMS"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Copen"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Corolla"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Corolla Cross"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Corolla II"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Corolla Levin"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Corolla Rumion"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Corolla Spacio"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Corolla Verso"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Corona"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Corona EXiV"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Corsa"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Cressida"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Cresta"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Crown"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Crown Kluger"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Crown Majesta"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Curren"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Cynos"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "CHR"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "C HRP"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Duet"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Echo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Esquire"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Estima"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Etios"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "FJ Cruiser"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Fortuner"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Frontlander"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "FunCargo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Gaia"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "GR86"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Grand HiAce"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Grand Highlander"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Granvia"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "GT86"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Harrier"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "HiAce"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Highlander"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Hilux"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Hilux Surf"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Innova"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Ipsum"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "iQ"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "ISis"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Ist"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Izoa"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Kluger"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Land Cruiser"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Land Cruiser Prado"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Levin"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Lite Ace"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Mark II"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Mark X"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Mark X ZiO"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "MasterAce Surf"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Matrix"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Mega Cruiser"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Mirai"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Model F"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "MR2"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "MR S"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Nadia"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Noah"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Opa"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Origin"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Paseo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Passo Sette"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Picnic"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Pixis Epoch"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Pixis Joy"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Pixis Mega"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Pixis Space"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Pixis Van"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Platz"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Porte"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Premio"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Previa"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Prius"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Prius v"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Prius Alpha"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Prius c"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "ProAce"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "ProAce City"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Probox"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Progres"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Pronard"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Publica"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Ractis"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Raize"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Raum"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "RAV4"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Regius"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "RegiusAce"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Roomy"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Rush"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Sai"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Scepter"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Sequoia"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Sera"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Sienna"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Sienta"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Soarer"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Soluna"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Spade"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Sparky"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Sports 800"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Sprinter"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Sprinter Carib"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Sprinter Marino"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Sprinter Trueno"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Starlet"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Starlet Cross"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Succeed"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Supra"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Tacoma"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Tank"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Tercel"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Touring HiAce"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "Town Ace"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Tundra"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Urban Cruiser"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Urban Cruiser Taisor"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Vanguard"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Vellfire"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Toyota Veloz"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Venza"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Verossa"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Verso"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Verso S"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Vios"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Vista"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Vitz"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Voltz"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Voxy"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Wigo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Wildlander"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "WiLL"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "WiLL Cypha"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Windom"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Wish"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "xA"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Yaris"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Yaris Cross"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Yaris Verso"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Zelas"));
                }

                BrandId = QueryBrand.getId(db, "UAZ (УАЗ)");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "3151"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "3153"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "3159"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "3160"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "3162 Simbir"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "469"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Astero"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Hunter"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Patriot"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Pickup"));
                }

                BrandId = QueryBrand.getId(db, "Vauxhall");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Adam"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Ampera"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Astra"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Carlton"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Cavalier"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Chevette"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "Combo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Corsa"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Firenza"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Frontera"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Insignia"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Lotus Carlton"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Meriva"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Mokka"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Monaro"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Omega"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Royale"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Tigra"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Vectra"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Velox"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Ventora"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Viceroy"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Victor"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Viva"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "Vivaro"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "VXR8"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Zafira"));
                }

                BrandId = QueryBrand.getId(db, "VAZ (ВАЗ)");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "1111 Oka"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "2101"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "2102"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "2103"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "2104"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "2105"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "2106"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "2107"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "2108"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "2109"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "21099"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "2110"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "2111"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "2112"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "2113"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "2114"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "2115"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "2120 Надежда"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "2121 4x4"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "2123"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "2129"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "2131 4x4"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Priora"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "2328"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "2329"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Aura"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Azimut"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "EL Lada"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "e-Largus"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Granta"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Iskra"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Kalina"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Largus"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "НИВА"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "НИВА Legend"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "НИВА Travel"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Revolution"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Vesta"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "XRAY"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X cross 5"));
                }

                BrandId = QueryBrand.getId(db, "Venucia");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "D60 Plus"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "VX6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "V Online"));
                }

                BrandId = QueryBrand.getId(db, "VGV");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Bolden"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "U70"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "U70 Pro"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "U75 Plus"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "VX7"));
                }

                BrandId = QueryBrand.getId(db, "Volga");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "C40"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "K30"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "K40"));
                }

                BrandId = QueryBrand.getId(db, "Volkswagen");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "181"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Amarok"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Arteon"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Arteon_R"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Atlas"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Atlas_Cross_Sport"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Beetle"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Bora"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Caddy"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "California"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Caravelle"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Corrado"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "C Trek"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Derby"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Eos"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "EuroVan"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Fox"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Gol"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Golf"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Golf Country"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Golf GTI"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Golf Plus"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Golf R"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Golf R32"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Golf Sportsvan"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "ID 3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "ID 4"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "ID 5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "ID 6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "ID 7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "ID Buzz"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "ID Unyx"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "ID Unyx_06"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Iltis"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Jetta"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "K70"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Karmann Ghia"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Lamando"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Lavida"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Lavida XR"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Lupo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Lupo GTI"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Magotan"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Multivan"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Parati"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Passat"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Passat CC"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Passat North America and China"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Phaeton"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Phideon"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Pointer"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Polo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Polo GTI"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Polo R_WRC"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Quantum"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Rabbit"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Routan"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Sagitar"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Santana"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Scirocco"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "Scirocco R"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Sharan"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "SpaceFox"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Tacqua"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Taigo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Taigun"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Talagon"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Taos"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Taro"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Tavendor"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Tayron"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Teramont"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Tharu"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Tharu XR"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Tiguan"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Tiguan R"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Touareg"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Touareg R"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Touran"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Transporter"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Type 1"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Type 166"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Type 2"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Type 3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Type 4"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Type 82"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "T Cross"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "T Roc"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "T Roc R"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Up"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Vento"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Viloran"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Voyage"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "XL1"));
                }

                BrandId = QueryBrand.getId(db, "Volvo");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "120 Series"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "140 Series"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "164"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "240 Series"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "260 Series"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "300 Series"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "440"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "460"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "480"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "66"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "740"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "760"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "780"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "850"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "940"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "960"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "C30"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "C40"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "C70"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "EC40"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "EM90"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "ES90"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "EX30"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "EX30 Cross Country"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "EX40"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "EX90"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Laplander"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "P1800"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "P1900"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "PV444"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "PV544"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "S40"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "S60"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "S60 Cross Country"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "S70"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "S80"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "S90"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "V40"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "V40 Cross Country"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "V50"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "V60"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "V60 Cross Country"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "V70"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "V90"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "V90 Cross Country"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "XC40"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "XC60"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "XC70"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "XC90"));
                }

                BrandId = QueryBrand.getId(db, "Vortex");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Corda"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Estina"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Tingo"));
                }

                BrandId = QueryBrand.getId(db, "Voyah");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Courage"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Dream"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Free"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Passion"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Taishan"));
                }

                BrandId = QueryBrand.getId(db, "Wartburg");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "1 3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "353"));
                }

                BrandId = QueryBrand.getId(db, "Weltmeister");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "E5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "EX5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "EX6 Plus"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "W6"));
                }

                BrandId = QueryBrand.getId(db, "Wey");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "05"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "07"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "80"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Coffee 01"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Gaoshan High Mountain"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Lanshan Blue Mountain"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Latte"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Macchiato"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Mocca"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "VV5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "VV6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "VV7"));
                }

                BrandId = QueryBrand.getId(db, "Willys");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "CJ"));
                    //db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Cabriolet, "Jeepster"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "MB"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Knight Model 20"));
                }

                BrandId = QueryBrand.getId(db, "Wuling");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Binguo"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Hongguang"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Hongguang Plus"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Hongguang S"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Hongguang V"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Jiachen"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Mini EV"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Starlight"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Starlight S"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Star Asta"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Sunshine"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Victory"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Xingchi"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Zhiguan EV"));
                }

                BrandId = QueryBrand.getId(db, "Xcite");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X Cross 7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X Cross 8"));
                }

                BrandId = QueryBrand.getId(db, "Xiaomi");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "SU7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "YU7"));
                }

                BrandId = QueryBrand.getId(db, "XinKai");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Pickup X3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "SR V X3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "SUV X3"));
                }

                BrandId = QueryBrand.getId(db, "Xpeng");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "G3"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "G6"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "G7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "G9"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Mona M03"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "P5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "P7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "P7i"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "P7P"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "X9"));
                }

                BrandId = QueryBrand.getId(db, "Yema");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "EC30"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Minivan, "Spica"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "T70"));
                }

                BrandId = QueryBrand.getId(db, "Yema");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "965"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "966"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "968"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Chance"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "1102 Tavriya"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "1103 Slavuta"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "1105 Dana"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Forza"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Lanos"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Sens"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Vida"));
                }

                BrandId = QueryBrand.getId(db, "Zeekr");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "001"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "007"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "009"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "7X"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "9X"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.StationWagon, "Mix"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "X"));
                }

                BrandId = QueryBrand.getId(db, "ZIL");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "111"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "114"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Coupe, "117"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "4104"));
                }

                BrandId = QueryBrand.getId(db, "ZIS");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "101"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "102"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "110"));
                }

                BrandId = QueryBrand.getId(db, "Zotye");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Coupa"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Domy X5"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Domy X7"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "E200"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Nomad RX6400"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "SR9"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "T300"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "T500"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "T600"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "T700"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "T800"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Hatchback, "Zotye_Z100"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Sedan, "Z300"));
                }

                BrandId = QueryBrand.getId(db, "ZX");
                if(BrandId != -1) {
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Admiral"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Van, "Grandlion"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Grand Tiger"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.SUV, "Landmark"));
                    db.execSQL(QueryModel.CreateInsert(BrandId, CarBody.Pickup_4_Doors, "Terralord"));
                }



                db.execSQL(QueryCompany.CREATE_TABLE);
                db.execSQL(QueryCompany.CreateInsert("Expert company", "", "", true));

                db.execSQL(QueryExpert.CREATE_TABLE);
                db.execSQL(QueryExpert.CreateInsert("Ivan Ivanov", "Senior Expert", "", true));

                db.execSQL(QueryCarPart.CREATE_TABLE);
                QueryCarPart.createSUV(db);
                QueryCarPart.createMinivan(db);
                QueryCarPart.createMicrovan(db);
                QueryCarPart.createSedan(db);
                QueryCarPart.createCoupe(db);
                QueryCarPart.createHatchback(db);
                QueryCarPart.createLiftback(db);
                QueryCarPart.createStationWagon(db);
                QueryCarPart.createPickup_4_Doors(db);
                QueryCarPart.createPickup_2_Doors(db);
                QueryCarPart.createVan(db);
                QueryCarPart.createCabriolet(db);

                db.execSQL(QueryCarPoint.CREATE_TABLE);

                {
                    int[] ids = QueryCarPart.getIds(db, CarBody.SUV);
                    for (int id : ids) {
                        QueryCarPoint.createSUV(db, id);
                    }
                }
                {
                    int[] ids = QueryCarPart.getIds(db, CarBody.Minivan);
                    for (int id : ids) {
                        QueryCarPoint.createMinivan(db, id);
                    }
                }
                {
                    int[] ids = QueryCarPart.getIds(db, CarBody.Microvan);
                    for (int id : ids) {
                        QueryCarPoint.createMicrovan(db, id);
                    }
                }
                {
                    int[] ids = QueryCarPart.getIds(db, CarBody.Sedan);
                    for (int id : ids) {
                        QueryCarPoint.createSedan(db, id);
                    }
                }
                {
                    int[] ids = QueryCarPart.getIds(db, CarBody.Coupe);
                    for (int id : ids) {
                        QueryCarPoint.createCoupe(db, id);
                    }
                }
                {
                    int[] ids = QueryCarPart.getIds(db, CarBody.Hatchback);
                    for (int id : ids) {
                        QueryCarPoint.createHatchback(db, id);
                    }
                }
                {
                    int[] ids = QueryCarPart.getIds(db, CarBody.Liftback);
                    for (int id : ids) {
                        QueryCarPoint.createLiftback(db, id);
                    }
                }
                {
                    int[] ids = QueryCarPart.getIds(db, CarBody.StationWagon);
                    for (int id : ids) {
                        QueryCarPoint.createStationWagon(db, id);
                    }
                }
                {
                    int[] ids = QueryCarPart.getIds(db, CarBody.Minivan);
                    for (int id : ids) {
                        QueryCarPoint.createMinivan(db, id);
                    }
                }

                {
                    int[] ids = QueryCarPart.getIds(db, CarBody.Pickup_4_Doors);
                    for (int id : ids) {
                        QueryCarPoint.createPickup_4_Doors(db, id);
                    }
                }
                {
                    int[] ids = QueryCarPart.getIds(db, CarBody.Pickup_2_Doors);
                    for (int id : ids) {
                        QueryCarPoint.createPickup_2_Doors(db, id);
                    }
                }
                {
                    int[] ids = QueryCarPart.getIds(db, CarBody.Cabriolet);
                    for (int id : ids) {
                        QueryCarPoint.createCabriolet(db, id);
                    }
                }
                {
                    int[] ids = QueryCarPart.getIds(db, CarBody.Van);
                    for (int id : ids) {
                        QueryCarPoint.createVan(db, id);
                    }
                }


                db.execSQL(QueryReport.CREATE_TABLE);
                db.execSQL(QueryMeasure.CREATE_TABLE);

                db.execSQL(QueryCarPartImg.CREATE_TABLE);

                db.execSQL(REPORT_IMG_CREATE_TABLE);

            }
            catch (Exception e)
            {
                ///LogAdapter.AddLine(" . База данных не работает: " + e.getMessage());
                //LogUtil.d(" . DB FAILED: " + e);
            }
            return 0;
        }

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
        }

        @Override
        protected void onPostExecute(Integer result) {
            if(mSuccess != null)
            {
                mSuccess.onEvent();
            }

        }
    }

    public void createBrands(SQLiteDatabase db)
    {
        db.execSQL(QueryBrand.CREATE_TABLE);
        db.execSQL(QueryBrand.CreateInsert("Abarth"));
        db.execSQL(QueryBrand.CreateInsert("AC"));
        db.execSQL(QueryBrand.CreateInsert("Acura"));
        db.execSQL(QueryBrand.CreateInsert("Aito"));
        db.execSQL(QueryBrand.CreateInsert("Alfa Romeo"));
        db.execSQL(QueryBrand.CreateInsert("Alpina"));
        db.execSQL(QueryBrand.CreateInsert("Alpine"));
        db.execSQL(QueryBrand.CreateInsert("AMC"));
        db.execSQL(QueryBrand.CreateInsert("Asia"));
        db.execSQL(QueryBrand.CreateInsert("Aston Martin"));
        db.execSQL(QueryBrand.CreateInsert("Audi"));
        db.execSQL(QueryBrand.CreateInsert("Aurus"));
        db.execSQL(QueryBrand.CreateInsert("Avatr"));
        db.execSQL(QueryBrand.CreateInsert("BAIC"));
        db.execSQL(QueryBrand.CreateInsert("Baojun"));
        db.execSQL(QueryBrand.CreateInsert("BAW"));
        db.execSQL(QueryBrand.CreateInsert("Belgee"));
        db.execSQL(QueryBrand.CreateInsert("Bentley"));
        db.execSQL(QueryBrand.CreateInsert("Bestune"));
        db.execSQL(QueryBrand.CreateInsert("BMW"));
        db.execSQL(QueryBrand.CreateInsert("Borgward"));
        db.execSQL(QueryBrand.CreateInsert("Brilliance"));
        db.execSQL(QueryBrand.CreateInsert("Bugatti"));
        db.execSQL(QueryBrand.CreateInsert("Buick"));
        db.execSQL(QueryBrand.CreateInsert("BYD"));
        db.execSQL(QueryBrand.CreateInsert("Changan"));
        db.execSQL(QueryBrand.CreateInsert("Changhe"));
        db.execSQL(QueryBrand.CreateInsert("Chery"));
        db.execSQL(QueryBrand.CreateInsert("Chevrolet"));
        db.execSQL(QueryBrand.CreateInsert("Chrysler"));
        db.execSQL(QueryBrand.CreateInsert("Citroen"));
        db.execSQL(QueryBrand.CreateInsert("Cupra"));
        db.execSQL(QueryBrand.CreateInsert("Dacia"));
        db.execSQL(QueryBrand.CreateInsert("Dadi"));
        db.execSQL(QueryBrand.CreateInsert("Daewoo"));
        db.execSQL(QueryBrand.CreateInsert("Daihatsu"));
        db.execSQL(QueryBrand.CreateInsert("Datsun"));
        db.execSQL(QueryBrand.CreateInsert("DeLorean"));
        db.execSQL(QueryBrand.CreateInsert("Denza"));
        db.execSQL(QueryBrand.CreateInsert("Derways"));
        db.execSQL(QueryBrand.CreateInsert("Dodge"));
        db.execSQL(QueryBrand.CreateInsert("Dongfeng"));
        db.execSQL(QueryBrand.CreateInsert("Doninvest"));
        db.execSQL(QueryBrand.CreateInsert("DW Hower"));
        db.execSQL(QueryBrand.CreateInsert("Eagle"));
        db.execSQL(QueryBrand.CreateInsert("Eonyx"));
        db.execSQL(QueryBrand.CreateInsert("Evolute"));
        db.execSQL(QueryBrand.CreateInsert("Exeed"));
        db.execSQL(QueryBrand.CreateInsert("FAW"));
        db.execSQL(QueryBrand.CreateInsert("Ferrari"));
        db.execSQL(QueryBrand.CreateInsert("Fiat"));
        db.execSQL(QueryBrand.CreateInsert("Ford"));
        db.execSQL(QueryBrand.CreateInsert("Forthing"));
        db.execSQL(QueryBrand.CreateInsert("Foton"));
        db.execSQL(QueryBrand.CreateInsert("GAC"));
        db.execSQL(QueryBrand.CreateInsert("GAZ (ГАЗ)"));
        db.execSQL(QueryBrand.CreateInsert("Geely"));
        db.execSQL(QueryBrand.CreateInsert("Genesis"));
        db.execSQL(QueryBrand.CreateInsert("Geo"));
        db.execSQL(QueryBrand.CreateInsert("GMC"));
        db.execSQL(QueryBrand.CreateInsert("Great Wall"));
        db.execSQL(QueryBrand.CreateInsert("Hafei"));
        db.execSQL(QueryBrand.CreateInsert("Haima"));
        db.execSQL(QueryBrand.CreateInsert("Haval"));
        db.execSQL(QueryBrand.CreateInsert("Hawtai"));
        db.execSQL(QueryBrand.CreateInsert("HiPhi"));
        db.execSQL(QueryBrand.CreateInsert("Honda"));
        db.execSQL(QueryBrand.CreateInsert("Hongqi"));
        db.execSQL(QueryBrand.CreateInsert("Hozon"));
        db.execSQL(QueryBrand.CreateInsert("Hummer"));
        db.execSQL(QueryBrand.CreateInsert("Hycan"));
        db.execSQL(QueryBrand.CreateInsert("Hyperion"));
        db.execSQL(QueryBrand.CreateInsert("Hyundai"));
        db.execSQL(QueryBrand.CreateInsert("iCar"));
        db.execSQL(QueryBrand.CreateInsert("IG"));
        db.execSQL(QueryBrand.CreateInsert("IM Motors"));
        db.execSQL(QueryBrand.CreateInsert("Ineos"));
        db.execSQL(QueryBrand.CreateInsert("Infiniti"));
        db.execSQL(QueryBrand.CreateInsert("IranKhodro"));
        db.execSQL(QueryBrand.CreateInsert("Isuzu"));
        db.execSQL(QueryBrand.CreateInsert("Iveco"));
        db.execSQL(QueryBrand.CreateInsert("JAC"));
        db.execSQL(QueryBrand.CreateInsert("Jaecoo"));
        db.execSQL(QueryBrand.CreateInsert("Jaguar"));
        db.execSQL(QueryBrand.CreateInsert("Jeep"));
        db.execSQL(QueryBrand.CreateInsert("JETOUR"));
        db.execSQL(QueryBrand.CreateInsert("Jetta"));
        db.execSQL(QueryBrand.CreateInsert("Jinbei"));
        db.execSQL(QueryBrand.CreateInsert("JMC"));
        db.execSQL(QueryBrand.CreateInsert("Kaiyi"));
        db.execSQL(QueryBrand.CreateInsert("KGM"));
        db.execSQL(QueryBrand.CreateInsert("Kia"));
        db.execSQL(QueryBrand.CreateInsert("Knewstar"));
        db.execSQL(QueryBrand.CreateInsert("Koenigsegg"));
        db.execSQL(QueryBrand.CreateInsert("Lamborghini"));
        db.execSQL(QueryBrand.CreateInsert("Lancia"));
        db.execSQL(QueryBrand.CreateInsert("Landwind"));
        db.execSQL(QueryBrand.CreateInsert("LandRover"));
        db.execSQL(QueryBrand.CreateInsert("Leapmotor"));
        db.execSQL(QueryBrand.CreateInsert("Lexus"));
        db.execSQL(QueryBrand.CreateInsert("Lifan"));
        db.execSQL(QueryBrand.CreateInsert("Lincoln"));
        db.execSQL(QueryBrand.CreateInsert("Livan"));
        db.execSQL(QueryBrand.CreateInsert("Lixiang"));
        db.execSQL(QueryBrand.CreateInsert("Lotus"));
        db.execSQL(QueryBrand.CreateInsert("LuAZ (ЛуАЗ)"));
        db.execSQL(QueryBrand.CreateInsert("Luxgen"));
        db.execSQL(QueryBrand.CreateInsert("Lynk & Co"));
        db.execSQL(QueryBrand.CreateInsert("Marussia"));
        db.execSQL(QueryBrand.CreateInsert("Maserati"));
        db.execSQL(QueryBrand.CreateInsert("Maxus"));
        db.execSQL(QueryBrand.CreateInsert("Maybach"));
        db.execSQL(QueryBrand.CreateInsert("Mazda"));
        db.execSQL(QueryBrand.CreateInsert("McLaren"));
        db.execSQL(QueryBrand.CreateInsert("MercedesBenz"));
        db.execSQL(QueryBrand.CreateInsert("Mercury"));
        db.execSQL(QueryBrand.CreateInsert("MG"));
        db.execSQL(QueryBrand.CreateInsert("Mini"));
        db.execSQL(QueryBrand.CreateInsert("Mitsubishi"));
        db.execSQL(QueryBrand.CreateInsert("Mitsuoka"));
        db.execSQL(QueryBrand.CreateInsert("Morgan"));
        db.execSQL(QueryBrand.CreateInsert("Moskvich"));
        db.execSQL(QueryBrand.CreateInsert("M Hero"));
        db.execSQL(QueryBrand.CreateInsert("Nio"));
        db.execSQL(QueryBrand.CreateInsert("Nissan"));
        db.execSQL(QueryBrand.CreateInsert("Oldsmobile"));
        db.execSQL(QueryBrand.CreateInsert("Omoda"));
        db.execSQL(QueryBrand.CreateInsert("Opel"));
        db.execSQL(QueryBrand.CreateInsert("Ora"));
        db.execSQL(QueryBrand.CreateInsert("Oshan"));
        db.execSQL(QueryBrand.CreateInsert("Oting"));
        db.execSQL(QueryBrand.CreateInsert("Packard"));
        db.execSQL(QueryBrand.CreateInsert("Pagani"));
        db.execSQL(QueryBrand.CreateInsert("Peugeot"));
        db.execSQL(QueryBrand.CreateInsert("Plymouth"));
        db.execSQL(QueryBrand.CreateInsert("PolarStone"));
        db.execSQL(QueryBrand.CreateInsert("Polestar"));
        db.execSQL(QueryBrand.CreateInsert("Pontiac"));
        db.execSQL(QueryBrand.CreateInsert("Porsche"));
        db.execSQL(QueryBrand.CreateInsert("Proton"));
        db.execSQL(QueryBrand.CreateInsert("Qiantu"));
        db.execSQL(QueryBrand.CreateInsert("Qingling"));
        db.execSQL(QueryBrand.CreateInsert("Qoros"));
        db.execSQL(QueryBrand.CreateInsert("Qvale"));
        db.execSQL(QueryBrand.CreateInsert("Ram"));
        db.execSQL(QueryBrand.CreateInsert("Ravon"));
        db.execSQL(QueryBrand.CreateInsert("Renault"));
        db.execSQL(QueryBrand.CreateInsert("Rising Auto"));
        db.execSQL(QueryBrand.CreateInsert("Roewe"));
        db.execSQL(QueryBrand.CreateInsert("Rolls Royce"));
        db.execSQL(QueryBrand.CreateInsert("Rover"));
        db.execSQL(QueryBrand.CreateInsert("Rox"));
        db.execSQL(QueryBrand.CreateInsert("Saab"));
        db.execSQL(QueryBrand.CreateInsert("Saipa"));
        db.execSQL(QueryBrand.CreateInsert("Samsung"));
        db.execSQL(QueryBrand.CreateInsert("Saturn"));
        db.execSQL(QueryBrand.CreateInsert("Scion"));
        db.execSQL(QueryBrand.CreateInsert("SEAT"));
        db.execSQL(QueryBrand.CreateInsert("Seres"));
        db.execSQL(QueryBrand.CreateInsert("Shuang Huan"));
        db.execSQL(QueryBrand.CreateInsert("Skoda"));
        db.execSQL(QueryBrand.CreateInsert("Skywell"));
        db.execSQL(QueryBrand.CreateInsert("Smart"));
        db.execSQL(QueryBrand.CreateInsert("Solaris"));
        db.execSQL(QueryBrand.CreateInsert("Sollers"));
        db.execSQL(QueryBrand.CreateInsert("Soueast"));
        db.execSQL(QueryBrand.CreateInsert("SsangYong"));
        db.execSQL(QueryBrand.CreateInsert("Subaru"));
        db.execSQL(QueryBrand.CreateInsert("Suzuki"));
        db.execSQL(QueryBrand.CreateInsert("SWM"));
        db.execSQL(QueryBrand.CreateInsert("Tank"));
        db.execSQL(QueryBrand.CreateInsert("TagAZ (ТагАЗ)"));
        db.execSQL(QueryBrand.CreateInsert("Tata"));
        db.execSQL(QueryBrand.CreateInsert("Tenet"));
        db.execSQL(QueryBrand.CreateInsert("Tesla"));
        db.execSQL(QueryBrand.CreateInsert("Tianma"));
        db.execSQL(QueryBrand.CreateInsert("Tianye"));
        db.execSQL(QueryBrand.CreateInsert("Toyota"));
        db.execSQL(QueryBrand.CreateInsert("UAZ (УАЗ)"));
        db.execSQL(QueryBrand.CreateInsert("Vauxhall"));
        db.execSQL(QueryBrand.CreateInsert("VAZ (ВАЗ)"));
        db.execSQL(QueryBrand.CreateInsert("Venucia"));
        db.execSQL(QueryBrand.CreateInsert("VGV"));
        db.execSQL(QueryBrand.CreateInsert("Volga"));
        db.execSQL(QueryBrand.CreateInsert("Volkswagen"));
        db.execSQL(QueryBrand.CreateInsert("Volvo"));
        db.execSQL(QueryBrand.CreateInsert("Vortex"));
        db.execSQL(QueryBrand.CreateInsert("Voyah"));
        db.execSQL(QueryBrand.CreateInsert("Wartburg"));
        db.execSQL(QueryBrand.CreateInsert("Weltmeister"));
        db.execSQL(QueryBrand.CreateInsert("Wey"));
        db.execSQL(QueryBrand.CreateInsert("Willys"));
        db.execSQL(QueryBrand.CreateInsert("Wuling"));
        db.execSQL(QueryBrand.CreateInsert("Xcite"));
        db.execSQL(QueryBrand.CreateInsert("Xiaomi"));
        db.execSQL(QueryBrand.CreateInsert("XinKai"));
        db.execSQL(QueryBrand.CreateInsert("Xpeng"));
        db.execSQL(QueryBrand.CreateInsert("Yema"));
        db.execSQL(QueryBrand.CreateInsert("ZAZ"));
        db.execSQL(QueryBrand.CreateInsert("Zeekr"));
        db.execSQL(QueryBrand.CreateInsert("ZIL"));
        db.execSQL(QueryBrand.CreateInsert("ZIS"));
        db.execSQL(QueryBrand.CreateInsert("Zotye"));
        db.execSQL(QueryBrand.CreateInsert("ZX"));
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        ReportDbHelper.CreateDbTask createDbTask = new ReportDbHelper.CreateDbTask();
        createDbTask.execute(db);

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        try
        {
            db.execSQL(QueryBrand.EXISTS_TABLE);
            db.execSQL(QueryCarBody.EXISTS_TABLE);
            db.execSQL(QueryModel.EXISTS_TABLE);
            db.execSQL(QueryCompany.EXISTS_TABLE);
            db.execSQL(QueryExpert.EXISTS_TABLE);
            db.execSQL(QueryCarPart.EXISTS_TABLE);
            db.execSQL(QueryCarPart.EXISTS_TABLE);

            db.execSQL(QueryReport.EXISTS_TABLE);
            db.execSQL(QueryMeasure.EXISTS_TABLE);

            db.execSQL(QueryCarPartImg.EXISTS_TABLE);

            db.execSQL(REPORT_IMG_EXISTS_TABLE);

            onCreate(db);
        }
        catch (Exception e)
        {
            LogAdapter.AddLine(" . База данных не работает: " + e.getMessage());
        }
    }
}
