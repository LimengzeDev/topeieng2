package com.tpln.crashlib.crash;

import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import androidx.appcompat.app.AppCompatActivity;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import s.h.e.l.l.C;

public class CrashTestActivity extends AppCompatActivity implements OnClickListener {
    static {
        C.i(167772192);
    }

    @SensorsDataInstrumented
    public void onClick(View view) {
    }

    protected native void onCreate(Bundle bundle);
}