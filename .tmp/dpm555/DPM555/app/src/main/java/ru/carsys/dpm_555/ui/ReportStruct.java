package ru.carsys.dpm_555.ui;

import android.app.Activity;
import android.content.Context;

import java.util.List;

import ru.carsys.dpm_555.DataBase.Brand;
import ru.carsys.dpm_555.DataBase.CarBody;
import ru.carsys.dpm_555.DataBase.Company;
import ru.carsys.dpm_555.DataBase.Expert;
import ru.carsys.dpm_555.DataBase.Model;
import ru.carsys.dpm_555.DataBase.Report;

public class ReportStruct {
    public Context context;
    public Company company;
    public CarBody carBody;
    public Report report;
    public Expert expert;
    public List<MeasureStruct> ListMeasure;
}
