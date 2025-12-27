package com.tpln.crashlib.crash;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.io.File;
import java.util.List;
import s.h.e.l.l.C;

@Route(name = "崩溃日志列表页", path = "/tplink/crash/list")
public class CrashListActivity extends AppCompatActivity implements OnClickListener {
    private CrashInfoAdapter crashInfoAdapter;
    private List<File> fileList;
    private Handler handler;
    private LinearLayout mActivityCrashList;
    private LinearLayout mLlBack;
    private RecyclerView mRecycleView;
    private SwipeRefreshLayout mSwipeRefreshLayout;
    private TextView mTvDelete;
    private ProgressDialog progressDialog;

    static {
        C.i(167772191);
    }

    static /* synthetic */ void access$000(CrashListActivity crashListActivity) {
    }

    static /* synthetic */ void access$200(CrashListActivity crashListActivity) {
    }

    static /* synthetic */ void access$400(CrashListActivity crashListActivity) {
    }

    private void deleteAll() {
    }

    private void getCrashList() {
    }

    private void initAdapter() {
    }

    private void initCrashFileList() {
    }

    private void initFindViewById() {
    }

    private void initListener() {
    }

    private void initRefreshView() {
    }

    private void initViews() {
    }

    public static void openLink(Context context, String str) {
    }

    @SensorsDataInstrumented
    public void onClick(View view) {
    }

    protected native void onCreate(Bundle bundle);

    protected void onDestroy() {
    }
}