package com.xs.utils;

import android.app.Activity;
import android.content.Context;
import android.media.AudioRecord;
import android.os.Build.VERSION;
import android.text.TextUtils;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import java.util.ArrayList;

public class AuthorityUtils {
    public static boolean permissionChecksRequest(Activity activity, String[] strArr, int i) {
        ArrayList arrayList = new ArrayList();
        boolean z = true;
        if (VERSION.SDK_INT < 23) {
            return true;
        }
        for (String str : strArr) {
            if (ContextCompat.checkSelfPermission(activity, str) == -1) {
                arrayList.add(str);
            }
        }
        if (arrayList.size() > 0) {
            ActivityCompat.requestPermissions(activity, (String[]) arrayList.toArray(new String[arrayList.size()]), i);
            z = false;
        }
        return z;
    }

    private static boolean isHasPermission() {
        AudioRecord audioRecord = new AudioRecord(1, 16000, 16, 2, AudioRecord.getMinBufferSize(16000, 16, 2));
        try {
            audioRecord.startRecording();
        } catch (IllegalStateException e) {
            e.printStackTrace();
        }
        if (audioRecord.getRecordingState() != 3) {
            return false;
        }
        audioRecord.stop();
        audioRecord.release();
        return true;
    }

    public static boolean permissionChecks(Context context, String str) {
        boolean z = true;
        if (VERSION.SDK_INT < 23) {
            if (TextUtils.equals(str, "android.permission.RECORD_AUDIO")) {
            }
            return true;
        }
        if (ContextCompat.checkSelfPermission(context, str) == -1) {
            z = false;
        }
        return z;
    }
}