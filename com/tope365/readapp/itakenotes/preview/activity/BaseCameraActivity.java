package com.tope365.readapp.itakenotes.preview.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import com.readapp.common.mvvm.base.BaseVmActivity;
import java.io.File;
import opencv.xiaowei.listeners.CameraPhotoListener;
import org.opencv.android.BaseLoaderCallback;
import org.opencv.android.JavaCameraView;

public abstract class BaseCameraActivity extends BaseVmActivity {
    private JavaCameraView cameraView;
    public Intent intent;
    private CameraPhotoListener mCameraPhotoListener;
    private BaseLoaderCallback mLoaderCallback;
    private String[] permissions;
    private RelativeLayout relTopContainer;
    private Bundle savedInstanceState;

    /* renamed from: com.tope365.readapp.itakenotes.preview.activity.BaseCameraActivity$1 */
    class AnonymousClass1 extends BaseLoaderCallback {
        final /* synthetic */ BaseCameraActivity this$0;

        AnonymousClass1(BaseCameraActivity baseCameraActivity, Context context) {
        }

        public void onManagerConnected(int i) {
        }
    }

    static /* synthetic */ void access$100(BaseCameraActivity baseCameraActivity) {
    }

    private void refreshCamera() {
    }

    public abstract void cropSuccess(String str);

    public abstract View getTopContainerView();

    public void init() {
    }

    protected void onActivityResult(int i, int i2, Intent intent) {
    }

    protected void onCreate(Bundle bundle) {
    }

    public abstract void onCreateView(Bundle bundle);

    protected void onDestroy() {
    }

    protected void onPause() {
    }

    protected void onResume() {
    }

    public void swapCamera() {
    }

    public void takingPhotos(String str, String str2) {
    }

    public abstract void takingPhotosSuccess(byte[] bArr, File file);
}