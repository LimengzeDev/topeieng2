package com.tope365.readapp.maincomponent.ui.activity.personal;

import android.os.Handler;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.OnScrollListener;
import com.readapp.basecommonnet.interfaces.OnServerResponseListener;
import com.readapp.common.mvvm.adapter.BaseAdapter;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;

public class InitiationDetailActivity extends BaseMvcActivity implements OnClickListener {
    private static final String TAG = InitiationDetailActivity.class.getSimpleName();
    private String createTime;
    private RecyclerView initiationDetailRv;
    private BaseAdapter initiationPassbookDetailAdapter;
    private int lastVisibleItem;
    private LinearLayoutManager linearLayoutManager;
    private int mCurrentPage;
    private Handler mHandler;
    private OnScrollListener mOnScrollListener;
    private RelativeLayout netError;
    private String newcreateTime;
    private TextView noData;
    private OnServerResponseListener onServerResponseListener;

    static /* synthetic */ void access$300(InitiationDetailActivity initiationDetailActivity) {
    }

    private void loadPage() {
    }

    public void initBefore() {
    }

    public void initView() {
    }

    public void initdata() {
    }

    @SensorsDataInstrumented
    public void onClick(View view) {
    }

    public void onDestroy() {
    }

    public void reflash() {
    }

    public boolean setHasWL() {
        return true;
    }

    public String setTag() {
        return null;
    }

    public int setXMLView() {
        return 0;
    }
}