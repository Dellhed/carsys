package ru.carsys.dpm_555;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;

import java.util.List;

import ru.carsys.dpm_555.DataBase.EasyMeasure;
import ru.carsys.dpm_555.DataBase.RangeLimits;
import ru.carsys.dpm_555.DataBase.Setting;
import ru.carsys.dpm_555.ui.Convert;
import ru.carsys.dpm_555.ui.ImageTools;
import ru.carsys.dpm_555.ui.MeasureListAdapter;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link HomeFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class HomeFragment extends Fragment {

    private String TAG = "HomeFragment";
    MeasureListAdapter measureListAdapter;
    Button pB_ClearEasyMeasureList;
    TextView textV_Result;
    TextView tView_MetalTypeBase;
    TextView tView_Unit;
    TextView tView_MetalTypExt;
    TextView tView_Count;
    TextView textV_MinimumValue;
    TextView textV_MaximumValue;
    TextView textV_MediumValue;
    TextView tView_Description;

    TextView tView_Mode;
    View view_TurboMode;

    TextView tView_SN;
    TextView tView_Voltage;
    View view_ContinuousMode;

    View view_Message;
    ImageView view_Batt;

    LinearLayout lLayout_RangBox;
    View view_Rang;

    View view_Offset;
    TextView tView_Offset;
    float Rk = 0;

    RangeLimits rangeLimits;

    Context context;

    public HomeFragment() {
        // Required empty public constructor
    }

    public void setContext(Activity activity) {
        super.onAttach(activity);
        context = activity.getApplicationContext();
    }

    public static HomeFragment newInstance() {
        return new HomeFragment();
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }
    ListView List_Measure;
    @SuppressLint("MissingInflatedId")
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState)
    {

        View view = inflater.inflate(R.layout.fragment_home, container, false);
        context = getContext();
        if (context == null) {
            Log.d(TAG, " . onCreateView(), context == null");
        }

        textV_Result = view.findViewById(R.id.textV_Result);
        tView_MetalTypeBase = view.findViewById(R.id.tView_MetalTypeBase);
        pB_ClearEasyMeasureList = view.findViewById(R.id.pB_ClearEasyMeasureList);
        tView_Unit = view.findViewById(R.id.tView_Unit);
        tView_MetalTypExt = view.findViewById(R.id.tView_MetalTypExt);
        tView_Count = view.findViewById(R.id.tView_Count);

        textV_MinimumValue = view.findViewById(R.id.textV_MinimumValue);
        textV_MaximumValue = view.findViewById(R.id.textV_MaximumValue);
        textV_MediumValue = view.findViewById(R.id.textV_MediumValue);

        tView_Description = view.findViewById(R.id.tView_Description);

        lLayout_RangBox = view.findViewById(R.id.lLayout_RangBox);
        view_Rang = view.findViewById(R.id.view_Rang);

        tView_Mode = view.findViewById(R.id.tView_Mode);
        view_TurboMode = view.findViewById(R.id.view_TurboMode);

        view_Message = view.findViewById(R.id.view_Message);

        tView_SN = view.findViewById(R.id.tView_SN);
        tView_Voltage = view.findViewById(R.id.tView_Voltage);
        view_ContinuousMode = view.findViewById(R.id.view_ContinuousMode);
        view_Batt = view.findViewById(R.id.view_Batt);
        view_Message.setVisibility(View.GONE);

        view_Offset = view.findViewById(R.id.view_Offset);
        view_Offset.setVisibility(View.GONE);

        tView_Offset = view.findViewById(R.id.tView_Offset);
        tView_Offset.setVisibility(View.GONE);

        rangeLimits = new RangeLimits(context);

        tView_Unit.setText(Setting.getUnitsOfMeasurementString());

        view.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener()
        {
            @Override
            public boolean onPreDraw()
            {
                if (view.getViewTreeObserver().isAlive())
                {
                    view.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                UpdateRk();
                return true;
            }
        });

        List_Measure = view.findViewById(R.id.lView_Measure);

        if(List_Measure == null)
        {
            if(DebugActivity.DEBUG)
            {
                Log.d(TAG, " . List_Measure == null");
            }

            return view;
        }
        EasyMeasure pEasyMeasure = new EasyMeasure(context);
        List<EasyMeasure> pEasyMeasureList = pEasyMeasure.readItems("id DESC");
        measureListAdapter = new MeasureListAdapter(context, pEasyMeasureList);
        List_Measure.setAdapter(measureListAdapter);
        StatisticUpdate(pEasyMeasureList);
        pB_ClearEasyMeasureList.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                if(pEasyMeasure.delTable())
                {

                }
                view_Message.animate().scaleX(0);
                view_Message.animate().scaleY(0);
                view_Message.animate().setDuration(100);
                view_Message.animate().start();
                view_Message.animate().withEndAction(() -> {
                            view_Message.setVisibility(View.GONE);
                        }).start();

                MeasureListUpdate();
            }
        });
        DeviceInfo.sendRead();
        return view;
    }

    private void DrawRangBox()
    {
        String Query = "SELECT * FROM " + RangeLimits.TABLE_NAME + " WHERE " + RangeLimits.ENABLED + "=1";
        List<RangeLimits> RangeLimitsList = rangeLimits.readItemsQuery(Query);
        int Min = 0;
        int Max = 0;
        UpdateRk();

        //Log.d(TAG, " . Load, RK: " + Rk + ", RK2: " + Rk2);
        for(int index = 0;index < RangeLimitsList.size();index++)
        //for(RangeLimits RangeLimitsItem : RangeLimitsList)
        {
            RangeLimits RangeLimitsItem = RangeLimitsList.get(index);
            if(Max + 1 != RangeLimitsItem.getMin())
            {
                Max = RangeLimitsItem.getMin() - 1;
                View view_Range = new View(context);
                view_Range.setBackgroundColor(Color.GRAY);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(
                        (int) ((Max - Min) / Rk),
                        (int) Convert.DpToPixel(context, 12)
                );
                view_Range.setLayoutParams(layoutParams);
                lLayout_RangBox.addView(view_Range);
            }
            int Width = RangeLimitsItem.getMax() - RangeLimitsItem.getMin();
            Min = RangeLimitsItem.getMin();
            Max = RangeLimitsItem.getMax();
            View view_Range = new View(context);
            if (RangeLimitsItem.getEnabled() != 0)
            {
                view_Range.setBackgroundColor(Color.parseColor(RangeLimitsItem.getColor()));
            }
            else
            {
                view_Range.setBackgroundColor(Color.GRAY);
            }
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(
                    (int) (Width / Rk),
                    (int) Convert.DpToPixel(context, 12)
            );

            view_Range.setLayoutParams(layoutParams);
            lLayout_RangBox.addView(view_Range);
            if(index == RangeLimitsList.size() - 1)
            {
                if(Max < DeviceInfo.getMaxMeasureThick())
                {
                    View view_RangeEnd = new View(context);
                    view_RangeEnd.setBackgroundColor(Color.GRAY);
                    LinearLayout.LayoutParams layoutParamsEnd = new LinearLayout.LayoutParams(
                            (int) ((DeviceInfo.getMaxMeasureThick() - Max) / Rk),
                            (int) Convert.DpToPixel(context, 12)
                    );
                    view_RangeEnd.setLayoutParams(layoutParamsEnd);
                    lLayout_RangBox.addView(view_RangeEnd);
                }
            }
        }
    }

    private void UpdateRk()
    {
        if(DeviceInfo.getMaxMeasureThick() != 0)
        {
            Rk = (float)((float)DeviceInfo.getMaxMeasureThick() / (float)lLayout_RangBox.getWidth());
        }
        else
        {
            Rk = (float)(3500.0f / (float)lLayout_RangBox.getWidth());
        }
    }


    private void RangUpdate(int value)
    {
        if(lLayout_RangBox.getWidth() > 0)
        {
            ConstraintLayout.LayoutParams lp = (ConstraintLayout.LayoutParams) view_Rang.getLayoutParams();
            int Margin = (int)(value / Rk) + 21;
            lp.setMarginStart(Margin);
            view_Rang.setLayoutParams(lp);
        }
    }

    public static boolean getFlag(int Var, int Flag)
    {
        return ((Var & Flag) == Flag);
    }

    private void StatisticUpdate(List<EasyMeasure> pEasyMeasureList)
    {
        EasyMeasure pEasyMeasure = new EasyMeasure(context);
        if(!pEasyMeasureList.isEmpty())
        {
            if(Setting.getUnitsOfMeasurementID() == 0)
            {
                textV_Result.setText("" + (float)((float)pEasyMeasureList.get(0).getValue() / 1000.0f));
                textV_MinimumValue.setText(pEasyMeasure.getMimValue() / 1000.0f + " " + Setting.getUnitsOfMeasurementString());
                textV_MaximumValue.setText(pEasyMeasure.getMaxValue() / 1000.0f + " " + Setting.getUnitsOfMeasurementString());
                textV_MediumValue.setText(pEasyMeasure.getMediumValue() / 1000.0f + " " + Setting.getUnitsOfMeasurementString());
            }
            else
            {
                textV_Result.setText("" + pEasyMeasureList.get(0).getValue());
                textV_MinimumValue.setText(pEasyMeasure.getMimValue() + " " + Setting.getUnitsOfMeasurementString());
                textV_MaximumValue.setText(pEasyMeasure.getMaxValue() + " " + Setting.getUnitsOfMeasurementString());
                textV_MediumValue.setText(pEasyMeasure.getMediumValue() + " " + Setting.getUnitsOfMeasurementString());
            }
            if(getFlag(pEasyMeasureList.get(0).getMode(), Status.MODE_F))
            {
                tView_Mode.setText(getString(R.string.FE));
            }
            else if(getFlag(pEasyMeasureList.get(0).getMode(), Status.MODE_N))
            {
                tView_Mode.setText(getString(R.string.NFE));
            }
            else
            {
                tView_Mode.setText(getString(R.string.AUTO));
            }

            if(getFlag(pEasyMeasureList.get(0).getTurbo(), Status.TURBO_MODE))
            {
                view_TurboMode.setVisibility(View.VISIBLE);
            }
            else
            {
                view_TurboMode.setVisibility(View.INVISIBLE);
            }
            tView_Unit.setText(Setting.getUnitsOfMeasurementString());
            tView_MetalTypeBase.setText(pEasyMeasureList.get(0).getBaseMaterial());
            tView_MetalTypExt.setText(pEasyMeasureList.get(0).getExtMaterial());
            if((pEasyMeasureList.get(0).getFlags() & DeviceMeasure.FLAG_PUTTY) == DeviceMeasure.FLAG_PUTTY)
            {
                tView_Description.setVisibility(View.VISIBLE);
                view_Message.setVisibility(View.VISIBLE);

                view_Message.animate().scaleX(1);
                view_Message.animate().scaleY(1);
                view_Message.animate().setDuration(100);
                view_Message.animate().withEndAction(() -> {
                    tView_Description.setText(pEasyMeasureList.get(0).getExtMaterial());
                    tView_Description.setTextColor(Color.RED);

                        }).start();
                tView_MetalTypExt.setTextColor(Color.RED);
            }
            else
            {
                tView_MetalTypExt.setTextColor(Color.WHITE);
                RangeLimits rangeLimits = new RangeLimits(getContext());
                RangeLimits range = rangeLimits.getRang(pEasyMeasureList.get(0).getValue());
                if(DeviceMeasure.getOffset() != 0)
                {
                    view_Message.setVisibility(View.GONE);
                    tView_Description.setVisibility(View.GONE);
                }
                else
                {
                    view_Message.setVisibility(View.VISIBLE);
                    tView_Description.setVisibility(View.VISIBLE);
                }
                view_Message.animate().scaleX(1);
                view_Message.animate().scaleY(1);
                view_Message.animate().setDuration(100);

                view_Message.animate().withEndAction(() -> {
                    if(range != null)
                    {
                        tView_Description.setText(range.getComment());
                    }
                    else
                    {
                        tView_Description.setText("");
                    }

                    tView_Description.setTextColor(Color.WHITE);
                        }).start();

            }
            tView_Count.setText("" + pEasyMeasureList.size());
            if(pEasyMeasureList.get(0).getValue() < 0)
            {
                RangUpdate(0);
            }
            else
            {
                RangUpdate(pEasyMeasureList.get(0).getValue());
            }
        }
        else
        {
            textV_Result.setText("----");
            tView_MetalTypeBase.setText("");
            tView_MetalTypExt.setText("");
            tView_Count.setText("0");
            textV_MinimumValue.setText("-");
            textV_MaximumValue.setText("-");
            textV_MediumValue.setText("-");
            tView_Description.setText("");
            view_TurboMode.setVisibility(View.INVISIBLE);

            view_Offset.setVisibility(View.GONE);
            tView_Offset.setVisibility(View.GONE);
            RangUpdate(0);
        }
    }


    @SuppressLint("SetTextI18n")
    public void MeasureListUpdate()
    {
        context = getContext();
        if(context == null)
        {
            Log.d(TAG, " . InfoUpdate(), context == null!");
            return;
        }

        if(DeviceMeasure.getOffset() != 0)
        {
            view_Message.setVisibility(View.GONE);
            view_Offset.setVisibility(View.VISIBLE);
            tView_Offset.setVisibility(View.VISIBLE);
            if(Setting.getUnitsOfMeasurementID() == 1)
            {
                tView_Offset.setText(getString(R.string.ComparisonMode) + " " + DeviceMeasure.getOffset() + " " + Setting.getUnitsOfMeasurementString());
            }
            else
            {
                tView_Offset.setText(getString(R.string.ComparisonMode) + " " + ((float)DeviceMeasure.getOffset() / 1000.0f) + " " + Setting.getUnitsOfMeasurementString());
            }
        }
        else
        {
            view_Message.setVisibility(View.VISIBLE);
            view_Offset.setVisibility(View.GONE);
            tView_Offset.setVisibility(View.GONE);
        }
        EasyMeasure pEasyMeasure = new EasyMeasure(context);
        List<EasyMeasure> pEasyMeasureList = pEasyMeasure.readItems("id DESC");
        measureListAdapter.updateList(pEasyMeasureList);
        StatisticUpdate(pEasyMeasureList);
    }

    @SuppressLint({"ResourceAsColor", "SetTextI18n", "DefaultLocale"})
    public void InfoUpdate()
    {
        context = getContext();
        if(context == null)
        {
            Log.d(TAG, " . InfoUpdate(), context == null!");
            return;
        }
        UpdateRk();
        DrawRangBox();
        if(DebugActivity.DEBUG)
        {
            Log.d(TAG, " . InfoUpdate(), Ok!");
        }
        if(tView_SN == null || tView_Mode == null || view_ContinuousMode == null || view_TurboMode == null)
        {
            return;
        }
        tView_SN.setText("#" + String.format("%04X", (DeviceInfo.getDeviceNumber() & 0xFFFF)));
        float v = DeviceInfo.getBatteryResult() / 100.0f;
        if(DeviceInfo.getBatteryResult() < DeviceInfo.getLowBatteryThreshold())
        {
            ImageTools.setColor(context, view_Batt, R.drawable.battery, Color.RED, "this");
        }
        else
        {
            ImageTools.setColor(context, view_Batt, R.drawable.battery, R.color.textColorPrimary, "this");
        }
        tView_Voltage.setText("" + String.format("%.02f",v));
        if(getFlag(Status.getMode(), Status.MODE_F))
        {
            tView_Mode.setText(getString(R.string.FE));
            view_ContinuousMode.setVisibility(View.VISIBLE);
        }
        else if(getFlag(Status.getMode(), Status.MODE_N))
        {
            tView_Mode.setText(getString(R.string.NFE));
        }
        else
        {
            tView_Mode.setText(getString(R.string.AUTO));
        }

        if(getFlag(Status.getContinuesMode(), Status.CONTINUES_MODE))
        {
            view_ContinuousMode.setVisibility(View.VISIBLE);
        }
        else
        {
            view_ContinuousMode.setVisibility(View.INVISIBLE);
        }

        if(getFlag(Status.getTurbo(), Status.TURBO_MODE))
        {
            view_TurboMode.setVisibility(View.VISIBLE);
        }
        else
        {
            view_TurboMode.setVisibility(View.INVISIBLE);
        }
    }
}