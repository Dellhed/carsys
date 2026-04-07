package ru.carsys.dpm_555.DataBase;

public class QueryCarPartImg {
    public static final String EXISTS_TABLE = "DROP TABLE IF EXISTS [main].[" + CarPartImg.TABLE_NAME + "];";
    /**
     * Table creation query string "car_part"
     **/
    public static final String CREATE_TABLE = "CREATE TABLE [main].[" + CarPartImg.TABLE_NAME + "] (" +
            "[" + CarPartImg.ID + "] INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE, " +
            "[" + CarPartImg.CAR_PART_ID + "] INTEGER NOT NULL REFERENCES [car_part]([id]) ON UPDATE CASCADE, " +
            "[" + CarPartImg.REPORT_ID + "] INTEGER NOT NULL REFERENCES [report]([id]) ON DELETE CASCADE ON UPDATE CASCADE, " +
            "[" + CarPartImg.IMG_URL + "] CHAR(128));";

    public static String CreateInsert(int car_part_id, int report_id, String img_url)
    {
        return "INSERT INTO " + CarPart.TABLE_NAME +
                " (" +
                CarPartImg.CAR_PART_ID + ", " +
                CarPartImg.REPORT_ID + ", " +
                CarPartImg.IMG_URL +
                ") VALUES (" +
                car_part_id + ", " +
                report_id + ", " +
                "'" + img_url + ");";
    }
}
