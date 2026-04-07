package ru.carsys.dpm_555.DataBase;

public class QueryReport {
    public static final String EXISTS_TABLE ="DROP TABLE IF EXISTS [main].[" + Report.TABLE_NAME + "];";
    /**
     * Table creation query string "report"
     **/
    public static final String CREATE_TABLE = "CREATE TABLE [main].[" + Report.TABLE_NAME + "] (" +
            "[" + Report.ID +"] INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE, " +
            "[" + Report.BRAND_NAME + "] CHAR(255), " +
            "[" + Report.MODEL_NAME + "] CHAR(255), " +
            "[" + Report.CAR_BODY_ID + "] INTEGER NOT NULL REFERENCES [" + CarBody.TABLE_NAME + "]([" + CarBody.ID + "]) ON DELETE RESTRICT ON UPDATE CASCADE, " +
            "[" + Report.COMPANY_ID + "] INTEGER NOT NULL REFERENCES [" + Company.TABLE_NAME + "]([" + Company.ID + "]) ON DELETE RESTRICT ON UPDATE CASCADE, " +
            "[" + Report.EXPERT_ID + "] INTEGER NOT NULL REFERENCES [" + Expert.TABLE_NAME + "]([" + Expert.ID + "]) ON DELETE RESTRICT ON UPDATE CASCADE, " +
            "[" + Report.NAME + "] CHAR(255), " +
            "[" + Report.COLOR + "] CHAR(255), " +
            "[" + Report.MILEAGE + "] INTEGER NOT NULL, " +
            "[" + Report.PLATE + "] CHAR(255), " +
            "[" + Report.VIN + "] CHAR(255), " +
            "[" + Report.YEAR + "] CHAR(255), " +
            "[" + Report.OWNER_PHONE + "] CHAR(255), " +
            "[" + Report.OWNER_NAME + "] CHAR(255), " +
            "[" + Report.DATE_TIME + "] datetime NOT NULL DEFAULT CURRENT_TIMESTAMP, " +
            "[" + Report.COMMENT + "] TEXT(1024), " +
            "[" + Report.SN_DEVICE + "] CHAR(255), " +
            "[" + Report.NAME_DEVICE + "] CHAR(255));";

    public static String CreateInsert(Report report)
    {
        return "INSERT INTO " + Report.TABLE_NAME + " ("  +
                Report.BRAND_NAME + ", " +
                Report.MODEL_NAME + ", " +
                Report.CAR_BODY_ID + ", " +
                Report.COMPANY_ID + ", " +
                Report.EXPERT_ID + ", " +
                Report.NAME + ", " +
                Report.COLOR + ", " +
                Report.MILEAGE + ", " +
                Report.PLATE + ", " +
                Report.VIN + ", " +
                Report.YEAR + ", " +
                Report.OWNER_PHONE + ", " +
                Report.OWNER_NAME + ", " +
                Report.DATE_TIME + ", " +
                Report.COMMENT + ", " +
                Report.SN_DEVICE + ", " +
                Report.NAME_DEVICE +
                ") VALUES (" +
                report.getBrandName() + ", " +
                report.getModelName() + ", " +
                report.getCarBodyId() + ", " +
                report.getCompanyId() + ", " +
                report.getExpertId() + ", '" +
                report.getName() + ", '" +
                report.getColor() + "', '" +
                report.getMileage() + "', '" +
                report.getPlate() + "', '" +
                report.getVin() + "', '" +
                report.getYear() + "', " +
                report.getOwnerPhone() + "', " +
                report.getOwnerName() + "', " +
                "datetime('now'), '" +
                report.getComment() + "', '" +
                report.getSnDevice() + "', '" +
                report.getNameDevice() + "');";
    }

}

