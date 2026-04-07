package ru.carsys.dpm_555.DataBase;

public class QueryCompany {

    public static final String EXISTS_TABLE ="DROP TABLE IF EXISTS [main].[company];";

    public static final String CREATE_TABLE = "CREATE TABLE [main].[" + Company.TABLE_NAME + "] (" +
            Company.ID + " INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE, " +
            Company.NAME + " CHAR(20), " +
            Company.LOGO_URL + " CHAR(128), " +
            Company.DESCRIPTION + " TEXT(20), " +
            Expert.DEF + " BOOLEAN NOT NULL DEFAULT false" +
            ");" ;

    public static String CreateInsert(String name, String logo_url, String description, boolean def)
    {
        return "INSERT INTO " + Company.TABLE_NAME +
                " (" + Company.NAME + ", " + Company.LOGO_URL + ", " + Company.DESCRIPTION + ", " + Company.DEF + ") VALUES ('" + name + "', '" + logo_url + "', '" + description + "', " + def + ");";
    }
}
