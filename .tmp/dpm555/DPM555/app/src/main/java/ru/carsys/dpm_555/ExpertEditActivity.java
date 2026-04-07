package ru.carsys.dpm_555;

import android.app.Activity;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.File;
import java.io.IOException;
import java.util.List;

import cn.wch.ch9140lib.utils.LogUtil;
import ru.carsys.dpm_555.DataBase.CarPartImg;
import ru.carsys.dpm_555.DataBase.Expert;
import ru.carsys.dpm_555.ui.CustomToast;
import ru.carsys.dpm_555.ui.ImageTools;

public class ExpertEditActivity extends AppCompatActivity {


    EditText tEdit_Position;
    ImageView iView_Avatar;
    EditText tEdit_Name;

    Expert expert;

    File destination;

    int SELECT_PICTURE = 200;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_expert_edit);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Bundle arguments = getIntent().getExtras();
        String expert_id = arguments.get("expert_id").toString();

        expert = new Expert(ExpertEditActivity.this);

        iView_Avatar = findViewById(R.id.iView_Avatar);
        tEdit_Name = findViewById(R.id.tEdit_Name);
        tEdit_Position = findViewById(R.id.tEdit_Position);

        Button pB_DeleteExpert = findViewById(R.id.pB_DeleteExpert);

        if(!expert_id.isEmpty())
        {
            expert.readItem(Integer.parseInt(expert_id));

            if (expert.getAvatarUrl() == null || expert.getAvatarUrl().isEmpty())
            {
                iView_Avatar.setImageDrawable(this.getResources().getDrawable(R.drawable.ic_expert));
            }
            else
            {
                File destination = new File(expert.getAvatarUrl());
                iView_Avatar.setImageURI(Uri.fromFile(destination));
            }
            tEdit_Name.setText(expert.getName());
            tEdit_Position.setText(expert.getPosition());
        }
        else
        {
            iView_Avatar.setImageDrawable(getDrawable(R.drawable.ic_expert));
            pB_DeleteExpert.setVisibility(View.GONE);
        }
    }

    void imageChooser()
    {
        Intent intent = new Intent();
        intent.setType("image/*");
        intent.setAction(Intent.ACTION_GET_CONTENT);
        startActivityForResult(Intent.createChooser(intent, "Select Picture"), SELECT_PICTURE);
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data)
    {
        super.onActivityResult(requestCode, resultCode, data);
        //LogUtil.d(" . requestCode=\"" + requestCode + "\"");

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
                    String PatchSourceFile = getPath(selectedImageUri);
                    String PatchDestFile = dir_images.getAbsolutePath() + "/" + FileTools.getFileName(PatchSourceFile);

                    //File source = new File(PatchSourceFile);
                    destination = new File(PatchDestFile);
                    //try {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        FileTools.storeImage(ImageTools.scaleBitmap(BitmapFactory.decodeFile(PatchSourceFile, options), 400), destination);
                        //FileTools.copyFile(source, destination);
                    //} catch (IOException e) {
                        //throw new RuntimeException(e);
                    //}
                    iView_Avatar.setImageURI(Uri.fromFile(destination));
                }
            }
        }
    }

    public String getPath(Uri uri)
    {
        String[] projection = { MediaStore.Images.Media.DATA };
        Cursor cursor = getContentResolver().query(uri, projection, null, null, null);
        if (cursor == null) return null;
        int column_index = cursor.getColumnIndexOrThrow(MediaStore.Images.Media.DATA);
        cursor.moveToFirst();
        String s=cursor.getString(column_index);
        cursor.close();
        return s;
    }

    public void onClick_pB_Back(View view) {
        Intent data = new Intent();
        setResult(Activity.RESULT_OK, data);
        finish();
    }

    public void onClick_iView_Avatar(View view) {
        imageChooser();
    }

    public void onClick_pB_SaveExpert(View view) {

        String Query = "SELECT * FROM " + Expert.TABLE_NAME + " WHERE " + Expert.NAME + "='" + tEdit_Name.getText().toString() + "' AND " + Expert.ID + "!=" + expert.getId();
        if(!expert.readItemsQuery(Query).isEmpty())
        {
            new CustomToast(this, getString(R.string.NameExists), getColor(R.color.red)).show();
            return;
        }

        if(tEdit_Name.getText().toString().isEmpty() || tEdit_Position.getText().toString().isEmpty())
        {
            new CustomToast(this, getString(R.string.PleaseFill), getColor(R.color.red)).show();
            return;
        }

        expert.setName(tEdit_Name.getText().toString());
        expert.setPosition(tEdit_Position.getText().toString());
        if (destination != null) {
            expert.setAvatarUrl(destination.getAbsolutePath());
        }

        if(expert.getId() == 0)
        {
            expert.insert();
        }
        else
        {
            expert.update();
        }

        Intent data = new Intent();
        setResult(Activity.RESULT_OK, data);
        finish();
    }

    public void onClick_pB_DeleteExpert(View view) {

        if(expert.delItem())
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