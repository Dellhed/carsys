package ru.carsys.dpm_555;

import android.util.Log;

public class Error {
    /**
     * Нет ошибок
     */
    public static final char ERR_NO = 0x00;
    /**
     * Неизвестная команда
     */
    public static final char ERR_COMMAND_UNKNOWN = 0x01;
    /**
     * Значение параметра не соответствует мин и макс
     */
    public static final char ERR_VALUE_MIN_MAX = 0x02;
    /**
     * Ошибка контрольной суммы
     */
    public static final char ERR_CS = 0x03;
    /**
     * Не правильный опкод в статус байте: READ = 0x55, WRITE = 0xАА
     */
    public static final char ERR_OPCODE = 0x04;

    private static int error;
    private static boolean IsLoad = false;

    public static void Clear()
    {
        error = 0;
        IsLoad = false;
    }

    public static void Load(Report report)
    {
        error = report.getWord(0);
        IsLoad = true;
    }

    public static boolean isLoad()
    {
        return IsLoad;
    }
    public static int get()
    {
        return error;
    }
}
