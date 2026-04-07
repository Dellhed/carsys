package ru.carsys.dpm_555;

import android.Manifest;
import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.pdf.PdfDocument;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Log;
import android.webkit.WebView;

import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.List;

import ru.carsys.dpm_555.ui.LogAdapter;

public class FileTools {



    private static String[] permissions_file = new String[]{
            Manifest.permission.READ_MEDIA_IMAGES
    };


    private static final String TAG = "FileTools";
    public static String getFileName(String Patch)
    {
        String[] path = Patch.split("/");
        return path[path.length - 1];
    }
    public static void PermissionFile(Activity activity, int RequestCode)
    {
        List<String> permissionsToRequest = new ArrayList<>();
        for (String permission : permissions_file)
        {
            if (ContextCompat.checkSelfPermission(activity, permission) != PackageManager.PERMISSION_GRANTED) {
                permissionsToRequest.add(permission);
            }
        }

        if (!permissionsToRequest.isEmpty()) {
            ActivityCompat.requestPermissions(activity, permissionsToRequest.toArray(new String[0]), RequestCode );
        } else {
            LogAdapter.AddLine(" . Все разрешения доступа к файловой системе предоставлены.");
            if(DebugActivity.DEBUG)
            {
                Log.d(TAG, " . PermissionFile(), All permissions have already been granted.");
            }
        }
    }


    public static void storeText(String text, File textFile) {

        try
        {
            FileWriter writer = new FileWriter(textFile);
            writer.append(text);
            writer.flush();
            writer.close();
        }
        catch (FileNotFoundException e)
        {
            Log.d(TAG, " . File not found: " + e.getMessage());
        }
        catch (IOException e)
        {
            Log.d(TAG, " . Error accessing file: " + e.getMessage());
        }
    }

    public static void storeImage(Bitmap image, File pictureFile) {

        try
        {
            FileOutputStream fos = new FileOutputStream(pictureFile);
            image.compress(Bitmap.CompressFormat.PNG, 90, fos);
            fos.close();
        }
        catch (FileNotFoundException e)
        {
            Log.d("FileTools", "File not found: " + e.getMessage());
        }
        catch (IOException e)
        {
            Log.d("FileTools", "Error accessing file: " + e.getMessage());
        }
    }

    public static void copyFile(File sourceFile, File destFile) throws IOException {
        if(!destFile.exists()) {
            destFile.createNewFile();
        }

        FileChannel source = null;
        FileChannel destination = null;

        try {
            source = new FileInputStream(sourceFile).getChannel();
            destination = new FileOutputStream(destFile).getChannel();
            destination.transferFrom(source, 0, source.size());
            Log.i("FileTools", " . Path: \"" + destFile.getPath() + "\"");
        }
        catch (Exception ex)
        {
            Log.i("FileTools", " . Path: ERROR");
        }
        finally {
            if(source != null) {
                source.close();
            }
            if(destination != null) {
                destination.close();
            }
        }
    }


    public static boolean DeleteFile(String FilePath)
    {
        File file = new File(FilePath);
        Log.d("FileTools"," . Path File : \"" + file.getPath() + "\"");
        if (file.exists())
        {
            if(file.delete())
            {
                Log.d("FileTools"," . File Del: Ok.");
                return true;
            }
            else
            {
                Log.d("FileTools"," . File Del: Filed.");
                return false;
            }
        }
        Log.d("FileTools"," . File Del: Filed, (no exists).");
        return false;
    }

    public static String getPath(Context context, Uri uri)
    {
        String[] projection = { MediaStore.Images.Media.DATA };

        ContentResolver contentResolver = context.getContentResolver();
        if (contentResolver == null)
        {
            Log.d("FileTools"," . contentResolver=null.");
            return null;
        }

        Cursor cursor = contentResolver.query(uri, projection, null, null, null);
        if (cursor == null)
        {
            Log.d("FileTools"," . cursor=null.");
            return null;
        }
        Log.d("FileTools"," . Ok.");
        int column_index = cursor.getColumnIndexOrThrow(MediaStore.Images.Media.DATA);
        Log.d("FileTools"," . column_index=\"" + column_index + "\"");
        cursor.moveToFirst();
        String s = cursor.getString(column_index);
        Log.d("FileTools"," . s=\"" + s + "\"");
        cursor.close();
        return s;
    }
}
