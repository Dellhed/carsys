package ru.carsys.dpm_555.ui;

import android.content.Context;

import java.util.ArrayList;
import java.util.List;

import ru.carsys.dpm_555.DataBase.Measure;

public class MeasureStruct {

    public List<Measure> ListMeasure;
    public String PartName;
    public String PartImg;
    public MeasureStruct(String part_name, String part_img)
    {
        PartName = part_name;
        PartImg = part_img;
        ListMeasure = new ArrayList<>();
    }
}
