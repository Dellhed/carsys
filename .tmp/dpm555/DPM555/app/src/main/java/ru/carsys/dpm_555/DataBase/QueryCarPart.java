package ru.carsys.dpm_555.DataBase;

import android.annotation.SuppressLint;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import ru.carsys.dpm_555.R;

public class QueryCarPart {
    public static final String EXISTS_TABLE = "DROP TABLE IF EXISTS [main].[" + CarPart.TABLE_NAME + "];";


    /**
     * Table creation query string "car_part"
     **/
    public static final String CREATE_TABLE = "CREATE TABLE [main].[" + CarPart.TABLE_NAME + "] (" +
            "[" + CarPart.ID + "] INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE, " +
            "[" + CarPart.CAR_BODY_ID + "] INTEGER NOT NULL REFERENCES [" + CarBody.TABLE_NAME + "]([" + CarBody.ID + "]) ON DELETE RESTRICT ON UPDATE CASCADE, " +
            "[" + CarPart.NAME_RES_ID + "] INTEGER(11), " +
            "[" + CarPart.PART_NAME + "] CHAR(32), " +
            "[" + CarPart.PART_HIDE_NAME + "] CHAR(32), " +
            "[" + CarPart.X + "] FLOAT, " +
            "[" + CarPart.Y + "] FLOAT, " +
            "[" + CarPart.Z + "] FLOAT, " +
            "[" + CarPart.ANGLE + "] FLOAT, " +
            "[" + CarPart.IS_PART + "] BOOLEAN, " +
            "[" + CarPart.CAR_SIDE + "] INTEGER(11));";

    public static String CreateInsert(int CarBodyId, int NameResId, String PartName, String PartHideName, float X, float Y, float Z, float Angle, boolean IsPart, int CarSide)
    {
        return "INSERT INTO " + CarPart.TABLE_NAME +
                " (" +
                CarPart.CAR_BODY_ID + ", " +
                CarPart.NAME_RES_ID + ", " +
                CarPart.PART_NAME + ", " +
                CarPart.PART_HIDE_NAME + ", " +
                CarPart.X + ", " +
                CarPart.Y + ", " +
                CarPart.Z + ", " +
                CarPart.ANGLE + ", " +
                CarPart.IS_PART + ", " +
                CarPart.CAR_SIDE +
                ") VALUES (" +
                CarBodyId + ", " +
                NameResId + ", " +
                "'" + PartName + "', " +
                "'" + PartHideName + "', " +
                X + ", " +
                Y + ", " +
                Z + ", " +
                Angle + ", " +
                IsPart + ", " +
                CarSide + ");";
    }

    @SuppressLint("Range")
    public static int getId(SQLiteDatabase db, int CarBodyId, int ResNameId)
    {
        String Query = "SELECT * FROM " + CarPart.TABLE_NAME + " WHERE " + CarPart.CAR_BODY_ID + "=" + CarBodyId + " AND " + CarPart.NAME_RES_ID + "=" + ResNameId;
        //Log.i(TAG, " . Query: \"" + Query + "\"");
        Cursor cursor = db.rawQuery(Query, null);
        if (cursor.moveToFirst())
        {
            return cursor.getInt(cursor.getColumnIndex(CarPart.ID));
        }

        return -1;
    }

    @SuppressLint("Range")
    public static int[] getIds(SQLiteDatabase db, int CarBodyId)
    {
        int[] IDs;
        String Query = "SELECT * FROM " + CarPart.TABLE_NAME + " WHERE " + CarPart.CAR_BODY_ID + "=" + CarBodyId;
        //Log.i(TAG, " . Query: \"" + Query + "\"");
        Cursor cursor = db.rawQuery(Query, null);
        IDs = new int[cursor.getCount()];
        int i = 0;
        while (cursor.moveToNext())
        {
            IDs[i++] = cursor.getInt(cursor.getColumnIndex(CarPart.ID));
        }
        return IDs;
    }

