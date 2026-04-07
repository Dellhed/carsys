package ru.carsys.dpm_555;

public class ReportBLE {

    private static final String TAG = "ReportBLE";

    private static final boolean DEBUG = false;



    public static Report Load(byte[] Data)
    {
        Report report = new Report();
        if(!report.Load(Data))
        {
            return null;
        }

        Status.Clear();
        Status.Load(report);

        if (report.getCommand() == CMD.DEV_INFO || report.getCommand() == CMD.PARAM)
        {
            DeviceInfo.Clear();
            DeviceInfo.Load(report);
        }
        else if(report.getCommand() == CMD.MEASUREMENT)
        {
            DeviceMeasure.Clear();
            DeviceMeasure.Load(report);
        }
        else if(report.getCommand() == CMD.DEV_SETTINGS)
        {
            DeviceSetting.Clear();
            DeviceSetting.Load(report);
        }
        else if(report.getCommand() == CMD.DEV_LCD_CONTRAST)
        {
            DeviceLcdContrast.Clear();
            DeviceLcdContrast.Load(report);
        }
        else if(report.getCommand() == CMD.GALVANIZED_DETECTOR)
        {
            GalvanizationDetector.Clear();
            GalvanizationDetector.Load(report);
        }
        else if(report.getCommand() == CMD.MAGNETIC_PUTTY_DETECTOR)
        {
            MagneticPuttyDetector.Clear();
            MagneticPuttyDetector.Load(report);
        }
        else if(report.getCommand() == CMD.DEV_RANGES)
        {
            DeviceRange.Clear();
            DeviceRange.Load(report);
        }
        else if(report.getCommand() == CMD.DEV_FE_CAL)
        {
            DeviceCalibrationFe.Load(report);
        }
        else if(report.getCommand() == CMD.DEV_NFE_CAL)
        {
            DeviceCalibrationNFe.Load(report);
        }
        return report;
    }

}
