package com.tpln.crashlib.crash;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.List;
import s.h.e.l.l.C;

public class CrashDetailsActivity extends AppCompatActivity implements OnClickListener {
    public static final String IntentKey_FilePath = "IntentKey_FilePath";
    private List<Class> activitiesClass;
    private String crashContent;
    private String filePath;
    private Handler handler;
    private LinearLayout mActivityCrashList;
    private ImageView mIvScreenShot;
    private LinearLayout mLlBack;
    private LinearLayout mProgressView;
    private ScrollView mScrollViewCrashDetails;
    private TextView mTvContent;
    private TextView mTvCopy;
    private TextView mTvProgressbarMsg;
    private TextView mTvScreenshot;
    private TextView mTvShare;
    private String matchErrorInfo;

    /* renamed from: com.tpln.crashlib.crash.CrashDetailsActivity$2 */
    class AnonymousClass2 implements Runnable {
        final /* synthetic */ CrashDetailsActivity this$0;
        final /* synthetic */ Bitmap val$bitmap;

        AnonymousClass2(CrashDetailsActivity crashDetailsActivity, Bitmap bitmap) {
        }

        public void run() {
        }
    }

    /* renamed from: com.tpln.crashlib.crash.CrashDetailsActivity$3 */
    class AnonymousClass3 implements Runnable {
        final /* synthetic */ CrashDetailsActivity this$0;
        final /* synthetic */ Bitmap val$bitmapCompress;

        AnonymousClass3(CrashDetailsActivity crashDetailsActivity, Bitmap bitmap) {
        }

        public void run() {
        }
    }

    /* renamed from: com.tpln.crashlib.crash.CrashDetailsActivity$4 */
    class AnonymousClass4 implements Runnable {
        final /* synthetic */ CrashDetailsActivity this$0;
        final /* synthetic */ String val$msg;

        AnonymousClass4(CrashDetailsActivity crashDetailsActivity, String str) {
        }

        public void run() {
        }
    }

    static {
        C.i(167772190);
    }

    static /* synthetic */ void access$600(CrashDetailsActivity crashDetailsActivity, Bitmap bitmap) {
    }

    private void initDatas() {
    }

    private void initFindViewById() {
    }

    private void initIntent() {
    }

    private void initListener() {
    }

    private void initView() {
    }

    private void savePicture(Bitmap bitmap) {
    }

    private void saveScreenShot() {
    }

    private void shareLogs() {
    }

    private void showToast(String str) {
    }

    public void dismissProgressLoading() {
    }

    @SensorsDataInstrumented
    public void onClick(View view) {
    }

    protected native void onCreate(Bundle bundle);

    protected void onDestroy() {
    }

    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
    }

    public void putTextIntoClip() {
    }

    public void showProgressLoading(String str) {
    }
}