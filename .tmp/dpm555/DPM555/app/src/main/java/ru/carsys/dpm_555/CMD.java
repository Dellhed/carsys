package ru.carsys.dpm_555;

public class CMD {

    /**
     * Чтение
     */
    public final static char READ = 0x55;
    /**
     * Запись
     */
    public static final char WRITE = 0xAA;

    /**
     * Передача данных о измерении
     */
    public final static char  MEASUREMENT = 0x71;
    /**
     */
    public final static char  PARAM = 0x72;
    /**
     */
    public final static char DEV_INFO = 0x81;

    /**
     */
    public final static char DEV_SETTINGS = 0x82;

    /**
     */
    public final static char DEV_LCD_CONTRAST = 0x83;

    /**
     */
    public final static char GALVANIZED_DETECTOR = 0x84;

    /**
     */
    public final static char MAGNETIC_PUTTY_DETECTOR = 0x85;

    /**
     */
    public final static char DEV_RANGES = 0x86;

    /**
     */
    public final static char DEV_FE_CAL = 0x87;
    /**
    */
    public final static char DEV_NFE_CAL = 0x88;

    /**
     */
    public final static char RESET_CAL = 0x89;

    /**
     */
    public final static char  CURRENT_CAL_AL = 0x00;

    /**
     */
    public final static char CURRENT_CAL_FE  = 0x20;

    /**
     */
    public final static char CLEAR_CURRENT_CAL_AL = 0x10;

    /**
     */
    public final static char CLEAR_CURRENT_CAL_FE = 0x30;

    /**
     */
    public final static char CLEAR_CAL_AL = 0xC0;

    /**
     */
    public final static char ERROR = 0xE0;

    /**
     */
    public final static char CLEAR_CAL_FE_AL = 0xF0;

    /**
     */
    public final static char CLEAR_OFFSET = 0x40;



}
