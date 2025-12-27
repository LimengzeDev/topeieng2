package com.tpln.authentication;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.webank.mbank.wehttp2.WeOkHttp;

public class FaceVerifyDemoActivity extends Activity {
    private static final long CLICK_GAP = 1000;
    private static final int SETTING_ACTIVITY = 2;
    private static final String TAG = "FaceVerifyDemoActivity";
    private AppHandler appHandler;
    private String appId;
    private long clickTime;
    private String color;
    private String compareType;
    private String faceId;
    private Button faceVerifyReflect;
    private String id;
    private EditText idNoEt;
    private boolean isPlayVoice;
    private boolean isRecordVideo;
    private boolean isShowFail;
    private boolean isShowSuccess;
    private String keyLicence;
    private WeOkHttp myOkHttp;
    private String name;
    private EditText nameEt;
    private String nonce;
    private String orderNo;
    private ProgressDialog progressDlg;
    private ImageView settingIv;
    private SignUseCase signUseCase;
    private TextView sitEnv;
    private String userId;

    static /* synthetic */ void access$800(FaceVerifyDemoActivity faceVerifyDemoActivity, String str) {
    }

    private void getSign(String str) {
    }

    private void initHttp() {
    }

    private void initProgress() {
    }

    private void initViews() {
    }

    private void setListeners() {
    }

    public void getFaceId(String str) {
    }

    public void hideLoading() {
    }

    protected void onActivityResult(int i, int i2, Intent intent) {
    }

    protected void onCreate(Bundle bundle) {
    }

    public void openCloudFaceService(String str) {
    }

    public void startFaceIdNetwork(String str) {
    }
}