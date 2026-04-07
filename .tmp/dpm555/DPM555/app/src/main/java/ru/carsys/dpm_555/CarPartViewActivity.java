package ru.carsys.dpm_555;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Matrix;
import android.opengl.GLSurfaceView;
import android.os.Bundle;
import android.util.Log;
import android.view.Display;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.devs.vectorchildfinder.VectorChildFinder;
import com.devs.vectorchildfinder.VectorDrawableCompat;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import android.view.LayoutInflater;

import cn.wch.ch9140lib.utils.LogUtil;
import ru.carsys.dpm_555.DataBase.CarBody;
import ru.carsys.dpm_555.DataBase.CarPart;
import ru.carsys.dpm_555.DataBase.CarPoint;
import ru.carsys.dpm_555.DataBase.QueryCarPart;
import ru.carsys.dpm_555.DataBase.QueryCarPoint;
import ru.carsys.dpm_555.DataBase.Setting;
import ru.carsys.dpm_555.ui.CarPartListAdapter;
import ru.carsys.dpm_555.ui.Convert;
import ru.carsys.dpm_555.ui.CustomToast;
import ru.carsys.dpm_555.ui.Point;

public class CarPartViewActivity extends AppCompatActivity {

    private static final String TAG = "CarPartViewActivity";

    ImageView iView_Car;
    FrameLayout fLayout_root;
    ListView lView_ListCarPart;
    CarBody carBody;
    CarPart carPart;

    String PartName;

    private final boolean MoveImg_Enabled = false;

    FloatingActionButton actionButton_Add;
    FloatingActionButton actionButton_Del;
    FloatingActionButton actionButton_Copy;
    FloatingActionButton actionButton_Default;

    List<Point> ListPoint = new ArrayList<>();

    float LayoutWidth;
    float LayoutHeight;

    float Z;

