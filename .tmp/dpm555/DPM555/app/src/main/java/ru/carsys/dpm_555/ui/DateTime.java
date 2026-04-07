package ru.carsys.dpm_555.ui;

import android.os.Build;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class DateTime {

    public static class Zone{
        public static final int EN = 0;
        public static final int RU = 1;
    }

    private static int zone = Zone.EN;



    public static String getCurrentRawString() {

        LocalDateTime currentDateTime = null;
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O)
        {
            currentDateTime = LocalDateTime.now();
        }
        assert currentDateTime != null;
        return currentDateTime.toString();
    }

    public static String getCurrentString()
    {
        String formattedDateTine = null;
        LocalDateTime currentDateTime = null;
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O)
        {
            currentDateTime = LocalDateTime.now();
            switch (DateTime.zone)
            {
                case Zone.EN:
                    formattedDateTine = currentDateTime.format(DateTimeFormatter.ofPattern("MM/dd/yyyy HH:mm:ss"));
                    break;
                case Zone.RU:
                    formattedDateTine = currentDateTime.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
                    break;
            }
        }
        return formattedDateTine;
    }

    public static String RawToString(String raw_data_time)
    {
        String formattedDateTine = null;
        LocalDateTime currentDateTime = null;
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O)
        {
            currentDateTime = LocalDateTime.parse(raw_data_time);
            switch (DateTime.zone)
            {
                case Zone.EN:
                    formattedDateTine = currentDateTime.format(DateTimeFormatter.ofPattern("MM/dd/yyyy HH:mm:ss"));
                    break;
                case Zone.RU:
                    formattedDateTine = currentDateTime.format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss"));
                    break;
            }
        }
        return formattedDateTine;
    }

    public static String RawToStringDate(String raw_data_time)
    {
        String formattedDateTine = null;
        LocalDateTime currentDateTime = null;
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O)
        {
            currentDateTime = LocalDateTime.parse(raw_data_time);
            switch (DateTime.zone)
            {
                case Zone.EN:
                    formattedDateTine = currentDateTime.format(DateTimeFormatter.ofPattern("MM/dd/yyyy"));
                    break;
                case Zone.RU:
                    formattedDateTine = currentDateTime.format(DateTimeFormatter.ofPattern("dd.MM.yyyy"));
                    break;
            }
        }
        return formattedDateTine;
    }

    public static String RawToStringTime(String raw_data_time)
    {
        String formattedDateTine = null;
        LocalDateTime currentDateTime = null;
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O)
        {
            currentDateTime = LocalDateTime.parse(raw_data_time);
            formattedDateTine = currentDateTime.format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        }
        return formattedDateTine;
    }

    public static String getCurrentData() {

        LocalDate currentDate = null;
        String formattedDate = null;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            currentDate = LocalDate.now();
            switch (DateTime.zone)
            {
                case Zone.EN:
                    formattedDate = currentDate.format(DateTimeFormatter.ofPattern("MM/dd/yyyy"));
                    break;
                case Zone.RU:
                    formattedDate = currentDate.format(DateTimeFormatter.ofPattern("dd.MM.yyyy"));
                    break;
            }
        }
        assert currentDate != null;
        return formattedDate;
    }

    public static String getCurrentTime()
    {
        LocalTime currentTime = null;
        String formattedTime = null;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            currentTime = LocalTime.now();
            formattedTime = currentTime.format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        }
        return formattedTime;
    }

    public static String getFileName(String file_extension)
    {
        String formattedDateTine = null;
        LocalDateTime currentDateTime = null;
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O)
        {
            currentDateTime = LocalDateTime.now();
            formattedDateTine = currentDateTime.format(DateTimeFormatter.ofPattern("MMddyyyy_HHmmss"));

        }
        return formattedDateTine + file_extension;
    }

    public static String getName(String raw_data_time)
    {
        String formattedDateTine = null;
        LocalDateTime currentDateTime = null;
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O)
        {
            currentDateTime = LocalDateTime.parse(raw_data_time);
            switch (DateTime.zone)
            {
                case Zone.EN:
                    formattedDateTine = currentDateTime.format(DateTimeFormatter.ofPattern("MM.dd.yyyy HH.mm.ss"));
                    break;
                case Zone.RU:
                    formattedDateTine = currentDateTime.format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH.mm.ss"));
                    break;
            }
        }
        return formattedDateTine;
    }

    public static void setZone(int zone)
    {
        DateTime.zone = zone;
    }
    public static int getZone()
    {
        return DateTime.zone;
    }
}
