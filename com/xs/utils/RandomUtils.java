package com.xs.utils;

import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import java.math.RoundingMode;
import java.text.DecimalFormat;

public class RandomUtils {
    private static final String TAG = "RandomUtils";

    public static double getRandomForMute() {
        String str = TAG;
        double d = 0.1d;
        double random = (Math.random() * 0.15d) + 0.1d;
        try {
            DecimalFormat uniqueKeyTreeMap = new UniqueKeyTreeMap("#.00");
            uniqueKeyTreeMap.setRoundingMode(RoundingMode.DOWN);
            d = Double.parseDouble(uniqueKeyTreeMap.format(random));
        } catch (Exception e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("random parse failed,randomTemp: ");
            stringBuilder.append(random);
            LocalLog.d(str, stringBuilder.toString());
            e.printStackTrace();
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("random for mute: ");
        stringBuilder2.append(d);
        LocalLog.d(str, stringBuilder2.toString());
        return d;
    }
}