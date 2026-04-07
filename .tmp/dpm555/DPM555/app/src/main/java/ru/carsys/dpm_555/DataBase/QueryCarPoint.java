package ru.carsys.dpm_555.DataBase;

import android.database.sqlite.SQLiteDatabase;

import ru.carsys.dpm_555.R;

public class QueryCarPoint {

    public static final String EXISTS_TABLE ="DROP TABLE IF EXISTS [main].[" + CarPoint.TABLE_NAME + "];";
    /**
     * Table creation query string "car_point"
     **/

    public static final String CREATE_TABLE = "CREATE TABLE [main].[" + CarPoint.TABLE_NAME + "] (" +
            "[" + CarPoint.ID + "] INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE, " +
            "[" + CarPoint.CAR_PART_ID + "] INTEGER NOT NULL REFERENCES [" + CarPart.TABLE_NAME + "]([" + CarPart.ID + "]) ON DELETE RESTRICT ON UPDATE CASCADE, " +
            "[" + CarPoint.NUM + "] INTEGER(11), " +
            "[" + CarPoint.X + "] FLOAT, " +
            "[" + CarPoint.Y + "] FLOAT);";

    public static String CreateInsert(int car_part_id, int num, float x, float y)
    {
        return "INSERT INTO " + CarPoint.TABLE_NAME +
                " (" +
                CarPoint.CAR_PART_ID + ", " +
                CarPoint.NUM + ", " +
                CarPart.X + ", " +
                CarPart.Y + " " +
                ") VALUES (" +
                car_part_id + ", " +
                num + ", " +
                x + ", " +
                y + ");";
    }

