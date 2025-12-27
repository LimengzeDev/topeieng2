package com.xs.utils;

public class IpUtils {
    public static boolean isIp(String str) {
        str = removeSpace(str);
        if (str.matches("\\d{1,3}\\.\\d{1,3}\\.\\d{1,3}\\.\\d{1,3}")) {
            String[] split = str.split("\\.");
            if (Integer.parseInt(split[0]) < 255 && Integer.parseInt(split[1]) < 255 && Integer.parseInt(split[2]) < 255 && Integer.parseInt(split[3]) < 255) {
                return true;
            }
        }
        return false;
    }

    private static String removeSpace(String str) {
        String str2;
        while (true) {
            str2 = " ";
            if (!str.startsWith(str2)) {
                break;
            }
            str = str.substring(1, str.length()).trim();
        }
        while (str.endsWith(str2)) {
            str = str.substring(0, str.length() - 1).trim();
        }
        return str;
    }
}