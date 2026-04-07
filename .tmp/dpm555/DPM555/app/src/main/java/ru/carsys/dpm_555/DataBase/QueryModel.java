package ru.carsys.dpm_555.DataBase;

import ru.carsys.dpm_555.R;

public class QueryModel {
    public static final String EXISTS_TABLE ="DROP TABLE IF EXISTS [main].[" + Model.TABLE_NAME + "];";
    /**
     * Table creation query string "model"
     **/
    public static final String CREATE_TABLE = "CREATE TABLE [main].[" + Model.TABLE_NAME + "] (" +
            "[" + Model.ID + "] INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE, " +
            "[" + Model.BRAND_ID + "] INTEGER NOT NULL REFERENCES [brand]([id]) ON DELETE RESTRICT ON UPDATE CASCADE, " +
            "[" + Model.DEF_CAR_BODY_ID + "] INTEGER NOT NULL REFERENCES [car_body]([id]) ON DELETE RESTRICT ON UPDATE CASCADE, " +
            "[" + Model.NAME + "] CHAR(255) COLLATE NOCASE);";

    public static String CreateInsert(int BrandId, int CarBodyId, String Name)
    {
        return "INSERT INTO " + Model.TABLE_NAME +
                " (" + Model.BRAND_ID + ", " + Model.DEF_CAR_BODY_ID + ", " + Model.NAME + ") VALUES " +
                "(" + BrandId + ", " + CarBodyId + ", '" + Name + "');";
    }
}
