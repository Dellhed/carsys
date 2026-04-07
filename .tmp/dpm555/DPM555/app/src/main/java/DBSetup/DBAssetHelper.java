package DBSetup;

import static androidx.test.InstrumentationRegistry.getContext;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.readystatesoftware.sqliteasset.SQLiteAssetHelper;

import ru.carsys.dpm_555.DataBase.SqlIte;

public class DBAssetHelper extends SQLiteAssetHelper {

    public DBAssetHelper(Context context) {
        super(context, SqlIte.DBName, null, SqlIte.DBVersion);
    }

    public void Del(Context context)
    {
        context.deleteDatabase(SqlIte.DBName);
    }
}
