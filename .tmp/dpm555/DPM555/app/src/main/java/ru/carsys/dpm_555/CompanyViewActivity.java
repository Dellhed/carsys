package ru.carsys.dpm_555;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ContentResolver;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;

import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import cn.wch.ch9140lib.utils.LogUtil;
import ru.carsys.dpm_555.DataBase.Company;
import ru.carsys.dpm_555.DataBase.Expert;
import ru.carsys.dpm_555.ui.CustomToast;
import ru.carsys.dpm_555.ui.ImageTools;
import ru.carsys.dpm_555.ui.LogAdapter;

public class CompanyViewActivity extends AppCompatActivity {

    String TAG = "CompanyViewActivity";
    EditText tEdit_Name;
    ImageView iView_Icon;
    EditText eText_Comment;

    Company company;

    File destination;

    private final int REQUEST_FILE_CODE = 110;

    int SELECT_PICTURE = 200;
    @SuppressLint("UseCompatLoadingForDrawables")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_company_view);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Bundle arguments = getIntent().getExtras();
        String company_id = arguments.get("company_id").toString();
        //Log.i(TAG, "company_id=" + company_id);

        company = new Company(CompanyViewActivity.this);

        iView_Icon = findViewById(R.id.iView_Icon);
        tEdit_Name = findViewById(R.id.tEdit_Name);

        eText_Comment = findViewById(R.id.eText_Comment);

        Button pB_DeleteCompany = findViewById(R.id.pB_DeleteCompany);

        if(!company_id.isEmpty())
        {
            company.readItem(Integer.parseInt(company_id));
        }
        else
        {
            company.setName("");
            //company.Insert();

            pB_DeleteCompany.setVisibility(View.GONE);
        }

        if(Objects.equals(company.getLogoUrl(), ""))
        {
            iView_Icon.setImageDrawable(getDrawable(R.drawable.ic_company));
        }
        else
        {
            File destination = new File(company.getLogoUrl());
            iView_Icon.setImageURI(Uri.fromFile(destination));
        }
        eText_Comment.setText(company.getDescription());
        tEdit_Name.setText(company.getName());
    }

    void imageChooser()
    {
        //FileTools.PermissionFile(this, REQUEST_FILE_CODE);
        Intent intent = new Intent();
        intent.setType("image/*");
        intent.setAction(Intent.ACTION_GET_CONTENT);
        startActivityForResult(Intent.createChooser(intent, "Select Picture"), SELECT_PICTURE);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode,
                                           @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == REQUEST_FILE_CODE) {
            List<String> deniedPermissions = new ArrayList<>();
            for (int i = 0; i < permissions.length; i++) {
                if (grantResults[i] != PackageManager.PERMISSION_GRANTED) {
                    deniedPermissions.add(permissions[i]);
                }
            }

            if (deniedPermissions.isEmpty()) {
                LogAdapter.AddLine(" . Все разрешения доступа к файловой системе предоставлены.");
                if (DebugActivity.DEBUG) {
                    Log.d(TAG, " . onRequestPermissionsResult(), All permissions granted");
                }
            } else {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                    LogAdapter.AddLine(" . Нет разрешений доступа к файловой системе: " + deniedPermissions);
                    if (DebugActivity.DEBUG) {
                        Log.d(TAG, " . onRequestPermissionsResult(), Permissions denied: " + deniedPermissions);
                    }
                }
            }
        }
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data)
    {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK)
        {
            if (requestCode == SELECT_PICTURE)
            {
                Uri selectedImageUri = data.getData();
                if (null != selectedImageUri)
                {
                    File dir_images = new File(getFilesDir().getAbsolutePath() + "/images");
                    if(!dir_images.exists())
                    {
                        if(!dir_images.mkdir())
                        {
                            return;
                        }
                    }

                    String PatchSourceFile = FileTools.getPath(this, selectedImageUri);
                    if(DebugActivity.DEBUG)
                    {
                        Log.d(TAG," . PatchSourceFile=\"" + PatchSourceFile + "\"");
                    }

                    if(PatchSourceFile == null)
                    {
                        return;
                    }
                    String PatchDestFile = dir_images.getAbsolutePath() + "/" + FileTools.getFileName(PatchSourceFile);
                    if(DebugActivity.DEBUG)
                    {
                        Log.d(TAG," . PatchDestFile=\"" + PatchDestFile + "\"");
                    }

                    if(PatchDestFile == null)
                    {
                        return;
                    }

                    File source = new File(PatchSourceFile);
                    destination = new File(PatchDestFile);

                    BitmapFactory.Options options = new BitmapFactory.Options();
                    FileTools.storeImage(ImageTools.scaleBitmap(BitmapFactory.decodeFile(PatchSourceFile, options), 400), destination);
                    /*
                    try {
                        FileTools.copyFile(source, destination);
                        if(DebugActivity.DEBUG)
                        {
                            Log.d(TAG," . Copy ok.");
                        }

                    } catch (IOException e) {
                        if(DebugActivity.DEBUG)
                        {
                            Log.d(TAG, " . Copy error.");
                        }
                    }*/
                    iView_Icon.setImageURI(Uri.fromFile(destination));
                }
            }
        }
    }


    public void onClick_iView_Icon(View view) {
        imageChooser();
    }

    public void onClick_pB_Back(View view) {
        Intent data = new Intent();
        setResult(Activity.RESULT_OK, data);
        finish();
    }

    public void onClick_pB_SaveCompany(View view)
    {
        String Query = "SELECT * FROM " + Company.TABLE_NAME + " WHERE " + Company.NAME + "='" + tEdit_Name.getText().toString() + "' AND " + Company.ID + "!=" + company.getId();
        if(!company.readItemsQuery(Query).isEmpty())
        {
            new CustomToast(this, getString(R.string.NameExists), getColor(R.color.red)).show();
            return;
        }

        if(tEdit_Name.getText().toString().isEmpty() || eText_Comment.getText().toString().isEmpty())
        {
            new CustomToast(this, getString(R.string.PleaseFill), getColor(R.color.red)).show();
            return;
        }

        if(company.getId() == 0)
        {


            company = new Company(this);
            company.setName(String.valueOf(tEdit_Name.getText()));
            if (destination != null)
            {
                company.setLogoUrl(destination.getAbsolutePath());
            }
            else
            {
                company.setLogoUrl("");
            }

            company.setDescription(String.valueOf(eText_Comment.getText()));
            company.insert();
        }
        else
        {
            company.setName(String.valueOf(tEdit_Name.getText()));
            if (destination != null)
            {
                company.setLogoUrl(destination.getAbsolutePath());
            }

            company.setDescription(String.valueOf(eText_Comment.getText()));
            company.update();
        }
        Intent data = new Intent();
        setResult(Activity.RESULT_OK, data);
        finish();
    }

    public void onClick_pB_DeleteCompany(View view)
    {
        if(company.delItem())
        {
            Intent data = new Intent();
            setResult(Activity.RESULT_OK, data);
            finish();
        }
        else
        {
            new CustomToast(this, getString(R.string.ToDeleteFirstDelete), getColor(R.color.red)).show();
        }
    }
}