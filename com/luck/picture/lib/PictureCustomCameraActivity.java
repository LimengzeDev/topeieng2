package com.luck.picture.lib;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.luck.picture.lib.camera.CustomCameraView;
import com.luck.picture.lib.dialog.PictureCustomDialog;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import s.h.e.l.l.C;

public class PictureCustomCameraActivity extends PictureSelectorCameraEmptyActivity {
    private static final String TAG = PictureCustomCameraActivity.class.getSimpleName();
    protected boolean isEnterSetting;
    private CustomCameraView mCameraView;

    static {
        C.i(167772164);
    }

    private /* synthetic */ void b(String str, ImageView imageView) {
    }

    @SensorsDataInstrumented
    private /* synthetic */ void d(PictureCustomDialog pictureCustomDialog, View view) {
    }

    @SensorsDataInstrumented
    private /* synthetic */ void f(PictureCustomDialog pictureCustomDialog, View view) {
    }

    private void requestCamera() {
    }

    public /* synthetic */ void c(String str, ImageView imageView) {
    }

    public /* synthetic */ void e(PictureCustomDialog pictureCustomDialog, View view) {
    }

    public /* synthetic */ void g(PictureCustomDialog pictureCustomDialog, View view) {
    }

    protected void initView() {
    }

    public boolean isImmersive() {
        return false;
    }

    public void onBackPressed() {
    }

    protected native void onCreate(Bundle bundle);

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return false;
    }

    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
    }

    protected void onResume() {
    }

    protected void showPermissionsDialog(boolean z, String[] strArr, String str) {
    }
}