    @SuppressLint({"MissingInflatedId", "UseCompatLoadingForDrawables"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_car_part_view);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Bundle arguments = getIntent().getExtras();
        carBody = new CarBody(CarPartViewActivity.this);
        carBody.readItem(Integer.parseInt(arguments.get("car_body_id").toString()));


        iView_Car = findViewById(R.id.iView_Car);
        fLayout_root = findViewById(R.id.fLayout_root);

        GetLayoutWH();

        actionButton_Add = findViewById(R.id.actionButton_Add);
        actionButton_Add.setEnabled(false);
        actionButton_Del = findViewById(R.id.actionButton_Del);
        actionButton_Del.setEnabled(false);

        actionButton_Copy = findViewById(R.id.actionButton_Copy);
        actionButton_Copy.setEnabled(false);

        actionButton_Default = findViewById(R.id.actionButton_Default);
        actionButton_Default.setEnabled(false);

        VectorChildFinder vector = new VectorChildFinder(this, carBody.getImageResId(), iView_Car);

        carPart = new CarPart(CarPartViewActivity.this);


        String Query = "SELECT * FROM " + CarPart.TABLE_NAME + " WHERE " + CarPart.CAR_BODY_ID + "=" + carBody.getId();

        List<CarPart> ListCarPart = carPart.readItemsQuery(Query);

        lView_ListCarPart = findViewById(R.id.lView_ListCarPart);
        CarPartListAdapter carPartListAdapter = new CarPartListAdapter(CarPartViewActivity.this, ListCarPart);
        lView_ListCarPart.setAdapter(carPartListAdapter);

        lView_ListCarPart.setOnItemClickListener(new AdapterView.OnItemClickListener()
        {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id)
            {
                actionButton_Default.setEnabled(true);

                carPartListAdapter.switchSelection(position);
                carPart = (CarPart) carPartListAdapter.getItem(position);
                String NewPartName = carPart.getPartName();
                if((PartName != null) && PartName.equals(NewPartName))
                {
                    return;
                }
                PartName = NewPartName;
                fLayout_root.removeAllViews();
                fLayout_root.addView(iView_Car);
                if(ToggleItem.IsRun)
                {
                    ToggleItem.Stop(true);
                }

                iView_Car.animate().rotation(carPart.getAngle()).setDuration(Setting.getAnimationSpeed());
                final float[] dX = new float[1];
                final float[] dY = new float[1];
                if(MoveImg_Enabled) {
                    iView_Car.setOnTouchListener(new View.OnTouchListener() {
                        @SuppressLint("ClickableViewAccessibility")
                        @Override
                        public boolean onTouch(View v, MotionEvent event) {
                            switch (event.getAction()) {
                                case MotionEvent.ACTION_DOWN:
                                    dX[0] = iView_Car.getX() - event.getRawX();
                                    dY[0] = iView_Car.getY() - event.getRawY();
                                    break;

                                case MotionEvent.ACTION_MOVE:
                                    iView_Car.animate()
                                            .x(event.getRawX() + dX[0])
                                            .y(event.getRawY() + dY[0])
                                            .setDuration(0)
                                            .start();
                                    break;
                                case MotionEvent.ACTION_UP:
                                    Log.d(TAG, " . X=\"" + Convert.PixelsToDp(CarPartViewActivity.this, (float) (event.getRawX() + dX[0])) + "f\"");
                                    Log.d(TAG, " . Y=\"" + Convert.PixelsToDp(CarPartViewActivity.this, (float) (event.getRawY() + dY[0])) + "f\"");
                                    break;
                                case MotionEvent.ACTION_CANCEL:
                                    break;
                                default:
                                    return false;
                            }
                            return true;
                        }
                    });
                }
                iView_Car.animate().x(Convert.DpToPixel(CarPartViewActivity.this, carPart.getX())).setDuration(Setting.getAnimationSpeed());
                iView_Car.animate().y(Convert.DpToPixel(CarPartViewActivity.this, carPart.getY())).setDuration(Setting.getAnimationSpeed());
                //iView_Car.animate().x(ListCarPart.get(position).GetX()).setDuration(1200);
                //iView_Car.animate().y(ListCarPart.get(position).GetY()).setDuration(1200);
                Z = carPart.getZ();
                iView_Car.animate().scaleY(Z).setDuration(Setting.getAnimationSpeed());;
                iView_Car.animate().scaleX(Z).setDuration(Setting.getAnimationSpeed());

                iView_Car.animate().withEndAction(() -> {
                    VectorDrawableCompat.VFullPath ToggleVector = vector.findPathByName(PartName);
                    VectorDrawableCompat.VFullPath HideVector = vector.findPathByName(carPart.getPartHideName());
                    ToggleItem.ToggleItemInit(iView_Car, ToggleVector, HideVector);
                    ToggleItem.Start(40);
                    LoadPoints();
                }).start();
            }
        });
    }

    public void GetLayoutWH()
    {
        fLayout_root.post(new Runnable(){
            public void run(){
                LayoutWidth = fLayout_root.getHeight();
                LayoutHeight = fLayout_root.getWidth();
            }
        });
    }

    public void onClick_Back(View view) {
        this.finish();
    }

    int getIdRightSide(int side, int car_body_id)
    {
        int new_side = side & 0x0F | CarPart.SIDE_RIGHT;
        String NewQuery = "SELECT * FROM " + CarPart.TABLE_NAME + " WHERE " + CarPart.CAR_SIDE + "=" + new_side  + " AND " +CarPart.CAR_BODY_ID + "=" + car_body_id;
        CarPart NewCarPart = new CarPart(this);
        List<CarPart> ListCarPart = NewCarPart.readItemsQuery(NewQuery);
        if(ListCarPart.isEmpty())
        {
            return -1;
        }
        return ListCarPart.get(0).getId();
    }

    int getIdLeftSide(int side, int car_body_id)
    {
        int new_side = side & 0x0F | CarPart.SIDE_LEFT;
        String NewQuery = "SELECT * FROM " + CarPart.TABLE_NAME + " WHERE " + CarPart.CAR_SIDE + "=" + new_side  + " AND " +CarPart.CAR_BODY_ID + "=" + car_body_id;
        CarPart NewCarPart = new CarPart(this);
        List<CarPart> ListCarPart = NewCarPart.readItemsQuery(NewQuery);
        if(ListCarPart.isEmpty())
        {
            return -1;
        }
        return ListCarPart.get(0).getId();
    }

    public void setPointColor(Point point, int BorderColor, int FillColor) {

        VectorChildFinder iView_Point = new VectorChildFinder(CarPartViewActivity.this, R.drawable.icon_point, point.iView_Point);
        VectorDrawableCompat.VFullPath BorderItem = iView_Point.findPathByName("Point");
        BorderItem.setFillColor(BorderColor);
        VectorDrawableCompat.VFullPath FillItem = iView_Point.findPathByName("Point_fill");
        FillItem.setFillColor(FillColor);
        FillItem.setFillAlpha(0.5f);
        point.iView_Point.invalidate();
    }

    @SuppressLint("ClickableViewAccessibility")
    void LoadPoints()
    {
        CarPoint carPoint = new CarPoint(CarPartViewActivity.this);
        String Query = "SELECT * FROM " + CarPoint.TABLE_NAME + " WHERE " + CarPoint.CAR_PART_ID + "=" + carPart.getId() + " ORDER BY " + CarPoint.NUM;
        List<CarPoint> ListCarPoint = carPoint.readItemsQuery(Query);
        ListPoint.clear();
        fLayout_root.removeAllViews();
        fLayout_root.addView(iView_Car);
        actionButton_Add.setEnabled(false);
        actionButton_Del.setEnabled(false);

        for(CarPoint ItemPoint : ListCarPoint)
        {
            Point point = new Point(CarPartViewActivity.this, ItemPoint.getNum());
            point.Data = ItemPoint;
            point.Ui.setX(Convert.DpToPixel(CarPartViewActivity.this, ItemPoint.getX()) * 1);
            point.Ui.setY(Convert.DpToPixel(CarPartViewActivity.this, ItemPoint.getY()) * 1);
            ListPoint.add(point);

            fLayout_root.addView(point.Ui, (int) Convert.DpToPixel(CarPartViewActivity.this, 32.0f), (int)Convert.DpToPixel(CarPartViewActivity.this, 32.0f));
            final float[] dX = new float[1];
            final float[] dY = new float[1];


            point.Ui.setOnTouchListener(new View.OnTouchListener()
            {
                @SuppressLint("UseCompatLoadingForDrawables")
                @Override
                public boolean onTouch(View v, MotionEvent event) {
                    for(Point point :  ListPoint)
                    {
                       // point.Ui.setBackground(getDrawable(R.drawable.icon_point_black));
                        setPointColor(point, Color.BLACK, Color.WHITE);
                        point.Ui.invalidate();
                        point.Action = false;
                    }
                    point.Ui.setBackground(getDrawable(R.drawable.icon_point_red));
                    setPointColor(point, Color.RED, Color.WHITE);
                    point.Action = true;
                    actionButton_Del.setEnabled(true);
                    switch (event.getAction())
                    {
                        case MotionEvent.ACTION_DOWN:
                            dX[0] = point.Ui.getX() - event.getRawX();
                            dY[0] = point.Ui.getY() - event.getRawY();
                            break;

                        case MotionEvent.ACTION_MOVE:
                            point.Ui.animate()
                                    .x(event.getRawX() + dX[0])
                                    .y(event.getRawY() + dY[0])
                                    .setDuration(0)
                                    .start();
                            break;
                        case MotionEvent.ACTION_UP:
                            point.Data.setX(Convert.PixelsToDp(CarPartViewActivity.this, point.Ui.getX()));
                            point.Data.setY(Convert.PixelsToDp(CarPartViewActivity.this, point.Ui.getY()));
                            point.Data.update();
                            break;
                        case MotionEvent.ACTION_CANCEL:
                            break;
                        default:
                            return false;
                    }
                    return true;
                }
            });
        }
        if(ListCarPoint.size() < 20)
        {
            actionButton_Add.setEnabled(true);
        }
        else
        {
            actionButton_Add.setEnabled(false);
        }

        if(ListCarPoint.isEmpty())
        {
            actionButton_Copy.setEnabled(false);
        }
        else
        {
            //CarPart carPart = new CarPart(CarPartViewActivity.this);
            //carPart.readItem(carPart.getId());

            if((carPart.getCarSide() & CarPart.SIDE_UPPER) == CarPart.SIDE_UPPER)
            {
                actionButton_Copy.setEnabled(false);
            }
            else
            {
                int side = 0;
                if((carPart.getCarSide() & CarPart.SIDE_RIGHT) == CarPart.SIDE_RIGHT)
                {
                    if(getIdLeftSide(carPart.getCarSide(), carPart.getCarBodyId()) == -1)
                    {
                        actionButton_Copy.setEnabled(false);
                    }
                    else
                    {
                        actionButton_Copy.setEnabled(true);
                    }
                }
                else if((carPart.getCarSide() & CarPart.SIDE_LEFT) == CarPart.SIDE_LEFT)
                {
                    if(getIdRightSide(carPart.getCarSide(), carPart.getCarBodyId()) == -1)
                    {
                        actionButton_Copy.setEnabled(false);
                    }
                    else
                    {
                        actionButton_Copy.setEnabled(true);
                    }
                }

            }

        }
    }

    @SuppressLint({"UseCompatLoadingForDrawables", "ClickableViewAccessibility"})
    public void on_actionButton_Add(View view) {
        //Point point = new Point(CarPartViewActivity.this);

        CarPoint carPoint = new CarPoint(CarPartViewActivity.this);

        int NewId = (ListPoint.size() + 1);
        if(NewId < 20)
        {
            actionButton_Add.setEnabled(true);
        }
        else
        {
            actionButton_Add.setEnabled(false);
        }
        carPoint.setNum(NewId);
        carPoint.setCarPartId(carPart.getId());
        carPoint.setX(Convert.PixelsToDp(CarPartViewActivity.this, (LayoutHeight / 2)) - 16);
        carPoint.setY(Convert.PixelsToDp(CarPartViewActivity.this, (LayoutWidth / 2)) - 16);
        carPoint.insert();
        LoadPoints();
    }

    public void on_actionButton_Del(View view)
    {
        for(int index = 0; index < ListPoint.size(); index++)
        {
            Point point = ListPoint.get(index);
            if(point.Action)
            {
                if(point.Data.delItem())
                {
                    new CustomToast(CarPartViewActivity.this, getString(R.string.Removed), Color.GREEN).show();
                }
                else
                {
                    new CustomToast(CarPartViewActivity.this, getString(R.string.Error), Color.RED).show();
                }
                break;
            }
        }
        LoadPoints();
        for(int index = 0; index < ListPoint.size(); index++)
        {
            Point point = ListPoint.get(index);
            if(point.Data.getNum() != index + 1)
            {
                point.Data.setNum(index + 1);
                point.Data.update();
            }
        }
        actionButton_Del.setEnabled(false);
        ListPoint.clear();
        LoadPoints();
    }

    public void on_actionButton_Copy(View view)
    {
        new CustomToast(CarPartViewActivity.this, getString(R.string.ThePointsCopied), getColor(R.color.textColorPrimary)).show();

        CarPart CurrentCarPart = new CarPart(CarPartViewActivity.this);
        CurrentCarPart.readItem(carPart.getId());

        String CurrentQuery = "SELECT * FROM " + CarPoint.TABLE_NAME + " WHERE " + CarPoint.CAR_PART_ID + "=" + carPart.getId() + " ORDER BY " + CarPoint.NUM;
        CarPoint CurrentCarPoint = new CarPoint(this);
        List<CarPoint> CurrentListCarPoint = CurrentCarPoint.readItemsQuery(CurrentQuery);

        CarPart NewCarPart = new CarPart(CarPartViewActivity.this);
        if((CurrentCarPart.getCarSide() & CarPart.SIDE_RIGHT) == CarPart.SIDE_RIGHT)
        {
            NewCarPart.readItem(getIdLeftSide(CurrentCarPart.getCarSide(), CurrentCarPart.getCarBodyId()));
        }
        else if((CurrentCarPart.getCarSide() & CarPart.SIDE_LEFT) == CarPart.SIDE_LEFT)
        {
            NewCarPart.readItem(getIdRightSide(CurrentCarPart.getCarSide(), CurrentCarPart.getCarBodyId()));
        }
        CarPoint NewCarPoint = new CarPoint(this);
        String NewQuery = "SELECT * FROM " + CarPoint.TABLE_NAME + " WHERE " + CarPoint.CAR_PART_ID + " = " + NewCarPart.getId() + " ORDER BY " + CarPoint.NUM;
        List<CarPoint> NewListCarPoint = NewCarPoint.readItemsQuery(NewQuery);
        for(CarPoint DelCarPoint : NewListCarPoint)
        {
            DelCarPoint.delItem();
        }
        for(int index = 0;index < CurrentListCarPoint.size();index++)
        {
            CarPoint ItemCarPoint = new CarPoint(this);
            ItemCarPoint.setCarPartId(NewCarPart.getId());
            ItemCarPoint.setNum(CurrentListCarPoint.get(index).getNum());
            ItemCarPoint.setX(Convert.PixelsToDp(CarPartViewActivity.this, LayoutHeight) - CurrentListCarPoint.get(index).getX() - 32);
            ItemCarPoint.setY(CurrentListCarPoint.get(index).getY());
            ItemCarPoint.insert();
        }
    }

    public void on_actionButton_Default(View view) {

        CarPoint carPoint = new CarPoint(CarPartViewActivity.this);
        carPoint.delete(CarPoint.CAR_PART_ID + " = " + carPart.getId());
        carPoint.setDef(carBody.getId(), carPart.getId());
        new CustomToast(CarPartViewActivity.this,getString(R.string.ThePointsReset), getColor(R.color.textColorPrimary)).show();

        //carPoint.delTable();
        LoadPoints();
    }
}