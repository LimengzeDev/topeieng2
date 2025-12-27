package com.tpln.message.activity;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.core.utils.mediaplayer.MediaPlayerUtil;
import com.tpln.message.databinding.MsgActivityDetailJinbiBinding;
import com.tpln.message.databinding.MsgItemJinbiBinding;
import com.tpln.message.model.NameValuePairs;
import com.tpln.message.provider.MessageService;
import com.tpln.message.viewmodel.GoldViewModel;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.view.adapter.BaseRVSimpleAdapter;
import com.tpln.view.widget.xrecyclerview.XRecyclerView;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010 \u001a\u00020!H\u0016J\b\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020%H\u0002J\b\u0010&\u001a\u00020%H\u0002J\b\u0010'\u001a\u00020\rH\u0016J\b\u0010(\u001a\u00020%H\u0016J\b\u0010)\u001a\u00020%H\u0016J\b\u0010*\u001a\u00020%H\u0016J\b\u0010+\u001a\u00020,H\u0016J\b\u0010-\u001a\u00020%H\u0014J\b\u0010.\u001a\u00020%H\u0002J\b\u0010/\u001a\u00020%H\u0002R'\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u00068BX\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u000e\u0010\f\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u000b\u001a\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0013\u001a\u0004\u0018\u00010\u00148BX\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u000b\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0018\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u001b\u001a\u00020\u001c8BX\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u000b\u001a\u0004\b\u001d\u0010\u001e¨\u00060"}, d2 = {"Lcom/tpln/message/activity/GoldMessageListActivity;", "Lcom/tpln/message/activity/PageMessageActivity;", "Lcom/tpln/message/databinding/MsgActivityDetailJinbiBinding;", "Lcom/tpln/message/model/NameValuePairs;", "()V", "adapter", "Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "Lcom/tpln/message/databinding/MsgItemJinbiBinding;", "getAdapter", "()Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "adapter$delegate", "Lkotlin/Lazy;", "mItemGoldCount", "", "mLayoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getMLayoutManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "mLayoutManager$delegate", "mMessageProvider", "Lcom/tpln/message/provider/MessageService;", "getMMessageProvider", "()Lcom/tpln/message/provider/MessageService;", "mMessageProvider$delegate", "mNotGetGoldCount", "mediaPlayerUtil", "Lcom/tpln/core/utils/mediaplayer/MediaPlayerUtil;", "viewModel", "Lcom/tpln/message/viewmodel/GoldViewModel;", "getViewModel", "()Lcom/tpln/message/viewmodel/GoldViewModel;", "viewModel$delegate", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "bindXRecyclerView", "Lcom/tpln/view/widget/xrecyclerview/XRecyclerView;", "blankDataDisplay", "", "dissMedia", "getLayoutId", "initData", "initObserve", "initView", "isShowEmptyWithNoData", "", "onDestroy", "playGoldAnim", "requestNotGetGoldCount", "enmessage_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: GoldMessageListActivity.kt */
public final class GoldMessageListActivity extends PageMessageActivity<MsgActivityDetailJinbiBinding, NameValuePairs> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @NotNull
    private final Lazy adapter$delegate;
    private int mItemGoldCount;
    @NotNull
    private final Lazy mLayoutManager$delegate;
    @NotNull
    private final Lazy mMessageProvider$delegate;
    private int mNotGetGoldCount;
    @NotNull
    private final MediaPlayerUtil mediaPlayerUtil;
    @NotNull
    private final Lazy viewModel$delegate;

    public static final /* synthetic */ void access$blankDataDisplay(GoldMessageListActivity goldMessageListActivity) {
    }

    public static final /* synthetic */ void access$dissMedia(GoldMessageListActivity goldMessageListActivity) {
    }

    public static final /* synthetic */ void access$playGoldAnim(GoldMessageListActivity goldMessageListActivity) {
    }

    public static final /* synthetic */ void access$requestNotGetGoldCount(GoldMessageListActivity goldMessageListActivity) {
    }

    public static final /* synthetic */ void access$setMItemGoldCount$p(GoldMessageListActivity goldMessageListActivity, int i) {
    }

    public static final /* synthetic */ void access$setMNotGetGoldCount$p(GoldMessageListActivity goldMessageListActivity, int i) {
    }

    public static /* synthetic */ void b(GoldMessageListActivity goldMessageListActivity, View view) {
    }

    private final void blankDataDisplay() {
    }

    private final void dissMedia() {
    }

    private final BaseRVSimpleAdapter<NameValuePairs, MsgItemJinbiBinding> getAdapter() {
        return null;
    }

    private final LinearLayoutManager getMLayoutManager() {
        return null;
    }

    private final MessageService getMMessageProvider() {
        return null;
    }

    private final GoldViewModel getViewModel() {
        return null;
    }

    @SensorsDataInstrumented
    /* renamed from: initView$lambda-3 */
    private static final void m400initView$lambda-3(GoldMessageListActivity goldMessageListActivity, View view) {
    }

    private final void playGoldAnim() {
    }

    private final void requestNotGetGoldCount() {
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Nullable
    public View _$_findCachedViewById(int i) {
        return null;
    }

    @NotNull
    public BaseViewModel bindVm() {
        return null;
    }

    @NotNull
    public XRecyclerView bindXRecyclerView() {
        return null;
    }

    public int getLayoutId() {
        return 0;
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }

    public boolean isShowEmptyWithNoData() {
        return false;
    }

    protected void onDestroy() {
    }
}