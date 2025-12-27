package com.qihoo360.replugin.component.dummy;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.qihoo360.loader2.PMF;
import com.qihoo360.replugin.helper.LogRelease;

public class ForwardActivity extends Activity {
    protected void onCreate(Bundle bundle) {
        super.onCreate(null);
        String str = "ws001";
        LogRelease.d(str, "f.a: o.c");
        Intent intent = getIntent();
        if (intent == null) {
            LogRelease.b(str, "f.a: nul i");
        }
        PMF.c(this, intent);
    }
}