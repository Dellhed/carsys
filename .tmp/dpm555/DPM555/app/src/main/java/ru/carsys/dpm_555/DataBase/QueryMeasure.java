package ru.carsys.dpm_555.DataBase;

public class QueryMeasure {
    public static final String EXISTS_TABLE ="DROP TABLE IF EXISTS [main].[measure];";
    /**
     * Table creation query string "measure"
     **/
    public static final String CREATE_TABLE = "CREATE TABLE [main].[measure] (" +
            "[id] INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE, " +
            "[report_id] INTEGER NOT NULL REFERENCES [" + Report.TABLE_NAME + "]([id]) ON DELETE CASCADE ON UPDATE CASCADE, " +
            "[car_point_id] INTEGER NOT NULL REFERENCES [" + CarPoint.TABLE_NAME + "]([id]), " +
            "[value] INTEGER(11), " +
            "[flags] INTEGER(11), " +
            "[color] CHAR(20), " +
            "[note] CHAR(32), " +
            "[date] CHAR(20), " +
            "[time] CHAR(20));";
}
