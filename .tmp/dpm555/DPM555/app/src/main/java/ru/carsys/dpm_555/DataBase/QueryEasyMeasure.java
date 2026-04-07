package ru.carsys.dpm_555.DataBase;

public class QueryEasyMeasure {
    public static final String EXISTS_TABLE ="DROP TABLE IF EXISTS [main].[" + EasyMeasure.TABLE_NAME + "];";

    public static final String CREATE_TABLE = "CREATE TABLE [main].[" + EasyMeasure.TABLE_NAME + "] (" +
            "[" + EasyMeasure.ID +"] INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE, " +
            "[" + EasyMeasure.VALUE + "] INTEGER NOT NULL, " +
            "[" + EasyMeasure.FLAGS + "] INTEGER NOT NULL, " +
            "[" + EasyMeasure.UNIT + "] INTEGER NOT NULL, " +
            "[" + EasyMeasure.MODE + "] INTEGER NOT NULL, " +
            "[" + EasyMeasure.TURBO + "] INTEGER NOT NULL, " +
            "[" + EasyMeasure.OFFSET + "] INTEGER NOT NULL, " +
            "[" + EasyMeasure.DATE_TIME + "] datetime NOT NULL DEFAULT CURRENT_TIMESTAMP);";

    public static String CreateInsert(EasyMeasure easyMeasure)
    {
        return "INSERT INTO " + EasyMeasure.TABLE_NAME + " ("  +
                EasyMeasure.VALUE + ", " +
                EasyMeasure.FLAGS + ", " +
                EasyMeasure.UNIT + ", " +
                EasyMeasure.MODE + ", " +
                EasyMeasure.TURBO + ", " +
                EasyMeasure.OFFSET + ", " +
                EasyMeasure.DATE_TIME +
                ") VALUES (" +
                easyMeasure.getValue() + ", " +
                easyMeasure.getFlags() + ", " +
                easyMeasure.getMode() + ", " +
                easyMeasure.getTurbo() + ", " +
                easyMeasure.getOffset() + ", " +
                easyMeasure.getUnit() + ", " +
                "datetime('now'));";
    }
}
