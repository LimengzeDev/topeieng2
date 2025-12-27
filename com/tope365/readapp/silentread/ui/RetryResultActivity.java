package com.tope365.readapp.silentread.ui;

import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.silentread.entity.SilentExamTestUpdateResponse.SilentExamTestUpdateModel;
import com.tpln.core.router.provider.StatisticService;

@Route(name = "重新答题结果页", path = "/silentread/retryresult")
public class RetryResultActivity extends BaseMvcActivity implements OnClickListener {
    private int isFavorite;
    private ImageView ivCollect;
    private ImageView ivResultStatus;
    private ImageView ivShine;
    private StatisticService mStatisticService;
    private SilentExamTestUpdateModel model;
    private LinearLayout operationLayout;
    private LinearLayout operationLayout2;
    private TextView tvAnalysis;
    private TextView tvAnalysis2;
    private TextView tvBooklevel;
    private TextView tvMsg;
    private TextView tvNextModule;
    private TextView tvNextModule2;
    private TextView tvRate;
    private TextView tvRightNum;
    private TextView tvTime;
    private TextView tvTips;
    private TextView tvTryAgain;
    private TextView tvWrongNum;

    private void collectOrUncollectBook() {
    }

    private String getAnswer(int i) {
        return null;
    }

    private void toAnalyze() {
    }

    private void toRecommendPage() {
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

    public <E> void onSuccess(int i, String str, E e) {
    }

    public void onfail(int i, String str) {
    }

    public void reflash() {
    }

    public boolean setHasWL() {
        return false;
    }

    public String setTag() {
        return null;
    }

    public int setXMLView() {
        return 0;
    }
}