    public static void createSUV(SQLiteDatabase db)
    {
        // SUV
        db.execSQL(QueryCarPart.CreateInsert(CarBody.SUV, R.string.RightFrontFender, "RightFrontFender", "", -311.83334f, 311.0f, 4.5f, 0f, false, (1 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.SUV, R.string.RightFrontDoor, "RightFrontDoor", "" ,-79.79134f, 332.042f, 4.5f, 0f, false, (2 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.SUV, R.string.RightBackDoor, "RightBackDoor", "", 119.333336f, 309.66666f, 4.5f, 0f, false, (3 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.SUV, R.string.RightBackFender, "RightBackFender", "",261.83334f, 314.65268f, 4.0f, 0f, false, (4 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.SUV, R.string.RightFrontDoorFrame, "RightFrontDoorFrame", "RightFrontGlass", -61.333332f, 318.33334f, 4.0f,0f,  false, (5 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.SUV, R.string.RightBackDoorFrame, "RightBackDoorFrame", "RightRearGlass",105.333336f, 325.66666f, 4.0f, 0f, false, (6 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.SUV, R.string.RightPillar1, "RightPillar1","", 30.666666f, 237.0f, 2.5f, 0f, false, (7 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.SUV, R.string.RightPillar2, "RightPillar2","", 27.666666f, 332.5f, 4.0f, 0f, false, (8 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.SUV, R.string.RightRockerPanel, "RightRockerPanel","", -20.666666f, 178.0f, 3.0f, 0.0f, false, (9 | CarPart.SIDE_RIGHT)));

        db.execSQL(QueryCarPart.CreateInsert(CarBody.SUV, R.string.LeftFrontFender, "LeftFrontFender","", 311.83334f, 311.0f, 4.5f, 180f, false, (1 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.SUV, R.string.LeftFrontDoor, "LeftFrontDoor","", 79.79134f, 332.042f, 4.5f, 180f,false, (2 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.SUV, R.string.LeftBackDoor, "LeftBackDoor", "",-119.333336f, 309.66666f, 4.4f, 180f,false, (3 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.SUV, R.string.LeftBackFender, "LeftBackFender","", -261.83334f, 314.65268f, 4.0f, 180f,false, (4 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.SUV, R.string.LeftFrontDoorFrame, "LeftFrontDoorFrame", "LeftFrontGlass",61.333332f, 318.33334f, 4.0f, 180f,false, (5 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.SUV, R.string.LeftBackDoorFrame, "LeftBackDoorFrame", "LeftRealGlass",-105.333336f, 325.66666f, 4.0f, 180f,false, (6 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.SUV, R.string.LeftPillar1, "LeftPillar1", "",-30.666666f, 237.0f, 2.5f, 180f,false, (7 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.SUV, R.string.LeftPillar2, "LeftPillar2", "",-27.666666f, 332.5f, 4.0f, 180f,false, (8 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.SUV, R.string.LeftRockerPanel, "LeftRockerPanel", "",20.666666f, 178.0f, 3.0f, 180f,false, (9 | CarPart.SIDE_LEFT)));

        db.execSQL(QueryCarPart.CreateInsert(CarBody.SUV, R.string.Hood, "Hood", "",-249.01172f, 0f, 3.5f, 0f,false, (10 | CarPart.SIDE_UPPER)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.SUV, R.string.EngineCompartment, "EngineCompartment", "HoodLines",-249.01172f, 0f, 3.5f, 0f, false, (11 | CarPart.SIDE_UPPER)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.SUV, R.string.TrunkLid, "TrunkLid", "",0f, 500.0f, 3.5f, 90f, false, (12 | CarPart.SIDE_UPPER)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.SUV, R.string.Trunk, "Trunk","TrunkLidPart", 0f, 500.0f, 3.2f, 90f,false, (13 | CarPart.SIDE_UPPER)));

        db.execSQL(QueryCarPart.CreateInsert(CarBody.SUV, R.string.Roof, "Roof", "",97.0f, 0f, 3.0f, 0f, false, (14 | CarPart.SIDE_UPPER)));
    }

    public static void createSedan(SQLiteDatabase db)
    {
        // SEDAN
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Sedan, R.string.RightFrontFender, "RightFrontFender","", -274.42438f, 320.64148f, 4.2f, 0f, false, (1 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Sedan, R.string.RightFrontDoor, "RightFrontDoor","", -75.581245f, 308.2493f, 4.0f, 0f, false, (2 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Sedan, R.string.RightBackDoor, "RightBackDoor","", 120.948166f, 327.85715f, 4.2f, 0f, false, (3 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Sedan, R.string.RightBackFender, "RightBackFender","", 232.3011f, 277.83755f, 3.5f, 0f, false, (4 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Sedan, R.string.RightFrontDoorFrame, "RightFrontDoorFrame","RightFrontGlass", -66.75023f, 342.87698f, 4.0f, 0f, false, (5 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Sedan, R.string.RightBackDoorFrame, "RightBackDoorFrame","RightRearGlass", 113.17134f, 347.73975f, 4.0f,0f,  false, (6 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Sedan, R.string.RightPillar1, "RightPillar1","", -158.88748f, 549.5633f, 5.5f, 0f, false, (7 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Sedan, R.string.RightPillar2, "RightPillar2","", 61.42624f, 418.6417f, 4.0f, 0f, false, (10 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Sedan, R.string.RightPillar3, "RightPillar3","", 292.01447f, 501.46524f, 5.0f, 0f, false, (9 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Sedan, R.string.RightPillar4, "RightPillar4","", 44.485065f, 344.28876f, 4.0f, 0f, false, (8 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Sedan, R.string.RightRockerPanel, "RightRockerPanel","", -11.16619f, 210.22206f, 3.0f, 0f, false, (11 | CarPart.SIDE_RIGHT)));

        db.execSQL(QueryCarPart.CreateInsert(CarBody.Sedan, R.string.LeftFrontFender, "LeftFrontFender","", 274.42438f, 320.64148f, 4.2f, 180f, false, (1 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Sedan, R.string.LeftFrontDoor, "LeftFrontDoor","", 75.581245f, 308.2493f, 4.0f, 180f,false, (2 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Sedan, R.string.LeftBackDoor, "LeftBackDoor","", -120.948166f, 327.85715f, 4.2f, 180f,false, (3 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Sedan, R.string.LeftBackFender, "LeftBackFender","", -232.3011f, 277.83755f, 3.5f, 180f,false, (4 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Sedan, R.string.LeftFrontDoorFrame, "LeftFrontDoorFrame","LeftFrontGlass", 66.75023f, 342.87698f, 4.0f, 180f,false, (5 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Sedan, R.string.LeftBackDoorFrame, "LeftBackDoorFrame","LeftRealGlass", -113.17134f, 347.73975f, 4.0f, 180f,false, (6 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Sedan, R.string.LeftPillar1, "LeftPillar1","", 158.88748f, 549.5633f, 5.5f, 180f,false, (7 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Sedan, R.string.LeftPillar2, "LeftPillar2","", -61.42624f, 418.6417f, 4.0f, 180f,false, (10 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Sedan, R.string.LeftPillar3, "LeftPillar3","", -292.01447f, 501.46524f, 5.0f, 180f,false, (9 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Sedan, R.string.LeftPillar4, "LeftPillar4","", -44.485065f, 344.28876f, 4.0f, 180f,false, (8 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Sedan, R.string.LeftRockerPanel, "LeftRockerPanel","", 11.16619f, 210.22206f, 3.0f, 180f,false, (11 | CarPart.SIDE_LEFT)));

        db.execSQL(QueryCarPart.CreateInsert(CarBody.Sedan, R.string.Hood, "Hood","", -238.90881f, -10.4598465f, 3.2f, 0f,false, (12 | CarPart.SIDE_UPPER)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Sedan, R.string.EngineCompartment, "EngineCompartment","HoodPart", -238.90881f, -10.4598465f, 3.2f, 0f,false, (13 | CarPart.SIDE_UPPER)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Sedan, R.string.TrunkLid, "TrunkLid","", 266.67734f, -15.479435f, 3.2f, 0f,false, (14 | CarPart.SIDE_UPPER)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Sedan, R.string.Trunk, "Trunk","TrunkLidPart", 266.67734f, -15.479435f, 3.2f, 0f,false, (15 | CarPart.SIDE_UPPER)));

        db.execSQL(QueryCarPart.CreateInsert(CarBody.Sedan, R.string.Roof, "Roof","", 41.816444f, -21.753944f, 3.2f, 0f,false, (16 | CarPart.SIDE_UPPER)));
    }

    public static void createHatchback(SQLiteDatabase db)
    {
        // Hatchback
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Hatchback, R.string.RightFrontFender, "RightFrontFender","", -267.5f, 357.0f, 4.5f, 0f, false, (1 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Hatchback, R.string.RightFrontDoor, "RightFrontDoor","", -60.458008f, 363.37534f, 4.5f, 0f, false, (2 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Hatchback, R.string.RightBackDoor, "RightBackDoor","", 164.66667f, 378.66666f, 4.5f, 0f, false, (3 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Hatchback, R.string.RightBackFender, "RightBackFender","", 261.83334f, 314.65268f, 4.0f, 0f, false, (4 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Hatchback, R.string.RightFrontDoorFrame, "RightFrontDoorFrame","RightFrontGlass", -54.839844f, 346.0f, 4.0f,0f,  false, (5 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Hatchback, R.string.RightBackDoorFrame, "RightBackDoorFrame","RightRearGlass", 144.66667f, 356.0f, 4.0f, 0f, false, (6 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Hatchback, R.string.RightPillar1, "RightPillar1","", 30.666666f, 237.0f, 2.5f, 0f, false, (7 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Hatchback, R.string.RightPillar2, "RightPillar2","", 61.0f, 359.5f, 4.0f, 0f, false, (8 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Hatchback, R.string.RightRockerPanel, "RightRockerPanel","", 9.666667f, 206.66667f, 3.0f, 0.0f, false, (9 | CarPart.SIDE_RIGHT)));

        db.execSQL(QueryCarPart.CreateInsert(CarBody.Hatchback, R.string.LeftFrontFender, "LeftFrontFender","", 267.5f, 357.0f, 4.5f, 180f, false, (1 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Hatchback, R.string.LeftFrontDoor, "LeftFrontDoor","", 60.458008f, 363.37534f, 4.5f, 180f,false, (2 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Hatchback, R.string.LeftBackDoor, "LeftBackDoor","", -164.66667f, 378.66666f, 4.5f, 180f,false, (3 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Hatchback, R.string.LeftBackFender, "LeftBackFender","", -261.83334f, 314.65268f, 4.0f, 180f,false, (4 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Hatchback, R.string.LeftFrontDoorFrame, "LeftFrontDoorFrame","LeftFrontGlass", 54.839844f, 346.0f, 4.0f, 180f,false, (5 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Hatchback, R.string.LeftBackDoorFrame, "LeftBackDoorFrame","LeftRealGlass", -144.66667f, 356.0f, 4.0f, 180f,false, (6 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Hatchback, R.string.LeftPillar1, "LeftPillar1","", -30.666666f, 237.0f, 2.5f, 180f,false, (7 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Hatchback, R.string.LeftPillar2, "LeftPillar2","", -61.0f, 359.5f, 4.0f, 180f,false, (8 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Hatchback, R.string.LeftRockerPanel, "LeftRockerPanel","", -9.666667f, 206.66667f, 3.0f, 180f,false, (9 | CarPart.SIDE_LEFT)));

        db.execSQL(QueryCarPart.CreateInsert(CarBody.Hatchback, R.string.Hood, "Hood","", -249.01172f, 0f, 3.5f, 0f,false, (10 | CarPart.SIDE_UPPER)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Hatchback, R.string.EngineCompartment, "EngineCompartment","PartHood", -249.01172f, 0f, 3.5f, 0f, false, (11 | CarPart.SIDE_UPPER)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Hatchback, R.string.TrunkLid, "TrunkLid","", 0f, 500.0f, 3.5f, 90f, false, (12 | CarPart.SIDE_UPPER)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Hatchback, R.string.Trunk, "Trunk","PartTrunkLid", 0f, 500.0f, 3.5f, 90f,false, (13 | CarPart.SIDE_UPPER)));

        db.execSQL(QueryCarPart.CreateInsert(CarBody.Hatchback, R.string.Roof, "Roof", "",97.0f, 0f, 3.0f, 0f, false, (14 | CarPart.SIDE_UPPER)));
    }

    public static void createStationWagon(SQLiteDatabase db)
    {
        // StationWagon
        db.execSQL(QueryCarPart.CreateInsert(CarBody.StationWagon, R.string.RightFrontFender, "RightFrontFender","", -311.83334f, 326.66666f, 4.5f, 0f, false, (1 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.StationWagon, R.string.RightFrontDoor, "RightFrontDoor","", -80.79134f, 332.37534f, 4.5f, 0f, false, (2 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.StationWagon, R.string.RightBackDoor, "RightBackDoor","", 133.46648f, 351.33334f, 4.5f, 0f, false, (3 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.StationWagon, R.string.RightBackFender, "RightBackFender","", 261.83334f, 314.65268f, 4.0f, 0f, false, (4 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.StationWagon, R.string.RightFrontDoorFrame, "RightFrontDoorFrame","RightFrontGlass", -54.839844f, 346.0f, 4.0f,0f,  false, (5 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.StationWagon, R.string.RightBackDoorFrame, "RightBackDoorFrame","RightRearGlass", 113.666664f, 339.0f, 4.0f, 0f, false, (6 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.StationWagon, R.string.RightPillar1, "RightPillar1","", 30.666666f, 237.0f, 2.5f, 0f, false, (7 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.StationWagon, R.string.RightPillar2, "RightPillar2","", 34.333332f, 335.83334f, 4.0f, 0f, false, (8 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.StationWagon, R.string.RightRockerPanel, "RightRockerPanel","", -16.287848f, 169.37778f, 3.0f, 0.0f, false, (9 | CarPart.SIDE_RIGHT)));

        db.execSQL(QueryCarPart.CreateInsert(CarBody.StationWagon, R.string.LeftFrontFender, "LeftFrontFender","", 311.83334f, 326.66666f, 4.5f, 180f, false, (1 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.StationWagon, R.string.LeftFrontDoor, "LeftFrontDoor","", 80.79134f, 332.37534f, 4.5f, 180f,false, (2 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.StationWagon, R.string.LeftBackDoor, "LeftBackDoor","", -133.46648f, 351.33334f, 4.5f, 180f,false, (3 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.StationWagon, R.string.LeftBackFender, "LeftBackFender","", -261.83334f, 314.65268f, 4.0f, 180f,false, (4 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.StationWagon, R.string.LeftFrontDoorFrame, "LeftFrontDoorFrame","LeftFrontGlass", 54.839844f, 346.0f, 4.0f, 180f,false, (5 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.StationWagon, R.string.LeftBackDoorFrame, "LeftBackDoorFrame","LeftRealGlass", -113.666664f, 339.0f, 4.0f, 180f,false, (6 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.StationWagon, R.string.LeftPillar1, "LeftPillar1", "",-30.666666f, 237.0f, 2.5f, 180f,false, (7 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.StationWagon, R.string.LeftPillar2, "LeftPillar2","", -34.333332f, 335.83334f, 4.0f, 180f,false, (8 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.StationWagon, R.string.LeftRockerPanel, "LeftRockerPanel","", 16.287848f, 169.37778f, 3.0f, 180f,false, (9 | CarPart.SIDE_LEFT)));

        db.execSQL(QueryCarPart.CreateInsert(CarBody.StationWagon, R.string.Hood, "Hood","", -249.01172f, 0f, 3.5f, 0f,false, (12 | CarPart.SIDE_UPPER)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.StationWagon, R.string.EngineCompartment, "EngineCompartment","PartHood", -249.01172f, 0f, 3.5f, 0f, false, (13 | CarPart.SIDE_UPPER)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.StationWagon, R.string.TrunkLid, "TrunkLid","", 0f, 500.0f, 3.5f, 90f, false, (14 | CarPart.SIDE_UPPER)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.StationWagon, R.string.Trunk, "Trunk","PartTrunkLid", 0f, 500.0f, 3.5f, 90f,false, (15 | CarPart.SIDE_UPPER)));

        db.execSQL(QueryCarPart.CreateInsert(CarBody.StationWagon, R.string.Roof, "Roof","", 77f, 0f, 3.0f, 0f, false, (16 | CarPart.SIDE_UPPER)));
    }

    public static void createMinivan(SQLiteDatabase db)
    {
        // Minivan
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Minivan, R.string.RightFrontFender, "RightFrontFender","", -311.83334f, 326.66666f, 4.8f, 0f, false, (1 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Minivan, R.string.RightFrontDoor, "RightFrontDoor","", -117.12467f, 339.70865f, 4.8f, 0f, false, (2 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Minivan, R.string.RightBackDoor, "RightBackDoor","", 96.13314f, 351.66666f, 4.8f, 0f, false, (3 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Minivan, R.string.RightBackFender, "RightBackFender","", 269.16666f, 299.31934f, 4.3f, 0f, false, (4 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Minivan, R.string.RightFrontDoorFrame, "RightFrontDoorFrame","RightFrontGlass", -97.83984f, 313.0f, 4.0f,0f,  false, (5 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Minivan, R.string.RightBackDoorFrame, "RightBackDoorFrame","RightRearGlass", 83.666664f, 321.66666f, 4.0f, 0f, false, (6 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Minivan, R.string.RightPillar1, "RightPillar1","", -219.0f, 457.83334f, 5.0f, 0f, false, (7 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Minivan, R.string.RightPillar2, "RightPillar2","", 50.333332f, 253.33333f, 2.5f, 0f, false, (8 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Minivan, R.string.RightPillar3, "RightPillar3","", 390.0f, 502.16666f, 5.0f, 0f, false, (9 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Minivan, R.string.RightPillar4, "RightPillar4","", -13.666667f, 331.83334f, 4.0f, 0f, false, (10 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Minivan, R.string.RightRockerPanel, "RightRockerPanel", "",9.666667f, 206.66667f, 3.0f, 0.0f, false, (11 | CarPart.SIDE_RIGHT)));

        db.execSQL(QueryCarPart.CreateInsert(CarBody.Minivan, R.string.LeftFrontFender, "LeftFrontFender","", 311.83334f, 326.66666f, 4.8f, 180f, false, (1 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Minivan, R.string.LeftFrontDoor, "LeftFrontDoor","", 117.12467f, 339.70865f, 4.8f, 180f,false, (2 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Minivan, R.string.LeftBackDoor, "LeftBackDoor","", -96.13314f, 351.66666f, 4.8f, 180f,false, (3 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Minivan, R.string.LeftBackFender, "LeftBackFender","", -269.16666f, 299.31934f, 4.3f, 180f,false, (4 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Minivan, R.string.LeftFrontDoorFrame, "LeftFrontDoorFrame","LeftFrontGlass", 97.83984f, 313.0f, 4.0f, 180f,false, (5 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Minivan, R.string.LeftBackDoorFrame, "LeftBackDoorFrame","LeftRealGlass", -83.666664f, 321.66666f, 4.0f, 180f,false, (6 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Minivan, R.string.LeftPillar1, "LeftPillar1","", 219.0f, 457.83334f, 5.0f, 180f,false, (7 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Minivan, R.string.LeftPillar2, "LeftPillar2","", -50.333332f, 253.33333f, 2.5f, 180f,false, (8 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Minivan, R.string.LeftPillar3, "LeftPillar3","", -390.0f, 502.16666f, 5.0f, 180f,false, (9 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Minivan, R.string.LeftPillar4, "LeftPillar4","", 13.666667f, 331.83334f, 4.0f, 180f,false, (10 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Minivan, R.string.LeftRockerPanel, "LeftRockerPanel","", -9.666667f, 206.66667f, 3.0f, 180f,false, (11 | CarPart.SIDE_LEFT)));

        db.execSQL(QueryCarPart.CreateInsert(CarBody.Minivan, R.string.Hood, "Hood","", -314.01172f, -5.6666665f, 4.0f, 0f,false, (12 | CarPart.SIDE_UPPER)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Minivan, R.string.EngineCompartment, "EngineCompartment","Hood", -314.01172f, -5.6666665f, 4.0f, 0f, false, (13 | CarPart.SIDE_UPPER)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Minivan, R.string.TrunkLid, "TrunkLid","", 0f, 469.66666f, 3.5f, 90f, false, (14 | CarPart.SIDE_UPPER)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Minivan, R.string.Trunk, "Trunk","HideTrunkLid", 0f, 469.66666f, 3.5f, 90f,false, (15 | CarPart.SIDE_UPPER)));

        db.execSQL(QueryCarPart.CreateInsert(CarBody.Minivan, R.string.Roof, "Roof","", 72.0f, -9.333333f, 2.4f, 0f, false, (16 | CarPart.SIDE_UPPER)));
    }

    public static void createMicrovan(SQLiteDatabase db)
    {
        // Microvan
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Microvan, R.string.RightFrontFender, "RightFrontFender","", -294.16666f, 327.0f, 4.8f, 0f, false, (1 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Microvan, R.string.RightFrontDoor, "RightFrontDoor","", -117.12467f, 339.70865f, 4.8f, 0f, false, (2 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Microvan, R.string.RightBackDoor, "RightBackDoor","", 96.13314f, 351.66666f, 4.8f, 0f, false, (3 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Microvan, R.string.RightBackFender, "RightBackFender","", 251.5f, 354.986f, 4.3f, 0f, false, (4 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Microvan, R.string.RightFrontDoorFrame, "RightFrontDoorFrame","RightFrontGlass", -97.83984f, 313.0f, 4.0f,0f,  false, (5 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Microvan, R.string.RightBackDoorFrame, "RightBackDoorFrame","RightRearGlass", 83.666664f, 321.66666f, 4.0f, 0f, false, (6 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Microvan, R.string.RightPillar1, "RightPillar1","", -14.628906f, 275.12924f, 3.0f, 0f, false, (7 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Microvan, R.string.RightPillar2, "RightPillar2","", -13.666667f, 331.83334f, 4.0f, 0f, false, (8 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Microvan, R.string.RightRockerPanel, "RightRockerPanel","", 9.666667f, 206.66667f, 3.0f, 0.0f, false, (9 | CarPart.SIDE_RIGHT)));

        db.execSQL(QueryCarPart.CreateInsert(CarBody.Microvan, R.string.LeftFrontFender, "LeftFrontFender","", 294.16666f, 327.0f, 4.8f, 180f, false, (1 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Microvan, R.string.LeftFrontDoor, "LeftFrontDoor","", 117.12467f, 339.70865f, 4.8f, 180f,false, (2 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Microvan, R.string.LeftBackDoor, "LeftBackDoor", "",-96.13314f, 351.66666f, 4.8f, 180f,false, (3 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Microvan, R.string.LeftBackFender, "LeftBackFender","", -251.5f, 354.986f, 4.3f, 180f,false, (4 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Microvan, R.string.LeftFrontDoorFrame, "LeftFrontDoorFrame","LeftFrontGlass", 97.83984f, 313.0f, 4.0f, 180f,false, (5 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Microvan, R.string.LeftBackDoorFrame, "LeftBackDoorFrame","LeftRealGlass", -83.666664f, 321.66666f, 4.0f, 180f,false, (6 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Microvan, R.string.LeftPillar1, "LeftPillar1","", 14.628906f, 275.12924f, 3.0f, 180f,false, (7 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Microvan, R.string.LeftPillar2, "LeftPillar2","", 13.666667f, 331.83334f, 4.0f, 180f,false, (8 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Microvan, R.string.LeftRockerPanel, "LeftRockerPanel","", -9.666667f, 206.66667f, 3.0f, 180f,false, (9 | CarPart.SIDE_LEFT)));

        db.execSQL(QueryCarPart.CreateInsert(CarBody.Microvan, R.string.Hood, "Hood","", -314.01172f, -5.6666665f, 4.0f, 0f,false, (10 | CarPart.SIDE_UPPER)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Microvan, R.string.EngineCompartment, "EngineCompartment","PartHood", -314.01172f, -5.6666665f, 4.0f, 0f, false, (11 | CarPart.SIDE_UPPER)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Microvan, R.string.TrunkLid, "TrunkLid","", 0f, 469.66666f, 3.5f, 90f, false, (12 | CarPart.SIDE_UPPER)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Microvan, R.string.Trunk, "Trunk","PartTrunkLid", 0f, 469.66666f, 3.5f, 90f,false, (13 | CarPart.SIDE_UPPER)));

        db.execSQL(QueryCarPart.CreateInsert(CarBody.Microvan, R.string.Roof, "Roof","", 58.333332f, -9.0f, 2.4f, 0f, false, (14 | CarPart.SIDE_UPPER)));
    }

    public static void createCoupe(SQLiteDatabase db)
    {
        // Coupe
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Coupe, R.string.RightFrontFender, "RightFrontFender","", -273.16666f, 348.33334f, 4.8f, 0f, false, (1 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Coupe, R.string.RightDoor, "RightDoor","", -1.1246744f, 376.70865f, 4.8f, 0f, false, (2 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Coupe, R.string.RightBackFender, "RightBackFender","", 233.0f, 334.986f, 3.8f, 0f, false, (4 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Coupe, R.string.RightDoorFrame, "RightDoorFrame","RightGlass", -0.82682294f, 352.0f, 4.0f,0f,  false, (5 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Coupe, R.string.RightPillar1, "RightPillar1","", 42.295574f, 285.46255f, 3.0f, 0f, false, (7 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Coupe, R.string.RightPillar2, "RightPillar2","", 122.333336f, 352.83334f, 4.0f, 0f, false, (8 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Coupe, R.string.RightRockerPanel, "RightRockerPanel","", -3.6666667f, 200.0f, 3.0f, 0.0f, false, (9 | CarPart.SIDE_RIGHT)));

        db.execSQL(QueryCarPart.CreateInsert(CarBody.Coupe, R.string.LeftFrontFender, "LeftFrontFender","", 273.16666f, 348.33334f, 4.8f, 180f, false, (1 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Coupe, R.string.LeftDoor, "LeftDoor","", 1.1246744f, 376.70865f, 4.8f, 180f,false, (2 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Coupe, R.string.LeftBackFender, "LeftBackFender","", -233.0f, 334.986f, 3.8f, 180f,false, (4 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Coupe, R.string.LeftDoorFrame, "LeftDoorFrame","LeftGlass", 0.82682294f, 352.0f, 4.0f, 180f,false, (5 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Coupe, R.string.LeftPillar1, "LeftPillar1","", -42.295574f, 285.46255f, 3.0f, 180f,false, (7 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Coupe, R.string.LeftPillar2, "LeftPillar2","", -122.333336f, 352.83334f, 4.0f, 180f,false, (8 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Coupe, R.string.LeftRockerPanel, "LeftRockerPanel","", 3.6666667f, 200.0f, 3.0f, 180f,false, (9 | CarPart.SIDE_LEFT)));

        db.execSQL(QueryCarPart.CreateInsert(CarBody.Coupe, R.string.Hood, "Hood","", -217.01172f, -3.0f, 3.2f, 0f,false, (10 | CarPart.SIDE_UPPER)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Coupe, R.string.EngineCompartment, "EngineCompartment","Hood", -217.01172f, -3.0f, 3.2f, 0f, false, (11 | CarPart.SIDE_UPPER)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Coupe, R.string.TrunkLid, "TrunkLid","", 0f, 367.33334f, 4.0f, 90f, false, (12 | CarPart.SIDE_UPPER)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Coupe, R.string.Trunk, "Trunk","PartTrunkLid", 0f, 312.33334f, 3.5f, 90f,false, (13 | CarPart.SIDE_UPPER)));

        db.execSQL(QueryCarPart.CreateInsert(CarBody.Coupe, R.string.Roof, "Roof","", 58.333332f, -9.0f, 3.8f, 0f, false, (14 | CarPart.SIDE_UPPER)));
    }

    public static void createLiftback(SQLiteDatabase db)
    {
        // Liftback
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Liftback, R.string.RightFrontFender, "RightFrontFender","", -293.83334f, 359.66666f, 4.8f, 0f, false, (1 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Liftback, R.string.RightFrontDoor, "RightFrontDoor","", -64.12467f, 369.70865f, 4.8f, 0f, false, (2 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Liftback, R.string.RightBackDoor, "RightBackDoor","", 163.13313f, 402.0f, 4.8f, 0f, false, (3 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Liftback, R.string.RightBackFender, "RightBackFender","", 361.5f, 478.986f, 5.0f, 0f, false, (4 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Liftback, R.string.RightFrontDoorFrame, "RightFrontDoorFrame","RightFrontGlass", -48.79134f, 342.042f, 4.0f,0f,  false, (5 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Liftback, R.string.RightBackDoorFrame, "RightBackDoorFrame","RightRearGlass", 142.46648f, 339.33334f, 4.0f, 0f, false, (6 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Liftback, R.string.RightPillar1, "RightPillar1","", 30.96224f, 279.46255f, 3.0f, 0f, false, (7 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Liftback, R.string.RightPillar2, "RightPillar2","", 41.56543f, 339.2679f, 4.0f, 0f, false, (8 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Liftback, R.string.RightRockerPanel, "RightRockerPanel","", -11.0f, 207.0f, 3.0f, 0.0f, false, (9 | CarPart.SIDE_RIGHT)));

        db.execSQL(QueryCarPart.CreateInsert(CarBody.Liftback, R.string.LeftFrontFender, "LeftFrontFender","", 293.83334f, 359.66666f, 4.8f, 180f, false, (1 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Liftback, R.string.LeftFrontDoor, "LeftFrontDoor","", 64.12467f, 369.70865f, 4.8f, 180f,false, (2 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Liftback, R.string.LeftBackDoor, "LeftBackDoor", "",-163.13313f, 402.0f, 4.8f, 180f,false, (3 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Liftback, R.string.LeftBackFender, "LeftBackFender","", -361.5f, 478.986f, 5.0f, 180f,false, (4 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Liftback, R.string.LeftFrontDoorFrame, "LeftFrontDoorFrame","LeftFrontGlass", 48.79134f, 342.042f, 4.0f, 180f,false, (5 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Liftback, R.string.LeftBackDoorFrame, "LeftBackDoorFrame","LeftRealGlass", -142.46648f, 339.33334f, 4.0f, 180f,false, (6 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Liftback, R.string.LeftPillar1, "LeftPillar1","", -30.96224f, 279.46255f, 3.0f, 180f,false, (7 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Liftback, R.string.LeftPillar2, "LeftPillar2","", -41.56543f, 339.2679f, 4.0f, 180f,false, (8 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Liftback, R.string.LeftRockerPanel, "LeftRockerPanel","", 11.0f, 207.0f, 3.0f, 180f,false, (9 | CarPart.SIDE_LEFT)));

        db.execSQL(QueryCarPart.CreateInsert(CarBody.Liftback, R.string.Hood, "Hood","", -247.67839f, -7.3333335f, 3.7f, 0f,false, (10 | CarPart.SIDE_UPPER)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Liftback, R.string.EngineCompartment, "EngineCompartment","PartHood", -247.67839f, -7.3333335f, 3.7f, 0f, false, (11 | CarPart.SIDE_UPPER)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Liftback, R.string.TrunkLid, "TrunkLid","", 0f, 526.3333f, 3.5f, 90f, false, (12 | CarPart.SIDE_UPPER)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Liftback, R.string.Trunk, "Trunk","PartTrunkLid", 0f, 526.3333f, 3.5f, 90f,false, (13 | CarPart.SIDE_UPPER)));

        db.execSQL(QueryCarPart.CreateInsert(CarBody.Liftback, R.string.Roof, "Roof","", 78.82975f, -9.0f, 3.2f, 0f, false, (14 | CarPart.SIDE_UPPER)));
    }

    public static void createPickup_4_Doors(SQLiteDatabase db)
    {
        // Pickup_4_Doors
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Pickup_4_Doors, R.string.RightFrontFender, "RightFrontFender","", -341.16666f, 369.0f, 4.8f, 0f, false, (1 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Pickup_4_Doors, R.string.RightFrontDoor, "RightFrontDoor","", -126.79134f, 385.17935f, 5.0f, 0f, false, (2 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Pickup_4_Doors, R.string.RightBackDoor, "RightBackDoor","", 64.799805f, 421.66666f, 4.8f, 0f, false, (3 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Pickup_4_Doors, R.string.RightBackFender, "RightBackFender","", 257.16666f, 331.65268f, 4.0f, 0f, false, (4 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Pickup_4_Doors, R.string.RightFrontDoorFrame, "RightFrontDoorFrame","RightFrontGlass", -102.12467f, 354.042f, 4.0f,0f,  false, (5 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Pickup_4_Doors, R.string.RightBackDoorFrame, "RightBackDoorFrame","RightRearGlass", 56.145508f, 357.33334f, 4.0f, 0f, false, (6 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Pickup_4_Doors, R.string.RightPillar1, "RightPillar1","", -31.03776f, 301.7959f, 3.3f, 0f, false, (7 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Pickup_4_Doors, R.string.RightPillar2, "RightPillar2","", 122.56543f, 367.2679f, 4.0f, 0f, false, (9 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Pickup_4_Doors, R.string.RightPillar3, "RightPillar3","", -7.767904f, 355.93457f, 4.0f, 0f, false, (8 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Pickup_4_Doors, R.string.RightRockerPanel, "RightRockerPanel","", -11.0f, 207.0f, 3.0f, 0.0f, false, (10 | CarPart.SIDE_RIGHT)));

        db.execSQL(QueryCarPart.CreateInsert(CarBody.Pickup_4_Doors, R.string.LeftFrontFender, "LeftFrontFender","", 341.16666f, 369.0f, 4.8f, 180f, false, (1 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Pickup_4_Doors, R.string.LeftFrontDoor, "LeftFrontDoor","", 126.79134f, 385.17935f, 5.0f, 180f,false, (2 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Pickup_4_Doors, R.string.LeftBackDoor, "LeftBackDoor", "",-64.799805f, 421.66666f, 4.8f, 180f,false, (3 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Pickup_4_Doors, R.string.LeftBackFender, "LeftBackFender","", -257.16666f, 331.65268f, 4.0f, 180f,false, (4 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Pickup_4_Doors, R.string.LeftFrontDoorFrame, "LeftFrontDoorFrame","LeftFrontGlass", 102.12467f, 354.042f, 4.0f, 180f,false, (5 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Pickup_4_Doors, R.string.LeftBackDoorFrame, "LeftBackDoorFrame","LeftRealGlass", -56.145508f, 357.33334f, 4.0f, 180f,false, (6 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Pickup_4_Doors, R.string.LeftPillar1, "LeftPillar1","", 31.03776f, 301.7959f, 3.3f, 180f,false, (7 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Pickup_4_Doors, R.string.LeftPillar2, "LeftPillar2","", -122.56543f, 367.2679f, 4.0f, 180f,false, (9 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Pickup_4_Doors, R.string.LeftPillar3, "LeftPillar3","", 7.767904f, 355.93457f, 4.0f, 180f,false, (8 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Pickup_4_Doors, R.string.LeftRockerPanel, "LeftRockerPanel","", 11.0f, 207.0f, 3.0f, 180f,false, (10 | CarPart.SIDE_LEFT)));

        db.execSQL(QueryCarPart.CreateInsert(CarBody.Pickup_4_Doors, R.string.Hood, "Hood","", -279.67838f, -10.333333f, 3.7f, 0f,false, (11 | CarPart.SIDE_UPPER)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Pickup_4_Doors, R.string.EngineCompartment, "EngineCompartment","HoodPart", -279.67838f, -10.333333f, 3.7f, 0f, false, (12 | CarPart.SIDE_UPPER)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Pickup_4_Doors, R.string.TrunkLid, "TrunkLid","", 0f, 501.33334f, 3.5f, 90f, false, (13 | CarPart.SIDE_UPPER)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Pickup_4_Doors, R.string.Trunk, "Trunk","TrunkLid", 0f, 214.46289f, 3.5f, 90f,false, (14 | CarPart.SIDE_UPPER)));

        db.execSQL(QueryCarPart.CreateInsert(CarBody.Pickup_4_Doors, R.string.Roof, "Roof","", -17.336914f, -12.333333f, 3.2f, 0f, false, (15 | CarPart.SIDE_UPPER)));
    }

    public static void createPickup_2_Doors(SQLiteDatabase db)
    {
        // Pickup_4_Doors
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Pickup_2_Doors, R.string.RightFrontFender, "RightFrontFender","", -341.16666f, 369.0f, 4.8f, 0f, false, (1 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Pickup_2_Doors, R.string.RightDoor, "RightDoor","", -126.79134f, 385.17935f, 5.0f, 0f, false, (2 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Pickup_2_Doors, R.string.RightBackFender, "RightBackFender","", 172.66667f, 261.15268f, 3.0f, 0f, false, (4 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Pickup_2_Doors, R.string.RightDoorFrame, "RightDoorFrame","RightGlass", -102.12467f, 354.042f, 4.0f,0f,  false, (5 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Pickup_2_Doors, R.string.RightPillar1, "RightPillar1","", -58.03776f, 301.7959f, 3.3f, 0f, false, (7 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Pickup_2_Doors, R.string.RightPillar2, "RightPillar2","", 21.375f, 367.2679f, 4.0f, 0f, false, (9 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Pickup_2_Doors, R.string.RightPillar3, "RightPillar3","", -7.767904f, 355.93457f, 4.0f, 0f, false, (8 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Pickup_2_Doors, R.string.RightRockerPanel, "RightRockerPanel","", -11.0f, 207.0f, 3.0f, 0.0f, false, (10 | CarPart.SIDE_RIGHT)));

        db.execSQL(QueryCarPart.CreateInsert(CarBody.Pickup_2_Doors, R.string.LeftFrontFender, "LeftFrontFender","", 341.16666f, 369.0f, 4.8f, 180f, false, (1 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Pickup_2_Doors, R.string.LeftDoor, "LeftDoor","", 126.79134f, 385.17935f, 5.0f, 180f,false, (2 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Pickup_2_Doors, R.string.LeftBackFender, "LeftBackFender","", -172.66667f, 261.15268f, 3.0f, 180f,false, (4 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Pickup_2_Doors, R.string.LeftDoorFrame, "LeftDoorFrame","LeftGlass", 102.12467f, 354.042f, 4.0f, 180f,false, (5 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Pickup_2_Doors, R.string.LeftPillar1, "LeftPillar1","", 58.03776f, 301.7959f, 3.3f, 180f,false, (7 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Pickup_2_Doors, R.string.LeftPillar2, "LeftPillar2","", -21.375f, 367.2679f, 4.0f, 180f,false, (9 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Pickup_2_Doors, R.string.LeftPillar3, "LeftPillar3","", 7.767904f, 355.93457f, 4.0f, 180f,false, (8 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Pickup_2_Doors, R.string.LeftRockerPanel, "LeftRockerPanel","", 11.0f, 207.0f, 3.0f, 180f,false, (10 | CarPart.SIDE_LEFT)));

        db.execSQL(QueryCarPart.CreateInsert(CarBody.Pickup_2_Doors, R.string.Hood, "Hood","", -279.67838f, -10.333333f, 3.7f, 0f,false, (11 | CarPart.SIDE_UPPER)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Pickup_2_Doors, R.string.EngineCompartment, "EngineCompartment","HoodPart", -279.67838f, -10.333333f, 3.7f, 0f, false, (12 | CarPart.SIDE_UPPER)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Pickup_2_Doors, R.string.TrunkLid, "TrunkLid","", 0f, 501.33334f, 3.5f, 90f, false, (13 | CarPart.SIDE_UPPER)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Pickup_2_Doors, R.string.Trunk, "Trunk","TrunkLid", 0f, 160.46289f, 3.0f, 90f,false, (14 | CarPart.SIDE_UPPER)));

        db.execSQL(QueryCarPart.CreateInsert(CarBody.Pickup_2_Doors, R.string.Roof, "Roof","", -36.670246f, -12.333333f, 3.8f, 0f, false, (15 | CarPart.SIDE_UPPER)));
    }

    public static void createCabriolet(SQLiteDatabase db)
    {
        // Pickup_4_Doors
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Cabriolet, R.string.RightFrontFender, "RightFrontFender","", -293.48038f, 369.62744f, 4.8f, 0f, false, (1 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Cabriolet, R.string.RightDoor, "RightDoor","", -21.284906f, 335.297f, 4.0f, 0f, false, (2 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Cabriolet, R.string.RightBackFender, "RightBackFender","", 172.66667f, 261.15268f, 3.0f, 0f, false, (4 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Cabriolet, R.string.RightDoorFrame, "RightDoorFrame","PartRightDoor", -21.284906f, 335.297f, 4.0f,0f,  false, (5 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Cabriolet, R.string.RightPillar1, "RightPillar1","", -120.46913f, 506.97235f, 5.0f, 0f, false, (7 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Cabriolet, R.string.RightRockerPanel, "RightRockerPanel","", -11.0f, 207.0f, 3.0f, 0.0f, false, (10 | CarPart.SIDE_RIGHT)));

        db.execSQL(QueryCarPart.CreateInsert(CarBody.Cabriolet, R.string.LeftFrontFender, "LeftFrontFender","", 293.48038f, 369.62744f, 4.8f, 180f, false, (1 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Cabriolet, R.string.LeftDoor, "LeftDoor","", 21.284906f, 335.297f, 4.0f, 180f,false, (2 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Cabriolet, R.string.LeftBackFender, "LeftBackFender","", -172.66667f, 261.15268f, 3.0f, 180f,false, (4 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Cabriolet, R.string.LeftDoorFrame, "LeftDoorFrame","PartLeftDoor", 21.284906f, 335.297f, 4.0f, 180f,false, (5 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Cabriolet, R.string.LeftPillar1, "LeftPillar1","", 120.46913f, 506.97235f, 5.0f, 180f,false, (7 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Cabriolet, R.string.LeftRockerPanel, "LeftRockerPanel","", 11.0f, 207.0f, 3.0f, 180f,false, (10 | CarPart.SIDE_LEFT)));

        db.execSQL(QueryCarPart.CreateInsert(CarBody.Cabriolet, R.string.Hood, "Hood","", -210.03133f, -12.843137f, 3.0f, 0f,false, (11 | CarPart.SIDE_UPPER)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Cabriolet, R.string.EngineCompartment, "EngineCompartment","PartHood", -210.03133f, -12.843137f, 3.0f, 0f, false, (12 | CarPart.SIDE_UPPER)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Cabriolet, R.string.TrunkLid, "TrunkLid","", 0f, 299.60785f, 3.5f, 90f, false, (13 | CarPart.SIDE_UPPER)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Cabriolet, R.string.Trunk, "Trunk","PartTrunkLid", 0f, 299.60785f, 3.5f, 90f,false, (14 | CarPart.SIDE_UPPER)));
    }

    public static void createVan(SQLiteDatabase db)
    {
        // Pickup_4_Doors
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Van, R.string.RightFrontFender, "RightFrontFender","", -308.85294f, 323.19608f, 4.8f, 0f, false, (1 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Van, R.string.RightFrontDoor, "RightFrontDoor","", -173.85019f, 386.86978f, 5.0f, 0f, false, (2 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Van, R.string.RightSlidingDoor, "RightSlidingDoor","", 40.95667f, 325.35294f, 4.0f, 0f, false, (3 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Van, R.string.RightBackFender, "RightBackFender","", 228.93135f, 323.80954f, 4.0f, 0f, false, (4 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Van, R.string.RightFrontDoorFrame, "RightFrontDoorFrame","RightFrontGlass", -173.85019f, 386.86978f, 5.0f,0f,  false, (5 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Van, R.string.RightFrameSlidingDoor, "RightFrameSlidingDoor","RightRearGlass", 40.95667f, 325.35294f, 4.0f, 0f, false, (6 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Van, R.string.RightPillar1, "RightPillar1","", -246.25345f, 500.0704f, 5.0f, 0f, false, (7 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Van, R.string.RightPillar2, "RightPillar2","", 40.683075f, 238.32675f, 2.3f, 0f, false, (10 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Van, R.string.RightPillar3, "RightPillar3","", 321.46738f, 354.09146f, 4.0f, 0f, false, (9 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Van, R.string.RightPillar4, "RightPillar4","", -66.43457f, 339.9346f, 4.0f, 0f, false, (8 | CarPart.SIDE_RIGHT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Van, R.string.RightRockerPanel, "RightRockerPanel","", -11.941176f, 149.90196f, 3.0f, 0.0f, false, (11 | CarPart.SIDE_RIGHT)));

        db.execSQL(QueryCarPart.CreateInsert(CarBody.Van, R.string.LeftFrontFender, "LeftFrontFender","", 308.85294f, 323.19608f, 4.8f, 180f, false, (1 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Van, R.string.LeftFrontDoor, "LeftFrontDoor","", 173.85019f, 386.86978f, 5.0f, 180f,false, (2 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Van, R.string.LeftSlidingDoor, "LeftSlidingDoor", "",-40.95667f, 325.35294f, 4.0f, 180f,false, (3 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Van, R.string.LeftBackFender, "LeftBackFender","", -228.93135f, 323.80954f, 4.0f, 180f,false, (4 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Van, R.string.LeftFrontDoorFrame, "LeftFrontDoorFrame","LeftFrontGlass", 173.85019f, 386.86978f, 5.0f, 180f,false, (5 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Van, R.string.LeftFrameSlidingDoor, "LeftFrameSlidingDoor","LeftRealGlass", -40.95667f, 325.35294f, 4.0f, 180f,false, (6 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Van, R.string.LeftPillar1, "LeftPillar1","", 246.25345f, 500.0704f, 5.0f, 180f,false, (7 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Van, R.string.LeftPillar2, "LeftPillar2","", -40.683075f, 238.32675f, 2.3f, 180f,false, (10 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Van, R.string.LeftPillar3, "LeftPillar3","", -321.46738f, 354.09146f, 4.0f, 180f,false, (9 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Van, R.string.LeftPillar4, "LeftPillar4","", 66.43457f, 339.9346f, 4.0f, 180f,false, (8 | CarPart.SIDE_LEFT)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Van, R.string.LeftRockerPanel, "LeftRockerPanel","", 11.941176f, 149.90196f, 3.0f, 180f,false, (11 | CarPart.SIDE_LEFT)));

        db.execSQL(QueryCarPart.CreateInsert(CarBody.Van, R.string.Hood, "Hood","", -279.67838f, -10.333333f, 3.7f, 0f,false, (12 | CarPart.SIDE_UPPER)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Van, R.string.EngineCompartment, "EngineCompartment","", -279.67838f, -10.333333f, 3.7f, 0f, false, (13 | CarPart.SIDE_UPPER)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Van, R.string.RearSwingDoors, "RearSwingDoors","", 0f, 481.2549f, 3.5f, 90f, false, (14 | CarPart.SIDE_UPPER)));
        db.execSQL(QueryCarPart.CreateInsert(CarBody.Van, R.string.BackDoorFrame, "BackDoorFrame","RearGlass", 0f, 481.2549f, 3.5f, 90f,false, (15 | CarPart.SIDE_UPPER)));

        db.execSQL(QueryCarPart.CreateInsert(CarBody.Van, R.string.Roof, "Roof","", 50.42779f, -12.333333f, 2.3f, 0f, false, (16 | CarPart.SIDE_UPPER)));
    }
}

