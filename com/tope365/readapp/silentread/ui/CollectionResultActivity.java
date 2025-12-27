package com.tope365.readapp.silentread.ui;

import android.widget.ImageView;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.silentread.entity.SilentExamTestUpdateResponse.SilentExamTestUpdateModel;

@Route(name = "收藏答题结果页", path = "/silentread/collectionresult")
public class CollectionResultActivity extends BaseMvcActivity {
    private ImageView ivHead;
    private ImageView ivResultStatus;
    private ImageView ivShine;
    private SilentExamTestUpdateModel model;
    private TextView tvAnalysis;
    private TextView tvLeftTime;
    private TextView tvRightNum;
    private TextView tvRightRate;
    private TextView tvWrongNum;

    public void initBefore() {
    }

    public void initView() {
    }

    public void initdata() {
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