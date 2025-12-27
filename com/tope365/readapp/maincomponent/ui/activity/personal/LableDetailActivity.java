package com.tope365.readapp.maincomponent.ui.activity.personal;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View.OnClickListener;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView.OnScrollListener;
import com.readapp.basecommonnet.interfaces.OnServerResponseListener;
import com.readapp.basecommonnet.retrofit.newModel.FavoriteSentenceModel.RecordsBean;
import com.readapp.basecommonnet.retrofit.newModel.StudentSentenceTagModel;
import com.readapp.common.mvvm.adapter.BaseAdapter.OnItemDeleteClickListener;
import com.readapp.common.mvvm.base.BaseBlueTitleActivity;
import com.tope365.readapp.maincomponent.ui.adapter.FavoriteSentenceAdapter;
import com.tope365.readapp.maincomponent.ui.view.SentenceLabelEditDialog;
import com.tpln.refactor.databinding.ActivityLableDetailBinding;
import java.util.ArrayList;
import java.util.List;
import s.h.e.l.l.C;

public class LableDetailActivity extends BaseBlueTitleActivity {
    public static List<RecordsBean> datas = new ArrayList();
    private ActivityLableDetailBinding binding;
    private int lastVisibleItem;
    private boolean loadMore;
    private FavoriteSentenceAdapter mAdapter;
    private int mCurrentPage;
    private OnItemDeleteClickListener<RecordsBean> mDeleteClickListener;
    private Handler mHandler;
    private LinearLayoutManager mLayoutManager;
    private OnClickListener mOnClickListener;
    private OnScrollListener mOnScrollListener;
    private String name;
    private OnServerResponseListener onServerResponseListener;
    private SentenceLabelEditDialog sentenceLabelEditDialog;
    private StudentSentenceTagModel.RecordsBean sentenceLable;
    private String sentenceTagID;

    static {
        C.i(167772181);
    }

    static /* synthetic */ void access$1000(LableDetailActivity lableDetailActivity, String str) {
    }

    static /* synthetic */ void access$700(LableDetailActivity lableDetailActivity) {
    }

    static /* synthetic */ void access$900(LableDetailActivity lableDetailActivity) {
    }

    private void deleteItem() {
    }

    private void loadPage() {
    }

    private void request(String str) {
    }

    public void init() {
    }

    protected void onActivityResult(int i, int i2, Intent intent) {
    }

    protected native void onCreate(Bundle bundle);

    protected void onDestroy() {
    }
}