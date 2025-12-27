package com.qihoo360.replugin.packages;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.qihoo360.loader2.MP;
import com.qihoo360.loader2.PluginUtils;
import com.qihoo360.replugin.base.IPC;
import com.qihoo360.replugin.helper.LogDebug;
import com.qihoo360.replugin.model.PluginInfo;

public class PluginInfoUpdater {

    private static class UpdateReceiver extends BroadcastReceiver {
        public void onReceive(Context context, Intent intent) {
            if (TextUtils.equals(intent.getAction(), "com.qihoo360.replugin.pms.ACTION_UPDATE_INFO")) {
                PluginInfoUpdater.b(intent);
            }
        }

        private UpdateReceiver() {
        }
    }

    private static boolean b(Intent intent) {
        boolean z = LogDebug.a;
        String str = "PluginInfoUpdater";
        if (z) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("onReceiveUpdateInfo: in=");
            stringBuilder.append(intent);
            LogDebug.e(str, stringBuilder.toString());
        }
        String stringExtra = intent.getStringExtra("pn");
        if (TextUtils.isEmpty(stringExtra)) {
            return false;
        }
        PluginInfo b = MP.b(stringExtra, false);
        if (b == null) {
            return false;
        }
        String str2 = PluginInfo.PI_USED;
        if (intent.hasExtra(str2)) {
            boolean booleanExtra = intent.getBooleanExtra(str2, false);
            if (z) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("onReceiveUpdateInfo: pn=");
                stringBuilder2.append(stringExtra);
                stringBuilder2.append("; setIsUsed=");
                stringBuilder2.append(booleanExtra);
                LogDebug.e(str, stringBuilder2.toString());
            }
            b.setIsUsed(booleanExtra);
        }
        return true;
    }

    static void d(Context context, String str, boolean z) {
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("updateIsUsed: Prepare to send broadcast, pn=");
            stringBuilder.append(str);
            stringBuilder.append("; used=");
            stringBuilder.append(z);
            LogDebug.e("PluginInfoUpdater", stringBuilder.toString());
        }
        Intent uniqueKeyTreeMap = new UniqueKeyTreeMap("com.qihoo360.replugin.pms.ACTION_UPDATE_INFO");
        uniqueKeyTreeMap.putExtra("pn", str);
        uniqueKeyTreeMap.putExtra(PluginInfo.PI_USED, z);
        IPC.sendLocalBroadcast2All(context, uniqueKeyTreeMap);
    }

    public static Context c(Context context) {
        PluginUtils.a(context).b(new UpdateReceiver(), new UniqueKeyTreeMap("com.qihoo360.replugin.pms.ACTION_UPDATE_INFO"));
        return;
    }
}