    public static void createSUV(SQLiteDatabase db, int CarPartId)
    {
        if(CarPartId == QueryCarPart.getId(db, CarBody.SUV, R.string.RightFrontFender))
        {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 33.0666656494141f, 100.794097900391f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 87.8447952270508f, 110.029167175293f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 144.009368896484f, 117.310760498047f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 194.498611450195f, 124.411460876465f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 55.4819450378418f, 139.710403442383f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 104.888885498047f, 142.399993896484f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 163.946533203125f, 143.431243896484f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 207.644439697266f, 161.244430541992f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 42.3677101135254f, 179.847564697266f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 39.2298622131348f, 223.457992553711f));
        }
        else if(CarPartId == QueryCarPart.getId(db, CarBody.SUV, R.string.RightFrontDoor)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 77.1656265258789f, 134.557968139648f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 125.683334350586f, 134.557968139648f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 175.829849243164f, 134.557968139648f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 225.422225952148f, 134.557968139648f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 77.1656265258789f, 182.577774047852f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 125.683334350586f, 182.577774047852f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 175.829849243164f, 182.577774047852f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 225.422225952148f, 182.577774047852f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 77.1656265258789f, 228.100006103516f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 125.683334350586f, 228.100006103516f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 175.829849243164f, 228.100006103516f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 225.422225952148f, 228.100006103516f));
        }
        else if(CarPartId == QueryCarPart.getId(db, CarBody.SUV, R.string.RightBackDoor)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 58.3041648864746f, 97.2170104980469f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 112.243057250977f, 100.929168701172f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 167.837844848633f, 102.226737976074f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 220.853469848633f, 103.556945800781f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 116.62882232666f, 152.709716796875f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 168f, 153.953125f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 221.511108398438f, 154.488906860352f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 132.977783203125f, 203.568054199219f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 178.488891601563f, 203.917709350586f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 222.933334350586f, 204.622222900391f));
        }
        else if(CarPartId == QueryCarPart.getId(db, CarBody.SUV, R.string.RightBackFender)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 147.393051147461f, 75.0395812988281f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 120.908683776855f, 100.800003051758f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 90.8444442749023f, 129.600006103516f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 123.02222442627f, 143.822219848633f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 155.375350952148f, 145.573608398438f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 185.955551147461f, 145.955551147461f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 83.1999969482422f, 183.660415649414f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 116.622222900391f, 186.11735534668f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 151.131591796875f, 183.628128051758f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 185.600006103516f, 178.66667175293f));
        }
        else if(CarPartId == QueryCarPart.getId(db, CarBody.SUV, R.string.RightFrontDoorFrame)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 77.1968765258789f, 62.390625f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 137.481246948242f, 73.0666656494141f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 186.66667175293f, 102.595832824707f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 231.468399047852f, 137.771530151367f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 252.098617553711f, 184.835067749023f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 251.484375f, 239.815979003906f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 204.643753051758f, 265.399291992188f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 153.58854675293f, 265.079162597656f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 103.822219848633f, 264.355560302734f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 76.6222229003906f, 225.777770996094f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 71.466667175293f, 162.311126708984f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 56.8888893127441f, 98.3052062988281f));
        }
        else if(CarPartId == QueryCarPart.getId(db, CarBody.SUV, R.string.RightBackDoorFrame)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 103.487846374512f, 69.8243026733398f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 149.688888549805f, 70.5777740478516f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 194.481597900391f, 69.8444442749023f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 219.377777099609f, 110.77222442627f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 234.32292175293f, 166.222229003906f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 238.933334350586f, 226.671524047852f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 202.66667175293f, 270.404174804688f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 150.868057250977f, 269.155548095703f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 118.044441223145f, 235.199996948242f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 82.1333389282227f, 201.600006103516f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 47.3027763366699f, 161.161117553711f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 66.1333312988281f, 105.777778625488f));
        }
        else if(CarPartId == QueryCarPart.getId(db, CarBody.SUV, R.string.RightPillar1)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 275.934387207031f, 192.484024047852f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 251.861801147461f, 170.16145324707f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 223.28889465332f, 150.577774047852f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 194.488891601563f, 143.455551147461f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 167.132293701172f, 138.815628051758f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 136.909729003906f, 139.184722900391f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 106.311111450195f, 141.33332824707f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 75.0642395019531f, 143.466659545898f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 40.533332824707f, 146.311111450195f));
        }
        else if(CarPartId == QueryCarPart.getId(db, CarBody.SUV, R.string.RightPillar2)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 139.197570800781f, 88.2163162231445f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 148.826736450195f, 129.93229675293f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 158.220153808594f, 173.688888549805f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 161.256591796875f, 216.545486450195f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 160.701385498047f, 261.51806640625f));
        }
        else if(CarPartId == QueryCarPart.getId(db, CarBody.SUV, R.string.RightRockerPanel)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 265.12255859375f, 200.550689697266f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 228.27604675293f, 199.270492553711f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 196.456604003906f, 198.222229003906f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 162.66667175293f, 197.513198852539f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 128.13264465332f, 196.545837402344f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 96.5479202270508f, 196.074310302734f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 63.4124984741211f, 195.733337402344f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 33.2347221374512f, 193.257293701172f));
        }
        else if(CarPartId == QueryCarPart.getId(db, CarBody.SUV, R.string.LeftFrontFender)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 284.799987792969f, 100.794097900391f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 230.021881103516f, 110.029167175293f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 173.857299804688f, 117.310760498047f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 123.368057250977f, 124.411460876465f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 262.384735107422f, 139.710403442383f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 212.977783203125f, 142.399993896484f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 153.920135498047f, 143.431243896484f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 110.222229003906f, 161.244430541992f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 275.498962402344f, 179.847564697266f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 278.636810302734f, 223.457992553711f));
        }
        else if(CarPartId == QueryCarPart.getId(db, CarBody.SUV, R.string.LeftFrontDoor)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 92.4444427490234f, 134.557968139648f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 142.036819458008f, 134.557968139648f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 192.183334350586f, 134.557968139648f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 240.701049804688f, 134.557968139648f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 92.4444427490234f, 182.577774047852f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 142.036819458008f, 182.577774047852f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 192.183334350586f, 182.577774047852f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 240.701049804688f, 182.577774047852f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 92.4444427490234f, 228.100006103516f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 142.036819458008f, 228.100006103516f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 192.183334350586f, 228.100006103516f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 240.701049804688f, 228.100006103516f));
        }
        else if(CarPartId == QueryCarPart.getId(db, CarBody.SUV, R.string.LeftBackDoor)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 97.0131988525391f, 103.556945800781f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 150.028823852539f, 102.226737976074f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 205.623611450195f, 100.929168701172f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 259.5625f, 97.2170104980469f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 96.3555603027344f, 154.488906860352f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 149.866668701172f, 153.953125f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 201.237854003906f, 152.709716796875f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 94.9333343505859f, 204.622222900391f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 139.377777099609f, 203.917709350586f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 184.888885498047f, 203.568054199219f));
        }
        else if(CarPartId == QueryCarPart.getId(db, CarBody.SUV, R.string.LeftBackFender)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 170.473617553711f, 75.0395812988281f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 196.957977294922f, 100.800003051758f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 227.022216796875f, 129.600006103516f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 194.844451904297f, 143.822219848633f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 162.491317749023f, 145.573608398438f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 131.911117553711f, 145.955551147461f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 234.666687011719f, 183.660415649414f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 201.244445800781f, 186.11735534668f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 166.735076904297f, 183.628128051758f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 132.266662597656f, 178.66667175293f));
        }
        else if(CarPartId == QueryCarPart.getId(db, CarBody.SUV, R.string.LeftFrontDoorFrame)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 240.669799804688f, 62.390625f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 180.38542175293f, 73.0666656494141f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 131.199996948242f, 102.595832824707f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 86.3982696533203f, 137.771530151367f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 65.7680511474609f, 184.835067749023f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 66.3822937011719f, 239.815979003906f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 113.222915649414f, 265.399291992188f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 164.278121948242f, 265.079162597656f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 214.044448852539f, 264.355560302734f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 241.244445800781f, 225.777770996094f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 246.399993896484f, 162.311126708984f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 260.977783203125f, 98.3052062988281f));
        }
        else if(CarPartId == QueryCarPart.getId(db, CarBody.SUV, R.string.LeftBackDoorFrame)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 214.378814697266f, 69.8243026733398f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 168.177780151367f, 70.5777740478516f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 123.385070800781f, 69.8444442749023f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 98.4888916015625f, 110.77222442627f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 83.5437469482422f, 166.222229003906f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 78.9333343505859f, 226.671524047852f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 115.199996948242f, 270.404174804688f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 166.998611450195f, 269.155548095703f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 199.822235107422f, 235.199996948242f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 235.733337402344f, 201.600006103516f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 270.563903808594f, 161.161117553711f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 251.733337402344f, 105.777778625488f));
        }
        else if(CarPartId == QueryCarPart.getId(db, CarBody.SUV, R.string.LeftPillar1)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 41.9322814941406f, 192.484024047852f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 66.0048675537109f, 170.16145324707f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 94.5777740478516f, 150.577774047852f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 123.377777099609f, 143.455551147461f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 150.734375f, 138.815628051758f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 180.956939697266f, 139.184722900391f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 211.555557250977f, 141.33332824707f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 242.802429199219f, 143.466659545898f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 277.333343505859f, 146.311111450195f));
        }
        else if(CarPartId == QueryCarPart.getId(db, CarBody.SUV, R.string.LeftPillar2)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 178.669097900391f, 88.2163162231445f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 169.039932250977f, 129.93229675293f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 159.646514892578f, 173.688888549805f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 156.610076904297f, 216.545486450195f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 157.165283203125f, 261.51806640625f));
        }
        else if(CarPartId == QueryCarPart.getId(db, CarBody.SUV, R.string.LeftRockerPanel)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 52.7441101074219f, 200.550689697266f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 89.5906219482422f, 199.270492553711f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 121.410064697266f, 198.222229003906f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 155.199996948242f, 197.513198852539f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 189.734024047852f, 196.545837402344f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 221.318756103516f, 196.074310302734f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 254.454162597656f, 195.733337402344f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 284.631958007813f, 193.257293701172f));
        }
        else if(CarPartId == QueryCarPart.getId(db, CarBody.SUV, R.string.Hood)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 95.8222198486328f, 275.022216796875f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 155.061462402344f, 269.65380859375f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 209.066665649414f, 250.167709350586f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 110.896873474121f, 217.093399047852f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 163.010757446289f, 209.94792175293f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 218.951385498047f, 203.681945800781f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 108.417358398438f, 149.422912597656f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 159.834381103516f, 159.28889465332f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 218.320831298828f, 164.437850952148f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 97.0666656494141f, 91.1999969482422f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 150.755554199219f, 100.800003051758f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 208.017013549805f, 112.888885498047f));
        }
        else if(CarPartId == QueryCarPart.getId(db, CarBody.SUV, R.string.EngineCompartment)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 83.2180557250977f, 302.399993896484f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 139.706939697266f, 294.040588378906f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 191.640975952148f, 288.888885498047f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 224.355560302734f, 254.873962402344f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 236.800003051758f, 207.822219848633f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 237.155548095703f, 162.311111450195f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 226.500350952148f, 117.784378051758f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 186.698608398438f, 80.7312469482422f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 136.562515258789f, 76.9079895019531f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 82.1732635498047f, 70.1430587768555f));
        }
        else if(CarPartId == QueryCarPart.getId(db, CarBody.SUV, R.string.TrunkLid)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 80.1999969482422f, 158.749649047852f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 129.616668701172f, 157.645141601563f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 180.084381103516f, 158.933334350586f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 238.577774047852f, 158.399993896484f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 78.5319442749023f, 193.939239501953f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 129.774307250977f, 193.603469848633f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 184.513534545898f, 193.606597900391f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 238.568756103516f, 193.618408203125f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 79.2888870239258f, 227.737152099609f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 129.600006103516f, 229.155548095703f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 183.384719848633f, 226.423614501953f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 237.511108398438f, 225.971176147461f));
        }
        else if(CarPartId == QueryCarPart.getId(db, CarBody.SUV, R.string.Trunk)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 108.444442749023f, 145.955551147461f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 157.858673095703f, 142.71110534668f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 205.111801147461f, 145.220138549805f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 237.866668701172f, 165.517715454102f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 243.911117553711f, 202.096878051758f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 244.977783203125f, 238.769104003906f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 209.417358398438f, 267.028472900391f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 162.488876342773f, 268.266662597656f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 110.755554199219f, 268.802429199219f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 74.6666641235352f, 239.479858398438f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 75.7211837768555f, 202.819793701172f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 76.0888900756836f, 163.377777099609f));
        }
        else if(CarPartId == QueryCarPart.getId(db, CarBody.SUV, R.string.Roof)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 65.459716796875f, 238.755554199219f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 139.434722900391f, 242.350341796875f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 208.722229003906f, 242.643753051758f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 284.273956298828f, 249.244445800781f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 66.1333312988281f, 203.555557250977f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 137.236801147461f, 203.192016601563f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 207.972229003906f, 204.922576904297f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 291.214935302734f, 207.808334350586f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 65.5999984741211f, 127.822219848633f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 136.711090087891f, 126.048263549805f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 206.237854003906f, 123.8642578125f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 287.644439697266f, 117.866668701172f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 66.1333312988281f, 164.45832824707f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 14, 138.302062988281f, 164.800003051758f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 15, 207.629165649414f, 164.800003051758f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 16, 290.133331298828f, 158.755569458008f));
        }
    }

    public static void createSedan(SQLiteDatabase db, int CarPartId)
    {
        if(CarPartId == QueryCarPart.getId(db, CarBody.Sedan, R.string.RightFrontFender))
        {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 229.3708f, 153.9556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 175.8222f, 147.0222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 124.5872f, 139.9014f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 74.13333f, 133.6889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 210.1382f, 179.0222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 147.7333f, 162.6667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 94.22222f, 168f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 77.00035f, 201.4222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 65.42223f, 234.8445f));

        }
        else if(CarPartId == QueryCarPart.getId(db, CarBody.Sedan, R.string.RightFrontDoor)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 218.1333f, 153.6028f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 172.3583f, 150.7555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 131.7333f, 150.4486f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 90.48889f, 150.2222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 217.6f, 186.1333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 174.5778f, 184.3535f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 132.6222f, 185.4222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 92.8f, 186.4889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 216.3438f, 222.4f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 178.6736f, 220.8f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 131.5021f, 220.7267f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 86.04444f, 221.6889f));

        }else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Sedan, R.string.RightBackDoor)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 225.4222f, 149.8667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 187.7333f, 148.4444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 141.1555f, 148.6944f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 94.04444f, 147.9899f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 225.2444f, 190.0444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 183.8222f, 188.2212f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 142.9406f, 187.5802f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 223.2889f, 233.7778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 185.7778f, 232.0753f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 148.2667f, 230.2646f));

        }else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Sedan, R.string.RightBackFender)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 191.6444f, 151.4667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 147.9111f, 145.0667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 106.1497f, 143.6587f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 65.77778f, 138.0813f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 209.0889f, 180.0889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 164.2667f, 180.2667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 132.4444f, 181.1555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 102.7052f, 181.1555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 68.13577f, 180.4444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 241.6f, 209.2444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 259.5555f, 244.8f));

        }else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Sedan, R.string.RightFrontDoorFrame)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 82.13333f, 89.37187f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 136.8889f, 93.93681f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 180.7111f, 118.4889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 223.2889f, 148.766f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 247.8222f, 185.4222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 254.9333f, 232.3556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 242.1333f, 272.1778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 193.4979f, 274.6667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 142.0444f, 275.1979f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 88.83889f, 273.6f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 75.23055f, 224.3556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 69.68889f, 176.5333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 66.01667f, 124.2667f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Sedan, R.string.RightBackDoorFrame)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 136.8889f, 96.27465f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 182.0878f, 90.78403f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 216.3361f, 117.8667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 223.2889f, 161.9556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 222.9826f, 202.1333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 221.5111f, 246.0444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 198.7556f, 271.4667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 155.7333f, 274.3111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 124.0889f, 246.9333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 94.75555f, 211.5556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 73.6f, 176f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 70.4f, 133.8667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 102.2222f, 114.3111f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Sedan, R.string.RightPillar1)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 211.2f, 223.4667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 175.2889f, 199.3674f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 144.7111f, 172.2667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 111.6444f, 153.6601f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 76.97778f, 139.0222f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Sedan, R.string.RightPillar2)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 264.8889f, 166.2222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 216.7111f, 161.9556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 171.3004f, 159.4667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 128.3556f, 157.1555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 84.50347f, 161.1854f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 41.42222f, 172.9778f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Sedan, R.string.RightPillar3)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 216.7111f, 152.7111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 187.7333f, 171.7844f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 164.6222f, 189.5111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 137.7778f, 209.0667f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Sedan, R.string.RightPillar4)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 154.3111f, 99.73333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 160f, 132.7601f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 167.1111f, 164.0889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 170.6667f, 197.1555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 173.1555f, 233.4222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 169.9556f, 270.5778f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Sedan, R.string.RightRockerPanel)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 275.9111f, 212.4444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 246.0444f, 213.5111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 213.1555f, 214.092f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 179.9458f, 215.2889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 142.9667f, 213.1555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 106.8444f, 213.6889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 73.24445f, 215.2889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 41.6f, 213.5111f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Sedan, R.string.LeftFrontFender)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 88.49583f, 153.9556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 142.0444f, 147.0222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 193.2795f, 139.9014f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 243.7333f, 133.6889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 107.7285f, 179.0222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 170.1333f, 162.6667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 223.6444f, 168f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 240.8663f, 201.4222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 252.4445f, 234.8445f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Sedan, R.string.LeftFrontDoor)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 99.73334f, 153.6028f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 145.5083f, 150.7555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 186.1333f, 150.4486f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 227.3778f, 150.2222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 100.2667f, 186.1333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 143.2889f, 184.3535f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 185.2444f, 185.4222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 225.0667f, 186.4889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 101.5229f, 222.4f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 139.1931f, 220.8f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 186.3646f, 220.7267f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 231.8222f, 221.6889f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Sedan, R.string.LeftBackDoor)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 92.44444f, 149.8667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 130.1333f, 148.4444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 176.7111f, 148.6944f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 223.8222f, 147.9899f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 92.62222f, 190.0444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 134.0444f, 188.2212f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 174.926f, 187.5802f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 94.57777f, 233.7778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 132.0889f, 232.0753f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 169.6f, 230.2646f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Sedan, R.string.LeftBackFender)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 126.2222f, 151.4667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 169.9556f, 145.0667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 211.717f, 143.6587f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 252.0889f, 138.0813f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 108.7778f, 180.0889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 153.6f, 180.2667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 185.4222f, 181.1555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 215.1615f, 181.1555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 249.7309f, 180.4444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 76.26666f, 209.2444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 58.31113f, 244.8f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Sedan, R.string.LeftFrontDoorFrame)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 235.7333f, 89.37187f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 180.9778f, 93.93681f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 137.1556f, 118.4889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 94.57777f, 148.766f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 70.04445f, 185.4222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 62.93333f, 232.3556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 75.73334f, 272.1778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 124.3688f, 274.6667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 175.8222f, 275.1979f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 229.0278f, 273.6f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 242.6361f, 224.3556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 248.1778f, 176.5333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 251.85f, 124.2667f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Sedan, R.string.LeftBackDoorFrame)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 180.9778f, 96.27465f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 135.7788f, 90.78403f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 101.5306f, 117.8667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 94.57777f, 161.9556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 94.88403f, 202.1333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 96.35556f, 246.0444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 119.1111f, 271.4667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 162.1333f, 274.3111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 193.7778f, 246.9333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 223.1111f, 211.5556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 244.2667f, 176f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 247.4667f, 133.8667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 215.6444f, 114.3111f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Sedan, R.string.LeftPillar1)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 106.6667f, 223.4667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 142.5778f, 199.3674f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 173.1556f, 172.2667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 206.2222f, 153.6601f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 240.8889f, 139.0222f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Sedan, R.string.LeftPillar2)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 52.97778f, 166.2222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 101.1556f, 161.9556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 146.5663f, 159.4667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 189.5111f, 157.1555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 233.3632f, 161.1854f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 276.4445f, 172.9778f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Sedan, R.string.LeftPillar3)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 101.1556f, 152.7111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 130.1333f, 171.7844f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 153.2444f, 189.5111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 180.0889f, 209.0667f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Sedan, R.string.LeftPillar4)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 163.5556f, 99.73333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 157.8667f, 132.7601f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 150.7556f, 164.0889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 147.2f, 197.1555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 144.7111f, 233.4222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 147.9111f, 270.5778f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Sedan, R.string.LeftRockerPanel)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 41.95557f, 212.4444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 71.82222f, 213.5111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 104.7111f, 214.092f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 137.9208f, 215.2889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 174.9f, 213.1555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 211.0222f, 213.6889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 244.6222f, 215.2889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 276.2667f, 213.5111f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Sedan, R.string.Hood)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 97.42152f, 264f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 113.7542f, 220.6458f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 117.6889f, 171.0222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 111.258f, 126.0097f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 98.31111f, 83.55556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 151.4667f, 263.2889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 158.2222f, 218.8445f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 166.9333f, 171.9111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 154.6667f, 124.1816f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 142.7556f, 81.95556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 196.4444f, 260.6222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 214.7556f, 217.7778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 218.6667f, 170.8445f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 14, 213.5257f, 127.4417f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 15, 199.1111f, 84.8f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Sedan, R.string.EngineCompartment)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 95.28889f, 280.8889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 142.5778f, 280.3556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 192.7111f, 275.8392f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 228.2667f, 232.8712f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 238.9333f, 173.4198f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 228.4444f, 115.0222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 186.8344f, 73.25452f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 142.9333f, 69.40556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 95.14757f, 71.28889f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Sedan, R.string.TrunkLid)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 174.9333f, 83.26979f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 161.7778f, 121.2444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 153.9556f, 164.7865f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 159.6444f, 211.9076f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 177.7778f, 254.5778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 128.1778f, 85.15556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 118.4f, 122.0365f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 118.1153f, 165.8667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 122.2559f, 214.7556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 129.4222f, 250.4889f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Sedan, R.string.Trunk)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 177.0667f, 84.26667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 168.5333f, 120.6201f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 167.1111f, 163.7333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 165.9215f, 206.2771f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 176.7125f, 254.4285f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 146.4889f, 255.2128f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 115.5556f, 246.5778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 112.3556f, 207.2771f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 112f, 166.4f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 112.7111f, 132.8f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 113.4222f, 89.2177f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 146.1333f, 79.64445f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Sedan, R.string.Roof)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 78.93333f, 231.7948f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 120.5333f, 231.7948f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 164.6222f, 231.7948f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 204.4444f, 231.7948f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 247.1111f, 205.3333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 246.0444f, 166.0444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 247.8222f, 122.3111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 206.2323f, 98.77361f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 160.7417f, 98.77361f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 121.1111f, 98.77361f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 81.42223f, 98.77361f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 52.55729f, 124.2017f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 49.57431f, 160.7555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 14, 53.68889f, 201.7778f));

        }
    }

    public static void createHatchback(SQLiteDatabase db, int CarPartId)
    {
        if(CarPartId == QueryCarPart.getId(db, CarBody.Hatchback, R.string.RightFrontFender)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 261.1243f, 149.5111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 204.0889f, 138.2913f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 144.7111f, 130.6667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 88.71111f, 122.1333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 232.3556f, 168.7111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 171.9111f, 148.6222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 116.6222f, 159.1111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 88.17778f, 191.6444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 76.08889f, 244.6222f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Hatchback, R.string.RightFrontDoor)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 245.9326f, 143.8298f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 190.8962f, 140.1212f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 133.2813f, 132.4979f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 75.02222f, 130.3333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 244.2667f, 183.5236f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 188.8f, 184.3556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 134.0444f, 181.1555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 85.15556f, 182.2222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 242.3111f, 228.8f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 187.2f, 226.7781f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 134.4f, 226.6667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 80.71111f, 228.5538f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Hatchback, R.string.RightBackDoor)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 226.4889f, 141.9632f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 180.4444f, 138.0715f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 131.9111f, 135.7726f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 86.9118f, 136.2559f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 229.3333f, 192.5333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 178.9705f, 190.8073f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 123.3476f, 189.6156f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 234.6667f, 238.9333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 193.0667f, 237.4885f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 143.6444f, 234.1333f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Hatchback, R.string.RightBackFender)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 169.6f, 94.7132f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 136.226f, 93.0323f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 104.5333f, 88.35555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 168.5333f, 139.8858f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 125.1556f, 139.7333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 205.6889f, 173.1555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 235.7333f, 209.6f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Hatchback, R.string.RightFrontDoorFrame)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 73.71146f, 58.73299f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 124.8f, 62.4f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 173.1555f, 80f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 219.7333f, 108.6222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 257.4222f, 157.6889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 258.4889f, 219.3399f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 223.9858f, 265.4222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 166.5778f, 264.7111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 105.4222f, 264.3556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 62.15903f, 219.6701f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 61.86666f, 160.7111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 53.51111f, 104f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Hatchback, R.string.RightBackDoorFrame)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 122.3111f, 77.66597f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 176.3556f, 74.25139f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 228.3201f, 116.0889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 231.8222f, 169.0667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 238.3094f, 222.4872f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 210.4889f, 266.8445f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 156.8f, 266.1333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 121.2444f, 220.9778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 76.97778f, 171.9111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 84.97778f, 116.4444f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Hatchback, R.string.RightPillar1)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 290.3111f, 173.1555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 256.6035f, 152.6035f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 221.3333f, 136f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 182.4f, 124.6188f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 139.7333f, 124.0889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 96.35555f, 127.6444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 47.77847f, 132.8438f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Hatchback, R.string.RightPillar2)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 152f, 80.71111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 160f, 123.0302f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 163.0222f, 162.6667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 163.5556f, 202.4889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 164.6222f, 240.8889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 166.9333f, 278.2222f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Hatchback, R.string.RightRockerPanel)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 282.6667f, 196.4444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 250.3111f, 200.7111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 215.9576f, 201.4222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 178.4889f, 200.7111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 141.3333f, 201.7778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 108.8f, 201.7115f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 71.46667f, 202.4889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 35.73333f, 202.1333f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Hatchback, R.string.LeftFrontFender)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 56.74237f, 149.5111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 113.7778f, 138.2913f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 173.1556f, 130.6667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 229.1555f, 122.1333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 85.51111f, 168.7111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 145.9556f, 148.6222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 201.2444f, 159.1111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 229.6889f, 191.6444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 241.7778f, 244.6222f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Hatchback, R.string.LeftFrontDoor)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 71.93404f, 143.8298f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 126.9705f, 140.1212f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 184.5854f, 132.4979f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 242.8445f, 130.3333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 73.60001f, 183.5236f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 129.0667f, 184.3556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 183.8222f, 181.1555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 232.7111f, 182.2222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 75.55556f, 228.8f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 130.6667f, 226.7781f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 183.4667f, 226.6667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 237.1555f, 228.5538f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Hatchback, R.string.LeftBackDoor)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 91.37778f, 141.9632f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 137.4222f, 138.0715f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 185.9556f, 135.7726f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 230.9549f, 136.2559f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 88.53334f, 192.5333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 138.8962f, 190.8073f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 194.5191f, 189.6156f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 83.2f, 238.9333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 124.8f, 237.4885f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 174.2222f, 234.1333f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Hatchback, R.string.LeftBackFender)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 148.2667f, 94.7132f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 181.6406f, 93.0323f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 213.3333f, 88.35555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 149.3333f, 139.8858f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 192.7111f, 139.7333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 112.1778f, 173.1555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 82.13333f, 209.6f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Hatchback, R.string.LeftFrontDoorFrame)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 244.1552f, 58.73299f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 193.0667f, 62.4f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 144.7111f, 80f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 98.13333f, 108.6222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 60.44446f, 157.6889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 59.37778f, 219.3399f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 93.88091f, 265.4222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 151.2889f, 264.7111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 212.4444f, 264.3556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 255.7076f, 219.6701f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 256f, 160.7111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 264.3556f, 104f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Hatchback, R.string.LeftBackDoorFrame)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 195.5556f, 77.66597f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 141.5111f, 74.25139f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 89.54652f, 116.0889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 86.04445f, 169.0667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 79.5573f, 222.4872f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 107.3778f, 266.8445f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 161.0667f, 266.1333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 196.6222f, 220.9778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 240.8889f, 171.9111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 232.8889f, 116.4444f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Hatchback, R.string.LeftPillar1)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 27.55557f, 173.1555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 61.26318f, 152.6035f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 96.53334f, 136f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 135.4667f, 124.6188f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 178.1333f, 124.0889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 221.5111f, 127.6444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 270.0882f, 132.8438f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Hatchback, R.string.LeftPillar2)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 165.8667f, 80.71111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 157.8667f, 123.0302f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 154.8445f, 162.6667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 154.3111f, 202.4889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 153.2444f, 240.8889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 150.9333f, 278.2222f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Hatchback, R.string.LeftRockerPanel)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 35.20001f, 196.4444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 67.55556f, 200.7111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 101.909f, 201.4222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 139.3778f, 200.7111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 176.5333f, 201.7778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 209.0667f, 201.7115f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 246.4f, 202.4889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 282.1333f, 202.1333f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Hatchback, R.string.Hood)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 104.1778f, 297.4222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 124.0889f, 238.0958f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 139.0222f, 181.6889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 128.3556f, 126.7556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 110.9333f, 73.42223f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 163.5556f, 292.4445f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 183.1111f, 238.8764f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 186.9451f, 184.1778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 184.1778f, 132.0889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 177.4222f, 84.8f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 231.8222f, 251.3299f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 241.4222f, 185.7778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 236.2667f, 124.9778f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Hatchback, R.string.EngineCompartment)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 122.3111f, 310.4f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 177.0667f, 303.4667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 222.8847f, 277.9153f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 253.1555f, 244.4444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 252.0889f, 192.8889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 249.9556f, 137.4222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 225.7778f, 90.84444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 178.4889f, 64.33784f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 124.0889f, 57.24445f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Hatchback, R.string.TrunkLid)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 83.55556f, 160.1778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 120.2024f, 160.3555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 157.1503f, 159.6653f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 196.8f, 160f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 238.2222f, 160.5333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 88.88889f, 196.8f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 120.8181f, 195.7333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 157.8667f, 198.5778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 194.8445f, 197.8667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 236.0889f, 199.6444f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Hatchback, R.string.Trunk)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 89.42223f, 99.91111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 129.0667f, 97.24445f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 174.4f, 98.13333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 218.4889f, 101.1556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 257.0667f, 123.5556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 246.7556f, 174.4f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 204.2667f, 204.9809f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 155.5556f, 204.4444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 111.6444f, 204.9778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 72f, 177.6f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 63.52882f, 126.0444f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Hatchback, R.string.Roof)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 96.17778f, 248.4639f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 145.0667f, 249.0667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 194.8445f, 246.9333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 245.6889f, 245.5111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 264.5333f, 204.6222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 263.6445f, 163.2f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 240.1778f, 118.5556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 189.1555f, 118.2222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 142.7556f, 116.3288f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 97.24445f, 115.2194f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 73.95555f, 157.3333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 74.78889f, 201.4222f));

        }
    }

    public static void createStationWagon(SQLiteDatabase db, int CarPartId)
    {
        if(CarPartId == QueryCarPart.getId(db, CarBody.StationWagon, R.string.RightFrontFender)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 217.2444f, 144.201f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 167.8281f, 140.2667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 120.1813f, 133.1555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 70.75555f, 131.0222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 35.2f, 121.5389f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 273.7892f, 183.3004f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 217.9556f, 180.0868f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 186.6667f, 164.0889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 142.9333f, 162.3111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 96.71111f, 164.8f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 46.57778f, 162.3111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 54.93333f, 194.3111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 45.51111f, 233.0667f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.StationWagon, R.string.RightFrontDoor)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 226.4889f, 149.5111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 179.0309f, 148.0962f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 131.9111f, 146.6729f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 78.95277f, 144.9014f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 227.2333f, 184.3698f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 176.3555f, 183.659f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 129.4222f, 183.274f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 81.06667f, 180.4444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 224.3556f, 227.3778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 178.1333f, 225.2444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 132.5608f, 224.1778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 81.42223f, 222.4f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.StationWagon, R.string.RightBackDoor)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 237.1555f, 156.9778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 189.1555f, 156.2667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 130.8517f, 153.0552f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 73.24445f, 150.9333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 233.6069f, 198.5781f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 185.6f, 196.0889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 132.9778f, 196.0889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 232.8889f, 241.2688f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 187.7333f, 239.1219f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 144.7111f, 237.1302f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.StationWagon, R.string.RightBackFender)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 140.8f, 79.82222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 109.5111f, 108.2667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 76.44444f, 130.3101f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 170.6667f, 147.0222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 135.4667f, 146.1333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 100.6222f, 146.6687f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 182.0444f, 180.4444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 140.4302f, 187.5601f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 100.6222f, 187.2479f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 59.56181f, 187.9111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 226.1333f, 195.7333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 258.8445f, 221.6889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 273.7938f, 254.7642f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.StationWagon, R.string.RightFrontDoorFrame)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 88.20104f, 101.8663f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 137.9556f, 107.2f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 178.1333f, 125.3333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 217.9556f, 151.5247f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 247.4667f, 184.5333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 254.5778f, 220.9847f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 252.8f, 265.4222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 221.5191f, 287.1111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 176.3556f, 285.3333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 124.8f, 283.5555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 87.8243f, 258.3111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 84.62222f, 216.3556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 77.16424f, 174.0444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 14, 66.87986f, 135.657f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.StationWagon, R.string.RightBackDoorFrame)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 114.1333f, 93.34444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 151.7764f, 94.76285f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 190.2437f, 96.17778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 217.6f, 121.7778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 227.2017f, 157.9448f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 239.2944f, 201.4299f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 241.4222f, 247.4646f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 211.5556f, 277.5111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 161.0667f, 278.9333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 127.2889f, 258.3111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 104.1778f, 224.1778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 59.37778f, 203.2f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 62.22222f, 155.9111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 14, 79.64445f, 119.6444f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.StationWagon, R.string.RightPillar1)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 275.9111f, 197.5111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 249.2444f, 174.0486f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 218.3111f, 152f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 183.8222f, 149.1555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 145.7778f, 146.3288f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 110.9333f, 147.0222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 74.19271f, 148.0941f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 39.11111f, 148.4444f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.StationWagon, R.string.RightPillar2)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 142.2222f, 90.84444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 148.8f, 128f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 160.1646f, 161.6f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 166.7556f, 201.0691f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 168.8889f, 236.2667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 164.2535f, 273.9733f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.StationWagon, R.string.RightRockerPanel)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 275.2437f, 187.2219f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 237.5413f, 184.7111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 198.0767f, 183.5042f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 158.9333f, 184f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 119.8344f, 182.5899f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 80.35833f, 183.9948f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 41.61007f, 184.7111f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.StationWagon, R.string.LeftFrontFender)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 100.6222f, 144.201f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 150.0386f, 140.2667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 197.6854f, 133.1555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 247.1111f, 131.0222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 282.6667f, 121.5389f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 44.07742f, 183.3004f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 99.91112f, 180.0868f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 131.2f, 164.0889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 174.9333f, 162.3111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 221.1555f, 164.8f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 271.2889f, 162.3111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 262.9333f, 194.3111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 272.3556f, 233.0667f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.StationWagon, R.string.LeftFrontDoor)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 91.37778f, 149.5111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 138.8358f, 148.0962f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 185.9556f, 146.6729f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 238.9139f, 144.9014f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 90.63333f, 184.3698f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 141.5111f, 183.659f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 188.4444f, 183.274f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 236.8f, 180.4444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 93.51111f, 227.3778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 139.7333f, 225.2444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 185.3059f, 224.1778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 236.4445f, 222.4f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.StationWagon, R.string.LeftBackDoor)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 80.71112f, 156.9778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 128.7111f, 156.2667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 187.0149f, 153.0552f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 244.6222f, 150.9333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 84.25972f, 198.5781f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 132.2667f, 196.0889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 184.8889f, 196.0889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 84.97778f, 241.2688f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 130.1333f, 239.1219f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 173.1556f, 237.1302f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.StationWagon, R.string.LeftBackFender)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 177.0667f, 79.82222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 208.3556f, 108.2667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 241.4222f, 130.3101f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 147.2f, 147.0222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 182.4f, 146.1333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 217.2444f, 146.6687f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 135.8222f, 180.4444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 177.4365f, 187.5601f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 217.2444f, 187.2479f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 258.3049f, 187.9111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 91.73334f, 195.7333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 59.02222f, 221.6889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 44.07291f, 254.7642f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.StationWagon, R.string.LeftFrontDoorFrame)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 229.6656f, 101.8663f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 179.9111f, 107.2f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 139.7333f, 125.3333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 99.91112f, 151.5247f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 70.40001f, 184.5333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 63.28889f, 220.9847f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 65.06667f, 265.4222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 96.34756f, 287.1111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 141.5111f, 285.3333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 193.0667f, 283.5555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 230.0424f, 258.3111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 233.2444f, 216.3556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 240.7024f, 174.0444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 14, 250.9868f, 135.657f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.StationWagon, R.string.LeftBackDoorFrame)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 203.7333f, 93.34444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 166.0903f, 94.76285f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 127.6229f, 96.17778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 100.2667f, 121.7778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 90.66493f, 157.9448f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 78.57222f, 201.4299f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 76.44444f, 247.4646f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 106.3111f, 277.5111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 156.8f, 278.9333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 190.5778f, 258.3111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 213.6889f, 224.1778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 258.4889f, 203.2f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 255.6444f, 155.9111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 14, 238.2222f, 119.6444f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.StationWagon, R.string.LeftPillar1)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 41.95557f, 197.5111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 68.62222f, 174.0486f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 99.55556f, 152f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 134.0444f, 149.1555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 172.0889f, 146.3288f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 206.9333f, 147.0222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 243.674f, 148.0941f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 278.7556f, 148.4444f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.StationWagon, R.string.LeftPillar2)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 175.6444f, 90.84444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 169.0667f, 128f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 157.7021f, 161.6f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 151.1111f, 201.0691f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 148.9778f, 236.2667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 153.6132f, 273.9733f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.StationWagon, R.string.LeftRockerPanel)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 42.62292f, 187.2219f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 80.32535f, 184.7111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 119.7899f, 183.5042f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 158.9333f, 184f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 198.0323f, 182.5899f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 237.5083f, 183.9948f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 276.2566f, 184.7111f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.StationWagon, R.string.Hood)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 101.6889f, 287.8222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 106.6667f, 243.0222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 119.4667f, 184.7222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 106.1333f, 127.2889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 102.7764f, 82.66666f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 156.2667f, 278.6048f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 164.0889f, 229.8691f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 166.4f, 182.9361f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 160f, 134.0444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 148.2667f, 86.22222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 207.2889f, 259.0222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 217.2444f, 222.4f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 222.5778f, 180.9788f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 14, 212.6299f, 142.4076f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 15, 199.117f, 97.24445f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.StationWagon, R.string.EngineCompartment)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 87.11111f, 298.8445f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 138.6667f, 294.9333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 183.1111f, 286.4f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 220.8f, 264.3556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 243.9139f, 225.425f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 246.4035f, 181.1555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 240.3556f, 133.5111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 217.2549f, 94.76598f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 182.4052f, 75.91424f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 136.1778f, 70.57777f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 85.70834f, 68.16632f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.StationWagon, R.string.TrunkLid)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 60.81146f, 129.2483f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 77.15556f, 95.12118f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 120.1879f, 88.76146f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 160.3556f, 88.71111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 201.9556f, 87.12535f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 242.5052f, 96.76945f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 262.0444f, 131.7333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 78.57777f, 157.3333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 115.5556f, 156.2667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 158.1788f, 153.4229f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 198.3944f, 152.8889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 240.3556f, 154.4889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 77.51112f, 208.5333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 14, 120.6229f, 208.5792f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 15, 161.7778f, 207.8427f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 16, 200.8889f, 206.0576f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 17, 240.7111f, 206.4f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.StationWagon, R.string.Trunk)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 95.64445f, 99.41979f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 138.6903f, 97.59306f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 182.0552f, 95.47743f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 226.1385f, 99.03299f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 259.2f, 123.9111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 251.7333f, 168.7111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 247.4524f, 208.0128f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 214.059f, 223.6444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 174.2174f, 225.2444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 134.7556f, 225.6f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 97.06667f, 223.8222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 68.63403f, 205.3569f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 70.75555f, 168.3556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 14, 59.73333f, 125.3333f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.StationWagon, R.string.Roof)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 70.77084f, 239.1187f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 124.0889f, 237.6889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 178.8445f, 238.7521f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 231.1111f, 242.3111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 267.3813f, 222.0444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 268.8149f, 185.4236f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 265.2444f, 151.6444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 230.7618f, 122.8444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 173.5111f, 124.626f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 117.3219f, 128.8889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 68.62222f, 129.9556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 47.28437f, 162.6667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 48f, 198.5778f));

        }
    }

    public static void createMinivan(SQLiteDatabase db, int CarPartId)
    {
        if(CarPartId == QueryCarPart.getId(db, CarBody.Minivan, R.string.RightFrontFender)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 219.733337402344f, 127.466667175293f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 183.111465454102f, 109.85034942627f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 145.494094848633f, 95.0166702270508f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 214.770492553711f, 167.628143310547f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 165.909027099609f, 143.745483398438f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 123.4375f, 129.618743896484f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 82.8739624023438f, 117.851737976074f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 96.7118072509766f, 156.78645324707f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 74.1427001953125f, 190.553817749023f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 67.2961730957031f, 235.072570800781f));
        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Minivan, R.string.RightFrontDoor)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 231.3544921875f, 133.866668701172f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 177.675003051758f, 131.026733398438f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 126.271530151367f, 125.65625f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 78.9333190917969f, 125.300003051758f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 230.399993896484f, 181.866668701172f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 176f, 183.63020324707f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 126.589920043945f, 179.35173034668f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 80.7423706054688f, 180.784378051758f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 230.755554199219f, 233.777770996094f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 180.636810302734f, 231.259368896484f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 126.959045410156f, 232.548965454102f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 79.2888793945313f, 230.222229003906f));
        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Minivan, R.string.RightBackDoor)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 237.866668701172f, 130.311111450195f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 176.702789306641f, 128.686111450195f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 119.536468505859f, 127.838539123535f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 65.4222106933594f, 126.044441223145f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 236.818756103516f, 182.227432250977f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 178.133331298828f, 179.733337402344f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 117.688888549805f, 177.22673034668f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 66.14306640625f, 177.600006103516f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 235.377777099609f, 235.555557250977f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 174.887496948242f, 233.422225952148f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 118.760070800781f, 229.511108398438f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 65.4222106933594f, 228.444442749023f));
        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Minivan, R.string.RightBackFender)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 216.194442749023f, 103.631248474121f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 163.199996948242f, 102.577774047852f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 119.479858398438f, 101.856246948242f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 68.6222229003906f, 100.796180725098f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 214.357986450195f, 142.75553894043f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 162.133331298828f, 139.88264465332f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 114.488891601563f, 138.804168701172f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 61.511116027832f, 138.488906860352f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 222.675354003906f, 200.02326965332f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 188.088882446289f, 166.755554199219f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 96.3555526733398f, 171.911117553711f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 43.3777770996094f, 174.044448852539f));
        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Minivan, R.string.RightFrontDoorFrame)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 96f, 52.7999992370605f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 150.400009155273f, 60.9934043884277f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 202.66667175293f, 87.2888870239258f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 232.16389465332f, 128.861114501953f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 237.517364501953f, 179.036804199219f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 233.955551147461f, 228.800003051758f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 199.812850952148f, 268.266662597656f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 156.444427490234f, 267.203826904297f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 108.453819274902f, 267.153442382813f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 75.7333297729492f, 223.111114501953f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 71.6444473266602f, 161.955551147461f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 72.9128494262695f, 98.986457824707f));
        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Minivan, R.string.RightBackDoorFrame)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 103.111114501953f, 58.4888877868652f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 153.244445800781f, 58.4888877868652f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 210.133331298828f, 57.7777786254883f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 242.152084350586f, 100.079513549805f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 242.133331298828f, 162.66667175293f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 244.283340454102f, 224.888885498047f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 208.71110534668f, 273.78125f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 159.8125f, 272.001403808594f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 108.800003051758f, 271.822204589844f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 69.5111083984375f, 227.377777099609f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 68.6520843505859f, 161.172225952148f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 69.8666687011719f, 101.511108398438f));
        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Minivan, R.string.RightPillar1)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 223.644439697266f, 186.144790649414f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 183.126037597656f, 155.200012207031f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 134.755554199219f, 125.992362976074f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 87.466667175293f, 97.2444458007813f));
        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Minivan, R.string.RightPillar2)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 262.755554199219f, 154.488891601563f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 224.53125f, 153.44514465332f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 185.947219848633f, 150.920135498047f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 146.488891601563f, 150.203140258789f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 100.806251525879f, 149.327087402344f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 56.2503471374512f, 151.227081298828f));
        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Minivan, R.string.RightPillar3)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 195.904159545898f, 120.704170227051f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 154.366683959961f, 131.02082824707f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 134.043746948242f, 160.355560302734f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 125.154167175293f, 196.448608398438f));
        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Minivan, R.string.RightPillar4)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 151.864242553711f, 83.0097198486328f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 152.177780151367f, 119.994789123535f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 151.472229003906f, 160.533340454102f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 151.818054199219f, 202.46875f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 153.344100952148f, 240.00520324707f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 152.884719848633f, 280.355560302734f));
        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Minivan, R.string.RightRockerPanel)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 289.072906494141f, 230.222229003906f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 252.087844848633f, 230.567016601563f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 215.824645996094f, 230.750350952148f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 177.059371948242f, 228.853469848633f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 142.577774047852f, 228.088882446289f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 108.088890075684f, 228.088882446289f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 71.466667175293f, 224.909729003906f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 36.6097221374512f, 224.180206298828f));
        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Minivan, R.string.LeftFrontFender)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 98.13333f, 127.4667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 134.7552f, 109.8503f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 172.3726f, 95.01667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 103.0962f, 167.6281f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 151.9576f, 143.7455f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 194.4292f, 129.6187f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 234.9927f, 117.8517f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 221.1549f, 156.7865f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 243.724f, 190.5538f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 250.5705f, 235.0726f));
        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Minivan, R.string.LeftFrontDoor)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 86.51216f, 133.8667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 140.1917f, 131.0267f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 191.5951f, 125.6563f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 238.9333f, 125.3f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 87.46667f, 181.8667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 141.8667f, 183.6302f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 191.2767f, 179.3517f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 237.1243f, 180.7844f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 87.11111f, 233.7778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 137.2299f, 231.2594f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 190.9076f, 232.549f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 238.5778f, 230.2222f));
        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Minivan, R.string.LeftBackDoor)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 80f, 130.3111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 141.1639f, 128.6861f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 198.3302f, 127.8385f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 252.4445f, 126.0444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 81.04791f, 182.2274f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 139.7333f, 179.7333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 200.1778f, 177.2267f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 251.7236f, 177.6f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 82.48889f, 235.5556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 142.9792f, 233.4222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 199.1066f, 229.5111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 252.4445f, 228.4444f));
        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Minivan, R.string.LeftBackFender)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 101.6722f, 103.6312f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 154.6667f, 102.5778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 198.3868f, 101.8562f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 249.2444f, 100.7962f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 103.5087f, 142.7555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 155.7333f, 139.8826f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 203.3778f, 138.8042f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 256.3556f, 138.4889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 95.19131f, 200.0233f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 129.7778f, 166.7556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 221.5111f, 171.9111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 274.4889f, 174.0444f));
        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Minivan, R.string.LeftFrontDoorFrame)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 221.8667f, 52.8f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 167.4667f, 60.9934f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 115.2f, 87.28889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 85.70277f, 128.8611f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 80.3493f, 179.0368f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 83.91112f, 228.8f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 118.0538f, 268.2667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 161.4222f, 267.2038f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 209.4128f, 267.1534f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 242.1333f, 223.1111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 246.2222f, 161.9556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 244.9538f, 98.98646f));
        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Minivan, R.string.LeftBackDoorFrame)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 214.7556f, 58.48889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 164.6222f, 58.48889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 107.7333f, 57.77778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 75.71458f, 100.0795f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 75.73334f, 162.6667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 73.58333f, 224.8889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 109.1556f, 273.7813f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 158.0542f, 272.0014f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 209.0667f, 271.8222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 248.3556f, 227.3778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 249.2146f, 161.1722f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 248f, 101.5111f));
        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Minivan, R.string.LeftPillar1)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 94.22223f, 186.1448f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 134.7406f, 155.2f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 183.1111f, 125.9924f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 230.4f, 97.24445f));
        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Minivan, R.string.LeftPillar2)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 55.11111f, 154.4889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 93.33542f, 153.4451f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 131.9194f, 150.9201f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 171.3778f, 150.2031f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 217.0604f, 149.3271f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 261.6163f, 151.2271f));
        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Minivan, R.string.LeftPillar3)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 121.9625f, 120.7042f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 163.5f, 131.0208f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 183.8229f, 160.3556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 192.7125f, 196.4486f));
        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Minivan, R.string.LeftPillar4)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 166.0024f, 83.00972f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 165.6889f, 119.9948f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 166.3944f, 160.5333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 166.0486f, 202.4688f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 164.5226f, 240.0052f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 164.9819f, 280.3556f));
        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Minivan, R.string.LeftRockerPanel)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 28.79376f, 230.2222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 65.77882f, 230.567f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 102.042f, 230.7504f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 140.8073f, 228.8535f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 175.2889f, 228.0889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 209.7778f, 228.0889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 246.4f, 224.9097f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 281.257f, 224.1802f));
        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Minivan, R.string.Hood)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 119.8222f, 275.7333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 133.6944f, 230.2222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 134.7556f, 179.5691f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 130.8445f, 126.7642f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 119.8222f, 81.6f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 165.1555f, 262.5778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 170.8445f, 226.2965f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 167.9868f, 180.2722f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 168.1694f, 133.8667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 163.9111f, 93.68334f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 205.7437f, 249.3674f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 207.6444f, 213.8629f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 206.0444f, 178.8445f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 14, 208.341f, 143.9705f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 15, 206.5778f, 107.2f));
        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Minivan, R.string.EngineCompartment)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 109.1556f, 287.8222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 146.8445f, 278.5778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 187.3778f, 265.7663f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 214.4f, 227.3778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 215.8354f, 177.9556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 212.9778f, 130.8201f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 187.7333f, 91.91111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 150.4f, 80.17049f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 111.6663f, 73.0316f));
        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Minivan, R.string.TrunkLid)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 65.42986f, 155.5479f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 121.9569f, 152.532f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 190.2222f, 151.8361f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 252.4444f, 153.7778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 66.14306f, 195.0222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 121.4371f, 193.6299f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 189.5063f, 189.6889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 251.7333f, 192.5333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 66.21597f, 233.3722f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 124.8118f, 231.2753f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 189.1486f, 231.4597f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 249.9701f, 230.8083f));
        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Minivan, R.string.Trunk)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 85.34028f, 70.57118f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 156.8038f, 70.22222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 222.7625f, 72.01527f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 257.4222f, 104.3556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 260.6222f, 145.6f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 256.7403f, 199.2597f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 221.8514f, 235.8656f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 158.9333f, 235.9111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 94.5816f, 237.3503f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 62.22222f, 202.1333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 63.82222f, 148.4444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 59.73333f, 102.5778f));
        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Minivan, R.string.Roof)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 62.60313f, 228.1031f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 109.8632f, 228.0708f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 160.359f, 227.7257f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 209.0507f, 227.3778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 252.65f, 227.1618f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 286.9333f, 210.1229f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 287.2913f, 176.1601f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 286.2222f, 141.6889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 253.3816f, 123.7441f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 204.4545f, 122.8444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 155.0372f, 123.1139f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 108.0889f, 123.2f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 62.62014f, 121.6042f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 14, 34.13334f, 142.7556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 15, 33.6f, 175.6611f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 16, 34.47639f, 212.2944f));
        }
    }

    public static void createMicrovan(SQLiteDatabase db, int CarPartId)
    {
        if(CarPartId == QueryCarPart.getId(db, CarBody.Microvan, R.string.RightFrontFender)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 201.9556f, 105.7778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 156.8031f, 91.56319f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 116.6222f, 67.73333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 213.3358f, 147.7406f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 169.2649f, 132.0993f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 126.9417f, 113.9701f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 82.49375f, 99.02222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 94.04896f, 142.0361f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 76.44444f, 185.7778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 59.37778f, 242.3111f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Microvan, R.string.RightFrontDoor)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 219.3809f, 125.3403f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 170.3111f, 123.5642f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 126.2222f, 121.7778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 77.18576f, 118.2799f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 218.676f, 179.7427f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 173.5111f, 177.6f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 125.8806f, 176.9309f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 76.46181f, 176.2122f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 215.1212f, 229.8719f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 173.1555f, 229.5111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 125.8667f, 229.5111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 75.7868f, 227.7868f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Microvan, R.string.RightBackDoor)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 235.3892f, 131.3851f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 188.093f, 129.2403f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 133.7049f, 127.108f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 83.2f, 126.0444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 238.5778f, 184f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 188.0962f, 180.0962f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 141.5247f, 179.0358f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 96.71111f, 180.0889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 247.6444f, 235.2f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 201.0056f, 233.0667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 152.5333f, 231.6444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 108.8132f, 231.6837f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Microvan, R.string.RightBackFender)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 208.3556f, 40f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 153.9556f, 43.91111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 94.22222f, 51.73333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 69.4007f, 101.4816f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 211.2f, 160.8889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 160.7111f, 159.5024f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 109.883f, 155.2163f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 65.77778f, 154.1333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 217.9674f, 201.8135f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 168.8889f, 195.3778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 121.2903f, 193.1267f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 70.04444f, 193.9556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 239.6444f, 244.8f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Microvan, R.string.RightFrontDoorFrame)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 86.04444f, 43.55556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 134.5778f, 54.22222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 180.6226f, 81.24445f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 220.8035f, 124.9972f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 227.2f, 175.1111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 220.0889f, 231.6444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 196.9778f, 264.001f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 147.2f, 266.1333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 99.37778f, 264.8889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 80.4677f, 220.2667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 76.8f, 151.6444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 74.67292f, 87.29202f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Microvan, R.string.RightBackDoorFrame)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 110.9333f, 57.07049f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 157.5111f, 54.4f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 204.1045f, 57.4316f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 238.9462f, 105.2622f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 243.2f, 164.8f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 243.5556f, 229.1555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 204.8229f, 269.0166f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 155.3941f, 271.4667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 108.8f, 248.7111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 91.62326f, 199.2889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 82.66666f, 150.9333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 85.33334f, 100.0889f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Microvan, R.string.RightPillar1)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 273.0667f, 162.6667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 235.4083f, 138.4851f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 189.1555f, 115.3778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 143.4667f, 109.1556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 96.35555f, 108.6222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 50.03299f, 107.6559f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Microvan, R.string.RightPillar2)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 144.7111f, 72.18749f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 150.0444f, 109.3333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 152.1778f, 149.5111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 156.0889f, 192.8889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 156.8f, 235.2f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 154.6667f, 279.2889f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Microvan, R.string.RightRockerPanel)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 282.3111f, 226.6667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 242.6559f, 227.5448f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 204.0889f, 227.7333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 170.4163f, 226.4295f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 134.8587f, 228.3069f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 97.7802f, 228.5194f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 63.31944f, 222.0444f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Microvan, R.string.LeftFrontFender)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 115.9111f, 105.7778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 161.0635f, 91.56319f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 201.2444f, 67.73333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 104.5309f, 147.7406f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 148.6017f, 132.0993f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 190.925f, 113.9701f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 235.3729f, 99.02222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 223.8177f, 142.0361f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 241.4222f, 185.7778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 258.4889f, 242.3111f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Microvan, R.string.LeftFrontDoor)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 98.48576f, 125.3403f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 147.5556f, 123.5642f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 191.6444f, 121.7778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 240.6809f, 118.2799f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 99.19063f, 179.7427f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 144.3556f, 177.6f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 191.9861f, 176.9309f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 241.4048f, 176.2122f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 102.7455f, 229.8719f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 144.7111f, 229.5111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 192f, 229.5111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 242.0799f, 227.7868f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Microvan, R.string.LeftBackDoor)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 82.47743f, 131.3851f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 129.7736f, 129.2403f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 184.1618f, 127.108f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 234.6667f, 126.0444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 79.28889f, 184f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 129.7705f, 180.0962f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 176.342f, 179.0358f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 221.1555f, 180.0889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 70.22223f, 235.2f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 116.8611f, 233.0667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 165.3333f, 231.6444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 209.0535f, 231.6837f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Microvan, R.string.LeftBackFender)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 109.5111f, 40f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 163.9111f, 43.91111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 223.6444f, 51.73333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 248.466f, 101.4816f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 106.6667f, 160.8889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 157.1556f, 159.5024f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 207.9837f, 155.2163f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 252.0889f, 154.1333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 99.89931f, 201.8135f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 148.9778f, 195.3778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 196.5764f, 193.1267f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 247.8222f, 193.9556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 78.22223f, 244.8f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Microvan, R.string.LeftFrontDoorFrame)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 231.8222f, 43.55556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 183.2889f, 54.22222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 137.2441f, 81.24445f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 97.0632f, 124.9972f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 90.66667f, 175.1111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 97.77779f, 231.6444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 120.8889f, 264.001f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 170.6667f, 266.1333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 218.4889f, 264.8889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 237.399f, 220.2667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 241.0667f, 151.6444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 243.1938f, 87.29202f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Microvan, R.string.LeftBackDoorFrame)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 206.9333f, 57.07049f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 160.3556f, 54.4f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 113.7622f, 57.4316f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 78.92049f, 105.2622f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 74.66667f, 164.8f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 74.31111f, 229.1555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 113.0437f, 269.0166f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 162.4726f, 271.4667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 209.0667f, 248.7111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 226.2434f, 199.2889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 235.2f, 150.9333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 232.5333f, 100.0889f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Microvan, R.string.LeftPillar1)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 44.79999f, 162.6667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 82.45833f, 138.4851f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 128.7111f, 115.3778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 174.4f, 109.1556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 221.5111f, 108.6222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 267.8337f, 107.6559f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Microvan, R.string.LeftPillar2)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 173.1556f, 72.18749f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 167.8222f, 109.3333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 165.6889f, 149.5111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 161.7778f, 192.8889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 161.0667f, 235.2f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 163.2f, 279.2889f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Microvan, R.string.LeftRockerPanel)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 35.55557f, 226.6667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 75.21077f, 227.5448f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 113.7778f, 227.7333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 147.4503f, 226.4295f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 183.008f, 228.3069f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 220.0865f, 228.5194f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 254.5472f, 222.0444f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Microvan, R.string.Hood)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 101.5111f, 289.6f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 116.2667f, 240f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 120.3708f, 177.4375f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 116.2667f, 115.5556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 98.84444f, 62.4f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 135.45f, 288.1945f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 153.2444f, 240.1778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 159.8222f, 178.3111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 156.2948f, 117.5111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 137.5222f, 67.3f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 170.159f, 280.5333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 194.1333f, 238.9333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 200.5333f, 176.5333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 14, 194.1333f, 121.0764f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 15, 174.5778f, 79.41146f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Microvan, R.string.EngineCompartment)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 98.66666f, 295.8222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 136.5333f, 290.8445f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 172.4444f, 285.3333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 193.9556f, 249.6f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 204.9778f, 202.3438f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 204.0889f, 149.7851f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 191.7253f, 104.9049f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 171.2f, 72.42291f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 131.5569f, 62.41354f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 94.04444f, 62.57778f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Microvan, R.string.TrunkLid)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 76.8f, 154.1333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 133.407f, 156.9514f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 187.1337f, 154.7882f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 239.8774f, 151.5892f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 84.97778f, 195.0222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 135.8222f, 193.4222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 187.5469f, 195.3778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 239.4083f, 193.6f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 82.31111f, 230.5778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 138.276f, 229.3333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 190.9333f, 228.4444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 242.8445f, 230.2222f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Microvan, R.string.Trunk)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 94.93333f, 78.30972f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 156.8663f, 72.57813f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 222.7556f, 77.86667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 253.1555f, 116.0889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 253.5111f, 179.0222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 220.8f, 228.8f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 161.4222f, 232.3556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 103.1111f, 232.3556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 63.28889f, 184.7111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 64.71111f, 121.6f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Microvan, R.string.Roof)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 74.84027f, 220.6222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 118.5778f, 219.5556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 164.6222f, 217.9556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 208.3556f, 218.4889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 253.1555f, 219.3778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 279.1111f, 189.6889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 276.9778f, 152.7111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 245.8667f, 127.4667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 203.9726f, 131.3778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 160.1778f, 132.1097f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 112.8889f, 130.584f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 72f, 130.3111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 48.42708f, 158.7556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 14, 49.6f, 195.2f));

        }
    }

    public static void createCoupe(SQLiteDatabase db, int CarPartId)
    {
        if(CarPartId == QueryCarPart.getId(db, CarBody.Coupe, R.string.RightFrontFender)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 275.3778f, 128.5333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 233.343f, 103.6444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 181.4892f, 95.82222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 128.0243f, 92.81875f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 78.57777f, 95.35938f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 38.08715f, 88.35555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 142.9333f, 129.4809f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 96f, 133.0351f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 53.68889f, 130.9045f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 98.84444f, 177.6f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 58.30521f, 178.6667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 92.8f, 215.2889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 50.48889f, 216.6215f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Coupe, R.string.RightDoor)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 264.5333f, 126.4f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 206.5778f, 126.0444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 157.1555f, 126.9333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 108.4444f, 124.9778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 55.82222f, 123.2f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 270.5778f, 183.2889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 211.2f, 183.4667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 155.7333f, 181.6889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 105.2444f, 181.1555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 54.22222f, 181.5111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 266.6667f, 236.6222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 211.0222f, 238.2115f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 155.3778f, 237.1555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 14, 99.73333f, 235.5556f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Coupe, R.string.RightBackFender)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 163.5556f, 129.9556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 110.2396f, 148.4444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 55.11111f, 163.0222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 252.4444f, 173.3333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 196.2667f, 171.9111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 148.8f, 170.1333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 110.8823f, 185.4222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 261.6889f, 219.3778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 224.8889f, 217.9556f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Coupe, R.string.RightDoorFrame)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 67.86528f, 100.8f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 128.5431f, 106.841f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 187.3778f, 122.6667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 228.2667f, 152.3556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 272.7719f, 175.2326f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 274.4889f, 224.1778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 252.4444f, 267.9111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 196.2667f, 268.2667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 137.6f, 265.4222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 82.31111f, 256.8889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 51.61666f, 212.8f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 45.33333f, 151.6444f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Coupe, R.string.RightPillar1)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 278.0444f, 183.6444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 243.6337f, 161.2445f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 207.6444f, 140.9778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 169.6f, 135.2128f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 135.1111f, 135.6444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 95.64445f, 140.4444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 56.17778f, 145.2444f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Coupe, R.string.RightPillar2)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 142.2222f, 110.2222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 150.2379f, 147.7333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 149.6889f, 182.4f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 156.7997f, 212.4448f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 170.3111f, 248.3934f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Coupe, R.string.RightRockerPanel)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 285.5111f, 201.4222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 250.3111f, 204.6222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 215.4667f, 204.6222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 180.6809f, 204.9778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 144f, 205.5111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 108.0247f, 202.4889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 70.4f, 198.5778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 34.58681f, 188.4444f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Coupe, R.string.LeftFrontFender)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 42.48889f, 128.5333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 84.52362f, 103.6444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 136.3774f, 95.82222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 189.8424f, 92.81875f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 239.2889f, 95.35938f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 279.7795f, 88.35555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 174.9333f, 129.4809f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 221.8667f, 133.0351f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 264.1778f, 130.9045f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 219.0222f, 177.6f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 259.5615f, 178.6667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 225.0667f, 215.2889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 267.3778f, 216.6215f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Coupe, R.string.LeftDoor)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 53.33334f, 126.4f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 111.2889f, 126.0444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 160.7111f, 126.9333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 209.4222f, 124.9778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 262.0444f, 123.2f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 47.28888f, 183.2889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 106.6667f, 183.4667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 162.1333f, 181.6889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 212.6222f, 181.1555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 263.6444f, 181.5111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 51.20001f, 236.6222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 106.8445f, 238.2115f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 162.4889f, 237.1555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 14, 218.1333f, 235.5556f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Coupe, R.string.LeftBackFender)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 154.3111f, 129.9556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 207.6271f, 148.4444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 262.7556f, 163.0222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 65.42223f, 173.3333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 121.6f, 171.9111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 169.0667f, 170.1333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 206.9844f, 185.4222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 56.17776f, 219.3778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 92.97778f, 217.9556f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Coupe, R.string.LeftDoorFrame)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 250.0014f, 100.8f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 189.3236f, 106.841f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 130.4889f, 122.6667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 89.60001f, 152.3556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 45.09479f, 175.2326f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 43.37778f, 224.1778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 65.42223f, 267.9111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 121.6f, 268.2667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 180.2667f, 265.4222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 235.5555f, 256.8889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 266.25f, 212.8f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 272.5333f, 151.6444f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Coupe, R.string.LeftPillar1)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 39.82224f, 183.6444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 74.23299f, 161.2445f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 110.2222f, 140.9778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 148.2667f, 135.2128f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 182.7556f, 135.6444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 222.2222f, 140.4444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 261.6889f, 145.2444f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Coupe, R.string.LeftPillar2)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 175.6444f, 110.2222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 167.6288f, 147.7333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 168.1778f, 182.4f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 161.067f, 212.4448f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 147.5556f, 248.3934f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Coupe, R.string.LeftRockerPanel)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 32.35556f, 201.4222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 67.55556f, 204.6222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 102.4f, 204.6222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 137.1858f, 204.9778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 173.8667f, 205.5111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 209.842f, 202.4889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 247.4667f, 198.5778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 283.2798f, 188.4444f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Coupe, R.string.Hood)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 88.71111f, 283.0222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 99.40382f, 238.5517f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 106.3955f, 180.0889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 99.91111f, 128.3556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 81.53125f, 74.40694f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 139.0222f, 287.1111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 161.908f, 237.3333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 176f, 182.0444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 159.6858f, 129.4222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 143.6444f, 75.2f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 194.1333f, 280.8889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 221.8667f, 238.4f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 238.6667f, 180.8f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 14, 221.8667f, 128.7111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 15, 193.4222f, 79.82222f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Coupe, R.string.EngineCompartment)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 88.35555f, 292.2667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 152.1778f, 297.8521f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 207.2889f, 281.7778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 248.1778f, 239.4774f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 260.2667f, 179.7333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 248.1778f, 123.9111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 208.5333f, 81.42223f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 146.1333f, 71.60868f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 86.04444f, 72.35555f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Coupe, R.string.TrunkLid)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 249.6f, 209.6f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 200.5333f, 193.2444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 155.0222f, 191.8226f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 115.2f, 194.6687f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 70.57777f, 209.4222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 245.3333f, 169.9556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 203.0222f, 153.7778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 158.0444f, 154.4889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 113.1799f, 159.1472f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 71.82222f, 169.0667f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Coupe, R.string.Trunk)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 256.434f, 217.0667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 271.2889f, 182.5778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 246.5778f, 148.8f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 203.5556f, 136f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 155.7333f, 133.5111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 110.7552f, 136f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 72f, 145.1583f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 41.13507f, 181.8667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 64.37639f, 214.7347f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Coupe, R.string.Roof)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 88.17778f, 249.9556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 141.1555f, 249.2444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 189.1555f, 258.3111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 221.5111f, 218.8445f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 221.1555f, 178.6667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 217.7778f, 136f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 189.8667f, 100.6222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 142.3601f, 101.0632f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 88.53333f, 106.8444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 73.95556f, 154.1333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 75.73333f, 201.6f));

        }
    }

    public static void createLiftback(SQLiteDatabase db, int CarPartId)
    {
        if(CarPartId == QueryCarPart.getId(db, CarBody.Liftback, R.string.RightFrontFender)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 223.6444f, 120.0004f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 168.1635f, 115.0042f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 114.1333f, 112.9031f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 59.37778f, 107.9056f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 242.4885f, 144.5333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 125.5111f, 144.5333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 69.33334f, 146.6667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 78.58646f, 182.9333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 68.32779f, 225.9476f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Liftback, R.string.RightFrontDoor)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 243.9111f, 134.5778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 187.7521f, 135.9622f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 123.3868f, 135.3361f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 71.82986f, 134.9371f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 241.4222f, 187.5656f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 188.8f, 185.6f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 127.6368f, 184.7344f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 71.46667f, 184.7111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 243.2f, 239.1111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 190.5778f, 236.8f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 129.0715f, 236.6288f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 72.53333f, 236.2667f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Liftback, R.string.RightBackDoor)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 245.6889f, 164.0889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 186.6667f, 160.8889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 128.7111f, 152f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 75.41528f, 140.6521f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 248.5531f, 212.4344f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 188.8035f, 209.2444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 124.4444f, 206.7556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 244.9778f, 266.4889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 187.7333f, 263.2889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 133.3333f, 260.4445f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Liftback, R.string.RightBackFender)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 199.2889f, 154.142f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 156.4448f, 165.5573f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 111.6444f, 180.8f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 205.1555f, 186.1333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 162.8493f, 195.7382f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 212.9778f, 224.1778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 176.7111f, 230.5778f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Liftback, R.string.RightFrontDoorFrame)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 83.91111f, 86.93333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 134.7667f, 98.3f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 178.8521f, 119.6674f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 220.4444f, 143.1111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 255.2889f, 183.692f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 254.9333f, 239.8361f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 205.559f, 277.1698f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 157.5111f, 276.8101f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 110.5778f, 277.5215f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 78.60174f, 228.8118f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 71.12222f, 174.0608f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 59.38681f, 121.4313f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Liftback, R.string.RightBackDoorFrame)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 100.9778f, 98.31111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 152.5476f, 90.50729f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 200.1778f, 86.57777f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 232.5333f, 123.5556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 245.3365f, 169.7941f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 251.3778f, 224.5333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 228.2903f, 264.0118f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 187.0222f, 262.5778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 147.1951f, 260.084f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 120.8889f, 218.4889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 89.6f, 179.3778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 82.54305f, 131.3958f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Liftback, R.string.RightPillar1)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 284.4445f, 173.3333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 249.6198f, 152.351f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 215.4667f, 135.2889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 174.5778f, 128.5333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 132.2667f, 125.6951f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 88.17778f, 128.8861f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 36.27847f, 134.9333f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Liftback, R.string.RightPillar2)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 136.5333f, 89.07674f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 142.9333f, 127.4667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 152.1778f, 169.4222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 155.0222f, 217.7778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 155.3778f, 263.2889f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Liftback, R.string.RightRockerPanel)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 277.3493f, 217.0833f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 242.4688f, 216.0201f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 204.0889f, 216.7111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 167.8222f, 217.0611f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 129.4222f, 217.7778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 92.12187f, 217.3958f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 54.75555f, 217.4222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 20.28889f, 216.3556f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Liftback, R.string.LeftFrontFender)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 94.22223f, 120.0004f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 149.7031f, 115.0042f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 203.7333f, 112.9031f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 258.4889f, 107.9056f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 75.37813f, 144.5333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 192.3556f, 144.5333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 248.5333f, 146.6667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 239.2802f, 182.9333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 249.5389f, 225.9476f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Liftback, R.string.LeftFrontDoor)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 73.95555f, 134.5778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 130.1146f, 135.9622f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 194.4799f, 135.3361f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 246.0368f, 134.9371f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 76.44444f, 187.5656f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 129.0667f, 185.6f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 190.2299f, 184.7344f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 246.4f, 184.7111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 74.66667f, 239.1111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 127.2889f, 236.8f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 188.7951f, 236.6288f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 245.3333f, 236.2667f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Liftback, R.string.LeftBackDoor)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 72.17778f, 164.0889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 131.2f, 160.8889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 189.1556f, 152f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 242.4514f, 140.6521f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 69.31354f, 212.4344f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 129.0632f, 209.2444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 193.4222f, 206.7556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 72.88889f, 266.4889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 130.1333f, 263.2889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 184.5333f, 260.4445f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Liftback, R.string.LeftBackFender)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 118.5778f, 154.142f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 161.4219f, 165.5573f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 206.2222f, 180.8f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 112.7111f, 186.1333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 155.0174f, 195.7382f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 104.8889f, 224.1778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 141.1556f, 230.5778f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Liftback, R.string.LeftFrontDoorFrame)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 233.9556f, 86.93333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 183.1f, 98.3f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 139.0146f, 119.6674f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 97.42223f, 143.1111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 62.57777f, 183.692f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 62.93333f, 239.8361f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 112.3076f, 277.1698f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 160.3556f, 276.8101f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 207.2889f, 277.5215f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 239.2649f, 228.8118f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 246.7444f, 174.0608f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 258.4799f, 121.4313f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Liftback, R.string.LeftBackDoorFrame)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 216.8889f, 98.31111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 165.3191f, 90.50729f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 117.6889f, 86.57777f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 85.33333f, 123.5556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 72.53021f, 169.7941f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 66.48889f, 224.5333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 89.57639f, 264.0118f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 130.8445f, 262.5778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 170.6715f, 260.084f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 196.9778f, 218.4889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 228.2667f, 179.3778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 235.3236f, 131.3958f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Liftback, R.string.LeftPillar1)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 33.42221f, 173.3333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 68.24687f, 152.351f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 102.4f, 135.2889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 143.2889f, 128.5333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 185.6f, 125.6951f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 229.6889f, 128.8861f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 281.5882f, 134.9333f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Liftback, R.string.LeftPillar2)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 181.3333f, 89.07674f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 174.9333f, 127.4667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 165.6889f, 169.4222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 162.8445f, 217.7778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 162.4889f, 263.2889f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Liftback, R.string.LeftRockerPanel)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 40.51736f, 217.0833f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 75.39792f, 216.0201f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 113.7778f, 216.7111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 150.0444f, 217.0611f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 188.4444f, 217.7778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 225.7448f, 217.3958f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 263.1111f, 217.4222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 297.5778f, 216.3556f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Liftback, R.string.Hood)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 101.6934f, 281.4222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 113.0667f, 224.1778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 117.3333f, 179.3778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 115.9111f, 132.8f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 101.6788f, 74.85452f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 154.6667f, 266.8445f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 171.2118f, 222.7597f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 178.1333f, 176.5333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 171.7333f, 129.6f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 160.3826f, 80.88889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 217.2444f, 252.6222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 237.8667f, 214.2056f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 242.8445f, 177.6f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 14, 238.5778f, 139.2f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 15, 224f, 99.02222f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Liftback, R.string.EngineCompartment)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 96.01007f, 292.8f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 142.5778f, 286.0444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 189.1399f, 275.7274f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 231.4667f, 261.5111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 261.7108f, 232.3545f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 268.8344f, 179.0493f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 261.6889f, 129.9556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 236.2667f, 91.91111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 185.9854f, 75.57049f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 139.0222f, 64f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 95.32882f, 55.63021f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Liftback, R.string.TrunkLid)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 61.52465f, 146.6736f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 95.64445f, 123.9111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 136.8899f, 117.8736f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 174.0444f, 119.2889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 216.8889f, 123.9187f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 254.2625f, 144.9174f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 73.6f, 176.5333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 125.1556f, 186.4889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 193.4167f, 185.6056f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 242.4889f, 177.6f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 106.3201f, 216.7292f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 160.3622f, 219.9111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 213.3333f, 215.6444f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Liftback, R.string.Trunk)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 87.82291f, 126.4007f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 133.8687f, 119.2927f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 182.7556f, 120f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 227.2101f, 128.5531f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 249.2444f, 160.8889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 235.7333f, 195.7333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 207.6444f, 224.1778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 177.4222f, 244.8f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 137.9556f, 245.8667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 109.526f, 223.1062f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 82.90139f, 193.9583f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 65.77778f, 159.8368f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Liftback, R.string.Roof)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 82.50417f, 232.3503f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 128.366f, 231.6497f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 178.1333f, 236.6222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 224.7111f, 237.3333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 251.0222f, 210.6667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 254.2222f, 171.684f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 252.0889f, 133.8667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 213.8816f, 113.2448f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 174.3441f, 112.5375f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 131.2191f, 113.9462f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 80.02986f, 115.3927f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 68.62222f, 154.4889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 69.86667f, 186.8445f));

        }
    }

    public static void createPickup_4_Doors(SQLiteDatabase db, int CarPartId)
    {
        if(CarPartId == QueryCarPart.getId(db, CarBody.Pickup_4_Doors, R.string.RightFrontFender)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 254.2222f, 124.2667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 204.0889f, 122.8444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 158.5621f, 122.4889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 112.7111f, 116.7899f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 63.29236f, 110.4f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 204.8f, 152.7111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 159.8222f, 149.8667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 112.3611f, 147.3778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 64.71111f, 148.8f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 217.0524f, 180.8f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 59.02222f, 182.2222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 45.86666f, 224.1778f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Pickup_4_Doors, R.string.RightFrontDoor)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 238.9333f, 140.6222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 199.6444f, 138.4889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 157.1472f, 139.0139f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 118.0531f, 139.6042f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 76.8f, 138.1333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 235.0222f, 179.3778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 199.1111f, 177.6035f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 154.6667f, 176.5333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 117.6819f, 177.7753f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 76.8125f, 175.8246f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 233.6f, 214.9333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 194.199f, 216.7111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 155.7333f, 213.5111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 14, 119.1142f, 213.1555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 15, 77.87118f, 212.8f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Pickup_4_Doors, R.string.RightBackDoor)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 219.7333f, 69.51111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 164.9771f, 64.17778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 116.9712f, 63.29271f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 90.31111f, 87.28889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 89.60208f, 122.8465f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 215.4667f, 176.5333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 176.3691f, 174.0444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 138.4951f, 176.1694f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 100.2667f, 175.8934f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 214.4f, 221.6889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 175.4667f, 219.5556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 137.2858f, 220.6528f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 99.55556f, 220.9778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 14, 214.0444f, 267.5555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 15, 174.7774f, 264.4934f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 16, 135.8222f, 263.6444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 17, 100.9778f, 265.0667f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Pickup_4_Doors, R.string.RightBackFender)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 254.5778f, 154.4889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 220.0865f, 153.7778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 182.4017f, 153.0667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 146.8445f, 153.4413f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 108.1444f, 153.0052f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 69.33334f, 152f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 31.68993f, 152.4462f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 261.6889f, 187.2f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 219.374f, 186.8445f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 109.8601f, 186.851f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 63.30208f, 186.1333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 257.1837f, 227.7333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 88.53333f, 225.6f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 14, 52.97778f, 223.4667f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Pickup_4_Doors, R.string.RightFrontDoorFrame)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 103.4667f, 90.50555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 160f, 95.11111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 198.4f, 126.7799f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 235.3778f, 177.2444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 231.8222f, 233.0667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 204.4444f, 272f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 157.1555f, 269.6889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 108.9778f, 271.4667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 83.91111f, 230.9333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 84.26667f, 186.1333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 82.13333f, 140.6222f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Pickup_4_Doors, R.string.RightBackDoorFrame)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 137.9556f, 97.24445f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 185.6451f, 98.84444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 217.2444f, 129.9556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 220.0889f, 167.8865f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 220.2691f, 207.4667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 219.383f, 242.6719f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 192.3556f, 269.3333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 140.8f, 267.0222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 105.9556f, 238.0444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 105.6f, 203.2f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 103.1111f, 164.8f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 104.5431f, 130.3208f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Pickup_4_Doors, R.string.RightPillar1)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 270.5778f, 156.6222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 238.5997f, 134.6319f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 201.0667f, 117.3288f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 162.9028f, 115.8896f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 125.8667f, 116.4444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 89.24444f, 114.6667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 51.55556f, 115.0188f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Pickup_4_Doors, R.string.RightPillar2)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 167.6444f, 97.06667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 160.0055f, 126.767f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 157.5111f, 155.5556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 155.7333f, 184.5274f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 156.0889f, 213.5111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 156.0889f, 241.6f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 156.0889f, 273.7778f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Pickup_4_Doors, R.string.RightPillar3)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 166.4f, 99.2f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 166.0444f, 128.6812f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 168.5333f, 159.8222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 169.6f, 188.2924f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 169.9556f, 218.374f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 169.0604f, 246.5823f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 166.0424f, 271.8246f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Pickup_4_Doors, R.string.RightRockerPanel)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 281.2483f, 206.0444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 243.5656f, 205.6889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 207.2889f, 205.6889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 171.0222f, 203.5743f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 136.1778f, 204.0889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 101.6979f, 202.6844f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 67.53368f, 203.5556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 34.31111f, 202.8445f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Pickup_4_Doors, R.string.LeftFrontFender)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 63.64444f, 124.2667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 113.7778f, 122.8444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 159.3045f, 122.4889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 205.1555f, 116.7899f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 254.5743f, 110.4f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 113.0667f, 152.7111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 158.0444f, 149.8667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 205.5056f, 147.3778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 253.1555f, 148.8f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 100.8142f, 180.8f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 258.8445f, 182.2222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 272f, 224.1778f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Pickup_4_Doors, R.string.LeftFrontDoor)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 78.93333f, 140.6222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 118.2222f, 138.4889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 160.7195f, 139.0139f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 199.8135f, 139.6042f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 241.0667f, 138.1333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 82.84445f, 179.3778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 118.7556f, 177.6035f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 163.2f, 176.5333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 200.1847f, 177.7753f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 241.0542f, 175.8246f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 84.26666f, 214.9333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 123.6677f, 216.7111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 162.1333f, 213.5111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 14, 198.7524f, 213.1555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 15, 239.9955f, 212.8f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Pickup_4_Doors, R.string.LeftBackDoor)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 98.13333f, 69.51111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 152.8896f, 64.17778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 200.8955f, 63.29271f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 227.5555f, 87.28889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 228.2646f, 122.8465f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 102.4f, 176.5333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 141.4976f, 174.0444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 179.3715f, 176.1694f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 217.6f, 175.8934f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 103.4667f, 221.6889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 142.4f, 219.5556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 180.5809f, 220.6528f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 218.3111f, 220.9778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 14, 103.8222f, 267.5555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 15, 143.0892f, 264.4934f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 16, 182.0444f, 263.6444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 17, 216.8889f, 265.0667f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Pickup_4_Doors, R.string.LeftBackFender)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 63.28889f, 154.4889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 97.78021f, 153.7778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 135.4649f, 153.0667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 171.0222f, 153.4413f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 209.7222f, 153.0052f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 248.5333f, 152f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 286.1767f, 152.4462f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 56.17776f, 187.2f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 98.49271f, 186.8445f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 208.0066f, 186.851f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 254.5646f, 186.1333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 60.68298f, 227.7333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 229.3333f, 225.6f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 14, 264.8889f, 223.4667f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Pickup_4_Doors, R.string.LeftFrontDoorFrame)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 214.4f, 90.50555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 157.8667f, 95.11111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 119.4667f, 126.7799f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 82.48889f, 177.2444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 86.04445f, 233.0667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 113.4222f, 272f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 160.7111f, 269.6889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 208.8889f, 271.4667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 233.9556f, 230.9333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 233.6f, 186.1333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 235.7333f, 140.6222f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Pickup_4_Doors, R.string.LeftBackDoorFrame)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 179.9111f, 97.24445f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 132.2215f, 98.84444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 100.6222f, 129.9556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 97.77779f, 167.8865f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 97.59756f, 207.4667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 98.48369f, 242.6719f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 125.5111f, 269.3333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 177.0667f, 267.0222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 211.9111f, 238.0444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 212.2667f, 203.2f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 214.7556f, 164.8f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 213.3236f, 130.3208f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Pickup_4_Doors, R.string.LeftPillar1)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 47.28888f, 156.6222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 79.26701f, 134.6319f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 116.8f, 117.3288f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 154.9639f, 115.8896f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 192f, 116.4444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 228.6222f, 114.6667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 266.3111f, 115.0188f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Pickup_4_Doors, R.string.LeftPillar2)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 150.2222f, 97.06667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 157.8611f, 126.767f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 160.3556f, 155.5556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 162.1333f, 184.5274f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 161.7778f, 213.5111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 161.7778f, 241.6f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 161.7778f, 273.7778f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Pickup_4_Doors, R.string.LeftPillar3)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 151.4667f, 99.2f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 151.8222f, 128.6812f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 149.3333f, 159.8222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 148.2667f, 188.2924f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 147.9111f, 218.374f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 148.8063f, 246.5823f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 151.8243f, 271.8246f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Pickup_4_Doors, R.string.LeftRockerPanel)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 36.61841f, 206.0444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 74.30104f, 205.6889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 110.5778f, 205.6889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 146.8445f, 203.5743f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 181.6889f, 204.0889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 216.1688f, 202.6844f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 250.333f, 203.5556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 283.5555f, 202.8445f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Pickup_4_Doors, R.string.Hood)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 110.2222f, 273.9556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 125.5111f, 220.9778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 130.8445f, 169.8299f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 124.0819f, 124.2809f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 116.2667f, 74.85139f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 164.9778f, 264.3535f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 172.7882f, 218.5361f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 175.8271f, 168.8889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 174.2222f, 123.5611f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 162.8445f, 85.51111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 214.0444f, 246.2222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 219.0139f, 204.6222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 220.8f, 168f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 14, 218.1333f, 134.0413f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 15, 209.7778f, 99.37778f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Pickup_4_Doors, R.string.EngineCompartment)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 112.0125f, 284.2917f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 161.0667f, 277.1555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 201.6f, 262.9458f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 231.1111f, 234.6667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 237.8667f, 190.4f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 236.4444f, 143.657f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 231.8222f, 103.0507f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 196.9628f, 78.43715f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 153.7778f, 66.84444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 112.8889f, 60.26667f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Pickup_4_Doors, R.string.TrunkLid)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 72.88889f, 174.7556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 110.9333f, 173.4996f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 161.2445f, 173.6889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 203.0222f, 174.2222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 243.2f, 173.6868f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 73.24444f, 214.9347f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 112.3556f, 213.1555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 158.5778f, 212.4444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 202.3111f, 210.0615f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 244.6139f, 210.3111f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Pickup_4_Doors, R.string.Trunk)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 72.71111f, 259.3778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 72.90938f, 211.7417f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 71.82222f, 167.6444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 69.51007f, 125.3378f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 71.82222f, 86.93333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 106.6736f, 81.08056f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 140.0889f, 80.91805f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 176.3555f, 80.53333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 213.3333f, 80.17778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 248.5333f, 81.77778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 254.2101f, 124.3153f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 253.1555f, 165.5111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 251.7333f, 211.3851f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 14, 249.9556f, 259.3778f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Pickup_4_Doors, R.string.Roof)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 78.58264f, 226.6667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 120.899f, 227.7333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 164.2667f, 225.4222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 208f, 228.0889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 231.1177f, 206.4066f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 236.4444f, 168f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 230.0444f, 133.8754f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 206.0444f, 112.8889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 163.5556f, 112.1778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 120.5333f, 116.0889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 77.86667f, 117.1556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 65.25208f, 148.0889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 63.63264f, 196.4444f));

        }
    }

    public static void createPickup_2_Doors(SQLiteDatabase db, int CarPartId)
    {
        if(CarPartId == QueryCarPart.getId(db, CarBody.Pickup_2_Doors, R.string.RightFrontFender)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 254.2222f, 124.2667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 204.0889f, 122.8444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 158.5621f, 122.4889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 112.7111f, 116.7899f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 63.29236f, 110.4f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 204.8f, 152.7111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 159.8222f, 149.8667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 112.3611f, 147.3778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 64.71111f, 148.8f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 217.0524f, 180.8f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 59.02222f, 182.2222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 45.86666f, 224.1778f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Pickup_2_Doors, R.string.RightDoor)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 238.9333f, 140.6222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 199.6444f, 138.4889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 157.1472f, 139.0139f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 118.0531f, 139.6042f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 76.8f, 138.1333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 235.0222f, 179.3778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 199.1111f, 177.6035f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 154.6667f, 176.5333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 117.6819f, 177.7753f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 76.8125f, 175.8246f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 233.6f, 214.9333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 194.199f, 216.7111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 155.7333f, 213.5111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 14, 119.1142f, 213.1555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 15, 77.87118f, 212.8f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Pickup_2_Doors, R.string.RightBackFender)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 258.4889f, 173.3333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 228.2698f, 172.2667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 198.0444f, 172.2667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 168.8889f, 172.9778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 139.0247f, 172.6299f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 109.5118f, 173.3333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 80f, 172.2667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 47.64271f, 169.4278f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 262.4f, 205.6889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 228.9778f, 204.2667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 198.7556f, 204.9778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 97.77778f, 202.1333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 65.77778f, 202.1333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 14, 264.5333f, 236.6222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 15, 240f, 238.4f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 16, 211.2f, 236.9778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 17, 88.88889f, 238.4f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 18, 61.51111f, 234.4889f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Pickup_2_Doors, R.string.RightDoorFrame)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 103.4667f, 90.50555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 160f, 95.11111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 198.4f, 126.7799f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 235.3778f, 177.2444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 231.8222f, 233.0667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 204.4444f, 272f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 157.1555f, 269.6889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 108.9778f, 271.4667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 83.91111f, 230.9333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 84.26667f, 186.1333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 82.13333f, 140.6222f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Pickup_2_Doors, R.string.RightPillar1)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 243.5556f, 157.6917f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 219.0222f, 139.9111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 196.2667f, 122.4889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 166.1879f, 117.016f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 134.7555f, 116.4444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 105.6017f, 114.6719f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 77.51111f, 113.6f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Pickup_2_Doors, R.string.RightPillar2)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 132.15f, 97.24445f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 123.3778f, 128.5333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 123.0222f, 160.1778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 171.7333f, 190.4f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 133.6837f, 189.6889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 175.2889f, 229.1639f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 134.0444f, 230.5778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 176.7111f, 271.4667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 135.0854f, 271.4667f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Pickup_2_Doors, R.string.RightPillar3)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 169.958f, 95.11354f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 171.3885f, 129.6045f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 174.5778f, 163.751f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 176f, 199.6517f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 176.3556f, 234.8445f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 172.0889f, 270.0444f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Pickup_2_Doors, R.string.RightRockerPanel)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 281.2483f, 206.0444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 243.5656f, 205.6889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 207.2889f, 205.6889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 171.0222f, 203.5743f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 136.1778f, 204.0889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 101.6979f, 202.6844f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 67.53368f, 203.5556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 34.31111f, 202.8445f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Pickup_2_Doors, R.string.LeftFrontFender)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 63.64444f, 124.2667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 113.7778f, 122.8444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 159.3045f, 122.4889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 205.1555f, 116.7899f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 254.5743f, 110.4f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 113.0667f, 152.7111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 158.0444f, 149.8667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 205.5056f, 147.3778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 253.1555f, 148.8f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 100.8142f, 180.8f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 258.8445f, 182.2222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 272f, 224.1778f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Pickup_2_Doors, R.string.LeftDoor)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 78.93333f, 140.6222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 118.2222f, 138.4889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 160.7195f, 139.0139f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 199.8135f, 139.6042f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 241.0667f, 138.1333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 82.84445f, 179.3778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 118.7556f, 177.6035f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 163.2f, 176.5333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 200.1847f, 177.7753f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 241.0542f, 175.8246f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 84.26666f, 214.9333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 123.6677f, 216.7111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 162.1333f, 213.5111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 14, 198.7524f, 213.1555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 15, 239.9955f, 212.8f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Pickup_2_Doors, R.string.LeftBackFender)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 59.37778f, 173.3333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 89.59688f, 172.2667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 119.8222f, 172.2667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 148.9778f, 172.9778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 178.842f, 172.6299f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 208.3549f, 173.3333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 237.8667f, 172.2667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 270.224f, 169.4278f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 55.46667f, 205.6889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 88.88889f, 204.2667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 119.1111f, 204.9778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 220.0889f, 202.1333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 252.0889f, 202.1333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 14, 53.33334f, 236.6222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 15, 77.86667f, 238.4f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 16, 106.6667f, 236.9778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 17, 228.9778f, 238.4f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 18, 256.3556f, 234.4889f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Pickup_2_Doors, R.string.LeftDoorFrame)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 214.4f, 90.50555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 157.8667f, 95.11111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 119.4667f, 126.7799f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 82.48889f, 177.2444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 86.04445f, 233.0667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 113.4222f, 272f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 160.7111f, 269.6889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 208.8889f, 271.4667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 233.9556f, 230.9333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 233.6f, 186.1333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 235.7333f, 140.6222f));
        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Pickup_2_Doors, R.string.LeftPillar1)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 74.31111f, 157.6917f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 98.84445f, 139.9111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 121.6f, 122.4889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 151.6788f, 117.016f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 183.1111f, 116.4444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 212.2649f, 114.6719f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 240.3556f, 113.6f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Pickup_2_Doors, R.string.LeftPillar2)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 185.7167f, 97.24445f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 194.4889f, 128.5333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 194.8445f, 160.1778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 146.1333f, 190.4f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 184.183f, 189.6889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 142.5778f, 229.1639f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 183.8222f, 230.5778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 141.1556f, 271.4667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 182.7813f, 271.4667f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Pickup_2_Doors, R.string.LeftPillar3)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 147.9087f, 95.11354f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 146.4781f, 129.6045f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 143.2889f, 163.751f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 141.8667f, 199.6517f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 141.5111f, 234.8445f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 145.7778f, 270.0444f));

        }

        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Pickup_2_Doors, R.string.LeftRockerPanel)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 36.61841f, 206.0444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 74.30104f, 205.6889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 110.5778f, 205.6889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 146.8445f, 203.5743f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 181.6889f, 204.0889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 216.1688f, 202.6844f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 250.333f, 203.5556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 283.5555f, 202.8445f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Pickup_2_Doors, R.string.Hood)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 110.2222f, 273.9556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 125.5111f, 220.9778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 130.8445f, 169.8299f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 124.0819f, 124.2809f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 116.2667f, 74.85139f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 164.9778f, 264.3535f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 172.7882f, 218.5361f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 175.8271f, 168.8889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 174.2222f, 123.5611f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 162.8445f, 85.51111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 214.0444f, 246.2222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 219.0139f, 204.6222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 220.8f, 168f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 14, 218.1333f, 134.0413f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 15, 209.7778f, 99.37778f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Pickup_2_Doors, R.string.EngineCompartment)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 112.0125f, 284.2917f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 161.0667f, 277.1555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 201.6f, 262.9458f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 231.1111f, 234.6667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 237.8667f, 190.4f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 236.4444f, 143.657f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 231.8222f, 103.0507f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 196.9628f, 78.43715f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 153.7778f, 66.84444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 112.8889f, 60.26667f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Pickup_2_Doors, R.string.TrunkLid)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 251.7333f, 169.2472f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 204.0889f, 171.5556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 157.8667f, 169.7778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 111.6639f, 170.5083f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 68.45208f, 170.8445f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 251.0201f, 206.758f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 206.2222f, 206.7556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 159.6444f, 206.4f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 113.7986f, 207.1181f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 69.68889f, 207.8222f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Pickup_2_Doors, R.string.Trunk)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 89.6f, 257.0667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 89.275f, 213.8514f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 87.82222f, 173.6889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 87.46423f, 134.2247f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 89.58368f, 99.37778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 113.0705f, 73.06285f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 145.7778f, 72.71111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 174.5778f, 73.42223f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 204.1104f, 73.04514f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 231.8222f, 99.37778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 232.7111f, 135.2889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 233.2444f, 171.5556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 236.0889f, 212.0889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 14, 234.3153f, 251.1958f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Pickup_2_Doors, R.string.Roof)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 96.71111f, 238.4f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 132.9778f, 238.0444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 169.966f, 237.6993f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 204.8f, 238.4f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 230.7587f, 209.9556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 233.9556f, 168f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 226.8445f, 128.1667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 198.3826f, 101.9014f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 159.6653f, 103.634f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 124.0889f, 102.9333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 90.31111f, 105.7778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 93.85416f, 137.4222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 95.28889f, 169.7778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 14, 93.15556f, 205.3333f));

        }
    }
    public static void createCabriolet(SQLiteDatabase db, int CarPartId)
    {
        if(CarPartId == QueryCarPart.getId(db, CarBody.Cabriolet, R.string.RightFrontFender)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 244.9778f, 130.3111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 202.6667f, 127.8222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 165.6889f, 125.6889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 126.9406f, 122.4896f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 83.58715f, 117.8826f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 48.00834f, 111.4618f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 126.9479f, 154.859f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 90.48889f, 155.5556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 53.34792f, 155.9111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 93.16389f, 192.5497f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 55.46667f, 191.8222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 84.97778f, 223.4639f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 53.33333f, 223.8222f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Cabriolet, R.string.RightDoor)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 247.8153f, 163.3778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 205.1555f, 163.3778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 164.9778f, 162.6667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 119.1111f, 161.9556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 71.47639f, 156.9809f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 248.5333f, 202.4889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 205.8667f, 200.3556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 164.626f, 198.2222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 122.3253f, 197.5219f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 77.86667f, 197.8667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 248.1778f, 241.2444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 208.0035f, 241.6f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 164.9778f, 238.4f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 14, 126.5726f, 236.6222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 15, 87.46667f, 237.6889f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Cabriolet, R.string.RightBackFender)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 234.3111f, 166.7556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 202.6667f, 166.6945f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 169.9556f, 169.4319f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 140.8236f, 169.0823f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 112f, 172.2667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 81.06667f, 172.6222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 238.5778f, 197.1555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 207.6444f, 196.4444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 246.0444f, 227.7333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 214.7556f, 228.0889f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Cabriolet, R.string.RightDoorFrame)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 268.8f, 153.4222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 275.9111f, 192.8889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 274.8445f, 237.6889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 231.1111f, 254.0444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 187.7333f, 252.9778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 140.4444f, 249.7778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 95.28889f, 247.2889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 54.76146f, 223.1226f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 45.5132f, 181.5121f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 48.35556f, 138.4889f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Cabriolet, R.string.RightPillar1)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 178.4865f, 198.5802f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 141.7524f, 173.2191f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 109.1556f, 150.2222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 77.51111f, 129.2444f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Cabriolet, R.string.RightRockerPanel)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 275.9111f, 208.1729f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 239.6444f, 208.8889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 204.8f, 207.8222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 171.7333f, 206.401f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 139.0365f, 206.4132f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 105.7778f, 206.033f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 71.4743f, 202.8445f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 37.68889f, 202.8445f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Cabriolet, R.string.LeftFrontFender)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 72.88889f, 130.3111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 115.2f, 127.8222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 152.1778f, 125.6889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 190.926f, 122.4896f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 234.2795f, 117.8826f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 269.8583f, 111.4618f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 190.9188f, 154.859f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 227.3778f, 155.5556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 264.5187f, 155.9111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 224.7028f, 192.5497f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 262.4f, 191.8222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 232.8889f, 223.4639f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 264.5333f, 223.8222f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Cabriolet, R.string.LeftDoor)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 70.05139f, 163.3778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 112.7111f, 163.3778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 152.8889f, 162.6667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 198.7556f, 161.9556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 246.3903f, 156.9809f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 69.33333f, 202.4889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 112f, 200.3556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 153.2406f, 198.2222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 195.5413f, 197.5219f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 240f, 197.8667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 69.68889f, 241.2444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 109.8632f, 241.6f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 152.8889f, 238.4f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 14, 191.2941f, 236.6222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 15, 230.4f, 237.6889f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Cabriolet, R.string.LeftBackFender)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 83.55556f, 166.7556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 115.2f, 166.6945f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 147.9111f, 169.4319f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 177.0431f, 169.0823f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 205.8667f, 172.2667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 236.8f, 172.6222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 79.28889f, 197.1555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 110.2222f, 196.4444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 71.82222f, 227.7333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 103.1111f, 228.0889f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Cabriolet, R.string.LeftDoorFrame)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 49.06668f, 153.4222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 41.95557f, 192.8889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 43.02222f, 237.6889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 86.75555f, 254.0444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 130.1333f, 252.9778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 177.4222f, 249.7778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 222.5778f, 247.2889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 263.1052f, 223.1226f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 272.3535f, 181.5121f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 269.5111f, 138.4889f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Cabriolet, R.string.LeftPillar1)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 139.3802f, 198.5802f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 176.1142f, 173.2191f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 208.7111f, 150.2222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 240.3556f, 129.2444f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Cabriolet, R.string.LeftRockerPanel)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 41.95557f, 208.1729f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 78.22223f, 208.8889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 113.0667f, 207.8222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 146.1333f, 206.401f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 178.8302f, 206.4132f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 212.0889f, 206.033f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 246.3924f, 202.8445f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 280.1778f, 202.8445f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Cabriolet, R.string.Hood)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 92.8f, 259.7333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 105.6139f, 216.7111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 111.2976f, 163.742f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 105.2597f, 117.5188f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 93.15556f, 78.4f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 154.3111f, 258.3111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 168.8889f, 210.6667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 174.2222f, 163.017f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 168.1385f, 120f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 153.9993f, 79.13994f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 215.8222f, 247.6427f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 225.7837f, 209.2444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 227.5556f, 162.7858f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 14, 225.0667f, 121.0667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 15, 207.6444f, 87.99271f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Cabriolet, R.string.EngineCompartment)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 98.13333f, 276.4445f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 156.4403f, 274.6667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 205.5111f, 267.2f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 242.8445f, 241.9608f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 249.9608f, 203.2104f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 252.4399f, 165.1441f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 248.8889f, 126.0611f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 237.1555f, 94.4f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 200.8785f, 73.79861f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 151.8222f, 65.24445f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 98.48889f, 63.82222f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Cabriolet, R.string.TrunkLid)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 251.3816f, 202.8559f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 208f, 193.6f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 162.4889f, 190.766f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 117.3371f, 193.6038f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 70.40208f, 201.4212f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 244.9698f, 162.8684f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 204.2771f, 156.6222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 159.9976f, 155.5569f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 118.7587f, 158.7555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 75.02222f, 163.7333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 234.3257f, 130.3111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 200.5333f, 122.1333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 158.9333f, 119.6444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 14, 119.4667f, 122.1333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 15, 87.46667f, 126.7556f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Cabriolet, R.string.Trunk)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 260.2667f, 192.8903f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 252.4444f, 161.6177f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 229.3333f, 140.6222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 196.6316f, 131.4059f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 158.2222f, 129.9868f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 121.6f, 134.401f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 84.98229f, 142.066f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 61.51458f, 164.1024f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 54.75555f, 196.4444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 86.76563f, 207.101f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 130.4889f, 201.7778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 186.3111f, 201.4222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 228.6222f, 204.624f));

        }
    }

    public static void createVan(SQLiteDatabase db, int CarPartId)
    {
        if(CarPartId == QueryCarPart.getId(db, CarBody.Van, R.string.RightFrontFender)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 225.0667f, 140.9778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 194.1333f, 121.4122f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 165.1556f, 102.7649f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 138.6667f, 83.37778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 222.2222f, 180.4444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 193.7778f, 156.9778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 161.1771f, 139.9111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 123.0222f, 141.3368f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 178.8445f, 182.2222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 143.2889f, 165.3385f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 101.6889f, 169.7778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 69.51111f, 192.0601f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 49.06667f, 225.7733f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Van, R.string.RightFrontDoor)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 245.6889f, 153.7778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 243.9111f, 111.1115f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 214.4059f, 77.69618f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 186.3111f, 46.04445f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 146.1333f, 22.22222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 106.6667f, 20.44444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 72.9375f, 20.49306f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 58.66667f, 51.36736f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 59.73333f, 94.04444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 63.28889f, 137.7778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 213.3333f, 181.8667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 172.8f, 181.3333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 131.5556f, 182.9333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 14, 87.46667f, 181.5111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 15, 173.3333f, 224.7028f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 16, 129.0667f, 226.6667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 17, 87.46667f, 226.8445f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 18, 161.1014f, 274.3406f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 19, 123.7479f, 274.6667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 20, 88.53333f, 275.3986f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Van, R.string.RightSlidingDoor)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 236.7878f, 142.6364f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 235.7333f, 96.41944f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 210.1333f, 69.15556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 172.8f, 69.33334f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 128.3528f, 69.33334f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 88.88889f, 70.92951f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 216.8854f, 188.9778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 174.2222f, 191.1111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 135.2882f, 189.7333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 93.52778f, 189.6931f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 214.9382f, 230.5778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 172.4566f, 227.2049f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 132.2667f, 225.9556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 14, 92.97778f, 231.2889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 15, 215.1111f, 269.3333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 16, 174.3365f, 267.2f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 17, 134.6886f, 265.6f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 18, 91.9066f, 266.8445f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Van, R.string.RightBackFender)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 233.2444f, 66.31563f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 190.2347f, 67.00972f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 143.1111f, 67.02222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 96.71111f, 65.95556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 67.91111f, 95.11111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 67.55556f, 138.1333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 223.6444f, 180.8f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 173.1555f, 178.6667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 128f, 180.0889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 87.11111f, 180.8f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 220.9778f, 211.9122f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 172.6222f, 212.0889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 128.7115f, 212.4441f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 14, 86.74618f, 211.384f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 15, 240.3556f, 271.4667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 16, 232.1778f, 242.3111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 17, 113.7778f, 243.0222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 18, 83.91111f, 241.9556f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Van, R.string.RightFrontDoorFrame)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 78.93368f, 24f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 127.6444f, 21.86667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 167.1187f, 36.08889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 198.7556f, 64.1809f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 234.3111f, 102.9389f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 242.1333f, 142.3993f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 240.3556f, 181.8667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 213.3333f, 211.7333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 185.4222f, 238.7556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 173.8667f, 275.3778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 137.6f, 292.3302f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 102.0444f, 291.0243f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 67.55556f, 257.2444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 14, 64f, 209.7778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 15, 58.66667f, 160.1778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 16, 58.66667f, 113.2444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 17, 57.6f, 62.75555f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Van, R.string.RightFrameSlidingDoor)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 99.55556f, 71.64445f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 145.9556f, 68.44444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 195.5608f, 70.93715f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 234.3111f, 102.2222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 232.1885f, 146.6774f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 233.6f, 198.2392f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 232.1778f, 249.0667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 200.1778f, 287.1111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 155.3913f, 286.4f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 107.3778f, 284.6222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 70.04652f, 256.8927f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 70.4f, 203.9111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 68.62465f, 154.1382f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 14, 67.54688f, 107.5601f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Van, R.string.RightPillar1)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 188.0889f, 225.9556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 166.0483f, 196.4444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 138.6667f, 171.9111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 111.8222f, 144.1778f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Van, R.string.RightPillar2)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 262.7556f, 157.3333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 227.3795f, 156.2667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 193.7778f, 155.2f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 163.2f, 156.2649f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 129.2444f, 156.6222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 92.9816f, 157.3333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 62.22952f, 159.1111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 29.86667f, 158.4f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Van, R.string.RightPillar3)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 153.2444f, 74.48889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 147.9111f, 110.0542f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 143.6472f, 143.4722f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 141.1555f, 177.2444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 142.5778f, 208f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 142.2264f, 241.6042f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 141.8667f, 279.2889f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Van, R.string.RightPillar4)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 135.2156f, 98.06007f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 134.1524f, 129.9556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 136.891f, 168f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 137.6f, 204.2667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 141.5191f, 246.5858f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 145.7778f, 289.6f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Van, R.string.RightRockerPanel)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 262.7556f, 176.1778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 227.9111f, 173.3333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 194.4889f, 171.9111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 157.1555f, 171.5556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 120.7118f, 173.3333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 86.4f, 174.4f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 49.77778f, 174.7556f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Van, R.string.LeftFrontFender)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 92.8f, 140.9778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 123.7333f, 121.4122f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 152.7111f, 102.7649f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 179.2f, 83.37778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 95.64444f, 180.4444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 124.0889f, 156.9778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 156.6896f, 139.9111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 194.8445f, 141.3368f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 139.0222f, 182.2222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 174.5778f, 165.3385f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 216.1778f, 169.7778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 248.3556f, 192.0601f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 268.8f, 225.7733f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Van, R.string.LeftFrontDoor)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 72.17778f, 153.7778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 73.95555f, 111.1115f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 103.4608f, 77.69618f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 131.5556f, 46.04445f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 171.7333f, 22.22222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 211.2f, 20.44444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 244.9292f, 20.49306f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 259.2f, 51.36736f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 258.1333f, 94.04444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 254.5778f, 137.7778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 104.5333f, 181.8667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 145.0667f, 181.3333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 186.3111f, 182.9333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 14, 230.4f, 181.5111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 15, 144.5333f, 224.7028f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 16, 188.8f, 226.6667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 17, 230.4f, 226.8445f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 18, 156.7653f, 274.3406f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 19, 194.1187f, 274.6667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 20, 229.3333f, 275.3986f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Van, R.string.LeftSlidingDoor)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 81.07883f, 142.6364f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 82.13333f, 96.41944f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 107.7333f, 69.15556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 145.0667f, 69.33334f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 189.5139f, 69.33334f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 228.9778f, 70.92951f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 100.9812f, 188.9778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 143.6444f, 191.1111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 182.5785f, 189.7333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 224.3389f, 189.6931f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 102.9285f, 230.5778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 145.4101f, 227.2049f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 185.6f, 225.9556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 14, 224.8889f, 231.2889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 15, 102.7556f, 269.3333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 16, 143.5302f, 267.2f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 17, 183.1781f, 265.6f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 18, 225.9601f, 266.8445f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Van, R.string.LeftBackFender)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 84.62222f, 66.31563f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 127.6319f, 67.00972f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 174.7556f, 67.02222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 221.1555f, 65.95556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 249.9556f, 95.11111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 250.3111f, 138.1333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 94.22223f, 180.8f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 144.7111f, 178.6667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 189.8667f, 180.0889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 230.7556f, 180.8f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 96.88889f, 211.9122f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 145.2444f, 212.0889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 189.1552f, 212.4441f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 14, 231.1205f, 211.384f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 15, 77.51111f, 271.4667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 16, 85.68889f, 242.3111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 17, 204.0889f, 243.0222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 18, 233.9556f, 241.9556f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Van, R.string.LeftFrontDoorFrame)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 238.933f, 24f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 190.2222f, 21.86667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 150.7479f, 36.08889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 119.1111f, 64.1809f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 83.55556f, 102.9389f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 75.73334f, 142.3993f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 77.51111f, 181.8667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 104.5333f, 211.7333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 132.4444f, 238.7556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 144f, 275.3778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 180.2667f, 292.3302f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 215.8222f, 291.0243f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 250.3111f, 257.2444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 14, 253.8667f, 209.7778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 15, 259.2f, 160.1778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 16, 259.2f, 113.2444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 17, 260.2667f, 62.75555f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Van, R.string.LeftFrameSlidingDoor)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 218.3111f, 71.64445f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 171.9111f, 68.44444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 122.3059f, 70.93715f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 83.55556f, 102.2222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 85.67813f, 146.6774f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 84.26666f, 198.2392f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 85.68889f, 249.0667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 117.6889f, 287.1111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 162.4753f, 286.4f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 210.4889f, 284.6222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 247.8201f, 256.8927f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 247.4667f, 203.9111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 249.242f, 154.1382f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 14, 250.3198f, 107.5601f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Van, R.string.LeftPillar1)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 129.7778f, 225.9556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 151.8184f, 196.4444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 179.2f, 171.9111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 206.0444f, 144.1778f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Van, R.string.LeftPillar2)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 55.11111f, 157.3333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 90.48715f, 156.2667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 124.0889f, 155.2f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 154.6667f, 156.2649f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 188.6222f, 156.6222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 224.8851f, 157.3333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 255.6371f, 159.1111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 288f, 158.4f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Van, R.string.LeftPillar3)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 164.6222f, 74.48889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 169.9556f, 110.0542f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 174.2195f, 143.4722f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 176.7111f, 177.2444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 175.2889f, 208f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 175.6403f, 241.6042f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 176f, 279.2889f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Van, R.string.LeftPillar4)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 182.651f, 98.06007f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 183.7142f, 129.9556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 180.9757f, 168f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 180.2667f, 204.2667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 176.3476f, 246.5858f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 172.0889f, 289.6f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Van, R.string.LeftRockerPanel)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 55.11111f, 176.1778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 89.95555f, 173.3333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 123.3778f, 171.9111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 160.7111f, 171.5556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 197.1549f, 173.3333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 231.4667f, 174.4f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 268.0889f, 174.7556f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Van, R.string.Hood)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 130.4889f, 259.3778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 144.7111f, 220.6222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 149.8667f, 174.0444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 141.5111f, 128.5333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 134.5778f, 84.62222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 169.2444f, 251.5556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 178.4889f, 214.9222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 180.8f, 175.4667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 178.4865f, 134.2222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 171.7333f, 99.37778f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Van, R.string.EngineCompartment)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 127.2889f, 267.9111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 154.3135f, 260.0892f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 179.2f, 246.4f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 188.8f, 216.3556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 191.2889f, 179.384f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 190.4f, 144.884f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 183.1111f, 107.2f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 160f, 84.44444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 127.2889f, 74.84028f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Van, R.string.RearSwingDoors)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 250.6785f, 161.7701f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 247.5354f, 125.3583f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 223.6486f, 87.28889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 179.9292f, 81.2625f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 136.1778f, 83.38229f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 96.71111f, 84.08889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 68.9809f, 124.2667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 68.62222f, 163.7333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 228.983f, 211.3778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 183.1111f, 211.7333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 135.1111f, 213.1555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 88.44236f, 211.3906f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 232.5333f, 261.1555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 14, 183.8222f, 260.0889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 15, 134.7556f, 258.3111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 16, 87.82222f, 259.3778f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Van, R.string.BackDoorFrame)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 101.6889f, 68.8f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 140.0889f, 67.26527f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 175.2889f, 65.6f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 211.9403f, 65.70417f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 241.4222f, 95.11111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 247.1111f, 129.2444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 247.4667f, 171.9111f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 246.7556f, 211.0222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 244.6271f, 254.0444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 220.8f, 275.7333f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 184.5333f, 280f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 141.5111f, 279.2889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 102.4f, 280f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 14, 66.84444f, 251.2f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 15, 67.24618f, 209.6f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 16, 66.13333f, 172.6222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 17, 68.26667f, 133.1555f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 18, 77.15556f, 97.95556f));

        }
        else
        if(CarPartId == QueryCarPart.getId(db, CarBody.Van, R.string.Roof)) {
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 1, 57.24271f, 210.6764f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 2, 95.28889f, 212.4444f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 3, 136.1778f, 213.8667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 4, 172.8028f, 213.5115f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 5, 212.2667f, 212.8f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 6, 250.3111f, 214.5778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 7, 284.0889f, 204.6222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 8, 288f, 172.6222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 9, 284.4445f, 141.3663f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 10, 248.8889f, 131.0222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 11, 214.0444f, 131.0222f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 12, 174.2233f, 131.3778f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 13, 135.2986f, 130.6667f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 14, 93.86667f, 132.0889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 15, 57.24445f, 128.8889f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 16, 26.13333f, 137.4819f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 17, 25.77604f, 166.7556f));
            db.execSQL(QueryCarPoint.CreateInsert(CarPartId, 18, 28.44444f, 195.5528f));

        }
    }

}
