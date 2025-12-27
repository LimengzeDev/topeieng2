package com.xs.utils;

public class MuteUtils {
    private static final String TAG = "MuteUtils";

    public static byte[] getMuteByte(long j, int i, int i2) {
        int randomForMute = (int) (((double) ((j * ((long) i)) * ((long) i2))) * RandomUtils.getRandomForMute());
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("muteByteSize: ");
        stringBuilder.append(randomForMute);
        LocalLog.d(TAG, stringBuilder.toString());
        return new byte[randomForMute];
    }
}