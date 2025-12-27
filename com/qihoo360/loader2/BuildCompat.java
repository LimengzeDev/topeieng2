package com.qihoo360.loader2;

import android.os.Build;
import android.os.Build.VERSION;

public class BuildCompat {
    public static final String[] a;
    public static final String[] b;
    public static final String[] c;

    static {
        String[] strArr;
        String[] strArr2;
        int i = VERSION.SDK_INT;
        if (i >= 21) {
            strArr = Build.SUPPORTED_ABIS;
            if (strArr != null) {
                strArr2 = new String[strArr.length];
                a = strArr2;
                System.arraycopy(strArr, 0, strArr2, 0, strArr2.length);
            } else {
                a = new String[]{Build.CPU_ABI, Build.CPU_ABI2};
            }
        } else {
            a = new String[]{Build.CPU_ABI, Build.CPU_ABI2};
        }
        if (i >= 21) {
            strArr = Build.SUPPORTED_32_BIT_ABIS;
            if (strArr != null) {
                strArr2 = new String[strArr.length];
                b = strArr2;
                System.arraycopy(strArr, 0, strArr2, 0, strArr2.length);
            } else {
                b = new String[]{Build.CPU_ABI, Build.CPU_ABI2};
            }
        } else {
            b = new String[]{Build.CPU_ABI, Build.CPU_ABI2};
        }
        if (i >= 21) {
            String[] strArr3 = Build.SUPPORTED_64_BIT_ABIS;
            if (strArr3 != null) {
                String[] strArr4 = new String[strArr3.length];
                c = strArr4;
                System.arraycopy(strArr3, 0, strArr4, 0, strArr4.length);
                return;
            }
            c = new String[]{Build.CPU_ABI, Build.CPU_ABI2};
            return;
        }
        c = new String[]{Build.CPU_ABI, Build.CPU_ABI2};
    }
}