package com.tpln.authentication;

import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import s.h.e.l.l.C;

public class SettingActivity extends Activity {
    private static final String TAG = SettingActivity.class.getSimpleName();
    private ImageView back;
    private RadioButton blackBtn;
    private RadioGroup colorChoose;
    private String colorMode;
    private String compareType;
    private RadioButton customBtn;
    private RadioButton idSrcBtn;
    private boolean isPlayVoice;
    private boolean isRecord;
    private boolean isShowFail;
    private boolean isShowSuccess;
    private RadioButton noneSrcBtn;
    private SlipButton playVoice;
    private SlipButton recordVideo;
    private SlipButton showFailPage;
    private SlipButton showSuccessPage;
    private RadioGroup srcChoose;
    private RadioButton whiteBtn;

    static {
        C.i(167772189);
    }

    private void init() {
    }

    protected native void onCreate(Bundle bundle);

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return false;
    }
}