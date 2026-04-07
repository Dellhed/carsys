package ru.carsys.dpm_555.DataBase;

public class QueryExpert {
    public static final String EXISTS_TABLE ="DROP TABLE IF EXISTS [main].[" + Expert.TABLE_NAME + "];";
    /**
     * Table creation query string "expert"
     **/
    public static final String CREATE_TABLE = "CREATE TABLE [main].[" + Expert.TABLE_NAME + "] (" +
            Expert.ID + " INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE, " +
            Expert.NAME + " CHAR(20), " +
            Expert.POSITION + " CHAR(128), " +
            Expert.AVATAR_URL + " CHAR(20), " +
            Expert.DEF + " BOOLEAN NOT NULL DEFAULT false" +
            ");" ;

    public static String CreateInsert(String name, String position, String url, boolean def)
    {
        return "INSERT INTO " + Expert.TABLE_NAME +
                " (" + Expert.NAME + ", " + Expert.POSITION + ", " + Expert.AVATAR_URL + ", " + Expert.DEF + ") VALUES ('" + name + "', '" + position + "', '" + url + "', " + def + ");";
    }
}
