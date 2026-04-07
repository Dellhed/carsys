package ru.carsys.dpm_555;

import android.util.Log;

import androidx.annotation.NonNull;

public class Report {
    private final String TAG = "Report";

    private char start;
    private char command;
    private short[] word = new short[6];
    private char status;
    private char cs;

    private final int Len = 16;

    public Report()
    {
        start = 0;
        command = 0;
        word = new short[6];
        status = 0;
        cs = 0;
    }

    public Report(char Command, char RW)
    {
        start = 0xFF;
        command = Command;
        word = new short[6];
        status = RW;
        cs = 0;
    }

    public char getCommand()
    {
        return command;
    }

    public void setCommand(char Command)
    {
        command = Command;
    }

    public short getWord(int Index)
    {
        return word[Index];
    }

    public void setWord(int Index, short Word)
    {
        word[Index] = Word;
    }

    public char getStatus()
    {
        return status;
    }

    public char getLen()
    {
        return Len;
    }

    public void setStatus(char Status)
    {
        start = Status;
    }

    public boolean Load(byte[] Data)
    {
        start = (char) (Data[0] & 0xFF);
        command = (char) (Data[1] & 0xFF);
        word = new short[6];
        word[0] = (short) (Data[2] & 0xFF | (Data[3] & 0xFF) << 8);
        word[1] = (short) (Data[4] & 0xFF | (Data[5] & 0xFF) << 8);
        word[2] = (short) (Data[6] & 0xFF | (Data[7] & 0xFF) << 8);
        word[3] = (short) (Data[8] & 0xFF | (Data[9] & 0xFF) << 8);
        word[4] = (short) (Data[10] & 0xFF | (Data[11] & 0xFF) << 8);
        word[5] = (short) (Data[12] & 0xFF | (Data[13] & 0xFF) << 8);
        status = (char) (Data[14] & 0xFF);
        cs = (char) (Data[15] & 0xFF);

        if((0xFF & start) != 0xFF)
        {
            if(DebugActivity.DEBUG)
            {
                Log.i(TAG, " . Start: \"" + String.format("0x%02X", (0xFF & start)) + "\"");
            }
            return false;
        }
        if((cs & 0xFF) != (calcChecksum(Data) & 0xFF))
        {
            if(DebugActivity.DEBUG)
            {
                Log.i(TAG, " . In check sum: \"" + String.format("0x%02X", (0xFF & cs)) + "\"");
                Log.i(TAG, " . Calc check sum: \"" + String.format("0x%02X", (0xFF & calcChecksum(Data))) + "\"");
            }
            return false;
        }
        return true;
    }

    public byte[] ToByteArray() {
        byte[] Buffer = new byte[Len];
        Buffer[0] = (byte) 0xFF;
        Buffer[1] = (byte) command;
        Buffer[2] = (byte) (word[0] & 0xFF);
        Buffer[3] = (byte) ((word[0] >> 8) & 0xFF);
        Buffer[4] = (byte) (word[1] & 0xFF);
        Buffer[5] = (byte) ((word[1] >> 8) & 0xFF);
        Buffer[6] = (byte) (word[2] & 0xFF);
        Buffer[7] = (byte) ((word[2] >> 8) & 0xFF);
        Buffer[8] = (byte) (word[3] & 0xFF);
        Buffer[9] = (byte) ((word[3] >> 8) & 0xFF);
        Buffer[10] = (byte) (word[4] & 0xFF);
        Buffer[11] = (byte) ((word[4] >> 8) & 0xFF);
        Buffer[12] = (byte) (word[5] & 0xFF);
        Buffer[13] = (byte) ((word[5] >> 8) & 0xFF);
        Buffer[14] = (byte) status;
        Buffer[15] = (byte) calcChecksum(Buffer);
        return Buffer;
    }

    private char calcChecksum(@NonNull byte[] data)
    {
        char summ = 0;
        for (int i = 1; i < Len - 1; i++)
        {
            summ += (char) (data[i] & 0xFF);
        }
        return (char) ((char)(~summ)+1);
    }
}
